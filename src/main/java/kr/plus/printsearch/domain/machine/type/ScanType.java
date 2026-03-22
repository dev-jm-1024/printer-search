package kr.plus.printsearch.domain.machine.type;

import lombok.Getter;

@Getter
public enum ScanType {

    ENABLED_SCAN("스캔가능"),
    DISABLED_SCAN("스캔 불가능");

    private final String displayName;

    ScanType(String displayName) {
        this.displayName = displayName;
    }
}
