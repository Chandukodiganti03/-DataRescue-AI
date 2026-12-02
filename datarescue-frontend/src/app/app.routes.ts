// import { Routes } from '@angular/router';

// import { Dashboard } from './dashboard/dashboard';
// import { Upload } from './upload/upload';
// import { DatasetDetail } from './dataset-detail/dataset-detail';
// import { DatasetPreviewComponent } from './dataset-preview/dataset-preview';
// import { CleaningReport } from './cleaning-report/cleaning-report';

// import { ChartBuilder } from './chart-builder/chart-builder';

// export const routes: Routes = [

//   {
//     path: '',
//     component: Dashboard
//   },

//   {
//     path: 'upload',
//     component: Upload
//   },

//   {
//     path: 'dataset/:id',
//     component: DatasetDetail
//   },

//   {
//     path: 'dataset/:id/preview',
//     component: DatasetPreviewComponent
//   },

//   {
//     path: 'dataset/:id/report',
//     component: CleaningReport
//   },

//   {
//   path: 'chart-builder',
//   component: ChartBuilder
//   },

//   {
//     path: '**',
//     redirectTo: ''
//   }

// ];





import { Routes } from '@angular/router';

import { Dashboard } from './dashboard/dashboard';
import { Upload } from './upload/upload';
import { DatasetDetail } from './dataset-detail/dataset-detail';
import { DatasetPreviewComponent } from './dataset-preview/dataset-preview';
import { CleaningReport } from './cleaning-report/cleaning-report';
import { ChartBuilder } from './chart-builder/chart-builder';

import { Login } from './login/login';
import { Register } from './register/register';
import { authGuard } from './services/auth.guard';

export const routes: Routes = [
  {
    path: 'login',
    component: Login
  },
  {
    path: 'register',
    component: Register
  },
  {
    path: '',
    component: Dashboard,
    canActivate: [authGuard]
  },
  {
    path: 'upload',
    component: Upload,
    canActivate: [authGuard]
  },
  {
    path: 'dataset/:id',
    component: DatasetDetail,
    canActivate: [authGuard]
  },
  {
    path: 'dataset/:id/preview',
    component: DatasetPreviewComponent,
    canActivate: [authGuard]
  },
  {
    path: 'dataset/:id/report',
    component: CleaningReport,
    canActivate: [authGuard]
  },
  {
    path: 'chart-builder',
    component: ChartBuilder,
    canActivate: [authGuard]
  },
  {
    path: '**',
    redirectTo: ''
  }
];
