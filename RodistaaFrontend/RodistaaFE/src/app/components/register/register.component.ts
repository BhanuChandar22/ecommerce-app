import { HttpClient } from '@angular/common/http';
import { Component } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { register } from 'src/app/contracts/register';
import { AuthServiceService } from 'src/app/services/auth-service.service';
import { Router } from '@angular/router';

@Component({
  selector: 'app-register',
  templateUrl: './register.component.html',
  styleUrls: ['./register.component.css'],
})
export class RegisterComponent {
  registrationForm: FormGroup;
  submitted = false;
  errorMessage = '';

  constructor(private fb: FormBuilder,private router: Router,private authSer:AuthServiceService) {
    this.registrationForm = this.fb.group({
      name: ['', [Validators.required, Validators.minLength(2)]],
      email: ['', [Validators.required, Validators.email]],
      mobileNumber: [
        '',
        [Validators.required, Validators.pattern('^[0-9]{10}$')],
      ],
    });
  }

  // Getter for easy access to form controls in HTML
  get f() {
    return this.registrationForm.controls;
  }

  onSubmit() {
    this.submitted = true;

    if (this.registrationForm.invalid) {
      return;
    }
    const userData:register = this.registrationForm.value;
    console.log('Form Submitted:', userData);
    // You can now send this to your API using HttpClient
    this.authSer.register(userData).subscribe({
      next: (resp:any) => {
        console.log(resp);
        this.router.navigate(['/login'], { queryParams: { registered: 'true' } });
      },
      error: (err) => {
    this.errorMessage = 'Registration failed.';
  }
    })
  }
}
