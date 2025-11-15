package com.example.Confeitaria.repository;

import com.example.Confeitaria.entity.Ingrediente;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface IngredienteRepository extends JpaRepository<Ingrediente,Integer> {

    @Modifying
    @Transactional
    @Query("UPDATE Ingrediente i SET i.status = -1 WHERE i.id = :id")
    void apagarIngrediente(@Param("id") Integer id);
}
