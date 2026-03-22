package kr.plus.printsearch.domain.machine.service;

import kr.plus.printsearch.domain.machine.Machine;
import kr.plus.printsearch.domain.machine.dto.RequestCreateMachine;
import kr.plus.printsearch.domain.machine.dto.RequestUpdateMachine;
import kr.plus.printsearch.domain.machine.dto.ResponseCreateMachine;
import kr.plus.printsearch.domain.machine.dto.ResponseUpdateMachine;

public interface MachineCommandService {

    ResponseCreateMachine createMachine(RequestCreateMachine request);
    ResponseUpdateMachine updateMachine(RequestUpdateMachine request);
    void deleteMachine(String publicId);
}
