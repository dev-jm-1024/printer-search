package kr.plus.printsearch.domain.machine.service;

import kr.plus.printsearch.domain.machine.view.ViewMachineDetail;
import kr.plus.printsearch.domain.machine.view.ViewMachineSummary;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface MachineQueryService {

    Optional<String> getMachineEntityByPublicId(String publicId);
    Page<ViewMachineSummary> getViewMachineSummary(int page, int size);
    ViewMachineDetail getViewMachineDetailByPublicId(String publicId);
}
