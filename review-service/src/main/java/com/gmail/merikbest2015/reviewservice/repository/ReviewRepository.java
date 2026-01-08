package com.gmail.merikbest2015.reviewservice.repository;

import com.gmail.merikbest2015.reviewservice.domain.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReviewRepository extends JpaRepository<Review, Long> {
    List<Review> findByPerfumeIdOrderByDateDesc(Long perfumeId);

    @Query("SELECT r.perfumeId, COUNT(r) FROM Review r WHERE r.perfumeId IN :perfumeIds GROUP BY r.perfumeId")
    List<Object[]> countByPerfumeIds(@Param("perfumeIds") List<Long> perfumeIds);

    long countByPerfumeId(Long perfumeId);
}
