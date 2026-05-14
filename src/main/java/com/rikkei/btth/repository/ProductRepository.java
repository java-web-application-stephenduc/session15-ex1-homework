package com.rikkei.btth.repository;

import com.rikkei.btth.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    // Tìm kiếm sản phẩm theo danh mục và giá
    @Query("SELECT p FROM Product p WHERE  p.price <= :maxPrice AND p.stockQuantity > 0")
    List<Product> findAvailableProducts(@Param("category") String category, @Param("maxPrice") Double maxPrice);

}

