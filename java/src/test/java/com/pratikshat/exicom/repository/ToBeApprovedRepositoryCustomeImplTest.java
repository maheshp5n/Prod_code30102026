package com.pratikshat.exicom.repository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.atLeastOnce;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.test.util.ReflectionTestUtils;

import com.pratikshat.exicom.entity.Accounts;
import com.pratikshat.exicom.entity.Approval;
import com.pratikshat.exicom.entity.ApprovalSteps;
import com.pratikshat.exicom.entity.CaseDetails;
import com.pratikshat.exicom.entity.EmployeeDetails;
import com.pratikshat.exicom.entity.ExpenseManagement;
import com.pratikshat.exicom.entity.LoginUser;
import com.pratikshat.exicom.entity.ObjectDefinition;
import com.pratikshat.exicom.entity.ObjectLog;
import com.pratikshat.exicom.entity.ProductTransferEwaybill;
import com.pratikshat.exicom.entity.Quote;
import com.pratikshat.exicom.entity.ServiceAppointment;
import com.pratikshat.exicom.entity.ToBeApproved;
import com.pratikshat.exicom.entity.VendorInvoiceDetails;
import com.pratikshat.exicom.entity.WccCustomer;
import com.pratikshat.exicom.entity.WccDetails;
import com.pratikshat.exicom.exception.BadRequestException;
import com.pratikshat.exicom.exception.UnauthoriseException;
import com.pratikshat.exicom.model.request.ApprovalRequest;

import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;

public class ToBeApprovedRepositoryCustomeImplTest {

	static class SyntheticMismatchedAuditEntity {
		@SuppressWarnings("unused")
		private String modifiedBy;
		@SuppressWarnings("unused")
		private LocalDateTime modifiedDate;
	}

	@Test
	void ec01_resolvesModifiedByAndModifiedDateForServiceAppointmentCaseQuoteExpense() {
		for (Class<?> cls : List.of(
				ServiceAppointment.class,
				CaseDetails.class,
				Quote.class,
				ExpenseManagement.class)) {
			assertEquals("modifiedBy",
					ToBeApprovedRepositoryCustomeImpl.resolveAuditField(
							cls, EmployeeDetails.class, "lastModifiedBy", "modifiedBy"),
					cls.getSimpleName());
			assertEquals("modifiedDate",
					ToBeApprovedRepositoryCustomeImpl.resolveAuditField(
							cls, Date.class, "lastModifiedDate", "modifiedDate", "lastModified"),
					cls.getSimpleName());
		}

		ToBeApprovedRepositoryCustomeImpl.AuditUpdateQuery query =
				ToBeApprovedRepositoryCustomeImpl.buildStatusUpdateQuery(
						"ServiceAppointment", "claimStatus.claimStatusId",
						"serviceAppointmentId", "modifiedBy", "modifiedDate");
		assertEquals(
				"update ServiceAppointment obj set obj.claimStatus.claimStatusId=?1,obj.modifiedBy=?2,obj.modifiedDate=?3 where obj.serviceAppointmentId=?4",
				query.hql());
		assertTrue(query.hasModifiedBy());
		assertTrue(query.hasModifiedDate());
	}

	@Test
	void ec02_resolvesModifiedByAndLastModifiedForAccounts() {
		assertEquals("modifiedBy",
				ToBeApprovedRepositoryCustomeImpl.resolveAuditField(
						Accounts.class, EmployeeDetails.class, "lastModifiedBy", "modifiedBy"));
		assertEquals("lastModified",
				ToBeApprovedRepositoryCustomeImpl.resolveAuditField(
						Accounts.class, Date.class, "lastModifiedDate", "modifiedDate", "lastModified"));

		ToBeApprovedRepositoryCustomeImpl.AuditUpdateQuery query =
				ToBeApprovedRepositoryCustomeImpl.buildStatusUpdateQuery(
						"Accounts", "status", "sapCustomerNumber", "modifiedBy", "lastModified");
		assertEquals(
				"update Accounts obj set obj.status=?1,obj.modifiedBy=?2,obj.lastModified=?3 where obj.sapCustomerNumber=?4",
				query.hql());
	}

	@Test
	void ec03_resolvesInheritedAuditFieldsFromAuditableSuperclass() {
		assertEquals("lastModifiedBy",
				ToBeApprovedRepositoryCustomeImpl.resolveAuditField(
						WccCustomer.class, EmployeeDetails.class, "lastModifiedBy", "modifiedBy"));
		assertEquals("lastModifiedDate",
				ToBeApprovedRepositoryCustomeImpl.resolveAuditField(
						WccCustomer.class, Date.class, "lastModifiedDate", "modifiedDate", "lastModified"));
	}

	@Test
	void ec04_preservesDirectLastModifiedFieldsForWccAndVendorInvoice() {
		for (Class<?> cls : List.of(WccDetails.class, VendorInvoiceDetails.class)) {
			assertEquals("lastModifiedBy",
					ToBeApprovedRepositoryCustomeImpl.resolveAuditField(
							cls, EmployeeDetails.class, "lastModifiedBy", "modifiedBy"));
			assertEquals("lastModifiedDate",
					ToBeApprovedRepositoryCustomeImpl.resolveAuditField(
							cls, Date.class, "lastModifiedDate", "modifiedDate", "lastModified"));
		}
	}

	@Test
	void ec05_omitsMissingAuditFieldsFromUpdateQueryAndKeepsParametersAligned() {
		assertNull(ToBeApprovedRepositoryCustomeImpl.resolveAuditField(
				ProductTransferEwaybill.class, EmployeeDetails.class, "lastModifiedBy", "modifiedBy"));
		assertNull(ToBeApprovedRepositoryCustomeImpl.resolveAuditField(
				ProductTransferEwaybill.class, Date.class, "lastModifiedDate", "modifiedDate", "lastModified"));

		ToBeApprovedRepositoryCustomeImpl.AuditUpdateQuery noAuditQuery =
				ToBeApprovedRepositoryCustomeImpl.buildStatusUpdateQuery(
						"ProductTransferEwaybill", "approvalStatus", "id", null, null);
		assertEquals(
				"update ProductTransferEwaybill obj set obj.approvalStatus=?1 where obj.id=?2",
				noAuditQuery.hql());
		assertFalse(noAuditQuery.hasModifiedBy());
		assertFalse(noAuditQuery.hasModifiedDate());

		ToBeApprovedRepositoryCustomeImpl.AuditUpdateQuery onlyByQuery =
				ToBeApprovedRepositoryCustomeImpl.buildStatusUpdateQuery(
						"CustomObj", "status", "id", "modifiedBy", null);
		assertEquals(
				"update CustomObj obj set obj.status=?1,obj.modifiedBy=?2 where obj.id=?3",
				onlyByQuery.hql());
		assertTrue(onlyByQuery.hasModifiedBy());
		assertFalse(onlyByQuery.hasModifiedDate());
	}

	@Test
	void ec06_approveServiceAppointmentHandlesNullAuditFieldsSafely() throws Exception {
		ToBeApprovedRepositoryCustomeImpl repo = new ToBeApprovedRepositoryCustomeImpl();
		EntityManager em = mock(EntityManager.class);
		UserProfileRepository dbProfile = mock(UserProfileRepository.class);
		SimpMessagingTemplate msgTemplate = mock(SimpMessagingTemplate.class);
		ReflectionTestUtils.setField(repo, "em", em);
		ReflectionTestUtils.setField(repo, "dbProfile", dbProfile);
		ReflectionTestUtils.setField(repo, "msgTemplate", msgTemplate);
		ReflectionTestUtils.setField(repo, "feedbackurl", "http://localhost:3000");

		String approverEmail = "satpal.sharma@exicom.in";
		EmployeeDetails approver = new EmployeeDetails(approverEmail);
		approver.setFirstName("Satpal");
		approver.setLastName("Sharma");
		LoginUser loginUser = new LoginUser(approverEmail);

		Approval approval = new Approval(10L);
		ReflectionTestUtils.setField(approval, "objectName", "ServiceAppointment");
		ReflectionTestUtils.setField(approval, "objectClassName", "ServiceAppointment");
		ReflectionTestUtils.setField(approval, "objectIdFiledName", "serviceAppointmentId");
		ReflectionTestUtils.setField(approval, "approvalStages", 1);

		ApprovalSteps step = new ApprovalSteps(1L);
		step.setApproval(approval);
		step.setApprovedStage(1);
		ReflectionTestUtils.setField(step, "objectFiledName", "claimStatus.claimStatusId");
		ReflectionTestUtils.setField(step, "onAprovedValue", "7");
		ReflectionTestUtils.setField(step, "onRejectedValue", "8");

		ToBeApproved pendingItem = new ToBeApproved(294192L);
		pendingItem.setApprovalRuleId(10L);
		pendingItem.setObjectName("ServiceAppointment");
		pendingItem.setObjectId(162051L);
		pendingItem.setObjectManualId("SA-0162051");
		pendingItem.setObjectUrl("serviceappointment/162051");
		pendingItem.setAssignedTo(approver);
		pendingItem.setStage(1);
		pendingItem.setStatus(false);

		stubCommonQueries(em, approverEmail, approver, step, pendingItem, null, null, null);

		Query updateQuery = mock(Query.class);
		when(updateQuery.setParameter(anyInt(), any())).thenReturn(updateQuery);
		when(updateQuery.executeUpdate()).thenReturn(1);
		String expectedUpdateHql =
				"update ServiceAppointment obj set obj.claimStatus.claimStatusId=?1,obj.modifiedBy=?2,obj.modifiedDate=?3 where obj.serviceAppointmentId=?4";
		when(em.createQuery(expectedUpdateHql)).thenReturn(updateQuery);

		ApprovalRequest request = new ApprovalRequest();
		request.setApprovalId(294192L);
		request.setAction("Approved");
		request.setRemark("done");

		ApprovalRequest result = repo.approveReject(request, new EmployeeDetails(approverEmail), loginUser);

		assertNotNull(result);
		verify(em).createQuery(expectedUpdateHql);
		verify(updateQuery).setParameter(1, 7L);
		verify(updateQuery).setParameter(eq(2), any(EmployeeDetails.class));
		verify(updateQuery).setParameter(eq(3), any(Date.class));
		verify(updateQuery).setParameter(4, 162051L);
		verify(updateQuery).executeUpdate();

		ArgumentCaptor<Object> persisted = ArgumentCaptor.forClass(Object.class);
		verify(em, atLeastOnce()).persist(persisted.capture());
		List<ObjectLog> logs = persisted.getAllValues().stream()
				.filter(ObjectLog.class::isInstance)
				.map(ObjectLog.class::cast)
				.toList();
		ObjectLog statusLog = logs.stream()
				.filter(l -> "claimStatus".equals(l.getKeyName()))
				.findFirst()
				.orElseThrow();
		assertEquals("", statusLog.getOldValue());
		assertEquals("7", statusLog.getValue());
	}

	@Test
	void ec07_rejectsIncompatibleAuditFieldTypes() {
		assertNull(ToBeApprovedRepositoryCustomeImpl.resolveAuditField(
				SyntheticMismatchedAuditEntity.class, EmployeeDetails.class, "lastModifiedBy", "modifiedBy"));
		assertNull(ToBeApprovedRepositoryCustomeImpl.resolveAuditField(
				SyntheticMismatchedAuditEntity.class, Date.class, "lastModifiedDate", "modifiedDate", "lastModified"));
	}

	@Test
	void ec08_fallsBackToObjectNameWhenObjectClassNameNotFound() {
		Approval approval = new Approval(1L);
		ReflectionTestUtils.setField(approval, "objectClassName", "ProductTransferEwaybillRequest");
		ApprovalSteps step = new ApprovalSteps(1L);
		step.setApproval(approval);

		ToBeApproved item = new ToBeApproved(1L);
		item.setObjectName("ServiceAppointment");

		assertEquals(ServiceAppointment.class,
				ToBeApprovedRepositoryCustomeImpl.resolveTargetEntityClass(step, item));

		item.setObjectName("NonExistentEntity");
		assertNull(ToBeApprovedRepositoryCustomeImpl.resolveTargetEntityClass(step, item));
	}

	@Test
	void ec09_rejectServiceAppointmentUsesModifiedByAndLogsResolvedKeys() throws Exception {
		ToBeApprovedRepositoryCustomeImpl repo = new ToBeApprovedRepositoryCustomeImpl();
		EntityManager em = mock(EntityManager.class);
		UserProfileRepository dbProfile = mock(UserProfileRepository.class);
		SimpMessagingTemplate msgTemplate = mock(SimpMessagingTemplate.class);
		ReflectionTestUtils.setField(repo, "em", em);
		ReflectionTestUtils.setField(repo, "dbProfile", dbProfile);
		ReflectionTestUtils.setField(repo, "msgTemplate", msgTemplate);
		ReflectionTestUtils.setField(repo, "feedbackurl", "http://localhost:3000");

		String approverEmail = "satpal.sharma@exicom.in";
		EmployeeDetails approver = new EmployeeDetails(approverEmail);
		approver.setFirstName("Satpal");
		approver.setLastName("Sharma");
		LoginUser loginUser = new LoginUser(approverEmail);

		EmployeeDetails prevModifier = new EmployeeDetails("sachchid@exicom.in");
		Date prevDate = new Date(1700000000000L);

		Approval approval = new Approval(10L);
		ReflectionTestUtils.setField(approval, "objectName", "ServiceAppointment");
		ReflectionTestUtils.setField(approval, "objectClassName", "ServiceAppointment");
		ReflectionTestUtils.setField(approval, "objectIdFiledName", "serviceAppointmentId");
		ReflectionTestUtils.setField(approval, "approvalStages", 1);

		ApprovalSteps step = new ApprovalSteps(1L);
		step.setApproval(approval);
		step.setApprovedStage(1);
		ReflectionTestUtils.setField(step, "objectFiledName", "claimStatus.claimStatusId");
		ReflectionTestUtils.setField(step, "onAprovedValue", "7");
		ReflectionTestUtils.setField(step, "onRejectedValue", "8");

		ToBeApproved pendingItem = new ToBeApproved(294193L);
		pendingItem.setApprovalRuleId(10L);
		pendingItem.setObjectName("ServiceAppointment");
		pendingItem.setObjectId(162051L);
		pendingItem.setObjectManualId("SA-0162051");
		pendingItem.setObjectUrl("serviceappointment/162051");
		pendingItem.setAssignedTo(approver);
		pendingItem.setStage(1);
		pendingItem.setStatus(false);

		stubCommonQueries(em, approverEmail, approver, step, pendingItem, prevModifier, prevDate, 1L);

		Query updateQuery = mock(Query.class);
		when(updateQuery.setParameter(anyInt(), any())).thenReturn(updateQuery);
		when(updateQuery.executeUpdate()).thenReturn(1);
		String expectedUpdateHql =
				"update ServiceAppointment obj set obj.claimStatus.claimStatusId=?1,obj.modifiedBy=?2,obj.modifiedDate=?3 where obj.serviceAppointmentId=?4";
		when(em.createQuery(expectedUpdateHql)).thenReturn(updateQuery);

		ApprovalRequest request = new ApprovalRequest();
		request.setApprovalId(294193L);
		request.setAction("Rejected");
		request.setRemark("missing fsr");

		repo.approveReject(request, new EmployeeDetails(approverEmail), loginUser);

		verify(updateQuery).setParameter(1, 8L);
		verify(updateQuery).setParameter(4, 162051L);
		verify(updateQuery).executeUpdate();

		ArgumentCaptor<Object> persisted = ArgumentCaptor.forClass(Object.class);
		verify(em, atLeastOnce()).persist(persisted.capture());
		List<ObjectLog> logs = persisted.getAllValues().stream()
				.filter(ObjectLog.class::isInstance)
				.map(ObjectLog.class::cast)
				.toList();
		assertTrue(logs.stream().anyMatch(l -> "modifiedBy".equals(l.getKeyName())
				&& "sachchid@exicom.in".equals(l.getOldValue())));
		assertTrue(logs.stream().anyMatch(l -> "modifiedDate".equals(l.getKeyName())));
		assertTrue(logs.stream().anyMatch(l -> "claimStatus".equals(l.getKeyName())
				&& "1".equals(l.getOldValue()) && "8".equals(l.getValue())));
	}

	@Test
	void ec10_stringFallbackWhenNumericParseFailsStillBindsAlignedParameters() throws Exception {
		ToBeApprovedRepositoryCustomeImpl repo = new ToBeApprovedRepositoryCustomeImpl();
		EntityManager em = mock(EntityManager.class);
		UserProfileRepository dbProfile = mock(UserProfileRepository.class);
		SimpMessagingTemplate msgTemplate = mock(SimpMessagingTemplate.class);
		ReflectionTestUtils.setField(repo, "em", em);
		ReflectionTestUtils.setField(repo, "dbProfile", dbProfile);
		ReflectionTestUtils.setField(repo, "msgTemplate", msgTemplate);
		ReflectionTestUtils.setField(repo, "feedbackurl", "http://localhost:3000");

		String approverEmail = "satpal.sharma@exicom.in";
		EmployeeDetails approver = new EmployeeDetails(approverEmail);
		approver.setFirstName("Satpal");
		approver.setLastName("Sharma");
		LoginUser loginUser = new LoginUser(approverEmail);

		Approval approval = new Approval(10L);
		ReflectionTestUtils.setField(approval, "objectName", "ServiceAppointment");
		ReflectionTestUtils.setField(approval, "objectClassName", "ServiceAppointment");
		ReflectionTestUtils.setField(approval, "objectIdFiledName", "serviceAppointmentId");
		ReflectionTestUtils.setField(approval, "approvalStages", 1);

		ApprovalSteps step = new ApprovalSteps(1L);
		step.setApproval(approval);
		step.setApprovedStage(1);
		ReflectionTestUtils.setField(step, "objectFiledName", "remark");
		ReflectionTestUtils.setField(step, "onAprovedValue", "APPROVED_STR");
		ReflectionTestUtils.setField(step, "onRejectedValue", "REJECTED_STR");

		ToBeApproved pendingItem = new ToBeApproved(294194L);
		pendingItem.setApprovalRuleId(10L);
		pendingItem.setObjectName("ServiceAppointment");
		pendingItem.setObjectId(162051L);
		pendingItem.setObjectManualId("SA-0162051");
		pendingItem.setObjectUrl("serviceappointment/162051");
		pendingItem.setAssignedTo(approver);
		pendingItem.setStage(1);
		pendingItem.setStatus(false);

		stubCommonQueries(em, approverEmail, approver, step, pendingItem, null, null, "old remark");

		Query updateQuery = mock(Query.class);
		when(updateQuery.setParameter(anyInt(), any())).thenReturn(updateQuery);
		when(updateQuery.executeUpdate()).thenReturn(1);
		String expectedUpdateHql =
				"update ServiceAppointment obj set obj.remark=?1,obj.modifiedBy=?2,obj.modifiedDate=?3 where obj.serviceAppointmentId=?4";
		when(em.createQuery(expectedUpdateHql)).thenReturn(updateQuery);

		ApprovalRequest request = new ApprovalRequest();
		request.setApprovalId(294194L);
		request.setAction("Approved");
		request.setRemark("done");

		repo.approveReject(request, new EmployeeDetails(approverEmail), loginUser);

		verify(updateQuery).setParameter(1, "APPROVED_STR");
		verify(updateQuery).setParameter(4, 162051L);
		verify(updateQuery).executeUpdate();
	}

	@Test
	void ec11_preservesValidationAndDuplicateSubmissionGuards() {
		ToBeApprovedRepositoryCustomeImpl repo = new ToBeApprovedRepositoryCustomeImpl();
		EntityManager em = mock(EntityManager.class);
		ReflectionTestUtils.setField(repo, "em", em);

		ApprovalRequest missingRemark = new ApprovalRequest();
		missingRemark.setAction("Approve");
		assertThrows(BadRequestException.class,
				() -> repo.approveReject(missingRemark, new EmployeeDetails("a@b.com"), new LoginUser("a@b.com")));

		ApprovalRequest missingAction = new ApprovalRequest();
		missingAction.setRemark("ok");
		assertThrows(BadRequestException.class,
				() -> repo.approveReject(missingAction, new EmployeeDetails("a@b.com"), new LoginUser("a@b.com")));

		@SuppressWarnings("unchecked")
		TypedQuery<EmployeeDetails> empQuery = mock(TypedQuery.class);
		EmployeeDetails approver = new EmployeeDetails("satpal.sharma@exicom.in");
		when(em.createQuery("select usr from EmployeeDetails usr where usr.emailId=?1", EmployeeDetails.class))
				.thenReturn(empQuery);
		when(empQuery.setParameter(1, "satpal.sharma@exicom.in")).thenReturn(empQuery);
		when(empQuery.getSingleResult()).thenReturn(approver);

		@SuppressWarnings("unchecked")
		TypedQuery<ToBeApproved> tbaQuery = mock(TypedQuery.class);
		ToBeApproved alreadyDone = new ToBeApproved(1L);
		alreadyDone.setObjectName("ServiceAppointment");
		alreadyDone.setAssignedTo(approver);
		alreadyDone.setStatus(true);
		when(em.createQuery("select apr from ToBeApproved apr join apr.assignedTo asg where apr.id=?1",
				ToBeApproved.class)).thenReturn(tbaQuery);
		when(tbaQuery.setParameter(1, 1L)).thenReturn(tbaQuery);
		when(tbaQuery.getSingleResult()).thenReturn(alreadyDone);

		ApprovalRequest dupReq = new ApprovalRequest();
		dupReq.setApprovalId(1L);
		dupReq.setAction("Approve");
		dupReq.setRemark("done");
		assertThrows(BadRequestException.class,
				() -> repo.approveReject(dupReq, new EmployeeDetails("satpal.sharma@exicom.in"),
						new LoginUser("satpal.sharma@exicom.in")));
		verify(em, never()).persist(any(ObjectLog.class));
	}

	@SuppressWarnings("unchecked")
	private static void stubCommonQueries(
			EntityManager em,
			String approverEmail,
			EmployeeDetails approver,
			ApprovalSteps step,
			ToBeApproved pendingItem,
			EmployeeDetails existingModifier,
			Date existingModifiedDate,
			Object existingFieldValue) {
		TypedQuery<EmployeeDetails> empQuery = mock(TypedQuery.class);
		when(em.createQuery("select usr from EmployeeDetails usr where usr.emailId=?1", EmployeeDetails.class))
				.thenReturn(empQuery);
		when(empQuery.setParameter(1, approverEmail)).thenReturn(empQuery);
		when(empQuery.getSingleResult()).thenReturn(approver);

		TypedQuery<ToBeApproved> tbaQuery = mock(TypedQuery.class);
		when(em.createQuery("select apr from ToBeApproved apr join apr.assignedTo asg where apr.id=?1",
				ToBeApproved.class)).thenReturn(tbaQuery);
		when(tbaQuery.setParameter(1, pendingItem.getId())).thenReturn(tbaQuery);
		when(tbaQuery.getSingleResult()).thenReturn(pendingItem);

		TypedQuery<ObjectDefinition> objDefQuery = mock(TypedQuery.class);
		when(em.createQuery("select obj from ObjectDefinition obj where obj=?1", ObjectDefinition.class))
				.thenReturn(objDefQuery);
		when(objDefQuery.setParameter(eq(1), any(ObjectDefinition.class))).thenReturn(objDefQuery);
		when(objDefQuery.getSingleResult()).thenThrow(new NoResultException());

		TypedQuery<ApprovalSteps> stepsQuery = mock(TypedQuery.class);
		when(em.createQuery(
				"select stps from ApprovalSteps stps join stps.approval apr where apr=?1 and stps.approvedStage=?2",
				ApprovalSteps.class)).thenReturn(stepsQuery);
		when(stepsQuery.setParameter(eq(1), any(Approval.class))).thenReturn(stepsQuery);
		when(stepsQuery.setParameter(2, pendingItem.getStage())).thenReturn(stepsQuery);
		when(stepsQuery.getSingleResult()).thenReturn(step);

		TypedQuery<EmployeeDetails> modByQuery = mock(TypedQuery.class);
		when(em.createQuery(
				"SELECT obj.modifiedBy FROM ServiceAppointment obj WHERE obj.serviceAppointmentId = :id",
				EmployeeDetails.class)).thenReturn(modByQuery);
		when(modByQuery.setParameter("id", pendingItem.getObjectId())).thenReturn(modByQuery);
		when(modByQuery.getSingleResult()).thenReturn(existingModifier);

		TypedQuery<Date> modDateQuery = mock(TypedQuery.class);
		when(em.createQuery(
				"SELECT obj.modifiedDate FROM ServiceAppointment obj WHERE obj.serviceAppointmentId = :id",
				Date.class)).thenReturn(modDateQuery);
		when(modDateQuery.setParameter("id", pendingItem.getObjectId())).thenReturn(modDateQuery);
		when(modDateQuery.getSingleResult()).thenReturn(existingModifiedDate);

		Query oldValQuery = mock(Query.class);
		String statusField = step.getObjectFiledName();
		String idField = step.getApproval().getObjectIdFiledName();
		String oldValHql = String.format("select COALESCE(obj.%s,'') from %s obj where obj.%s=?1",
				statusField, step.getApproval().getObjectClassName(), idField);
		when(em.createQuery(oldValHql)).thenReturn(oldValQuery);
		when(oldValQuery.setParameter(1, pendingItem.getObjectId())).thenReturn(oldValQuery);
		when(oldValQuery.getSingleResult()).thenReturn(existingFieldValue);

		// Post-update owner SMS lookup safely short-circuits cleanly if no owner found
		TypedQuery<EmployeeDetails> ownerQuery = mock(TypedQuery.class);
		when(em.createQuery(anyString(), eq(EmployeeDetails.class))).thenReturn(ownerQuery);
		// Re-stub specific queries overridden by broad anyString() matcher
		when(em.createQuery("select usr from EmployeeDetails usr where usr.emailId=?1", EmployeeDetails.class))
				.thenReturn(empQuery);
		when(em.createQuery(
				"SELECT obj.modifiedBy FROM ServiceAppointment obj WHERE obj.serviceAppointmentId = :id",
				EmployeeDetails.class)).thenReturn(modByQuery);
		EmployeeDetails saOwner = new EmployeeDetails("owner@exicom.in");
		when(ownerQuery.setParameter(1, pendingItem.getObjectId())).thenReturn(ownerQuery);
		when(ownerQuery.getSingleResult()).thenReturn(saOwner);
	}
}
