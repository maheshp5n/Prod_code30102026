import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { WccCustComponent } from './wcc-cust.component';
import { WccCustRouting } from './wcc-cust-routing.module';
import { NgxSpinnerModule } from 'ngx-spinner';
import { FormsModule } from '@angular/forms';
import { ModalModule } from 'ngx-bootstrap/modal';
import { PopoverModule } from 'ngx-bootstrap/popover';
import { BsDropdownModule } from "ngx-bootstrap/dropdown";
import { PopupSuccessModule } from "../.././DirectivesView/popupSuccess/popupSuccess.module";
import { OrderModule } from 'ngx-order-pipe';
import { CreateWCCCustModule } from '../../DirectivesView/create-wcc-cust/create-wcc-cust.module';




@NgModule({
  declarations: [WccCustComponent],
  imports: [
    CommonModule,
    WccCustRouting,
    CreateWCCCustModule,
    NgxSpinnerModule,
    FormsModule,
    ModalModule,
    BsDropdownModule,
    PopupSuccessModule,
    OrderModule, PopoverModule
  ]
})
export class WccCustModule { }
