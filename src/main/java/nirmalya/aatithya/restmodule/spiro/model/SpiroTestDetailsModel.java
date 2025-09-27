package nirmalya.aatithya.restmodule.spiro.model;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.databind.ObjectMapper;

public class SpiroTestDetailsModel {

	private Integer type;
	private Integer testType;
	private String createdAt;
	private String createdDt;
	private String testTime;
	private Boolean active;
	private List<SpiroTrialResultModel> trialResult = new ArrayList<SpiroTrialResultModel>();
	private List<SpiroVarianceModel> variance = new ArrayList<SpiroVarianceModel>();

	public SpiroTestDetailsModel() {
		super();
	}

	public Integer getType() {
		return type;
	}

	public void setType(Integer type) {
		this.type = type;
	}

	public Integer getTestType() {
		return testType;
	}

	public void setTestType(Integer testType) {
		this.testType = testType;
	}

	public String getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(String createdAt) {
		this.createdAt = createdAt;
	}

	public String getCreatedDt() {
		return createdDt;
	}

	public void setCreatedDt(String createdDt) {
		this.createdDt = createdDt;
	}

	public String getTestTime() {
		return testTime;
	}

	public void setTestTime(String testTime) {
		this.testTime = testTime;
	}

	public Boolean getActive() {
		return active;
	}

	public void setActive(Boolean active) {
		this.active = active;
	}

	public List<SpiroTrialResultModel> getTrialResult() {
		return trialResult;
	}

	public void setTrialResult(List<SpiroTrialResultModel> trialResult) {
		this.trialResult = trialResult;
	}

	public List<SpiroVarianceModel> getVariance() {
		return variance;
	}

	public void setVariance(List<SpiroVarianceModel> variance) {
		this.variance = variance;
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
