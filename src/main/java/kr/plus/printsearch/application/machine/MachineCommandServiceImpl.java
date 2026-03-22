package kr.plus.printsearch.application.machine;

import kr.plus.printsearch.domain.machine.Machine;
import kr.plus.printsearch.domain.machine.convert.MachineConverter;
import kr.plus.printsearch.domain.machine.dto.RequestCreateMachine;
import kr.plus.printsearch.domain.machine.dto.RequestUpdateMachine;
import kr.plus.printsearch.domain.machine.dto.ResponseCreateMachine;
import kr.plus.printsearch.domain.machine.dto.ResponseUpdateMachine;
import kr.plus.printsearch.domain.machine.entity.MachineEntity;
import kr.plus.printsearch.domain.machine.repo.MachineEntityCommandRepo;
import kr.plus.printsearch.domain.machine.repo.MachineEntityQueryRepo;
import kr.plus.printsearch.domain.machine.service.MachineCommandService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
public class MachineCommandServiceImpl implements MachineCommandService {

    private final MachineEntityCommandRepo machineEntityCommandRepo;
    private final MachineEntityQueryRepo machineEntityQueryRepo;

    public MachineCommandServiceImpl(MachineEntityCommandRepo machineEntityCommandRepo, MachineEntityQueryRepo machineEntityQueryRepo) {
        this.machineEntityCommandRepo = machineEntityCommandRepo;
        this.machineEntityQueryRepo = machineEntityQueryRepo;
    }

    @Override
    @Transactional
    public ResponseCreateMachine createMachine(RequestCreateMachine request) {

        boolean isExistModelName = machineEntityQueryRepo.existsByModelNameContaining(request.getModelName());

        //TODO : Bad Request 반환
        if(!isExistModelName) throw new IllegalArgumentException("model name exist");

        return MachineConverter.toCreateResponse( machineEntityCommandRepo.save(
                MachineEntity.of(
                        request.getManufacturerId(),
                        request.getModelName(),
                        request.getColorType(),
                        request.getConsumableUsageType(),
                        request.getFaxType(),
                        request.getScanType(),
                        request.getPrice()
                )
        ));
    }

    @Override
    @Transactional
    public ResponseUpdateMachine updateMachine(RequestUpdateMachine request) {

        //TODO : 404 ERROR Custom Error
        MachineEntity entity =
            machineEntityCommandRepo.findMachineEntityByPublicId(request.getMachinePublicId())
                    .orElseThrow(() -> new IllegalArgumentException("machine not exist"));

        Machine updatedDomain = updateDomain(entity,  request);
        entity.apply(updatedDomain);
        return MachineConverter.toUpdateResponse(entity);
    }

    private Machine updateDomain(MachineEntity entity, RequestUpdateMachine request) {
        Machine domain = MachineConverter.toDomain(entity);
        domain.updateModelName(request.getModelName());
        domain.updateColorType(request.getColorType());
        domain.updateConsumableUsageType(request.getConsumableUsageType());
        domain.updateFaxType(request.getFaxType());
        domain.updateScanType(request.getScanType());
        domain.updatePrice(request.getPrice());
        return domain;
    }

    @Override
    @Transactional
    public void deleteMachine(String publicId) {
        MachineEntity entity = machineEntityCommandRepo.findMachineEntityByPublicId(publicId).orElseThrow(
                () -> new IllegalArgumentException("machine not exist")
        );

        machineEntityCommandRepo.delete(entity);
    }
}
