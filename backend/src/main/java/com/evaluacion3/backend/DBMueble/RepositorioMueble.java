package com.evaluacion3.backend.DBMueble;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository

//Interface
public interface RepositorioMueble extends JpaRepository<Mueble, Integer>
{
    //Waos 2
}