package com.pratikshat.exicom.controller;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import jakarta.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.pratikshat.exicom.annotation.CurrentUser;
import com.pratikshat.exicom.entity.CustomerPo;
import com.pratikshat.exicom.entity.LoginUser;
import com.pratikshat.exicom.exception.BadRequestException;
import com.pratikshat.exicom.exception.UnauthoriseException;
import com.pratikshat.exicom.model.request.CustomerPoRequest;
import com.pratikshat.exicom.model.request.CustomerPoSearchRequest;
import com.pratikshat.exicom.model.request.PoSearchRequestFromCase;
import com.pratikshat.exicom.model.response.CustomerPoDTO;
import com.pratikshat.exicom.services.CustomerPoService;

@RestController
@RequestMapping("/api/customerpo")
public class CustomerPoController {

	@Autowired
	CustomerPoService customerPoService;
	
	
	@GetMapping("{id}")
	public CustomerPoDTO getSingle(@PathVariable("id")long id, @CurrentUser LoginUser user) throws BadRequestException, UnauthoriseException{
		
		return customerPoService.getSingle(id, user);
	}
	
	
	@GetMapping
	public Page<CustomerPoDTO> getPage(@RequestBody CustomerPoSearchRequest searchRequest, Pageable page, @CurrentUser LoginUser user) throws BadRequestException, UnauthoriseException{
		
		return customerPoService.getPage(searchRequest, page, user);
	}
	
	
	@PutMapping("{id}")
	public CustomerPoDTO updateRecord(@PathVariable("id")long id, @RequestBody CustomerPoRequest updateRequest, @CurrentUser LoginUser user) throws BadRequestException, UnauthoriseException {
		
		return customerPoService.updateCustomerPo(id,updateRequest, user);
	}
	
	@PostMapping("/bulkupload")
	ResponseEntity<ByteArrayResource> bulkUploadCustomerPo(@RequestParam("file") MultipartFile incomingFile,
			@CurrentUser LoginUser user, HttpServletResponse httpResponse)
			throws BadRequestException, UnauthoriseException, IOException {
		
		
		
		ByteArrayResource response = customerPoService.bulkUploadCustomerPo(incomingFile, user);
		
		
		String outputFileName = incomingFile.getOriginalFilename().substring(0,incomingFile.getOriginalFilename().indexOf("."))+"_output";
		
		return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename="+outputFileName+".xlsx")
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(response);
		
	}
	
	@GetMapping("/template")
	ResponseEntity<ByteArrayResource> getBulkUploadCustomerPoTemplate(@CurrentUser LoginUser user, HttpServletResponse httpResponse) throws IOException {
		
		ByteArrayResource response= customerPoService.getBulkUploadCustomerPoTemplate();
		
		return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=customer_po_template.xlsx")
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(response);
	}
	
	
	
	@PostMapping("/search")
	public List<Map<String,String>> serachPoForCase(@RequestBody PoSearchRequestFromCase poSearchRequestFromCase ,@CurrentUser LoginUser user) throws BadRequestException{
		
		return customerPoService.serachPoForCase(poSearchRequestFromCase, user);
	}
}
