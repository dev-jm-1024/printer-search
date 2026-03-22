package kr.plus.printsearch.domain.machine.vo;

import lombok.Getter;

@Getter
public final class Price {

    private Double price;
    private static final Double MIN_VALUE = 0.0d;

    private Price(Double price) {
        this.price = price;
    }

    public static Price of(double price) {
        return new Price(price);
    }

    private static void validatePrice(Double price) {
        if (price == null) throw new NullPointerException("price is null");
        else if (price < MIN_VALUE) throw new IllegalArgumentException("price is less than zero");
    }
}
