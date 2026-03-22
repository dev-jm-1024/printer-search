package kr.plus.printsearch.domain.machine.repo;

import kr.plus.printsearch.domain.machine.entity.MachineEntity;
import kr.plus.printsearch.domain.machine.view.ViewMachineDetail;
import kr.plus.printsearch.domain.machine.view.ViewMachineSummary;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface MachineEntityQueryRepo extends JpaRepository<MachineEntity, Long> {

    boolean existsByModelNameContaining(String modelName);

    @Query("SELECT new kr.plus.printsearch.domain.machine.view.ViewMachineSummary( " +
            "m.publicId, m.modelName, m.colorType , m.faxType, m.scanType ) " +
            "FROM MachineEntity m "
    )
    Page<ViewMachineSummary> findMachineEntitiesByPageable(Pageable pageable);

    @Query("SELECT new kr.plus.printsearch.domain.machine.view.ViewMachineDetail( " +
            "m.publicId, m.modelName, m.colorType, m.consumableUsageType, m.faxType, m.scanType, m.price) " +
            "FROM MachineEntity m " +
            "WHERE m.publicId = :publicId "
    )
    Optional<ViewMachineDetail> findViewMachineDetailByPublicId(String publicId);

    Optional<String> findMachineEntityByPublicId(String publicId);
}
