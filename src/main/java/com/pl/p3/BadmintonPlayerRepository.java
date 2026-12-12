package com.pl.p3;

import java.util.List;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repository for querying and persisting {@link BadmintonPlayer} records.
 */
public interface BadmintonPlayerRepository extends JpaRepository<BadmintonPlayer, Long> {

    List<BadmintonPlayer> findAllByOrderByRankAsc();

    List<BadmintonPlayer> findAllByOrderByRankAsc(Pageable pageable);

    List<BadmintonPlayer> findByNationalityIgnoreCaseOrderByRankAsc(String nationality);

    List<BadmintonPlayer> findByNationalityIgnoreCaseOrderByRankAsc(String nationality, Pageable pageable);
}
