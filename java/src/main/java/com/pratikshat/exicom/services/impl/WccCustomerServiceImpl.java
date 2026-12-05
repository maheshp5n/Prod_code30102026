package com.pratikshat.exicom.services.impl;

import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.ExampleMatcher;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.fasterxml.jackson.annotation.PropertyAccessor;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.pratikshat.exicom.config.MiscellaneousUtils;
import com.pratikshat.exicom.entity.Accounts;
import com.pratikshat.exicom.entity.ApplicationNotificationDetails;
import com.pratikshat.exicom.entity.Approval;
import com.pratikshat.exicom.entity.ApprovalSteps;
import com.pratikshat.exicom.entity.CircleDetails;
import com.pratikshat.exicom.entity.CustomerPo;
import com.pratikshat.exicom.entity.EmployeeDetails;
import com.pratikshat.exicom.entity.LoginUser;
import com.pratikshat.exicom.entity.LoginUserRoles;
import com.pratikshat.exicom.entity.ServiceAppointment;
import com.pratikshat.exicom.entity.ToBeApproved;
import com.pratikshat.exicom.entity.WccCustomer;
import com.pratikshat.exicom.entity.WccCustomerServiceAppointment;
import com.pratikshat.exicom.entity.WccCustomerServiceAppointmentId;
import com.pratikshat.exicom.entity.WccCustomerStatus;
import com.pratikshat.exicom.exception.BadRequestException;
import com.pratikshat.exicom.exception.UnauthoriseException;
import com.pratikshat.exicom.model.request.WccCustomerCreateRequest;
import com.pratikshat.exicom.model.request.WccCustomerEditRequest;
import com.pratikshat.exicom.model.request.WccCustomerSearchRequest;
import com.pratikshat.exicom.model.response.CustomerPoDTO;
import com.pratikshat.exicom.model.response.ServiceAppointmentRes;
import com.pratikshat.exicom.model.response.ServiceAppointmentResponse;
import com.pratikshat.exicom.model.response.WccCustomerDTO;
import com.pratikshat.exicom.model.response.WccCustomerFlatDTO;
import com.pratikshat.exicom.model.response.WccCustomerResponse;
import com.pratikshat.exicom.repository.AccountsRepository;
import com.pratikshat.exicom.repository.CaseDetailsRepository;
import com.pratikshat.exicom.repository.CircleDetailsRepository;
import com.pratikshat.exicom.repository.CustomerPoRepository;
import com.pratikshat.exicom.repository.ServiceAppointmentRepository;
import com.pratikshat.exicom.repository.SiteDetailsRepository;
import com.pratikshat.exicom.repository.UserProfileRepository;
import com.pratikshat.exicom.repository.WccCustomerRepository;
import com.pratikshat.exicom.repository.WccCustomerServiceAppointmentRepository;
import com.pratikshat.exicom.services.WccCustomerService;
import com.fasterxml.jackson.annotation.JsonAutoDetect;

@Service
public class WccCustomerServiceImpl implements WccCustomerService {
	
	@Autowired
	WccCustomerRepository wccCustomerRepo;
	
	@Autowired
	UserProfileRepository userProfileRepo;
	
	@Autowired
	CustomerPoRepository customerPoRepo;
	
	@Autowired
	CircleDetailsRepository circleRepo;
	
	@Autowired
	AccountsRepository accountRepo;
	
	@Autowired
	SiteDetailsRepository siteRepo;
	
	@Autowired
	WccCustomerServiceAppointmentRepository wccCustomerServiceAppointmentRepo;
	
	@Autowired
	ServiceAppointmentRepository serviceAppointmentRepo;
	
	@Autowired
	CaseDetailsRepository caseDetailsRepo;
	
	@PersistenceContext
	EntityManager entityManager;

	@Autowired
	private SimpMessagingTemplate messagingTemplate;
	
	
	@Override
	public Map<String, Object> getServiceAppointmentForCreatingWcc(WccCustomerSearchRequest searchRequest,
			LoginUser user) throws BadRequestException, UnauthoriseException {
		// TODO Auto-generated method stub
		
            //CustomerPo customerPo = new CustomerPo();
            
			if (searchRequest.getPoNumber() != null && !searchRequest.getPoNumber().isEmpty()) {

				Optional<CustomerPo> poExist = customerPoRepo.findByPoNumber(searchRequest.getPoNumber());
				if (!poExist.isPresent()) {
					throw new BadRequestException("Customer PO Number not present in system");
				}
			} else {
				throw new BadRequestException("PO Number is Missing");
			}

			if (searchRequest.getCircle() != null && !searchRequest.getCircle().isEmpty()) {
				CircleDetails circle = circleRepo.findByCircleName(searchRequest.getCircle().trim());
				if (circle == null) {
					throw new BadRequestException("Circle not present in system");
				}
			}

			if (searchRequest.getAccount() != null && !searchRequest.getAccount().isEmpty()) {
				Optional<Accounts> optionalAccount = accountRepo.findByName(searchRequest.getAccount().trim());
				if (!optionalAccount.isPresent()) {
					throw new BadRequestException("Customer not present in system");
				}
			}
            	
            	
            	
            	
			Optional<CustomerPo> poExist = customerPoRepo.findCustomerPo(searchRequest.getPoNumber().trim(), searchRequest.getAccount(), searchRequest.getCircle(), searchRequest.getActivity());
			if(!poExist.isPresent()) {
				throw new BadRequestException("Customer PO not found in the system");
			}
            
            
            
            

            
            
            
            
            
//            CustomerPo customerProbe = new CustomerPo();
//            
//            Accounts accountProbe = new Accounts();
//        	accountProbe.setName(searchRequest.getAccount().trim());
//            customerProbe.setAccount(accountProbe);
//            
//            customerProbe.setCircle(new CircleDetails(searchRequest.getCircle().trim()));
//            customerProbe.setActivity(searchRequest.getActivity().trim());
//            customerProbe.setPoNumber(searchRequest.getPoNumber().trim());
//            
//            ExampleMatcher exampleMatcher = ExampleMatcher.matchingAll();
//			
//			Optional<CustomerPo> poExist = customerPoRepo.findOne(Example.of(customerProbe,exampleMatcher));
//			if(!poExist.isPresent()) {
//				throw new BadRequestException("Customer PO not found in the system");
//			}
		
			CustomerPoDTO dto = new CustomerPoDTO().toDto(poExist.get());
			//dto.toDto(poExist.get());
		
			ObjectMapper objectMapper = new ObjectMapper();
			objectMapper.setVisibility(PropertyAccessor.FIELD, JsonAutoDetect.Visibility.ANY); // Ensure all fields are visible
			objectMapper.registerModule(new JavaTimeModule());  // Register Java 8 Time Module
	        objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS); // Write LocalDate as "yyyy-MM-dd"
			Map<String, Object> map = objectMapper.convertValue(dto, Map.class);

			List<ServiceAppointmentResponse> itemList = wccCustomerRepo.getServiceAppointmentForCreatingWcc(searchRequest.getPoNumber(), 
					searchRequest.getActivity(), searchRequest.getAccount(), searchRequest.getCircle());
			
			map.put("itemList", itemList);
		
		return map;
	}

	@Override
	public Page<WccCustomerDTO> getWccCustomerPage(WccCustomerSearchRequest searchRequest, LoginUser user, Pageable page) throws BadRequestException, UnauthoriseException {
		// TODO Auto-generated method stub
		
		boolean view = userProfileRepo.hasObjectAccess(user.getUsername(), WccCustomer.class, UserProfileRepository.VIEW);
		boolean viewAll = userProfileRepo.hasObjectAccess(user.getUsername(), WccCustomer.class, UserProfileRepository.VIEW_ALL);
		
		
		if(page!=null && page.getSort()!=null && page.getSort().isEmpty()) {
			
			page = PageRequest.of(page.getPageNumber(), page.getPageSize(), Sort.by("lastModifiedDate").descending());
			
		}
		
		
		if(viewAll) {
			
			Page<WccCustomer> resp = wccCustomerRepo.searchWccCustomer(searchRequest.getPoNumber(), searchRequest.getAccount(), 
					searchRequest.getCircle(), searchRequest.getActivity(), page);
			
			return resp.map(record->new WccCustomerDTO().toDto(record));
			
		} else if(view){
			
			Page<WccCustomer> resp = wccCustomerRepo.searchWccCustomerWithOwner(searchRequest.getPoNumber(), searchRequest.getAccount(), 
					searchRequest.getCircle(), searchRequest.getActivity(), user.getUsername(), page);
			
			return resp.map(record->new WccCustomerDTO().toDto(record));
			
		}else {
			throw new UnauthoriseException("You are not authorised");
		}
		
	}

	@Override
	public WccCustomerDTO getSingleWccCustomer(Long id, LoginUser user) throws BadRequestException, UnauthoriseException {
		// TODO Auto-generated method stub
		
		boolean view = userProfileRepo.hasObjectAccess(user.getUsername(), WccCustomer.class, UserProfileRepository.VIEW);
		boolean viewAll = userProfileRepo.hasObjectAccess(user.getUsername(), WccCustomer.class, UserProfileRepository.VIEW_ALL);
		
		if (view || viewAll) {
			
			Map<String,Object> resp = new HashMap<>();
			
			Optional<WccCustomer> wccCustomer = wccCustomerRepo.findById(id);
			if(wccCustomer.isPresent()) {
				WccCustomerDTO dto = new WccCustomerDTO().toDto(wccCustomer.get());
				
				List<ServiceAppointmentResponse> itemList = wccCustomerRepo.getServiceAppointmentForWcc(wccCustomer.get().getId());
				
				dto.setItemList(itemList);
				
				return dto;
			}else {
				throw new BadRequestException("Record Not Found");
			}
			
		} else {
			throw new UnauthoriseException("You are not authorised");
		}
		
	}

	@Transactional(propagation = Propagation.REQUIRES_NEW, isolation = Isolation.READ_UNCOMMITTED, rollbackFor = {
			 BadRequestException.class, UnauthoriseException.class, IOException.class, RuntimeException.class, Exception.class,
			SQLException.class })
	@Override
	public WccCustomerDTO createWccCustomer(WccCustomerCreateRequest wccCustomerCreateRequest, LoginUser user) throws BadRequestException, UnauthoriseException {
		// TODO Auto-generated method stub
		
		boolean create = userProfileRepo.hasObjectAccess(user.getUsername(), WccCustomer.class, UserProfileRepository.CREATE);
		
		if(create) {
			
			CircleDetails circle =null;
			Accounts account = null;
			
			if(wccCustomerCreateRequest.getServiceAppointmentList()==null || wccCustomerCreateRequest.getServiceAppointmentList().isEmpty()) {
				throw new BadRequestException("Please choose the service appointment");
			}
			
			String circleName = wccCustomerCreateRequest.getCircle();
	        if(circleName!=null && !circleName.isEmpty()) {
	        	circle = circleRepo.findByCircleName(circleName.trim());
	        	if(circle==null) {
	        		throw new BadRequestException("Circle not present in system");
	        	}
	        	
	        }else {
	        	throw new BadRequestException("Circle Name is Missing");
	        }
	        
	        String customerName = wccCustomerCreateRequest.getAccount();
	        if(customerName!=null && !customerName.isEmpty()) {
	        	
	        	Accounts accountProbe = new Accounts();
	        	accountProbe.setName(customerName.trim());
	        	
	        	Optional<Accounts> optionalAccount = accountRepo.findOne(Example.of(accountProbe));
	        	if(optionalAccount.isPresent()) {
	        		account = optionalAccount.get();
	        	}else {
	        		throw new BadRequestException("Customer not present in system");
	        	}
	        	
	        }else {
	        	throw new BadRequestException("Customer Name is Missing");
	        }
	        
	        String poNumber = wccCustomerCreateRequest.getPoNumber();
	        if(customerName==null || customerName.isEmpty()) {
	        	throw new BadRequestException("PO Number is Missing");
	        }
	        
	        
	        String activity = wccCustomerCreateRequest.getActivity();
	        if(activity==null || activity.isEmpty()) {
	        	throw new BadRequestException("Activity is Missing");
	        }
	        
			CustomerPo poExist = customerPoRepo.getCustomerPoByPoNumberAndAccountAndCircleAndActivity(poNumber.trim(), account.getName(), circle.getCircleName(), activity);
			if(poExist==null) {
				throw new BadRequestException("Customer PO not found");
			}
			
			
			LocalDate poValidityDate = poExist.getPoValidityDate();
			
			if(poValidityDate!=null) {
				if(poValidityDate.compareTo(LocalDate.now())<0) { // PO validity date should be present or future date
					throw new BadRequestException("Customer PO Expired");
				}
			}
			
			List<Long> saIdList = wccCustomerCreateRequest.getServiceAppointmentList();
			
			List<ServiceAppointment> saList = new ArrayList<>();
			
			for(Long saId :saIdList) {
				
				Optional<ServiceAppointment> Opsa = serviceAppointmentRepo.findById(saId);
				if(!Opsa.isPresent()) {
					throw new BadRequestException("Service Appointment not found for id "+saId);	
				}
				
				saList.add(Opsa.get());
			}
			
			
			WccCustomer wccCustomer = new WccCustomer();
			wccCustomer.setAccount(account);
			wccCustomer.setCircle(circle);
			wccCustomer.setActivity(activity);
			wccCustomer.setPoNumber(poNumber);
			wccCustomer.setOwner(new EmployeeDetails(user.getUsername()));
			wccCustomer.setStatus(new WccCustomerStatus(1L));
			
			long seqNo = wccCustomerRepo.getNextSeq();
			
			wccCustomer.setSeqNo(seqNo);
			
			String manualId="WCC-CUST-"+MiscellaneousUtils.fillZero(String.valueOf(seqNo), 5);
		
			wccCustomer.setManualId(manualId);
			
			wccCustomerRepo.save(wccCustomer);
			
			
			List<WccCustomerServiceAppointment> itemList = new ArrayList<>();
			for(ServiceAppointment sa :saList) {
				
				WccCustomerServiceAppointment wccCustomerServiceAppointment = new WccCustomerServiceAppointment();
				wccCustomerServiceAppointment.setWccCustomer(wccCustomer);
				wccCustomerServiceAppointment.setServiceAppointment(sa);
				
				WccCustomerServiceAppointmentId embeddedId = new WccCustomerServiceAppointmentId();
				embeddedId.setServiceAppointmentId(sa.getServiceAppointmentId());
				embeddedId.setWccCustomerId(wccCustomer.getId());
				
				wccCustomerServiceAppointment.setEmbeddedId(embeddedId);
				
				itemList.add(wccCustomerServiceAppointment);
				
			}
			
			wccCustomerServiceAppointmentRepo.saveAll(itemList);
			
			submitForApproval(wccCustomer, user);
			
			return getSingleWccCustomer(wccCustomer.getId(),user);
		}else {
			throw new UnauthoriseException("You are not authorised to create the record");
		}
	}

	
	
	@Transactional(propagation = Propagation.REQUIRES_NEW, isolation = Isolation.READ_UNCOMMITTED, rollbackFor = {
			 BadRequestException.class, UnauthoriseException.class, IOException.class, RuntimeException.class, Exception.class,
			SQLException.class })
	@Override
	public WccCustomerDTO updateWccCustomer(Long id, WccCustomerEditRequest wccCustomerEditRequest, LoginUser user) throws BadRequestException, UnauthoriseException {
		// TODO Auto-generated method stub
		
		if(id!=null && id.compareTo(wccCustomerEditRequest.getId())!=0) {
			throw new BadRequestException("Path variable id and request param id should be same");
		}
		
		boolean edit = userProfileRepo.hasObjectAccess(user.getUsername(), WccCustomer.class, UserProfileRepository.EDIT);
		
		if(edit) {
			
			if(wccCustomerEditRequest.getServiceAppointmentList()==null || wccCustomerEditRequest.getServiceAppointmentList().isEmpty()) {
				throw new BadRequestException("Please choose the service appointment");
			}
			
	        
			Optional<WccCustomer> wccExist = wccCustomerRepo.findById(id);
			
			if(!wccExist.isPresent()) {
				throw new BadRequestException("Customer PO not found");
			}
			
			WccCustomer wccCustomer = wccExist.get();
			
			if(wccCustomer.getStatus().getId()!=null && wccCustomer.getStatus().getId()!=3) {
				throw new BadRequestException("Editing is allowed only for rejected WCC customers");
			}
			
			
			List<Long> saIdList = wccCustomerEditRequest.getServiceAppointmentList();
			
			List<ServiceAppointment> saList = new ArrayList<>();
			
			for(Long saId :saIdList) {
				
				Optional<ServiceAppointment> Opsa = serviceAppointmentRepo.findById(saId);
				if(!Opsa.isPresent()) {
					throw new BadRequestException("Service Appointment not found for id "+saId);	
				}
				
				saList.add(Opsa.get());
			}
			
			wccCustomer.setStatus(new WccCustomerStatus(1L));
			
			wccCustomerRepo.save(wccCustomer);
			
			
			wccCustomerServiceAppointmentRepo.deleteItemByWccId(id);
			
			List<WccCustomerServiceAppointment> itemList = new ArrayList<>();
			for(ServiceAppointment sa :saList) {
				
				WccCustomerServiceAppointment wccCustomerServiceAppointment = new WccCustomerServiceAppointment();
				wccCustomerServiceAppointment.setWccCustomer(wccCustomer);
				wccCustomerServiceAppointment.setServiceAppointment(sa);
				
				WccCustomerServiceAppointmentId embeddedId = new WccCustomerServiceAppointmentId();
				embeddedId.setServiceAppointmentId(sa.getServiceAppointmentId());
				embeddedId.setWccCustomerId(wccCustomer.getId());
				
				wccCustomerServiceAppointment.setEmbeddedId(embeddedId);
				
				itemList.add(wccCustomerServiceAppointment);
				
			}
			
			wccCustomerServiceAppointmentRepo.saveAll(itemList);
			
			submitForApproval(wccCustomer, user);
			
			return getSingleWccCustomer(wccCustomer.getId(),user);
		}else {
			throw new UnauthoriseException("You are not authorised to create the record");
		}
	}
	
	
	
	public void submitForApproval(WccCustomer wccCustomer, LoginUser user) throws BadRequestException {
		// approval process entry point
		try {

			Set<String> _roles = new java.util.HashSet<String>();
			Iterator ite = user.getAuthorities().iterator();
			while (ite.hasNext()) {
				LoginUserRoles _rr = (LoginUserRoles) ite
						.next();
				_roles.add(_rr.getAuthority());
			}

			boolean roleFound = false;
			boolean userFound = false;
			Approval _appliedRule = new Approval();

			List<Approval> _rulesLst = new ArrayList<Approval>();

			_rulesLst = entityManager.createQuery(
					"select apr from Approval apr where apr.objectClassName=?1 and apr.active=?2 and apr.businessDomain.businessDomainId=?3",Approval.class)
					.setParameter(1, "WccCustomer")
					.setParameter(2, true)
					.setParameter(3, 2)
					.getResultList();

			for (Approval _appr : _rulesLst) {
				String submitters[] = _appr.getInitialSubmitters().split(",");
				for (String submi : submitters) {
					String _subs[] = submi.split(":");
					if (_subs[0].equalsIgnoreCase("ROLE")) {
						if (_roles.contains(_subs[1])) {
							roleFound = true;
							break;
						}
					}
					if (_subs[0].equalsIgnoreCase("USER")) {
						if (user.getUsername().equalsIgnoreCase(_subs[1])) {
							userFound = true;
							break;
						}
					}
				}
				if (roleFound || userFound) {
					_appliedRule = _appr;
					break;
				}
			}

			ApprovalSteps _stapes = entityManager
					.createQuery("select stp from ApprovalSteps stp where stp.approval=?1 and stp.approvedStage=?2",ApprovalSteps.class)
					.setParameter(1, _appliedRule)
					.setParameter(2, 1)
					.getSingleResult();

			String assigned[] = _stapes.getApprovedBy().split(":");

			String assigneUserEmailId = "";

			if (assigned[0].equalsIgnoreCase("USER")) {
				assigneUserEmailId = assigned[1];
			}
			if (assigned[0].equalsIgnoreCase("APPROVAL-MANAGER")) {
				assigneUserEmailId = entityManager.createQuery(
						"select apm.emailId from EmployeeDetails emp join emp.approvalManager apm where emp.emailId=?1",
						String.class).setParameter(1, user.getUsername()).getSingleResult();
			}

			if (assigned[0].equalsIgnoreCase("MANAGER")) {
				assigneUserEmailId = entityManager.createQuery(
						"select apm.emailId from EmployeeDetails emp join emp.manager apm where emp.emailId=?1",
						String.class).setParameter(1, user.getUsername()).getSingleResult();
			}

			if (assigned[0].equalsIgnoreCase("ROLE")) {
				assigneUserEmailId = getApproverEmail(assigned[1], user.getUsername(), entityManager);
			}

			ToBeApproved _toBeApproved = new ToBeApproved();
			_toBeApproved.setAssignedTo(new EmployeeDetails(assigneUserEmailId));
			_toBeApproved.setAssignedDate(new java.util.Date());
			_toBeApproved.setObjectId(wccCustomer.getId());
			_toBeApproved.setObjectName("WccCustomer");
			_toBeApproved.setObjectManualId(wccCustomer.getManualId());
			_toBeApproved.setObjectUrl("/wcc_customer/" + wccCustomer.getId());
			_toBeApproved.setRemark("");
			_toBeApproved.setApprovalRuleId(_appliedRule.getId());
			_toBeApproved.setStage(1);
			_toBeApproved.setStatus(false);
			_toBeApproved.setPreviousRemarks(null);
			entityManager.persist(_toBeApproved);

			ApplicationNotificationDetails notificationDetails = new ApplicationNotificationDetails();
			notificationDetails.setNofificationDate(new Date());
			notificationDetails.setNotificationActionUrl("/itemtobeapproved");
			notificationDetails.setNotificationMessage(String.format("WCC Customer %s received for your appoval",wccCustomer.getId()));
			notificationDetails.setNotificationRead(false);
			notificationDetails.setUserEmailId(assigneUserEmailId);

			entityManager.persist(notificationDetails);

			try {
				messagingTemplate.convertAndSend("/topic/" + assigneUserEmailId, notificationDetails);
			} catch (Exception ex) {
			}

		} catch (Exception ex) {
			ex.printStackTrace();
			throw new BadRequestException("Unable to submit request for approval");

		}

	}
	
	private String getApproverEmail(String role, String userMailId, EntityManager _em) {
		EmployeeDetails emp = null;
		emp = _em
				.createQuery("select mng from EmployeeDetails emp join emp.manager mng where emp.emailId=?1",
						com.pratikshat.exicom.entity.EmployeeDetails.class)
				.setParameter(1, userMailId).getSingleResult();

		List<String> roles = _em.createQuery(
				"select rol.authority from LoginUserRoles rol join rol.loginUser usr where usr.username=?1",
				String.class).setParameter(1, emp.getEmailId()).getResultList();

		for (String _rl : roles) {
			if (_rl.equalsIgnoreCase(role)) {
				return emp.getEmailId();
			}
		}
		return getApproverEmail(role, emp.getEmailId(), _em);

	}

	@Override
	public List<ServiceAppointmentResponse> getWccCustomerSA(Long id, LoginUser user)
			throws BadRequestException, UnauthoriseException {
		// TODO Auto-generated method stub
		
		
		boolean view = userProfileRepo.hasObjectAccess(user.getUsername(), WccCustomer.class, UserProfileRepository.VIEW);
		boolean viewAll = userProfileRepo.hasObjectAccess(user.getUsername(), WccCustomer.class, UserProfileRepository.VIEW_ALL);
		
		if (view || viewAll) {
			
			Optional<WccCustomer> wccCustomer = wccCustomerRepo.findById(id);
			if(wccCustomer.isPresent()) {
				List<ServiceAppointmentResponse> itemList = wccCustomerRepo.getServiceAppointmentForWcc(wccCustomer.get().getId());
				
				if(itemList!=null && !itemList.isEmpty()) {
					return itemList;
				}else {
					
					return new ArrayList<>();
				}
			}else {
				throw new BadRequestException("WCC Not Found for Requested Id");
			}
			
		} else {
			throw new UnauthoriseException("You are not authorised");
		}
		
	}

//	@Override
//	public WccCustomerResponse getWccSaDetails(Long id, LoginUser user)throws BadRequestException, UnauthoriseException 
//	{
//		boolean view = userProfileRepo.hasObjectAccess(user.getUsername(), WccCustomer.class, UserProfileRepository.VIEW);
//		boolean viewAll = userProfileRepo.hasObjectAccess(user.getUsername(), WccCustomer.class, UserProfileRepository.VIEW_ALL);
//		
//		if (view || viewAll) 
//		{
//			
//			List<WccCustomerFlatDTO> list = wccCustomerRepo.getData(id);
//			if(list == null || list.isEmpty()) return null;
//			
//			com.pratikshat.exicom.model.response.WccCustomer first = list.get(0);
//			
//			WccCustomerResponse response = new WccCustomerResponse();
//			
//			response.setManualId(first.getManualId());
//			response.setTotalQuantity(first.getTotalQuantity());
//			response.setUsedQuantity(first.getUsedQuantity());
//			response.setUsedAmount(first.getUsedAmount());
//			response.setRemainingAmount(first.getRemainingAmount());
//			
//			List<ServiceAppointmentRes> appointment = new ArrayList<>();
//			
//			for(com.pratikshat.exicom.model.response.WccCustomer item : list) {
//				ServiceAppointmentRes app = new ServiceAppointmentRes();
//				app.setAppointmentNumber(item.getAppointmentNumber());
//				app.setCaseNumber(item.getCaseNumber());
//				app.setCaseReason(item.getCaseReason());
//				app.setCaseType(item.getCaseType());
//				app.setCircleName(item.getCircleName());
//				app.setCloseDate(item.getCloseDate());
//				app.setCustomerName(item.getCustomerName());
//				app.setPoNumber(item.getPoNumber());
//				app.setStatus(item.getStatus());
//				appointment.add(app);
//			}
//			response.setServiceAppointment(appointment);
//			
//			return response;
//			
//		}
//		else {
//			throw new BadRequestException("Record Not Found for wccCust Id");
//		}
//		
//}
}