import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { WccCustDetailsComponent } from './wcc-cust-details.component';

const routes: Routes = [
  {
    path: '',
    component: WccCustDetailsComponent
  }
];

@NgModule({
  imports: [RouterModule.forChild(routes)],
  exports: [RouterModule]
})
export class WccCustDetailsRoutingModule {}