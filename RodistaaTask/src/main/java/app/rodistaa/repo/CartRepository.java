package app.rodistaa.repo;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import app.rodistaa.entity.CartEntity;
import app.rodistaa.entity.ProductEntity;
import app.rodistaa.entity.UserEntity;

public interface CartRepository extends JpaRepository<CartEntity, Integer> {
	Optional<CartEntity> findByUserAndProduct(UserEntity user, ProductEntity product);
    List<CartEntity> findByUser(UserEntity user);
}
