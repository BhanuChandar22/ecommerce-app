package app.rodistaa.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import app.rodistaa.dto.AddToCartRequest;
import app.rodistaa.dto.CartItemResponse;
import app.rodistaa.entity.CartEntity;
import app.rodistaa.entity.ProductEntity;
import app.rodistaa.entity.UserEntity;
import app.rodistaa.repo.CartRepository;
import app.rodistaa.repo.ProductRepository;
import app.rodistaa.repo.UserRepository;

@Service
public class CartServiceImpl implements CartService {
	@Autowired
    private CartRepository cartRepo;
	
	@Autowired
    private ProductRepository productRepo;

    @Autowired
    private UserRepository userRepo;

	@Override
	public void addToCart(AddToCartRequest cartReq) {
		UserEntity user = userRepo.findById(cartReq.getUserId()).orElseThrow();
		ProductEntity product = productRepo.findById(cartReq.getProductId()).orElseThrow();
		CartEntity cartItem = cartRepo.findByUserAndProduct(user, product).orElse(new CartEntity(user, product, 0));
		cartItem.setQuantity(cartItem.getQuantity() + cartReq.getQuantity());
        cartRepo.save(cartItem);
	}

	@Override
	public List<CartItemResponse> getCartItems(Integer userId) {
		UserEntity user = userRepo.findById(userId).orElseThrow();
		
		List<CartEntity> cartItems = cartRepo.findByUser(user);
		return cartItems.stream().map(item -> new CartItemResponse(
                item.getId(),
                item.getProduct().getName(),
                item.getProduct().getImagePath(),
                item.getProduct().getPrice(),
                item.getQuantity()
        )).collect(Collectors.toList());
		
	}

	@Override
	public String removeItemById(Integer id) {
		Optional<CartEntity> cartItem = cartRepo.findById(id);
		if(cartItem.isPresent())
		{
			cartRepo.deleteById(id);
			return "Item deleted successfully !";
		}
		else
			return null;
	}
}
