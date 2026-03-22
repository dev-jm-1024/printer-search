package kr.plus.printsearch.application.machine;

import kr.plus.printsearch.domain.machine.repo.MachineEntityQueryRepo;
import kr.plus.printsearch.domain.machine.service.MachineQueryService;
import kr.plus.printsearch.domain.machine.view.ViewMachineDetail;
import kr.plus.printsearch.domain.machine.view.ViewMachineSummary;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Slf4j
@Service
public class MachineQueryServiceImpl implements MachineQueryService {

    private final MachineEntityQueryRepo  machineEntityQueryRepo;

    public MachineQueryServiceImpl(MachineEntityQueryRepo machineEntityQueryRepo) {
        this.machineEntityQueryRepo = machineEntityQueryRepo;
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<String> getMachineEntityByPublicId(String publicId) {
        return machineEntityQueryRepo.findMachineEntityByPublicId(publicId);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ViewMachineSummary> getViewMachineSummary(int page, int size) {
        Pageable pageable  = PageRequest.of(page, size, Sort.by(Sort.Direction.ASC, "modelName"));
        return machineEntityQueryRepo.findMachineEntitiesByPageable(pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public ViewMachineDetail getViewMachineDetailByPublicId(String publicId) {

        //TODO : 404 Not Found Custom Exception 작성
        return machineEntityQueryRepo.findViewMachineDetailByPublicId(publicId)
                .orElseThrow(() -> new IllegalArgumentException("not found"));
    }
}

