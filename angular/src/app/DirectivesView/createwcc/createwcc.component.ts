import { Component, OnInit, ViewChild, Input, Output, EventEmitter } from '@angular/core';
import { ModalDirective } from 'ngx-bootstrap/modal';
import { NgxSpinnerService } from 'ngx-spinner';
import { CityCatagory, WccRequest, WccTypes, CircleZoneForList, WccSA, WCCResponse, PODetailsbywcctypeID, ActivityDesc, wccSAReq, PendingSAIDs } from '../../services/model';
import { DatePipe } from '@angular/common';
import { DatepickerDateCustomClasses } from 'ngx-bootstrap/datepicker/models';
import { WCCService } from '../../services/wcc.services';
import { siteService } from '../../services/siteService.services';

@Component({
  selector: 'app-createwcc',
  templateUrl: './createwcc.component.html',
  styleUrls: ['./createwcc.component.scss']
})
export class CreatewccComponent implements OnInit {
  today = new Date();
  date: any = new Date();
  dateCustomClasses: DatepickerDateCustomClasses[];
  wccId: number;

  _isEditMode: boolean;

  @ViewChild('popupSuccessModel', { static: false }) popupSuccessModel: ModalDirective;
  alertmeta = {
    ngClass: 'alert-success',
    message: ''
  };

  @Input()
  set isEditMode(isEditMode: boolean) {
    this._isEditMode = isEditMode;
  }

  get isEditMode(): boolean {
    return this._isEditMode;
  }

  @Input()
  set ElementWCCID(WccId: number) {
    this.wccId = WccId;
    if (this._isEditMode) {
      this.getWcc(this.wccId);
      this.getWccsa(this.wccId);
    }
  }
  get ElementWCCID(): number {
    return this.wccId;
  }

  // variable decleare

  wcctypeList: Array<any> = [];

  // wcc use for edit mode
  wccSaList: Array<any> = [];

  _wccdetails: any = {
    wccTypeId: '0',
    startDate: this.today,
    toDate: this.today,
    amount: 0, taxAmount: 0, totalAmount: 0
  };
  _wccSa: Array<any> = [];
  _poArray: Array<any> = [];
  _onlyPo: Array<string> = [];

  @Output() onWccCreated: EventEmitter<string> = new EventEmitter<string>();

  @Output() onCancle: EventEmitter<string> = new EventEmitter<string>();


  constructor(private spinner: NgxSpinnerService,
    private datePipe: DatePipe,
    private wccservice: WCCService) {
    this.date = this.datePipe.transform(this.date, 'yyyy-MM-dd');
    this.dateCustomClasses = [
      { date: this.today, classes: ['bg-secondary'] }
    ];

  }


  ngOnInit() {
    this.getWccType();
  }
  getWccType() {
    this.spinner.show();
    this.wccservice.getType().subscribe(data => {
      this.wcctypeList = data;
      this.spinner.hide();
    }, error => this.spinner.hide());

  }

  findSa() {
    this.spinner.show();
    this.wccservice
      .getPendingSA(this._wccdetails.wccTypeId,
        this.datePipe.transform(this._wccdetails.startDate, 'yyyy-MM-dd HH:mm:ss'), this.datePipe.transform(this._wccdetails.toDate, 'yyyy-MM-dd HH:mm:ss'))
      .subscribe(data => {
        this.spinner.hide();
        this._wccSa = data;
        if (this.wccSaList.length > 0) {
          this.wccSaList.forEach(d => {
            this._wccSa.push({
              selected: true,
              appointmentNumber: d.appointmentNumber,
              caseCloseDate: d.caseCloseDate,
              caseId: d.caseId,
              customerName: d.customerName,
              caseType: d.caseType,
              caseReason: d.caseReason,
              circleName: d.circleName,
              poNumber: d.poNumber,
              poId: d.poDetailsId,
              service_appointment_id: d.service_appointment_id,
              amount: d.amount,
              taxRate: d.taxRate,
              taxAmount: d.taxAmount,
              totalAmount: d.totalAmount
            });
          });
        }
        this.recalculate();
      }, error => this.spinner.hide());
  }
  cancelData() {
    this.onCancle.emit('cancled');
  }

  getWccsa(wccId) {
    this.spinner.show();
    this.wccservice.getSAbyWccId(wccId).subscribe(data => {
      this.wccSaList = data;
      data.forEach(d => {
        this._wccSa.push({
          selected: true,
          appointmentNumber: d.appointmentNumber,
          caseCloseDate: d.caseCloseDate,
          caseId: d.caseId,
          customerName: d.customerName,
          caseType: d.caseType,
          caseReason: d.caseReason,
          circleName: d.circleName,
          poNumber: d.poNumber,
          poId: d.poDetailsId,
          service_appointment_id: d.service_appointment_id,
          amount: d.amount,
          taxRate: d.taxRate,
          taxAmount: d.taxAmount,
          totalAmount: d.totalAmount
        });
      });

      this.spinner.hide();
      this.recalculate();
    }, error => this.spinner.hide());
  }

  getPO(id) {
    this.wccservice.getPObyTypeId(id).subscribe(data => {
      this.spinner.hide();
      this._poArray = data;
      console.log(data)
      this._onlyPo = [];
      data.forEach(d => {
        let found = false;
        for (let i = 0; i < this._onlyPo.length; i++) {
          if (d.poNumber === this._onlyPo[i]) {
            found = true;
          }
        }
        if (!found) {
          this._onlyPo.push(d.poNumber);
        }
      });
      this.recalculate();
    }, error => this.spinner.hide());
  }
  getWcc(id) {
    this.wccservice.getWccById(id).subscribe(data => {
      this._wccdetails.id = data.id;
      this._wccdetails.wccTypeId = data.wccTypeId;
      this._wccdetails.startDate = data.fromDate;
      this._wccdetails.toDate = data.toDate;
      this.getPO(data.wccTypeId);
      this.recalculate();
    });
  }

  getActivityPriceList(poNumber): Array<any> {
    const temp = [];
    for (let i = 0; i < this._poArray.length; i++) {
      if (this._poArray[i].poNumber === poNumber) {
        temp.push(this._poArray[i]);
      }
    }
    return temp;
  }
  postWCC() {
    this._wccdetails.saIds = [];
    
    this._wccdetails.startDate = this.datePipe.transform(this._wccdetails.startDate, 'yyyy-MM-dd');
    this._wccdetails.toDate = this.datePipe.transform(this._wccdetails.toDate, 'yyyy-MM-dd');
    if (this._wccdetails.wccTypeId == undefined || this._wccdetails.wccTypeId == null || this._wccdetails.wccTypeId == 0) {
      this.showAlert('Wcc Type Not found');
      return;
    }
  
    if (!this._isEditMode) {
      for (let i = 0; i < this._wccSa.length; i++) {
        if (this._wccSa[i].selected) {
          this._wccdetails.saIds.push({ saId: this._wccSa[i].service_appointment_id, poId: this._wccSa[i].poId });
        }
      }
      if (this._wccdetails.saIds.length == 0) {
        this.showAlert('Please select SA from list');
        return;
      }
      this.spinner.show();
      this.wccservice.postWCC(this._wccdetails).subscribe(data => {
        this.spinner.hide();
        //this.showMessage('Created');
        this.onWccCreated.emit('');
      }, error => {

        this.spinner.hide();
        this.showAlert(error.error.message);
      });
    }
    if (this._isEditMode) {
      if (this._wccdetails.id == undefined || this._wccdetails.id == null || this._wccdetails.id == '' || this._wccdetails.id == 0) {
        this.showAlert(`Wcc ID missing`);
        return;
      }
      for (let i = 0; i < this._wccSa.length; i++) {
        if (this._wccSa[i].selected) {
          this._wccdetails.saIds.push({ saId: this._wccSa[i].service_appointment_id, poId: this.ponumberid });
        }
      }
      this.spinner.show();
      this.ponumberid
      this.wccservice.updateWCC(this._wccdetails, this.ElementWCCID).subscribe(data => {
        this.spinner.hide();
        // this.showMessage('updated');
        this.onWccCreated.emit('');
      }, error => {
        this.spinner.hide();
        this.showAlert(error.error.message);
      });
    }
  }

  findPoLocall(poid) {
    const ln = this._poArray.length;
    for (let i = 0; i < ln; i++) {
      if (this._poArray[i].id == poid) {
        return this._poArray[i];
        break;
      }
    }
  }
  ponumberid:any;
  pochange(ponum){
    console.log(ponum);
    console.log(this._poArray);
    this._poArray.forEach(e=>{
      if(e.poNumber==ponum){
      
     this.ponumberid=e.id;
      }
    })
  }

  recalculate() {
    const lt = this._wccSa.length;
    let wccAmount = 0;
    let wccTaxamount = 0;
    let wccTotalAmount = 0;
    for (let i = 0; i < lt; i++) {
      let po = this.findPoLocall(this._wccSa[i].poId);
      try {
        this._wccSa[i].amount = po.activityPrice;
        this._wccSa[i].taxRate = po.taxRate;
        this._wccSa[i].taxAmount = po.activityPrice * po.taxRate / 100;
        this._wccSa[i].totalAmount = this._wccSa[i].amount + this._wccSa[i].taxAmount;
        if (this._wccSa[i].selected) {
          wccAmount += this._wccSa[i].amount;
          wccTaxamount += this._wccSa[i].taxAmount;
          wccTotalAmount += this._wccSa[i].totalAmount;
        }
      } catch (e) {
        console.log(e);
      }

    }
    this._wccdetails.amount = wccAmount;
    this._wccdetails.taxAmount = wccTaxamount;
    this._wccdetails.totalAmount = wccTotalAmount;
  }

  showAlert(message) {
    this.alertmeta.ngClass = 'alert alert-danger';
    this.alertmeta.message = message;
    this.popupSuccessModel.show();
  }
  showMessage(message) {
    this.alertmeta.ngClass = 'alert alert-success';
    this.alertmeta.message = message;
    this.popupSuccessModel.show();
  }

  getRemainingQuanitty(poid) {
    const len = this._poArray.length;
    for (let i = 0; i < len; i++) {
      if (this._poArray[i].id == poid) {
        return this._poArray[i].remainingQuantity;
      }
    }
  }

}
