package kr.plus.printsearch.domain.machine;

import kr.plus.printsearch.domain.machine.entity.MachineEntity;
import kr.plus.printsearch.domain.machine.type.ColorType;
import kr.plus.printsearch.domain.machine.type.ConsumableUsageType;
import kr.plus.printsearch.domain.machine.type.FaxType;
import kr.plus.printsearch.domain.machine.type.ScanType;
import kr.plus.printsearch.domain.machine.vo.ModelName;
import kr.plus.printsearch.domain.machine.vo.Price;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;

@Getter
@AllArgsConstructor
@EqualsAndHashCode
public class Machine {

    private ModelName modelName;

    private ColorType colorType;
    private ConsumableUsageType consumableUsageType;
    private FaxType faxType;
    private ScanType scanType;

    private Price price;


    public static Machine of(String modelName, ColorType colorType,  ConsumableUsageType consumableUsageType, FaxType faxType, ScanType scanType,  double price) {
        return new Machine(
                ModelName.of(modelName),
                colorType, consumableUsageType, faxType, scanType,
                Price.of(price)
        );
    }

    //도메인 행위

    public void updateModelName(String newModelName) {
        this.modelName = ModelName.of(newModelName);
    }

    public void updateColorType(ColorType newColorType) {
        this.colorType = newColorType;
    }

    public void updateConsumableUsageType(ConsumableUsageType newConsumableUsageType) {
        this.consumableUsageType = newConsumableUsageType;
    }

    public void updateFaxType(FaxType newFaxType) {
        this.faxType = newFaxType;
    }

    public void updateScanType(ScanType newScanType) {
        this.scanType = newScanType;
    }

    public void updatePrice(double newPrice) {
        this.price = Price.of(newPrice);
    }

}
