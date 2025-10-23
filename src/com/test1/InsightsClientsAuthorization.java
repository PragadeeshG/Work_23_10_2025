package com.test1;

public class InsightsClientsAuthorization {
	private long authorizerId;
	private String inSightsClientsCatCode;
	private String inSightsClientsSubCatCode;
	private String dimensionOwner;
	private String dimensionVerifier;
	private String dimensionCompletionTeam;
	private String emailGroup;
	private long refDataId;
	private Integer sequence;
	private String modularData;
	private String creationDate;
	private String modifiedDate;
	private String entityState;

	public InsightsClientsAuthorization() {

	}

	public InsightsClientsAuthorization(long authorizerId, String inSightsClientsCatCode,
			String inSightsClientsSubCatCode, String dimensionOwner, String dimensionVerifier,
			String dimensionCompletionTeam, String emailGroup, long refDataId, Integer sequence, String modularData,
			String creationDate, String modifiedDate, String entityState) {
		super();
		this.authorizerId = authorizerId;
		this.inSightsClientsCatCode = inSightsClientsCatCode;
		this.inSightsClientsSubCatCode = inSightsClientsSubCatCode;
		this.dimensionOwner = dimensionOwner;
		this.dimensionVerifier = dimensionVerifier;
		this.dimensionCompletionTeam = dimensionCompletionTeam;
		this.emailGroup = emailGroup;
		this.refDataId = refDataId;
		this.sequence = sequence;
		this.modularData = modularData;
		this.creationDate = creationDate;
		this.modifiedDate = modifiedDate;
		this.entityState = entityState;
	}

	public long getAuthorizerId() {
		return authorizerId;
	}

	public void setAuthorizerId(long authorizerId) {
		this.authorizerId = authorizerId;
	}

	public String getInSightsClientsCatCode() {
		return inSightsClientsCatCode;
	}

	public void setInSightsClientsCatCode(String inSightsClientsCatCode) {
		this.inSightsClientsCatCode = inSightsClientsCatCode;
	}

	public String getInSightsClientsSubCatCode() {
		return inSightsClientsSubCatCode;
	}

	public void setInSightsClientsSubCatCode(String inSightsClientsSubCatCode) {
		this.inSightsClientsSubCatCode = inSightsClientsSubCatCode;
	}

	public String getDimensionOwner() {
		return dimensionOwner;
	}

	public void setDimensionOwner(String dimensionOwner) {
		this.dimensionOwner = dimensionOwner;
	}

	public String getDimensionVerifier() {
		return dimensionVerifier;
	}

	public void setDimensionVerifier(String dimensionVerifier) {
		this.dimensionVerifier = dimensionVerifier;
	}

	public String getDimensionCompletionTeam() {
		return dimensionCompletionTeam;
	}

	public void setDimensionCompletionTeam(String dimensionCompletionTeam) {
		this.dimensionCompletionTeam = dimensionCompletionTeam;
	}

	public String getEmailGroup() {
		return emailGroup;
	}

	public void setEmailGroup(String emailGroup) {
		this.emailGroup = emailGroup;
	}

	public long getRefDataId() {
		return refDataId;
	}

	public void setRefDataId(long refDataId) {
		this.refDataId = refDataId;
	}

	public Integer getSequence() {
		return sequence;
	}

	public void setSequence(Integer sequence) {
		this.sequence = sequence;
	}

	public String getModularData() {
		return modularData;
	}

	public void setModularData(String modularData) {
		this.modularData = modularData;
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

	public String getEntityState() {
		return entityState;
	}

	public void setEntityState(String entityState) {
		this.entityState = entityState;
	}

}
