package app.rodistaa.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class CartItemResponse {
    private Integer cartItemId;
    private String productName;
    private String productImage;
    private double price;
    private Integer quantity;
    private double subtotal;
    public CartItemResponse(Integer cartItemId, String productName, String productImage, double price, int quantity) {
        this.cartItemId = cartItemId;
        this.productName = productName;
        this.productImage = productImage;
        this.price = price;
        this.quantity = quantity;
        this.subtotal = price * quantity;
    }
}
