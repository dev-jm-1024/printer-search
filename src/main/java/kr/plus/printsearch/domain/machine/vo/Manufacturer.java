package kr.plus.printsearch.domain.machine.vo;

import kr.plus.printsearch.domain.machine.config.ValueConfig;

public final class Manufacturer {

    private final String manufacturerName;

    private Manufacturer(String manufacturerName){
        this.manufacturerName = manufacturerName;
    }

    public static Manufacturer of(String manufacturerName){
        validateManufacturerName(manufacturerName);
        return new Manufacturer(manufacturerName);
    }

    private static void validateManufacturerName(String manufacturerName){
        if(manufacturerName == null) throw new NullPointerException("manufacturerName is null");
        if(manufacturerName.isEmpty()) throw new IllegalArgumentException("manufacturerName is empty");
        if(manufacturerName.length() > ValueConfig.getManufacturerMaxValue() || manufacturerName.length() < ValueConfig.getManufacturerMinValue()) throw new IllegalArgumentException("manufacturerName is too long or too short");
    }

    public String getValue(){
        return this.manufacturerName;
    }
}
