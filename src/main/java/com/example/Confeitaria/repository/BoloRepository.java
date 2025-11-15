package com.example.Confeitaria.repository;

import com.example.Confeitaria.entity.Bolo;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface BoloRepository extends JpaRepository<Bolo, Integer> {

    @Modifying
    @Transactional
    @Query("UPDATE Bolo b SET b.status = -1 WHERE b.id = :id")
    void apagarBolo(@Param("id") Integer id);
}
