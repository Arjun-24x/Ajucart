package com.aju.ajucart.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.aju.ajucart.entity.order;

public interface orderRepository extends JpaRepository<order , Long>{
    Optional<order> findByReferenceId(String referenceId);
}
