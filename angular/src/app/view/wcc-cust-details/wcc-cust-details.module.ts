import { NgModule } from "@angular/core";
import { WccCustDetailsComponent } from "./wcc-cust-details.component";
import { CommonModule } from "@angular/common";
import { WccCustDetailsRoutingModule } from "./wcc-cust-details-routing.module";
import { NgxSpinnerModule } from "ngx-spinner";
import { ApprovalHistoryService } from "../../services/approvalHistory.service";
import { ItemapprovalModule } from "../../DirectivesView/itemapproval/itemapproval.module";

@NgModule({
    declarations: [WccCustDetailsComponent],
    imports: [CommonModule,
        WccCustDetailsRoutingModule,
        NgxSpinnerModule,
        ItemapprovalModule
    ],
    providers: [ApprovalHistoryService]
})

export class WccCustDetailsModule {}