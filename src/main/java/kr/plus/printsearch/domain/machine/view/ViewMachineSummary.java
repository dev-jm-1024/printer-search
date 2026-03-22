package kr.plus.printsearch.domain.machine.view;

import kr.plus.printsearch.domain.machine.type.ColorType;
import kr.plus.printsearch.domain.machine.type.FaxType;
import kr.plus.printsearch.domain.machine.type.ScanType;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public final class ViewMachineSummary {

    private String publicId;
    private String modelName;
    private ColorType colorType;
    private FaxType faxType;
    private ScanType scanType;
}
