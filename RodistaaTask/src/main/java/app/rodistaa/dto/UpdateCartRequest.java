package app.rodistaa.dto;

import lombok.Data;

@Data
public class UpdateCartRequest {
    private Integer cartItemId;
    private Integer quantity;
}