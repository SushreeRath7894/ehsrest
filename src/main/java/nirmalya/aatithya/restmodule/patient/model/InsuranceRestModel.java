package nirmalya.aatithya.restmodule.patient.model;

import java.io.IOException;
import java.math.BigInteger;
import java.util.List;

import com.fasterxml.jackson.databind.ObjectMapper;

import nirmalya.aatithya.restmodule.patient.model.InsuranceRestModel;


public class InsuranceRestModel {
	private String insuranceId;
	private String patientId;
	private String insuranceCompany; 
	private String insuranceType;
	private String healthInsuranceType;
	private String thirdPartyAdmin;
	private String policyNo;
	private Integer premiumAmount;
	private String policyStartDate;
	private String policyEndDate;
	private Integer totalInsuranceAmount;
	private Integer sumAssuredAmount;
	private String premiumDueDate;
	private Integer attachmentId;
	private String attachment;
	private List<RestInsuranceDocumentModel> documentList;
	private String profileImg;
	private String createdBy;
	
	private String slNo;
	private String memeberno;
	private String fNameNominee;
	private String mNameNominee;
	private String lNameNominee;
	private String titleNominee;
	private String dobNominee;
	private String relationNominee;
	private String maritalStatusNominee;
	private String height;
	private String weight;
	private String occupationNominee;
	private String primaryMember;
	private String name;
	
	private String coiNumber;
	private String requestId;
	private String jsonData;
	private String policyOrigin;
	private String sum_insured;
	
	private String uniqueid;
	private String masterinsurance_id;
	private String cultureinfo;
	
	
	private List<InsuranceRestModel> itemList;
	
	
	public InsuranceRestModel() {
		super();
		// TODO Auto-generated constructor stub
	}
	public InsuranceRestModel(Object insuranceId, Object patientId, Object insuranceCompany, Object insuranceType
			, Object healthInsuranceType, Object thirdPartyAdmin, Object policyNo, Object premiumAmount, Object policyStartDate
			, Object policyEndDate, Object totalInsuranceAmount, Object sumAssuredAmount, Object premiumDueDate,Object profileImg) {
		super();
		this.insuranceId = (String)insuranceId;
		this.patientId = (String)patientId;
		this.insuranceCompany = (String)insuranceCompany;
		this.insuranceType = (String)insuranceType;
		this.healthInsuranceType = (String)healthInsuranceType;
		this.thirdPartyAdmin = (String)thirdPartyAdmin;
		this.policyNo = (String)policyNo;
		this.premiumAmount = (Integer)premiumAmount;
		this.policyStartDate = (String)policyStartDate;
		this.policyEndDate = (String)policyEndDate;
		this.totalInsuranceAmount = (Integer)totalInsuranceAmount;
		this.sumAssuredAmount = (Integer)sumAssuredAmount;
		this.premiumDueDate = (String)premiumDueDate;
		this.profileImg = (String)profileImg;
		
	}	
	public InsuranceRestModel(Object patientId, Object policyStartDate, Object policyEndDate, Object coiNumber,
			Object requestId, Object jsonData, Object policyOrigin,Object premiumAmount,
			Object totalInsuranceAmount, Object sumAssuredAmount, Object insuranceCompany, Object insuranceType,
			Object healthInsuranceType , Object thirdPartyAdmin,Object premiumDueDate ) {
		super();
		this.patientId = (String)patientId;
		this.policyStartDate = (String)policyStartDate;
		this.policyEndDate = (String)policyEndDate;
		this.coiNumber = (String)coiNumber;
		this.requestId = (String)requestId;
		this.jsonData = (String)jsonData;
		this.policyOrigin = (String)policyOrigin;
		this.premiumAmount = (Integer)premiumAmount;
		this.totalInsuranceAmount = (Integer)totalInsuranceAmount;
		this.sumAssuredAmount = (Integer)sumAssuredAmount;
		this.insuranceCompany = (String)insuranceCompany;
		this.insuranceType = (String)insuranceType;
		this.healthInsuranceType = (String)healthInsuranceType;
		this.thirdPartyAdmin = (String)thirdPartyAdmin;
		this.premiumDueDate = (String)premiumDueDate;
		
	}

	public String getInsuranceId() {
		return insuranceId;
	}
	public void setInsuranceId(String insuranceId) {
		this.insuranceId = insuranceId;
	}
	public String getPatientId() {
		return patientId;
	}
	public void setPatientId(String patientId) {
		this.patientId = patientId;
	}
	public String getPolicyNo() {
		return policyNo;
	}
	public void setPolicyNo(String policyNo) {
		this.policyNo = policyNo;
	}
	public String getInsuranceCompany() {
		return insuranceCompany;
	}
	public void setInsuranceCompany(String insuranceCompany) {
		this.insuranceCompany = insuranceCompany;
	}
	
	public String getInsuranceType() {
		return insuranceType;
	}
	public void setInsuranceType(String insuranceType) {
		this.insuranceType = insuranceType;
	}
	public String getHealthInsuranceType() {
		return healthInsuranceType;
	}
	public void setHealthInsuranceType(String healthInsuranceType) {
		this.healthInsuranceType = healthInsuranceType;
	}
	public String getThirdPartyAdmin() {
		return thirdPartyAdmin;
	}
	public void setThirdPartyAdmin(String thirdPartyAdmin) {
		this.thirdPartyAdmin = thirdPartyAdmin;
	}
	
	
	public Integer getPremiumAmount() {
		return premiumAmount;
	}
	public void setPremiumAmount(Integer premiumAmount) {
		this.premiumAmount = premiumAmount;
	}
	public String getPolicyStartDate() {
		return policyStartDate;
	}
	public void setPolicyStartDate(String policyStartDate) {
		this.policyStartDate = policyStartDate;
	}
	public String getPolicyEndDate() {
		return policyEndDate;
	}
	public void setPolicyEndDate(String policyEndDate) {
		this.policyEndDate = policyEndDate;
	}
	public Integer getTotalInsuranceAmount() {
		return totalInsuranceAmount;
	}
	public void setTotalInsuranceAmount(Integer totalInsuranceAmount) {
		this.totalInsuranceAmount = totalInsuranceAmount;
	}
	public Integer getSumAssuredAmount() {
		return sumAssuredAmount;
	}
	public void setSumAssuredAmount(Integer sumAssuredAmount) {
		this.sumAssuredAmount = sumAssuredAmount;
	}
	public String getPremiumDueDate() {
		return premiumDueDate;
	}
	public void setPremiumDueDate(String premiumDueDate) {
		this.premiumDueDate = premiumDueDate;
	}
	
	public Integer getAttachmentId() {
		return attachmentId;
	}
	public void setAttachmentId(Integer attachmentId) {
		this.attachmentId = attachmentId;
	}
	public String getAttachment() {
		return attachment;
	}
	public void setAttachment(String attachment) {
		this.attachment = attachment;
	}
	public String getProfileImg() {
		return profileImg;
	}
	public void setProfileImg(String profileImg) {
		this.profileImg = profileImg;
	}
	
	public List<RestInsuranceDocumentModel> getDocumentList() {
		return documentList;
	}
	public void setDocumentList(List<RestInsuranceDocumentModel> documentList) {
		this.documentList = documentList;
	}
	
	
	public String getCreatedBy() {
		return createdBy;
	}
	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}
	public String getSlNo() {
		return slNo;
	}
	public void setSlNo(String slNo) {
		this.slNo = slNo;
	}
	public String getMemeberno() {
		return memeberno;
	}
	public void setMemeberno(String memeberno) {
		this.memeberno = memeberno;
	}
	public String getfNameNominee() {
		return fNameNominee;
	}
	public void setfNameNominee(String fNameNominee) {
		this.fNameNominee = fNameNominee;
	}
	public String getmNameNominee() {
		return mNameNominee;
	}
	public void setmNameNominee(String mNameNominee) {
		this.mNameNominee = mNameNominee;
	}
	public String getlNameNominee() {
		return lNameNominee;
	}
	public void setlNameNominee(String lNameNominee) {
		this.lNameNominee = lNameNominee;
	}
	public String getTitleNominee() {
		return titleNominee;
	}
	public void setTitleNominee(String titleNominee) {
		this.titleNominee = titleNominee;
	}
	public String getDobNominee() {
		return dobNominee;
	}
	public void setDobNominee(String dobNominee) {
		this.dobNominee = dobNominee;
	}
	public String getRelationNominee() {
		return relationNominee;
	}
	public void setRelationNominee(String relationNominee) {
		this.relationNominee = relationNominee;
	}
	public String getMaritalStatusNominee() {
		return maritalStatusNominee;
	}
	public void setMaritalStatusNominee(String maritalStatusNominee) {
		this.maritalStatusNominee = maritalStatusNominee;
	}
	public String getHeight() {
		return height;
	}
	public void setHeight(String height) {
		this.height = height;
	}
	public String getWeight() {
		return weight;
	}
	public void setWeight(String weight) {
		this.weight = weight;
	}
	public String getOccupationNominee() {
		return occupationNominee;
	}
	public void setOccupationNominee(String occupationNominee) {
		this.occupationNominee = occupationNominee;
	}
	public String getPrimaryMember() {
		return primaryMember;
	}
	public void setPrimaryMember(String primaryMember) {
		this.primaryMember = primaryMember;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public List<InsuranceRestModel> getItemList() {
		return itemList;
	}
	public void setItemList(List<InsuranceRestModel> itemList) {
		this.itemList = itemList;
	}
	
	public String getCoiNumber() {
		return coiNumber;
	}
	public void setCoiNumber(String coiNumber) {
		this.coiNumber = coiNumber;
	}
	public String getRequestId() {
		return requestId;
	}
	public void setRequestId(String requestId) {
		this.requestId = requestId;
	}
	public String getJsonData() {
		return jsonData;
	}
	public void setJsonData(String jsonData) {
		this.jsonData = jsonData;
	}
	public String getPolicyOrigin() {
		return policyOrigin;
	}
	public void setPolicyOrigin(String policyOrigin) {
		this.policyOrigin = policyOrigin;
	}
	
	public String getSum_insured() {
		return sum_insured;
	}
	public void setSum_insured(String sum_insured) {
		this.sum_insured = sum_insured;
	}
	public String getUniqueid() {
		return uniqueid;
	}
	public void setUniqueid(String uniqueid) {
		this.uniqueid = uniqueid;
	}
	public String getMasterinsurance_id() {
		return masterinsurance_id;
	}
	public void setMasterinsurance_id(String masterinsurance_id) {
		this.masterinsurance_id = masterinsurance_id;
	}
	public String getCultureinfo() {
		return cultureinfo;
	}
	public void setCultureinfo(String cultureinfo) {
		this.cultureinfo = cultureinfo;
	}
	@Override
	public String toString() {
		ObjectMapper mapperObj = new ObjectMapper();
		String jsonStr;
		try {
			jsonStr = mapperObj.writeValueAsString(this);
		} catch (IOException ex) {

			jsonStr = ex.toString();
		}
		return jsonStr;
	}
}
