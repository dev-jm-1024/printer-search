package kr.plus.printsearch.domain.machine.repo;

import kr.plus.printsearch.domain.machine.entity.MachineEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface MachineEntityCommandRepo extends JpaRepository<MachineEntity, Long> {
    Optional<MachineEntity> findMachineEntityByPublicId(String publicId);
}
