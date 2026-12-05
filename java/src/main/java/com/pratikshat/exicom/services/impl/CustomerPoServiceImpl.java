package com.pratikshat.exicom.services.impl;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.stream.IntStream;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.ExampleMatcher;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.pratikshat.exicom.entity.Accounts;
import com.pratikshat.exicom.entity.CircleDetails;
import com.pratikshat.exicom.entity.CustomerPo;
import com.pratikshat.exicom.entity.EmployeeDetails;
import com.pratikshat.exicom.entity.LoginUser;
import com.pratikshat.exicom.exception.BadRequestException;
import com.pratikshat.exicom.exception.UnauthoriseException;
import com.pratikshat.exicom.model.request.CustomerPoRequest;
import com.pratikshat.exicom.model.request.CustomerPoSearchRequest;
import com.pratikshat.exicom.model.request.PoSearchRequestFromCase;
import com.pratikshat.exicom.model.response.CustomerPoBulkRecordResponse;
import com.pratikshat.exicom.model.response.CustomerPoDTO;
import com.pratikshat.exicom.repository.AccountsRepository;
import com.pratikshat.exicom.repository.CircleDetailsRepository;
import com.pratikshat.exicom.repository.CustomerPoRepository;
import com.pratikshat.exicom.repository.SiteDetailsRepository;
import com.pratikshat.exicom.repository.UserProfileRepository;
import com.pratikshat.exicom.services.CustomerPoService;

import org.apache.poi.xssf.streaming.SXSSFWorkbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.poi.ss.usermodel.*;

@Service
public class CustomerPoServiceImpl implements CustomerPoService {

	@Autowired
	CustomerPoRepository customerPoRepo;
	
	@Autowired
	UserProfileRepository userProfileRepo;
	
	@Autowired
	CircleDetailsRepository circleRepo;
	
	@Autowired
	AccountsRepository accountRepo;
	
	@Autowired
	SiteDetailsRepository siteRepo;
	
	@Override
	public CustomerPoDTO getSingle(long id, LoginUser user) throws BadRequestException, UnauthoriseException {
		// TODO Auto-generated method stub
		
		boolean view = userProfileRepo.hasObjectAccess(user.getUsername(), CustomerPo.class, UserProfileRepository.VIEW);
		boolean viewAll = userProfileRepo.hasObjectAccess(user.getUsername(), CustomerPo.class, UserProfileRepository.VIEW_ALL);
		
		if (view || viewAll) {
			Optional<CustomerPo> customerPo = customerPoRepo.findById(id);
			if(customerPo.isPresent()) {
				CustomerPoDTO dto = new CustomerPoDTO();
				return dto.toDto(customerPo.get());
			}else {
				throw new BadRequestException("Record Not Found");
			}
			
		} else {
			throw new UnauthoriseException("You are not authorised");
		}
	}
	
	
	@Override
	public Page<CustomerPoDTO> getPage(CustomerPoSearchRequest searchRequest, Pageable page, LoginUser user)
			throws BadRequestException, UnauthoriseException {
		// TODO Auto-generated method stub
		
		boolean view = userProfileRepo.hasObjectAccess(user.getUsername(), CustomerPo.class, UserProfileRepository.VIEW);
		boolean viewAll = userProfileRepo.hasObjectAccess(user.getUsername(), CustomerPo.class, UserProfileRepository.VIEW_ALL);
		
		
		if(page!=null && page.getSort()!=null && page.getSort().isEmpty()) {
			
			page = PageRequest.of(page.getPageNumber(), page.getPageSize(), Sort.by("lastModifiedDate").descending());
			
		}
		
		
		if(viewAll) {
			
			Page<CustomerPo> resp = customerPoRepo.searchCustomerPo(searchRequest.getPoNumber(), searchRequest.getAccount(), searchRequest.getCircle(), searchRequest.getActivity(), page);
			
			return resp.map(record->new CustomerPoDTO().toDto(record));
			
		}else if(view){
			Page<CustomerPo> resp = customerPoRepo.searchCustomerPoWithOwner(searchRequest.getPoNumber(), searchRequest.getAccount(), searchRequest.getCircle(), searchRequest.getActivity(), user.getUsername(), page);
			
			return resp.map(record->new CustomerPoDTO().toDto(record));
		}else {
			throw new UnauthoriseException("You are not authorised");
		}
	}


	@Override
	public ByteArrayResource getBulkUploadCustomerPoTemplate() throws IOException {
		// TODO Auto-generated method stub
		
		try (Workbook workbook = new SXSSFWorkbook();
	             ByteArrayOutputStream outputStream = new ByteArrayOutputStream()) {
	            Sheet sheet = workbook.createSheet("template");

	            // Create header
	            Row headerRow = sheet.createRow(0);
	            headerRow.createCell(0).setCellValue("Circle");
	            headerRow.createCell(1).setCellValue("Customer Name");
	            headerRow.createCell(2).setCellValue("PO Number");
	            headerRow.createCell(3).setCellValue("PO Validity Date");
	            headerRow.createCell(4).setCellValue("PO Date");
	            headerRow.createCell(5).setCellValue("Activity");
	            headerRow.createCell(6).setCellValue("Item Description");
	            headerRow.createCell(7).setCellValue("Quantity");
	            headerRow.createCell(8).setCellValue("Rate Per Unit");
	            headerRow.createCell(9).setCellValue("Total Amount");
	            headerRow.createCell(10).setCellValue("Remark");
	            headerRow.createCell(11).setCellValue("Site Id");

	            workbook.write(outputStream);
	            return new ByteArrayResource(outputStream.toByteArray());
	        }
	}

	@Transactional(propagation = Propagation.REQUIRES_NEW, isolation = Isolation.READ_UNCOMMITTED, rollbackFor = {
			 BadRequestException.class, UnauthoriseException.class, IOException.class, RuntimeException.class, Exception.class,
			SQLException.class })
	@Override
	public ByteArrayResource bulkUploadCustomerPo(MultipartFile incomingFile, LoginUser user)
			throws BadRequestException, UnauthoriseException, IOException {
		// TODO Auto-generated method stub
		
		boolean create = userProfileRepo.hasObjectAccess(user.getUsername(), CustomerPo.class, UserProfileRepository.CREATE);
		boolean edit = userProfileRepo.hasObjectAccess(user.getUsername(), CustomerPo.class, UserProfileRepository.EDIT);
		
		if(create || edit) {
			List<CustomerPoBulkRecordResponse> results = new ArrayList<>();
			
			String fileName = incomingFile.getOriginalFilename();

			if(fileName.substring(fileName.lastIndexOf('.') + 1).equals("xlsx")) {
				
				try (InputStream inputStream = incomingFile.getInputStream();
			             Workbook workbook = new XSSFWorkbook(inputStream)) {
			            Sheet sheet = workbook.getSheetAt(0);
			            int totalRows = sheet.getPhysicalNumberOfRows();

			            ExecutorService executorService = Executors.newFixedThreadPool(Runtime.getRuntime().availableProcessors());

			            // Process rows in parallel
			            IntStream.range(1, totalRows).parallel().forEach(rowIndex -> {
			                Row row = sheet.getRow(rowIndex);
			                if (row != null) {
			                	CustomerPoBulkRecordResponse result = processRow(row, user);
			                    synchronized (results) {
			                        results.add(result);
			                    }
			                }
			            });

			            executorService.shutdown();
			        }
				
				// Generate Excel with status and reason
		        return generateExcelWithResults(results);
			}else {
				throw new BadRequestException("file is not excel");
			}
	        
		}else {
			throw new UnauthoriseException("You are not authorised");
		}
	}
	
	
	private synchronized CustomerPoBulkRecordResponse processRow(Row row, LoginUser user) {
		CustomerPoBulkRecordResponse result = new CustomerPoBulkRecordResponse();
		 DataFormatter formatter = new DataFormatter();
		 SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
        try {
            CustomerPo customerPo = new CustomerPo();
            
            String circleName = formatter.formatCellValue(row.getCell(0));
            if(circleName!=null && !circleName.isEmpty()) {
            	CircleDetails circle = circleRepo.findByCircleName(circleName.trim());
            	if(circle!=null) {
            		customerPo.setCircle(circle);
            	}else {
            		throw new BadRequestException("Circle not present in system");
            	}
            	
            }else {
            	throw new BadRequestException("Circle Name is Missing");
            }
            
            String customerName = formatter.formatCellValue(row.getCell(1));
            if(customerName!=null && !customerName.isEmpty()) {
            	
//            	Accounts accountProbe = new Accounts();
//            	accountProbe.setName(customerName.trim());
//            	
//            	Optional<Accounts> optionalAccount = accountRepo.findOne(Example.of(accountProbe));
            	Optional<Accounts> optionalAccount = accountRepo.findByName(customerName);
            	if(optionalAccount.isPresent()) {
            		customerPo.setAccount(optionalAccount.get());
            	}else {
            		throw new BadRequestException("Customer not present in system");
            	}
            	
            }else {
            	throw new BadRequestException("Customer Name is Missing");
            }
            
            String poNumber = formatter.formatCellValue(row.getCell(2));
            if(poNumber!=null && !poNumber.isEmpty()) {
            	customerPo.setPoNumber(poNumber.trim());
            }else {
            	throw new BadRequestException("PO Number is Missing");
            }
            
            
            String activity = formatter.formatCellValue(row.getCell(5));
            if(activity!=null && !activity.isEmpty()) {
            	customerPo.setActivity(activity.trim());
            }else {
            	throw new BadRequestException("Activity is Missing");
            }
            
//            CustomerPo customerProbe = new CustomerPo();
//            
//            Accounts accountProbe = new Accounts();
//        	accountProbe.setName(customerName.trim());
//            customerProbe.setAccount(accountProbe);
//            
//            customerProbe.setCircle(new CircleDetails(circleName.trim()));
//            customerProbe.setActivity(activity.trim());
//            customerProbe.setPoNumber(poNumber.trim());
//            
//            ExampleMatcher exampleMatcher = ExampleMatcher.matchingAll();
			
			Optional<CustomerPo> poExist = customerPoRepo.findByPoNumber(poNumber.trim());
			
			if(poExist.isPresent()) {
				customerPo= poExist.get();
			}
            
			
			
				try {
					Date poValidityDate = row.getCell(3).getDateCellValue();
					
					if(poValidityDate!=null) {
						if(poValidityDate.compareTo(sdf.parse(sdf.format(new Date())))>=0) { // PO validity date should be present or future date
							customerPo.setPoValidityDate(poValidityDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate());
						}else {
							throw new BadRequestException("PO Validity Date should be present or future date");
						}
					}else {
						throw new BadRequestException("PO Validity Date is Missing");
					}
					
				}catch(IllegalStateException | NumberFormatException ex) {
					throw new BadRequestException("PO Validity Date should be in dd-MM-yyyy format");
				}
			
				
				try {
					Date poDate = row.getCell(4).getDateCellValue();
					if(poDate!=null) {
						if(poDate.compareTo(sdf.parse(sdf.format(new Date())))<=0){ // PO date should be present or past date
							customerPo.setPoDate(poDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate());
						}else {
							throw new BadRequestException("PO Date is should be present or past date");
						}
					}else {
						throw new BadRequestException("PO Date is Missing");
					}
				}catch(IllegalStateException | NumberFormatException ex) {
					throw new BadRequestException("PO Date should be in dd-MM-yyyy format");
				}
			
            
			String itemDescription = formatter.formatCellValue(row.getCell(6));
			if(itemDescription!=null && !itemDescription.isEmpty()) {
				customerPo.setItemDescription(itemDescription.trim());
			}
            
			String totalQuantityString = formatter.formatCellValue(row.getCell(7));
			Integer totalQuantity = null;
			if(totalQuantityString!=null && !totalQuantityString.isEmpty()) {
				
				try {
					totalQuantity = Integer.parseInt(totalQuantityString);
					
					if(totalQuantity>0) {
						
						customerPo.setTotalQuantity(totalQuantity);
						
						if(poExist.isPresent()) {
							Integer remainingQuatity = totalQuantity-customerPo.getConsumedQuantity();
							
							if(remainingQuatity<0) {
								throw new BadRequestException("Total quantity is less than the consumed quantity");
							}else {
								customerPo.setRemainingQuantity(remainingQuatity);
							}
							
						}else {
							customerPo.setConsumedQuantity(0);
							customerPo.setRemainingQuantity(totalQuantity);
						}
						
					}else {
						throw new BadRequestException("Total Quantity should be more than zero");
					}
				}catch (NumberFormatException e) {
					throw new BadRequestException("Total Quantity should have numbers only");
				}
			}else {
				throw new BadRequestException("Total Quantity is missing");
			}
			
			
			String ratePerUnitString = formatter.formatCellValue(row.getCell(8));
			Double ratePerUnit = null;
			if(ratePerUnitString!=null && !ratePerUnitString.isEmpty()) {
				
				try {
					ratePerUnit = Double.parseDouble(ratePerUnitString);
					
					if(ratePerUnit>0) {
						customerPo.setRatePerUnit(ratePerUnit);
					}else {
						throw new BadRequestException("Rate Per Unit should be more than zero");
					}
				}catch (NumberFormatException e) {
					throw new BadRequestException("Rate Per Unit should have numbers only");
				}
			}else {
				throw new BadRequestException("Rate Per Unit is missing");
			}
			
			
			String totalAmountString = formatter.formatCellValue(row.getCell(9));
			
			if(totalAmountString!=null && !totalAmountString.isEmpty()) {
				
				try {
					Double totalAmount = Double.parseDouble(totalAmountString);
					
					if(totalAmount>0) {
						
						if(poExist.isPresent()) {
							Double remainingAmount = totalAmount-customerPo.getConsumedAmount();
							
							if(remainingAmount<0) {
								throw new BadRequestException("Total amount is less than the consumed amount");
							}else {
								customerPo.setTotalAmount(totalAmount);
								customerPo.setRemainingAmount(remainingAmount);
							}
							
						}else {
							customerPo.setTotalAmount(totalAmount);
							customerPo.setConsumedAmount(0.0);
							customerPo.setRemainingAmount(totalAmount);
						}
						
					}else {
						
						Double ta = ratePerUnit*totalQuantity;
						
						if(poExist.isPresent()) {
							Double remainingAmount = ta-customerPo.getConsumedAmount();
							
							if(remainingAmount<0) {
								throw new BadRequestException("Total amount is less than the consumed amount");
							}else {
								customerPo.setTotalAmount(totalAmount);
								customerPo.setRemainingAmount(remainingAmount);
							}
							
						}else {
							
							customerPo.setTotalAmount(ta);
							customerPo.setConsumedAmount(0.0);
							customerPo.setRemainingAmount(totalAmount);
						}
						
					}
					
				}catch(NumberFormatException ex) {
					throw new BadRequestException("Total Amount should have numbers only");
				}
				
				
			}else {
				Double ta = ratePerUnit*totalQuantity;
				
				if(poExist.isPresent()) {
					Double remainingAmount = ta-customerPo.getConsumedAmount();
					
					if(remainingAmount<0) {
						throw new BadRequestException("Total amount is less than the consumed amount");
					}else {
						customerPo.setTotalAmount(ta);
						customerPo.setRemainingAmount(remainingAmount);
					}
					
				}else {
					
					customerPo.setTotalAmount(ta);
					customerPo.setConsumedAmount(0.0);
					customerPo.setRemainingAmount(ta);
				}
			}
			
			
			
            String remark = formatter.formatCellValue(row.getCell(10));
            if(remark!=null && !remark.isEmpty()) {
            	customerPo.setRemark(remark.trim());
            }
            
            
            String siteId = formatter.formatCellValue(row.getCell(11));
            
            if(siteId!=null && !siteId.isEmpty()) {
            	
            	long siteCount =  siteRepo.countByManualSiteId(siteId.trim());
            	if(siteCount>0) {
            		customerPo.setSiteId(siteId.trim());
            	}else {
            		throw new BadRequestException("Site Id not present in system");
            	}
            }
            
            customerPo.setOwner(new EmployeeDetails(user.getUsername()));
            
            customerPoRepo.save(customerPo);
            
            result.setStatus("Success");
            
            if(poExist.isPresent()) {
            	result.setReason("Updated");
			}else {
				result.setReason("Created");
			}
            
        } catch (Exception e) {
            result.setStatus("Failed");
            result.setReason(e.getMessage());
        }finally {
        	
        	result.setCircle(formatter.formatCellValue(row.getCell(0)));
        	result.setAccount(formatter.formatCellValue(row.getCell(1)));
        	result.setPoNumber(formatter.formatCellValue(row.getCell(2)));
        	result.setPoValidityDate(formatter.formatCellValue(row.getCell(3)));
        	result.setPoDate(formatter.formatCellValue(row.getCell(4)));
        	result.setActivity(formatter.formatCellValue(row.getCell(5)));
            result.setItemDescription(formatter.formatCellValue(row.getCell(6)));
            result.setTotalQuantity(formatter.formatCellValue(row.getCell(7)));
            result.setRatePerUnit(formatter.formatCellValue(row.getCell(8)));
            result.setTotalAmount(formatter.formatCellValue(row.getCell(9)));
            result.setRemark(formatter.formatCellValue(row.getCell(10)));
        	result.setSiteId(formatter.formatCellValue(row.getCell(11)));
 
        }
        return result;
    }
	
	
	private ByteArrayResource generateExcelWithResults(List<CustomerPoBulkRecordResponse> results) throws IOException {
        try (Workbook workbook = new SXSSFWorkbook();
             ByteArrayOutputStream outputStream = new ByteArrayOutputStream()) {
            Sheet sheet = workbook.createSheet("Results");

            // Create header
            Row headerRow = sheet.createRow(0);
            headerRow.createCell(0).setCellValue("Circle");
            headerRow.createCell(1).setCellValue("Customer Name");
            headerRow.createCell(2).setCellValue("PO Number");
            headerRow.createCell(3).setCellValue("PO Validity Date");
            headerRow.createCell(4).setCellValue("PO Date");
            headerRow.createCell(5).setCellValue("Activity");
            headerRow.createCell(6).setCellValue("Item Description");
            headerRow.createCell(7).setCellValue("Quantity");
            headerRow.createCell(8).setCellValue("Rate Per Unit");
            headerRow.createCell(9).setCellValue("Total Amount");
            headerRow.createCell(10).setCellValue("Remark");
            headerRow.createCell(11).setCellValue("Site Id");
            headerRow.createCell(12).setCellValue("Status");
            headerRow.createCell(13).setCellValue("Reason");

            // Write results
            for (int i = 0; i < results.size(); i++) {
            	CustomerPoBulkRecordResponse result = results.get(i);
            	
                Row row = sheet.createRow(i + 1);
                
                row.createCell(0).setCellValue(result.getCircle());
                row.createCell(1).setCellValue(result.getAccount());
                row.createCell(2).setCellValue(result.getPoNumber());
                row.createCell(3).setCellValue(result.getPoValidityDate().toString());
                row.createCell(4).setCellValue(result.getPoDate().toString());
                row.createCell(5).setCellValue(result.getActivity());
                row.createCell(6).setCellValue(result.getItemDescription());
                row.createCell(7).setCellValue(result.getTotalQuantity());
                row.createCell(8).setCellValue(result.getRatePerUnit());
                row.createCell(9).setCellValue(result.getTotalAmount());
                row.createCell(10).setCellValue(result.getRemark());
                row.createCell(11).setCellValue(result.getSiteId());
                row.createCell(12).setCellValue(result.getStatus());
                row.createCell(13).setCellValue(result.getReason());
            }

            workbook.write(outputStream);
            return new ByteArrayResource(outputStream.toByteArray());
        }
    }

	@Transactional(propagation = Propagation.REQUIRES_NEW, isolation = Isolation.READ_UNCOMMITTED, rollbackFor = {
			BadRequestException.class, UnauthoriseException.class, RuntimeException.class, Exception.class,
			SQLException.class })
	@Override
	public CustomerPoDTO updateCustomerPo(Long id, CustomerPoRequest request, LoginUser user) throws BadRequestException, UnauthoriseException {
		// TODO Auto-generated method stub
		
			if(id!=null && id.compareTo(request.getId())!=0) {
				throw new BadRequestException("Path variable id and request param id should be same");
			}
			
			boolean edit = userProfileRepo.hasObjectAccess(user.getUsername(), CustomerPo.class, UserProfileRepository.EDIT);
			
			if(edit) {
				
				Optional<CustomerPo> optionalCustomerPo = customerPoRepo.findById(id);
				
				if(optionalCustomerPo.isPresent()) {
					
					CustomerPo customerPo = optionalCustomerPo.get();
					
					Date poValidityDate = request.getPoValidityDate();
					
					if(poValidityDate!=null) {
						if(poValidityDate.compareTo(new Date())>=0) { // PO validity date should be present or future date
							LocalDate date = poValidityDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
							customerPo.setPoValidityDate(date);
						}else {
							throw new BadRequestException("PO Validity Date should be present or future date");
						}
					}else {
						throw new BadRequestException("PO Validity Date is Missing");
					}
					
		            
					Date poDate = request.getPoDate();
					
					if(poDate!=null) {
						if(poDate.compareTo(new Date())<=0) { // PO date should be present or past date
							LocalDate date = poDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
							customerPo.setPoDate(date);
						}else {
							throw new BadRequestException("PO Date is should be present or past date");
						}
					}else {
						throw new BadRequestException("PO Date is Missing");
					}
		            
					String itemDescription = request.getItemDescription();
					if(itemDescription!=null && !itemDescription.isEmpty()) {
						customerPo.setItemDescription(itemDescription);
					}
		            
					Integer totalQuantity = request.getTotalQuantity();
					
					if(totalQuantity!=null && totalQuantity>0) {
						
						Integer remainingQuatity = totalQuantity-customerPo.getConsumedQuantity();
						if(remainingQuatity>0) {
							customerPo.setTotalQuantity(totalQuantity);
							customerPo.setRemainingQuantity(remainingQuatity);
						}else {
							throw new BadRequestException("total quantity is less than the quantity consumed");
						}
					}else {
						throw new BadRequestException("Total Quantity should be more than zero");
					}
					
					
					Double ratePerUnit = request.getRatePerUnit();
					
					if(ratePerUnit!=null && ratePerUnit>0) {
						customerPo.setRatePerUnit(ratePerUnit);
					}else {
						throw new BadRequestException("Rate Per Quantity should be more than zero");
					}
					
					Double totalAmount = request.getTotalAmount();
					
					if(totalAmount!=null && totalAmount>0) {
						
						Double remainingAmount = totalAmount-customerPo.getConsumedAmount();
						
						if(remainingAmount<0) {
							throw new BadRequestException("Total amount is less than the consumed amount");
						}else {
							customerPo.setTotalAmount(totalAmount);
							customerPo.setRemainingAmount(remainingAmount);
						}
						
					}else {
						Double ta = ratePerUnit*totalQuantity;
						
						Double remainingAmount = ta-customerPo.getConsumedAmount();
						
						if(remainingAmount<0) {
							throw new BadRequestException("Total amount is less than the consumed amount");
						}else {
							customerPo.setTotalAmount(ta);
							customerPo.setRemainingAmount(remainingAmount);
						}
						
					}
					
		            String remark = request.getRemark();
		            if(remark!=null && !remark.isEmpty()) {
		            	customerPo.setRemark(remark);
		            }
		            
		            
		            String siteId = request.getSiteId();
		            
		            if(siteId!=null && !siteId.isEmpty()) {
		            	
		            	long siteCount =  siteRepo.countByManualSiteId(siteId);
		            	if(siteCount>0) {
		            		customerPo.setSiteId(siteId);
		            	}else {
		            		throw new BadRequestException("Site Id not present in system");
		            	}
		            }
		            
		            CustomerPo po = customerPoRepo.save(customerPo);
		            
		            return new CustomerPoDTO().toDto(po);
		            
				}else {
					throw new BadRequestException("Record not found in the system");
				}
			}else {
				
				throw new UnauthoriseException("You are not authorised to edit this record");
			}
	}


	@Override
	public List<Map<String, String>> serachPoForCase(PoSearchRequestFromCase poSearchRequestFromCase, LoginUser user)
			throws BadRequestException {
		
		if(poSearchRequestFromCase.getPoNumber()==null || poSearchRequestFromCase.getPoNumber().isEmpty()) {
			throw new BadRequestException("Po number is missing");
		}
		
		if(poSearchRequestFromCase.getActivity()==null || poSearchRequestFromCase.getActivity().isEmpty()) {
			throw new BadRequestException("Activity is missing");
		}
		
		if(poSearchRequestFromCase.getCustomerName()==null || poSearchRequestFromCase.getCustomerName().isEmpty()) {
			throw new BadRequestException("Customer Name is missing");
		}
		
		if(poSearchRequestFromCase.getCircleName()==null || poSearchRequestFromCase.getCircleName().isEmpty()) {
			throw new BadRequestException("Circle Name is missing");
		}
		
		Pageable page = PageRequest.of(0, 10, Sort.by("poNumber").ascending());
		
		return customerPoRepo.searchCustomerPoForCase(poSearchRequestFromCase.getPoNumber(), poSearchRequestFromCase.getCustomerName(), poSearchRequestFromCase.getCircleName(), poSearchRequestFromCase.getActivity(), page).getContent();
	}

}
