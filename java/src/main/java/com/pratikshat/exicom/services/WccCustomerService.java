package com.pratikshat.exicom.services;

import java.util.List;
import java.util.Map;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.pratikshat.exicom.entity.LoginUser;
import com.pratikshat.exicom.exception.BadRequestException;
import com.pratikshat.exicom.exception.UnauthoriseException;
import com.pratikshat.exicom.model.request.WccCustomerCreateRequest;
import com.pratikshat.exicom.model.request.WccCustomerEditRequest;
import com.pratikshat.exicom.model.request.WccCustomerSearchRequest;
import com.pratikshat.exicom.model.response.ServiceAppointmentResponse;
import com.pratikshat.exicom.model.response.WccCustomerDTO;
import com.pratikshat.exicom.model.response.WccCustomerResponse;

public interface WccCustomerService {

	Map<String, Object> getServiceAppointmentForCreatingWcc(WccCustomerSearchRequest searchRequest, LoginUser user) throws BadRequestException, UnauthoriseException;
	
	Page<WccCustomerDTO> getWccCustomerPage(WccCustomerSearchRequest searchRequest, LoginUser user, Pageable page) throws BadRequestException, UnauthoriseException;
	
	WccCustomerDTO getSingleWccCustomer(Long id, LoginUser user) throws BadRequestException, UnauthoriseException;
	
	WccCustomerDTO createWccCustomer(WccCustomerCreateRequest wccCustomerCreateRequest, LoginUser user) throws BadRequestException, UnauthoriseException;
	
	WccCustomerDTO updateWccCustomer(Long id, WccCustomerEditRequest WccCustomerEditRequest, LoginUser user) throws BadRequestException, UnauthoriseException;

	List<ServiceAppointmentResponse> getWccCustomerSA(Long id, LoginUser user) throws BadRequestException, UnauthoriseException;
	
//	WccCustomerResponse getWccSaDetails(Long id, LoginUser user) throws BadRequestException, UnauthoriseException;

}
