package kr.plus.printsearch.domain.machine.type;

import lombok.Getter;

@Getter
public enum ColorType {
    COLOR_TYPE("컬러"),
    BLACK_AND_WHITE_TYPE("흑백");

    private final String displayName;

    ColorType(String displayName){
        this.displayName = displayName;
    }

}
