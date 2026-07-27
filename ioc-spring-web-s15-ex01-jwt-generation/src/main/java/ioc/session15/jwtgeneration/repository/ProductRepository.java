package ioc.session15.jwtgeneration.repository;

import ioc.session15.jwtgeneration.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
}
