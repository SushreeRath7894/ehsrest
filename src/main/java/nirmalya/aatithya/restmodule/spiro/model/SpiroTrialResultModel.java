package nirmalya.aatithya.restmodule.spiro.model;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.databind.ObjectMapper;

public class SpiroTrialResultModel {

	private Boolean isBest;
	private Boolean isPost;
	private List<SpiroGraphDataModel> graphDataList = new ArrayList<SpiroGraphDataModel>();
	private List<SpiroMeasurementModel> measurement = new ArrayList<SpiroMeasurementModel>();

	public SpiroTrialResultModel() {
		super();
	}

	public Boolean getIsBest() {
		return isBest;
	}

	public void setIsBest(Boolean isBest) {
		this.isBest = isBest;
	}

	public Boolean getIsPost() {
		return isPost;
	}

	public void setIsPost(Boolean isPost) {
		this.isPost = isPost;
	}

	public List<SpiroGraphDataModel> getGraphDataList() {
		return graphDataList;
	}

	public void setGraphDataList(List<SpiroGraphDataModel> graphDataList) {
		this.graphDataList = graphDataList;
	}

	public List<SpiroMeasurementModel> getMeasurement() {
		return measurement;
	}

	public void setMeasurement(List<SpiroMeasurementModel> measurement) {
		this.measurement = measurement;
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
