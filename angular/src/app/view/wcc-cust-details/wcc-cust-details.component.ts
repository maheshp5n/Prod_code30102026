import { Component, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { NgxSpinnerService } from 'ngx-spinner';
import { WccCustomerService } from '../../services/wcc-customer.service';
import { ApprovalHistoryService } from '../../services/approvalHistory.service';
import { ObjectServices } from '../../services/objecct.service';
import { ActionHistoryObjectAndId } from '../../services/model';
import { ItemapprovalModule } from '../../DirectivesView/itemapproval/itemapproval.module';


@Component({
  selector: 'app-wcc-cust-details',
  templateUrl: './wcc-cust-details.component.html',
  styleUrls: ['./wcc-cust-details.component.scss']
})
export class WccCustDetailsComponent implements OnInit {

  wccId: any;
  header: any = {};
  details: any[] = [];

  // Tabs
  activeTab: string = 'details';

  // Collapsible
  infoOpen: boolean = true;
  saOpen: boolean = true;

  // Related Tab
  historyList: Array<any> = [];
  actionLogList: Array<any> = [];
  actionLogTotal: number = 0;
  objectName: string = 'WccCustomer';

  constructor(
    private route: ActivatedRoute,
    private wccService: WccCustomerService,
    private spinner: NgxSpinnerService,
    private approvalHistoryService: ApprovalHistoryService,
    private objectServices: ObjectServices
  ) {
    this.route.params.subscribe(params => {
      this.wccId = params['id'];
      // approvereject
       console.log("WCC ID:", this.wccId);

      this.loadDetails(this.wccId);
    });
  }

  ngOnInit(): void { }

  setTab(tab: string) {
    this.activeTab = tab;
    if (tab === 'related') {
      this.getApprovalHistory();
      this.getActionLog();
    }
    return false;
  }

  toggleInfo() { this.infoOpen = !this.infoOpen; }
  toggleSA()   { this.saOpen   = !this.saOpen;   }

  // Details API
  loadDetails(id: any): void {
    this.spinner.show();
    this.wccService.getWccById(id).subscribe(
      (res: any) => {
        this.spinner.hide();
        if (Array.isArray(res) && res.length > 0) {
          this.header = {
            manualId:        res[0].manualId,
            totalQuantity:   res[0].totalQuantity,
            usedQuantity:    res[0].usedQuantity,
            usedAmount:      res[0].usedAmount,
            remainingAmount: res[0].remainingAmount
          };
          this.details = res;
        }
      },
      (err) => {
        this.spinner.hide();
        console.error('Error:', err);
      }
    );
  }

  // Approval History API
  getApprovalHistory(): void {
    this.spinner.show();
    this.approvalHistoryService.getApprovalStatus(this.objectName, this.wccId).subscribe(
      (data: any) => {
        this.spinner.hide();
        this.historyList = data;
      },
      (err) => {
        this.spinner.hide();
        console.error('Approval History Error:', err);
      }
    );
  }

  // Action Log API
  getActionLog(): void {
    this.spinner.show();
    const params = new ActionHistoryObjectAndId();
    params.objectName = this.objectName;
    params.objectId   = this.wccId;
    this.objectServices.getActionHistory(
      params,
      'page=0&size=5&sort=created_date,desc'
    ).subscribe(
      (data: any) => {
        this.spinner.hide();
        this.actionLogList  = data.content;
        this.actionLogTotal = data.totalElements;
      },
      (err) => {
        this.spinner.hide();
        console.error('Action Log Error:', err);
      }
    );
  }

  goBack(): void {
    window.history.back();
  }

}