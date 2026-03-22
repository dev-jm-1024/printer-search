package kr.plus.printsearch.domain.machine.type;

import lombok.Getter;

@Getter
public enum FaxType {
    ENABLED_FAX("팩스 가능"),
    DISABLED_FAX("팩스 불가");

    private final String displayName;

    FaxType(String displayName) {
        this.displayName = displayName;
    }
}
