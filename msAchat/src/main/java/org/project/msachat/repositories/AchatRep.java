package org.project.msachat.repositories;

import org.project.msachat.entities.Achat;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AchatRep extends JpaRepository<Achat, Long> {
//    List<Achat> findAllByAchatId(Long achatId);
}
