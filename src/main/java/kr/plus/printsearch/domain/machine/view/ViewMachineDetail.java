package kr.plus.printsearch.domain.machine.view;

import kr.plus.printsearch.domain.machine.type.ColorType;
import kr.plus.printsearch.domain.machine.type.ConsumableUsageType;
import kr.plus.printsearch.domain.machine.type.FaxType;
import kr.plus.printsearch.domain.machine.type.ScanType;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public final class ViewMachineDetail {

    private String publicId;
    private String modelName;
    private ColorType colorType;
    private ConsumableUsageType consumableUsageType;
    private FaxType faxType;
    private ScanType scanType;
    private double price;
}
