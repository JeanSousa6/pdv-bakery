import { Routes } from '@angular/router';
import { Template } from './template/template';
import { RegisterProducts } from './products/register-products/register-products';

export const routes: Routes = [
    {
        path: 'pages',
        component: Template,
        children: [
            {
                path: 'register-products',
                component: RegisterProducts
            }
        ]
    }


];
