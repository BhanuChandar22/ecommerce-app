package app.rodistaa.service;

import java.util.List;

import app.rodistaa.dto.AddToCartRequest;
import app.rodistaa.dto.CartItemResponse;

public interface CartService {
	public void addToCart(AddToCartRequest cartReq);
	public List<CartItemResponse> getCartItems(Integer userId);
	public String removeItemById(Integer id);
}
