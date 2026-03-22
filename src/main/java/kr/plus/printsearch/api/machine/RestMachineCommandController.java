package kr.plus.printsearch.api.machine;

import jakarta.validation.Valid;
import kr.plus.printsearch.domain.machine.dto.RequestCreateMachine;
import kr.plus.printsearch.domain.machine.dto.RequestUpdateMachine;
import kr.plus.printsearch.domain.machine.dto.ResponseCreateMachine;
import kr.plus.printsearch.domain.machine.dto.ResponseUpdateMachine;
import kr.plus.printsearch.domain.machine.service.MachineCommandService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Validated
@RestController
@RequestMapping("/api/v1/machine")
public class RestMachineCommandController {

    private final MachineCommandService machineCommandService;

    public RestMachineCommandController(MachineCommandService machineCommandService) {
        this.machineCommandService = machineCommandService;
    }

    @PostMapping
    public ResponseEntity<ResponseCreateMachine> createMachine(@Valid @RequestBody RequestCreateMachine request) {
        ResponseCreateMachine response
                 = machineCommandService.createMachine(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PatchMapping("/{machinePublicId}")
    public ResponseEntity<ResponseUpdateMachine> updateMachine(@Valid @RequestBody RequestUpdateMachine request, @PathVariable String machinePublicId) {
        ResponseUpdateMachine response =
                machineCommandService.updateMachine(request);

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @DeleteMapping("/{machinePublicId}")
    public ResponseEntity<Void> deleteMachine(@PathVariable String machinePublicId) {
        machineCommandService.deleteMachine(machinePublicId);
        return ResponseEntity.noContent().build();
    }
}
