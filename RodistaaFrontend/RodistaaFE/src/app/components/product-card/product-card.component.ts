import { Component, OnInit } from '@angular/core';
import { product } from 'src/app/contracts/product';
import { CartServiceService } from 'src/app/services/cart-service.service';
import { ProductServiceService } from 'src/app/services/product-service.service';

@Component({
  selector: 'app-product-card',
  templateUrl: './product-card.component.html',
  styleUrls: ['./product-card.component.css'],
})
export class ProductCardComponent implements OnInit {
  public products: product[] = [];

  constructor(
    private ser: ProductServiceService,
    private cartService: CartServiceService
  ) {}

  ngOnInit(): void {
    this.ser.fetchAllProducts().subscribe((data) => (this.products = data));
  }
  buyNow(productId: number) {
    const userToken: any = localStorage.getItem('token');
    const user = JSON.parse(userToken);
    // console.log(user);
    const request = {
      userId: user.id,
      productId: productId,
      quantity: 1,
    };
    // console.log(userToken + ' - ' + request.userId);
    this.cartService.addToCart(request).subscribe({
      next: (response) => {
        console.log('Response:', response); 
        alert(response);
      },
      error: (error) => {
        console.error('Error:', error);
        alert('Failed to add to cart');
      },
    });
  }
}
