package kr.plus.printsearch.domain.errorcode.vo;

import kr.plus.printsearch.domain.errorcode.value.ErrorCodeValue;
import lombok.Getter;

@Getter
public final class Code {

    private final String code;

    private Code (String code){
        this.code = code;
    }

    public static Code of (String code){
        return new Code(code);
    }

    private void validateCode(String code){
        if(code == null) throw new NullPointerException("code is null");
        else if(code.isEmpty()) throw new IllegalArgumentException("code is empty");
        else if(code.length() < ErrorCodeValue.getMinLength() || code.length() > ErrorCodeValue.getMaxLength()){
            throw new IllegalArgumentException(ErrorCodeValue.getMinLength() + " " + ErrorCodeValue.getMaxLength());
        }
    }
}
