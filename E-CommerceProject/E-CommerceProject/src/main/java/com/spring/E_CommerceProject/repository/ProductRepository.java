package com.spring.E_CommerceProject.repository;

import com.spring.E_CommerceProject.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository <Product ,Integer>{

}
