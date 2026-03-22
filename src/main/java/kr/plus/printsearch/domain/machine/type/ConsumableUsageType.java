package kr.plus.printsearch.domain.machine.type;

import lombok.Getter;

@Getter
public enum ConsumableUsageType {

    TONER("토너"),
    INK("잉크");

    private final String displayName;
    ConsumableUsageType(String displayName) {
        this.displayName = displayName;
    }
}
