package com.zosh.repository;

import com.zosh.model.Saloon;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface SaloonRepository extends JpaRepository<Saloon,Long> {

    Optional<Saloon> findByOwnerId(Long ownerId);


    @Query("SELECT s FROM Saloon s " +
            "WHERE LOWER(s.city) LIKE LOWER(CONCAT('%', :city, '%'))")
    List<Saloon> searchByCity(@Param("city") String city);
}
