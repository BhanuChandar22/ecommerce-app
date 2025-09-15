package app.rodistaa.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import app.rodistaa.dto.AddToCartRequest;
import app.rodistaa.dto.CartItemResponse;
import app.rodistaa.service.CartService;

@CrossOrigin(methods = {RequestMethod.GET,RequestMethod.POST,RequestMethod.DELETE})
@RestController
@RequestMapping("/api/cart")
public class CartController {
	
	@Autowired
	private CartService ser;
	
	@PostMapping("/add")
	public ResponseEntity<String> addItemToCart(@RequestBody AddToCartRequest req)
	{
		System.out.println(req);
		ser.addToCart(req);
		return ResponseEntity.ok("Product added/updated in cart.");
	}
	
	@GetMapping("/{userId}")
	public List<CartItemResponse> getCartItems(@PathVariable("userId") Integer userId) {
//		System.out.println("id : "+userId);
		List<CartItemResponse> cartItems = ser.getCartItems(userId);
//		System.out.println(cartItems);
		return cartItems;
	}
	
	@DeleteMapping("remove/{cartId}")
	public ResponseEntity<String> removeCartItem(@PathVariable("cartId") Integer id){
		String msg = ser.removeItemById(id);
		return (msg != null) ? new ResponseEntity<String>(msg, HttpStatus.OK) : new ResponseEntity<String>("Id not valid", HttpStatus.INTERNAL_SERVER_ERROR);
	}
}
