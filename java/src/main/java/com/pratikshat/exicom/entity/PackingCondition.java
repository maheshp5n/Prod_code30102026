package com.pratikshat.exicom.entity;



@jakarta.persistence.Entity
@jakarta.persistence.EntityListeners(com.pratikshat.exicom.interceptor.ObjectAuditListener.class)
public class PackingCondition implements java.io.Serializable,OldPresist<PackingCondition>{
	@jakarta.persistence.Id
	@jakarta.persistence.GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
	int id;
	String name;
	boolean synced;
	
	
	
	public PackingCondition() {
	
	}
	public PackingCondition(int id) {
		
		this.id = id;
	}
	/**
	 * @return the id
	 */
	public int getId() {
		return id;
	}
	/**
	 * @return the name
	 */
	public String getName() {
		return name;
	}
	/**
	 * @param id the id to set
	 */
	public void setId(int id) {
		this.id = id;
	}
	/**
	 * @param name the name to set
	 */
	public void setName(String name) {
		this.name = name;
	}
	public boolean isSynced() {
		return synced;
	}
	public void setSynced(boolean synced) {
		this.synced = synced;
	}
	

	@jakarta.persistence.Transient transient PackingCondition old;
	@Override
	@jakarta.persistence.PostLoad
	public void old() {
		old=(PackingCondition)org.apache.commons.lang.SerializationUtils.clone(this);
	}
	@Override
	public PackingCondition gOld() {
		return old;
	}
	public String toString() {
			return ""+id;
	}
}
