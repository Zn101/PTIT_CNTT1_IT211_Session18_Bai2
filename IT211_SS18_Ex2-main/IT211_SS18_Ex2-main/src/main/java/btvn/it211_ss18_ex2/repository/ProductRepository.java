package btvn.it211_ss18_ex2.repository;

import btvn.it211_ss18_ex2.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}