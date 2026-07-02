package com.onlineretail.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.onlineretail.entity.Category;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long>{

}
