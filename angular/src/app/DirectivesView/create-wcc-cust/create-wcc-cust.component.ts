import { DatePipe } from '@angular/common';
import { Component, Input, OnInit, Output, ViewChild,EventEmitter } from '@angular/core';
import { ModalDirective } from 'ngx-bootstrap/modal';
import { DatepickerDateCustomClasses } from 'ngx-bootstrap/datepicker';
import { NgxSpinnerService } from 'ngx-spinner';
import { GlobalserviceService } from '../.././globalservice.service';
import { WccCustomerService } from '../../services/wcc-customer.service';

@Component({
  selector: 'app-create-wcc-cust',
  templateUrl: './create-wcc-cust.component.html',
  styleUrls: ['./create-wcc-cust.component.scss']
})
export class CreateWccCustComponent implements OnInit {

  today = new Date();
  date: any = new Date();
  dateCustomClasses: DatepickerDateCustomClasses[];
  wccId: number;

  _isEditMode: boolean;
  vendorPoGlcode:number=0;

  // @ViewChild('popupSuccessModel', { static: false }) popupSuccessModel: ModalDirective;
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
      this.wccservice.getWccById(this.wccId).subscribe(data => {
        this._wccdetails.id = data.id;
        this._wccdetails.wccTypeId = data.wccTypeId;
        this._wccdetails.startDate = data.fromDate;
        this._wccdetails.toDate = data.toDate;
        // this.getPO(data.wccTypeId);
      
      });
      // this.getWccsa(this.wccId);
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
    poNumber: '',
    circle: '',
    account: '',
    activity: '',
    totalQuantity: 0,
    consumedQuantity: 0,
    consumedAmount: 0, remainingAmount: 0
  };
  _wccSa: Array<any> = [];
  _poArray: Array<any> = [];
  _onlyPo: Array<string> = [];

  @Output() onWccCreated: EventEmitter<string> = new EventEmitter<string>();

  @Output() onCancle: EventEmitter<string> = new EventEmitter<string>();


  constructor(private spinner: NgxSpinnerService,
    private datePipe: DatePipe,
    private wccservice: WccCustomerService,private _global : GlobalserviceService) {
    this.date = this.datePipe.transform(this.date, 'dd-MM-yyyy');
    this.dateCustomClasses = [
      { date: this.today, classes: ['bg-secondary'] }
    ];

  }


  ngOnInit() {
    
  }
  
  WCCTypeId : number;

  findSa() {
    console.log("Find SA");
    this.spinner.show();
    this.wccservice.getSaByPoId(this._wccdetails).subscribe(data => {
        this.spinner.hide();
        this.wccSaList = data.itemList; 
        this._wccdetails.totalQuantity = data.totalQuantity;
        this._wccdetails.consumedQuantity = data.consumedQuantity;
        this._wccdetails.consumedAmount = data.consumedAmount;
        this._wccdetails.remainingAmount = data.remainingAmount;

        if (this.wccSaList.length > 0) {
          this.wccSaList.forEach(d => {
            this._wccSa.push({
              selected: true,
              serviceAppointmentId: d.serviceAppointmentId,
              appointmentNumber: d.serviceAppointmentManulaId,
              caseCloseDate: d.caseCloserDate,
              caseId: d.caseIdManual,
              customerName: d.accountName,
              caseType: d.caseType,
              caseReason: d.caseReason,
              circleName: d.circleName,
              poNumber: d.poNumber,
              poId: d.poDetailsId,
              service_appointment_id: d.id,
              amount: d.amount,
              taxRate: d.taxRate,
              taxAmount: d.taxAmount,
              totalAmount: d.totalAmount
            });
          });
        }
        console.log(this.wccSaList);
        // this.recalculate();
        // this.getPO(this.vendorPoGlcode);
        
      }, error => this.spinner.hide());
  }
  cancelData() {
    this.onCancle.emit('cancled');
  }

  // getWccsa(wccId) {
  //   this.spinner.show();
  //   this.wccservice.getSAbyWccId(wccId).subscribe(data => {
  //     this.wccSaList = data;
  //     console.log(this.wccSaList);
  //     data.forEach(d => {
  //       this._wccSa.push({
  //         selected: true,
  //         appointmentNumber: d.appointmentNumber,
  //         caseCloseDate: d.caseCloseDate,
  //         caseId: d.caseId,
  //         customerName: d.customerName,
  //         caseType: d.caseType,
  //         caseReason: d.caseReason,
  //         circleName: d.circleName,
  //         poNumber: d.poNumber,
  //         poId: d.poDetailsId,
  //         service_appointment_id: d.id,
  //         amount: d.amount,
  //         taxRate: d.taxRate,
  //         taxAmount: d.taxAmount,
  //         totalAmount: d.totalAmount
  //       });
  //     });
      
  //     this.spinner.hide();
  //     this.recalculate();
  //   }, error => this.spinner.hide());
  // }

  // getPO(id) {
  //   this.wccservice.getPObyTypeId(id).subscribe(data => {
  //     this.spinner.hide();
  //     this._poArray = data;
  //     this._onlyPo = [];
  //     data.forEach(d => {
  //       let found = false;
  //       for (let i = 0; i < this._onlyPo.length; i++) {
  //         if (d.poNumber === this._onlyPo[i]) {
  //           found = true;
  //         }
  //       }
  //       if (!found) {
  //         this._onlyPo.push(d.poNumber);
  //       }
  //     });
  //     this.recalculate();
  //   }, error => this.spinner.hide());
  // }
  getWcc(id) {
    this.wccservice.getWccById(id).subscribe(data => {
      this._wccdetails.id = data.id;
      this._wccdetails.wccTypeId = data.wccTypeId;
      this._wccdetails.startDate = data.fromDate;
      this._wccdetails.toDate = data.toDate;
      // this.getPO(data.wccTypeId);
      // this.recalculate();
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
    this._wccdetails.serviceAppointmentList = [];
   
    if (!this._isEditMode) {
      for (let i = 0; i < this._wccSa.length; i++) {
     
        if (this._wccSa[i].selected) {
          this._wccdetails.serviceAppointmentList.push(this._wccSa[i].serviceAppointmentId);
        }
        if (this._wccdetails.serviceAppointmentList.length == 0) {
          this._global.alert({type:'alert',message:'Please Select SA From List'});
          return;
        }
      }
      this.spinner.show();
      const wccCreatePayload = {
        poNumber: this._wccdetails.poNumber,
        circle: this._wccdetails.circle,
        account: this._wccdetails.account,
        activity: this._wccdetails.activity,
        serviceAppointmentList: this._wccdetails.serviceAppointmentList
      }
      this.wccservice.createWccCustomer(wccCreatePayload).subscribe(data => {
        this.spinner.hide();
        this._global.alert({type:'',message:data.manulId+' WCC Created'});
        this.onWccCreated.emit('cancled');
      }, error => {
        this.spinner.hide();
        this._global.alert({type:'alert',message:error.error.message});
      });
    }
    if (this._isEditMode) {
      if (this._wccdetails.id == undefined || this._wccdetails.id == null || this._wccdetails.id == '' || this._wccdetails.id == 0) {     
        this._global.alert({type:'alert',message:`Wcc ID Missing`});
        return;
      }
// add by shagufta
      for (let i = 0; i < this._wccSa.length; i++) {
        if (this._wccSa[i].selected) {
          this._wccdetails.saIds.push({ saId: this._wccSa[i].service_appointment_id, poId: this.ponumberid });
        }
      }
      this.spinner.show();
      this.wccservice.updateWccCustomer(this._wccdetails).subscribe(data => {
        this.spinner.hide();
        this._global.alert({type:'',message:data.manulId+' WCC Updated'});
        this.onWccCreated.emit('cancled');
      }, error => {
        this.spinner.hide();
        this._global.alert({type:'alert',message:error.error.message});
      });
    }
  }

  findPoLocall(poid) {
    const ln = this._poArray.length;
    for (let i = 0; i < ln; i++) {
      if (this._poArray[i].id == poid) {
        console.log(this._poArray)
        return this._poArray[i];
        break;
      }
    }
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

  // showAlert(message) {
  //   this.alertmeta.ngClass = 'alert alert-danger';
  //   this.alertmeta.message = message;
  //   this.popupSuccessModel.show();
  // }
  // showMessage(message) {
  //   this.alertmeta.ngClass = 'alert alert-success';
  //   this.alertmeta.message = message;
  //   this.popupSuccessModel.show();
  // }

  getRemainingQuanitty(poid) {
    const len = this._poArray.length;
    for (let i = 0; i < len; i++) {
      if (this._poArray[i].id == poid) {
        return this._poArray[i].remainingQuantity;
      }
    }
  }
  ponumberid:any;
  pochange(ponum){
    console.log(ponum);
    this._poArray.forEach(e=>{
      if(e.poNumber==ponum){
      
     this.ponumberid=e.id;
      }
    })
  }

}
