package com.pratikshat.exicom.repository;

import com.pratikshat.exicom.exception.BadRequestException;
import com.pratikshat.exicom.exception.UnauthoriseException;

public interface PurchaseOrderRepositoryCustome {
	public com.pratikshat.exicom.model.request.PurchaseOrderRequest savePurchaseOrder(com.pratikshat.exicom.model.request.PurchaseOrderRequest purchaseOrder,com.pratikshat.exicom.entity.LoginUser user) throws BadRequestException, UnauthoriseException;
}
