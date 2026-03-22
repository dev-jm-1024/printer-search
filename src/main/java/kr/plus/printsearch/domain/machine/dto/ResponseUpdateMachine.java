package kr.plus.printsearch.domain.machine.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class ResponseUpdateMachine {

    private String publicId;
    private boolean result;
}
