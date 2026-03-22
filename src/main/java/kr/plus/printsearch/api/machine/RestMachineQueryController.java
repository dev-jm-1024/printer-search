package kr.plus.printsearch.api.machine;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import kr.plus.printsearch.domain.machine.service.MachineQueryService;
import kr.plus.printsearch.domain.machine.view.ViewMachineDetail;
import kr.plus.printsearch.domain.machine.view.ViewMachineSummary;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/machine")
public class RestMachineQueryController {

    private final MachineQueryService machineQueryService;

    public RestMachineQueryController(MachineQueryService machineQueryService) {
        this.machineQueryService = machineQueryService;
    }

    @GetMapping("/summary")
    public ResponseEntity<Page<ViewMachineSummary>> getMachineSummary(
            @RequestParam(defaultValue = "0") @Min(0) int page,
            @RequestParam(defaultValue = "10") @Min(1) @Max(20) int size
    ){
        Page<ViewMachineSummary> response = machineQueryService.getViewMachineSummary(page, size);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/detail/{publicId}")
    public ResponseEntity<ViewMachineDetail> getViewMachineDetailByPublicId(@PathVariable String publicId) {
        ViewMachineDetail response = machineQueryService.getViewMachineDetailByPublicId(publicId);
        return ResponseEntity.ok(response);
    }

}
