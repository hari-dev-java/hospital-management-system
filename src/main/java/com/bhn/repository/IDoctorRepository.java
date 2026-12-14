package com.bhn.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bhn.entity.DoctorEntity;

public interface IDoctorRepository extends JpaRepository<DoctorEntity, Integer> {

}
