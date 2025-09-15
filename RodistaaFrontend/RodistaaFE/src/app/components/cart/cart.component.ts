import { Component, OnInit } from '@angular/core';
import { cart } from 'src/app/contracts/cart';
import { CartServiceService } from 'src/app/services/cart-service.service';

@Component({
  selector: 'app-cart',
  templateUrl: './cart.component.html',
  styleUrls: ['./cart.component.css'],
})
export class CartComponent implements OnInit {
  cartItems: cart[] = [];
  constructor(private cartSer: CartServiceService) {}
  userToken: any = localStorage.getItem('token');
  user = JSON.parse(this.userToken);

  getCartDetails(id: number): void {
    this.cartSer.getCartDetilsById(id).subscribe((resp) => {
      this.cartItems = resp;
      this.getCartTotal();
    });
  }

  ngOnInit(): void {
    this.getCartDetails(this.user.id);
  }

  decreaseQuantity(item: number): void {}
  increaseQuantity(item: number): void {}
  removeFromCart(item: number): void {
    console.log('cart id : ' + item);
    this.cartSer.removeItemById(item).subscribe({
  next: (resp) => {
    console.log(resp);  // "Item deleted successfully !"
    alert(resp);
    this.getCartDetails(this.user.id);  // Refresh cart after deletion
  },
  error: (err) => {
    console.error('Delete error:', err);
    alert('Failed to delete cart item');
  }
});
  }
  getCartTotal(): number {
    let total = 0;
    this.cartItems.forEach((item) => {
      // total += item.price * item.quantity; // assuming item has price and quantity
      total += item.subtotal;
    });
    return total;
  }
}
