package com._9.BTTuan09.repository;

import com._9.BTTuan09.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findAllByOrderByPriceAsc();

    // Lấy các product của 1 category: vì relation Category <-> User, ta join qua user.categories
    @Query("SELECT p FROM Product p WHERE p.category.id = :categoryId")
    List<Product> findProductsByCategoryId(Long categoryId);

}
