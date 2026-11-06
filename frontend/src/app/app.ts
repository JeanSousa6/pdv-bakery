import { Component, signal } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import { Template } from './template/template';
import { RegisterProducts } from './products/register-products/register-products';
import { Title } from '@angular/platform-browser';



@Component({
  selector: 'app-root',
  imports: [RouterOutlet],
  templateUrl: './app.html',
  styleUrl: './app.scss'
})
export class App {


  constructor(public titleService: Title) {}
  protected readonly title = signal('frontend');
  
}
