package kr.plus.printsearch.domain.machine.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import kr.plus.printsearch.domain.machine.type.ColorType;
import kr.plus.printsearch.domain.machine.type.ConsumableUsageType;
import kr.plus.printsearch.domain.machine.type.FaxType;
import kr.plus.printsearch.domain.machine.type.ScanType;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class RequestUpdateMachine {

    @NotNull @NotEmpty
    private String machinePublicId;

    @NotNull @NotEmpty
    private Long manufacturerId;

    @NotNull @NotEmpty
    private String modelName;

    private ColorType colorType;
    private ConsumableUsageType consumableUsageType;
    private ScanType scanType;
    private FaxType faxType;

    private double price;
}
