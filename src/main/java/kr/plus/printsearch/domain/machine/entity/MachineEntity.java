package kr.plus.printsearch.domain.machine.entity;

import jakarta.persistence.*;
import kr.plus.printsearch.domain.machine.Machine;
import kr.plus.printsearch.domain.machine.type.ColorType;
import kr.plus.printsearch.domain.machine.type.ConsumableUsageType;
import kr.plus.printsearch.domain.machine.type.FaxType;
import kr.plus.printsearch.domain.machine.type.ScanType;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Getter
@NoArgsConstructor
@Entity
public class MachineEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id", nullable = false)
    private Long id;

    @Column(name = "manufacturer_id", nullable = false)
    private Long manufacturerId;

    @Column(nullable = false, unique = true)
    private String publicId;

    @Column(nullable = false, length = 255)
    private String modelName;

    @Enumerated(EnumType.STRING)
    private ColorType colorType;

    @Enumerated(EnumType.STRING)
    private ConsumableUsageType consumableUsageType;

    @Enumerated(EnumType.STRING)
    private FaxType faxType;

    @Enumerated(EnumType.STRING)
    private ScanType scanType;

    @Column(nullable = false)
    private double price;

    private MachineEntity(
            Long manufacturerId,
            String modelName,
            ColorType colorType,
            ConsumableUsageType consumableUsageType,
            FaxType faxType,
            ScanType scanType,
            double price
    ){
        this.manufacturerId = manufacturerId;
        this.modelName = modelName;
        this.colorType = colorType;
        this.consumableUsageType = consumableUsageType;
        this.faxType = faxType;
        this.scanType = scanType;
        this.price = price;
    }

    public static MachineEntity of(
            Long manufacturerId,
            String modelName,
            ColorType colorType,
            ConsumableUsageType consumableUsageType,
            FaxType faxType,
            ScanType scanType,
            double price
    ){
        return new MachineEntity(
                manufacturerId, modelName, colorType, consumableUsageType, faxType, scanType, price);
    }

    public void apply(Machine domain){
        this.modelName = domain.getModelName().getValue();
        this.colorType = domain.getColorType();
        this.consumableUsageType = domain.getConsumableUsageType();
        this.faxType = domain.getFaxType();
        this.scanType = domain.getScanType();
        this.price = domain.getPrice().getPrice();
    }

    private String generatePublicId() {
        String uuid = UUID.randomUUID().toString().replace("-", "");
        return uuid.substring(0, 20);
    }

    @PrePersist
    public void prePersist() {
        if (this.publicId == null) {
            this.publicId = generatePublicId();
        }
    }
}
