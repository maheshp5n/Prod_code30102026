import { WccCustComponent } from "./wcc-cust.component";
import { Routes, RouterModule } from "@angular/router";
import { NgModule } from "@angular/core";

export const routes:Routes=[{
    path:'',component:WccCustComponent
}]
@NgModule({
    imports:[RouterModule.forChild(routes)],
    exports:[RouterModule]
})
export class WccCustRouting{ }