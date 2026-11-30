package com.pratikshat.exicom.services;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import org.springframework.core.io.ByteArrayResource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.multipart.MultipartFile;

import com.pratikshat.exicom.entity.LoginUser;
import com.pratikshat.exicom.exception.BadRequestException;
import com.pratikshat.exicom.exception.UnauthoriseException;
import com.pratikshat.exicom.model.request.CustomerPoRequest;
import com.pratikshat.exicom.model.request.CustomerPoSearchRequest;
import com.pratikshat.exicom.model.request.PoSearchRequestFromCase;
import com.pratikshat.exicom.model.response.CustomerPoDTO;

public interface CustomerPoService {

	public Page<CustomerPoDTO> getPage(CustomerPoSearchRequest searchRequest, Pageable page, LoginUser user) throws BadRequestException, UnauthoriseException;
	
	public CustomerPoDTO getSingle(long id, LoginUser user) throws BadRequestException, UnauthoriseException;
	
	public ByteArrayResource getBulkUploadCustomerPoTemplate() throws IOException;
	
	public ByteArrayResource bulkUploadCustomerPo(MultipartFile incomingFile, LoginUser user) throws BadRequestException, UnauthoriseException, IOException;
	
	public CustomerPoDTO updateCustomerPo(Long id, CustomerPoRequest request, LoginUser user)throws BadRequestException, UnauthoriseException;

	public List<Map<String,String>> serachPoForCase(PoSearchRequestFromCase poSearchRequestFromCase, LoginUser user) throws BadRequestException;
}
