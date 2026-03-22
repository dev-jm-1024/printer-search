package kr.plus.printsearch.domain.machine.convert;

import kr.plus.printsearch.domain.machine.Machine;
import kr.plus.printsearch.domain.machine.dto.ResponseCreateMachine;
import kr.plus.printsearch.domain.machine.dto.ResponseUpdateMachine;
import kr.plus.printsearch.domain.machine.entity.MachineEntity;

public class MachineConverter {

    private static final boolean SUCCESS = true;


    public static Machine toDomain(MachineEntity entity){
        return Machine.of(
                entity.getModelName(),entity.getColorType(), entity.getConsumableUsageType(), entity.getFaxType(), entity.getScanType(), entity.getPrice()
        );
    }

    public static ResponseCreateMachine toCreateResponse(MachineEntity saved){
        return new ResponseCreateMachine(saved.getPublicId(), SUCCESS);
    }

    public static ResponseUpdateMachine toUpdateResponse(MachineEntity saved){
        return new ResponseUpdateMachine(saved.getPublicId(), SUCCESS);
    }
}
