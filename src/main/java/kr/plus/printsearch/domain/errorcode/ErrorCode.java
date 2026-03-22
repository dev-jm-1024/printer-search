package kr.plus.printsearch.domain.errorcode;

import kr.plus.printsearch.domain.errorcode.value.ErrorDescription;
import lombok.Getter;

@Getter
public class ErrorCode {

    private ErrorCode code;
    private ErrorDescription errorDescription;
}
