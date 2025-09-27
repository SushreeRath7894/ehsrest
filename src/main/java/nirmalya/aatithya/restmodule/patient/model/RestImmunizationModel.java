package nirmalya.aatithya.restmodule.patient.model;

import java.io.IOException;
import java.math.BigInteger;

import com.fasterxml.jackson.databind.ObjectMapper;

public class RestImmunizationModel {
	private String slNo;
	private String immunizationId;
	private String comment;
	private String immunizationDate;
	private String status;
	private String patientId;
	private String prescribedBy;

	
		public RestImmunizationModel() {
		super();
		// TODO Auto-generated constructor stub
	}




		public RestImmunizationModel(Object slNo, Object immunizationId,Object status, Object immunizationDate,
				  Object prescribedBy, Object comment) {
			super();
			this.slNo = (String)slNo;
			this.immunizationId = (String)immunizationId;
			this.status = (String)status;		
			this.immunizationDate = (String)immunizationDate;
			this.prescribedBy = (String)prescribedBy;
			this.comment = (String)comment;
		}

		public String getSlNo() {
			return slNo;
		}

		public void setSlNo(String slNo) {
			this.slNo = slNo;
		}

		public String getImmunizationId() {
			return immunizationId;
		}

		public void setImmunizationId(String immunizationId) {
			this.immunizationId = immunizationId;
		}

		public String getComment() {
			return comment;
		}

		public void setComment(String comment) {
			this.comment = comment;
		}

		public String getImmunizationDate() {
			return immunizationDate;
		}

		public void setImmunizationDate(String immunizationDate) {
			this.immunizationDate = immunizationDate;
		}

		public String getStatus() {
			return status;
		}

		public void setStatus(String status) {
			this.status = status;
		}

		public String getPatientId() {
			return patientId;
		}

		public void setPatientId(String patientId) {
			this.patientId = patientId;
		}

		public String getPrescribedBy() {
			return prescribedBy;
		}

		public void setPrescribedBy(String prescribedBy) {
			this.prescribedBy = prescribedBy;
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
