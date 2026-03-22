package kr.plus.printsearch.domain.machine.config;

import lombok.Getter;

@Getter
public class ValueConfig {

    private static final int MAX_VALUE = 50;
    private static final int MIN_VALUE = 3;

    public static int getManufacturerMaxValue() {
        return MAX_VALUE;
    }

    public static int getManufacturerMinValue() {
        return MIN_VALUE;
    }
}
