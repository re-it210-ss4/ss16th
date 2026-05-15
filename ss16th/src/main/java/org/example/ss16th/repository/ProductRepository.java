package org.example.ss16th.repository;

import org.example.ss16th.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor; // Import thêm cái này
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long>, JpaSpecificationExecutor<Product> {
    Page<Product> findByNameContaining(String name, Pageable pageable);

    // Thống kê 5 sản phẩm bán chạy nhất cho Dashboard (Native Query - Mục 3.3 SRS)
    @Query(value = "SELECT p.* FROM products p " +
            "JOIN order_details od ON p.id = od.product_id " +
            "GROUP BY p.id " +
            "ORDER BY SUM(od.quantity) DESC LIMIT 5",
            nativeQuery = true)
    List<Product> findTop5BestSellers();
}