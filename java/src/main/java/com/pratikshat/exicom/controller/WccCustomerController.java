package com.pratikshat.exicom.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pratikshat.exicom.annotation.CurrentUser;
import com.pratikshat.exicom.entity.LoginUser;
import com.pratikshat.exicom.entity.WccCustomer;
import com.pratikshat.exicom.entity.WccDetails;
import com.pratikshat.exicom.exception.BadRequestException;
import com.pratikshat.exicom.exception.UnauthoriseException;
import com.pratikshat.exicom.model.request.WccCustomerCreateRequest;
import com.pratikshat.exicom.model.request.WccCustomerEditRequest;
import com.pratikshat.exicom.model.request.WccCustomerSearchRequest;
import com.pratikshat.exicom.model.response.ServiceAppointmentResponse;
import com.pratikshat.exicom.model.response.WccCustomerDTO;
import com.pratikshat.exicom.model.response.WccCustomerResponse;
import com.pratikshat.exicom.repository.UserProfileRepository;
import com.pratikshat.exicom.repository.WccCustomerRepository;
import com.pratikshat.exicom.services.WccCustomerService;

@RestController
@RequestMapping("/api/wcc_customer")
public class WccCustomerController {
	
	@Autowired
	WccCustomerService wccCustomerService;
	
	@Autowired
	WccCustomerRepository wccCustomerRepo;
	
	@Autowired
	UserProfileRepository dbProfile;
	
	@PostMapping("/search/sa")
	public Map<String, Object> getServiceAppointmentForCreatingWcc(@RequestBody WccCustomerSearchRequest searchRequest , @CurrentUser LoginUser user) throws BadRequestException, UnauthoriseException{
		
		return wccCustomerService.getServiceAppointmentForCreatingWcc(searchRequest, user);
	}
	
	@PostMapping("list")
	public Page<WccCustomerDTO> getWccCustomerPage(@RequestBody WccCustomerSearchRequest searchRequest, @CurrentUser LoginUser user, Pageable page) throws BadRequestException, UnauthoriseException{
		
		return wccCustomerService.getWccCustomerPage(searchRequest, user, page);
	}
	
	
//	@GetMapping("{id}")
//	public WccCustomerDTO getSingleWccCustomer(@PathVariable("id") Long id, @CurrentUser LoginUser user) throws BadRequestException, UnauthoriseException{
//		
//		return wccCustomerService.getSingleWccCustomer(id, user);
//	}
	
	
	@PostMapping
	public WccCustomerDTO createWccCustomer(@RequestBody WccCustomerCreateRequest wccCustomerCreateRequest, @CurrentUser LoginUser user) throws BadRequestException, UnauthoriseException{
		
		return wccCustomerService.createWccCustomer(wccCustomerCreateRequest, user);
	}
	
	
	@PutMapping("{id}")
	public WccCustomerDTO updateWccCustomer(@PathVariable("id") Long id, @RequestBody WccCustomerEditRequest wccCustomerEditRequest, @CurrentUser LoginUser user) throws BadRequestException, UnauthoriseException {
		
		return wccCustomerService.updateWccCustomer(id, wccCustomerEditRequest, user);
	}
	
	@GetMapping("sa/{id}")
	public List<ServiceAppointmentResponse> getWccCustomerSA(@PathVariable("id") Long id, @CurrentUser LoginUser user) throws BadRequestException, UnauthoriseException{
		
		return wccCustomerService.getWccCustomerSA(id, user);
	}
	
	@GetMapping("{id}")
	public List<Map<String,Object>> getWccSaDetails(@PathVariable("id")Long id, @CurrentUser LoginUser user) throws BadRequestException, UnauthoriseException {
		if(dbProfile.hasObjectAccess(user.getUsername(), WccCustomer.class, UserProfileRepository.VIEW_ALL)||dbProfile.hasObjectAccess(user.getUsername(), WccCustomer.class, UserProfileRepository.VIEW))
			return wccCustomerRepo.getData(id);
		else
			return new ArrayList<>();
	}

}
