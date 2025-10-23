package com.test1;

public class InsightsClientsCategory {
	private String inSightsClientsCatCode;
	private String inSightsClientsCatName;
	private String inSightsClientsCatDescription;
	private String inSightsClientsCatDefinition;
	private long authorizerId;
	private String owner;
	private String userId;
	private long serviceNameId;
	private String creationDate;
	private String modifiedDate;

	public InsightsClientsCategory() {

	}

	public InsightsClientsCategory(String inSightsClientsCatCode, String inSightsClientsCatName,
			String inSightsClientsCatDescription, String inSightsClientsCatDefinition, long authorizerId, String owner,
			String userId, long serviceNameId, String creationDate, String modifiedDate) {
		super();
		this.inSightsClientsCatCode = inSightsClientsCatCode;
		this.inSightsClientsCatName = inSightsClientsCatName;
		this.inSightsClientsCatDescription = inSightsClientsCatDescription;
		this.inSightsClientsCatDefinition = inSightsClientsCatDefinition;
		this.authorizerId = authorizerId;
		this.owner = owner;
		this.userId = userId;
		this.serviceNameId = serviceNameId;
		this.creationDate = creationDate;
		this.modifiedDate = modifiedDate;
	}

	public String getInSightsClientsCatCode() {
		return inSightsClientsCatCode;
	}

	public void setInSightsClientsCatCode(String inSightsClientsCatCode) {
		this.inSightsClientsCatCode = inSightsClientsCatCode;
	}

	public String getInSightsClientsCatName() {
		return inSightsClientsCatName;
	}

	public void setInSightsClientsCatName(String inSightsClientsCatName) {
		this.inSightsClientsCatName = inSightsClientsCatName;
	}

	public String getInSightsClientsCatDescription() {
		return inSightsClientsCatDescription;
	}

	public void setInSightsClientsCatDescription(String inSightsClientsCatDescription) {
		this.inSightsClientsCatDescription = inSightsClientsCatDescription;
	}

	public String getInSightsClientsCatDefinition() {
		return inSightsClientsCatDefinition;
	}

	public void setInSightsClientsCatDefinition(String inSightsClientsCatDefinition) {
		this.inSightsClientsCatDefinition = inSightsClientsCatDefinition;
	}

	public long getAuthorizerId() {
		return authorizerId;
	}

	public void setAuthorizerId(long authorizerId) {
		this.authorizerId = authorizerId;
	}

	public String getOwner() {
		return owner;
	}

	public void setOwner(String owner) {
		this.owner = owner;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public long getServiceNameId() {
		return serviceNameId;
	}

	public void setServiceNameId(long serviceNameId) {
		this.serviceNameId = serviceNameId;
	}

	public String getCreationDate() {
		return creationDate;
	}

	public void setCreationDate(String creationDate) {
		this.creationDate = creationDate;
	}

	public String getModifiedDate() {
		return modifiedDate;
	}

	public void setModifiedDate(String modifiedDate) {
		this.modifiedDate = modifiedDate;
	}

}
