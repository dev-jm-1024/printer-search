package kr.plus.printsearch.domain.machine.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class ResponseCreateMachine {

    private String publicId;
    private boolean result;
}
