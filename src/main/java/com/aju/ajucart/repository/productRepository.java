package com.aju.ajucart.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import com.aju.ajucart.entity.product;

public interface productRepository extends JpaRepository<product, Long>,JpaSpecificationExecutor<product>{

}
