import { Component } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { login } from 'src/app/contracts/login';
import { AuthServiceService } from 'src/app/services/auth-service.service';
import { Router } from '@angular/router';
import { ActivatedRoute } from '@angular/router';

@Component({
  selector: 'app-login',
  templateUrl: './login.component.html',
  styleUrls: ['./login.component.css'],
})
export class LoginComponent {
  loginForm: FormGroup;
  submitted = false;
  errorMessage = '';
  successMessage = '';

  constructor(
    private fb: FormBuilder,
    private authSer: AuthServiceService,
    private router: Router,
    private route: ActivatedRoute
  ) {
    this.loginForm = this.fb.group({
      email: ['', [Validators.required, Validators.email]],
      password: ['', [Validators.required, Validators.minLength(6)]],
    });
    this.route.queryParams.subscribe((params) => {
      if (params['registered'] === 'true') {
        this.successMessage = 'Account created successfully. Please log in.';
      }
    });
  }

  get f() {
    return this.loginForm.controls;
  }
  onSubmit() {
    this.submitted = true;

    if (this.loginForm.invalid) {
      return;
    }

    const user: login = this.loginForm.value;
    let userResp: { id: 0; name: ''; email: ''; mobileNumber: 0; password: '' };
    let msg: string;

    this.authSer.loginn(user).subscribe({
      next: (response) => {
        console.log(user.password);
        userResp = response
        console.log('Login response:', response);
        if (userResp.password === user.password) {
          localStorage.setItem('token', JSON.stringify(response));
          this.router.navigate(['/dashboard']);
        } else {
          msg = response.name;
          this.errorMessage = 'Please check email/password';
        }
      },
      error: (error) => {
        console.error('Login error', error);
        this.errorMessage = 'Invalid email/password';
      },
    });
  }
}
