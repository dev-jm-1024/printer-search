package kr.plus.printsearch.domain.machine.vo;

import kr.plus.printsearch.domain.machine.config.ValueConfig;

public final class ModelName {
    private final String modelName;

    private ModelName(String modelName){
        this.modelName = modelName;
    }

    public static ModelName of(String modelName){
        validateModelName(modelName);
        return new ModelName(modelName);
    }

    private static void validateModelName(String modelName){
        if(modelName == null) throw new NullPointerException("modelName is null");
        if(modelName.isEmpty()) throw new IllegalArgumentException("modelName is empty");
        if(modelName.length() > ValueConfig.getManufacturerMaxValue() || modelName.length() < ValueConfig.getManufacturerMinValue()) throw new IllegalArgumentException("manufacturerName is too long or too short");
    }

    public String getValue(){
        return this.modelName;
    }
}
