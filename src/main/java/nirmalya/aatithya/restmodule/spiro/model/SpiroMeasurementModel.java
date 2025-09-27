package nirmalya.aatithya.restmodule.spiro.model;

import java.io.IOException;

import com.fasterxml.jackson.databind.ObjectMapper;

public class SpiroMeasurementModel {

	private String userId;
	private String measurement;
	private Double measuredValue;
	private Double predictedValue;
	private String unit;
	private Double lln;
	private Double uln;
	private Double zScore;
	private Double predictedPer;

	public SpiroMeasurementModel() {
		super();
	}

	public SpiroMeasurementModel(Object measurement, Object measuredValue, Object predictedValue, Object unit,
			Object lln, Object uln, Object zScore, Object predictedPer) {
		super();
		this.measurement = (String) measurement;
		this.measuredValue = (Double) measuredValue;
		this.predictedValue = (Double) predictedValue;
		this.unit = (String) unit;
		this.lln = (Double) lln;
		this.uln = (Double) uln;
		this.zScore = (Double) zScore;
		this.predictedPer = (Double) predictedPer;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public String getMeasurement() {
		return measurement;
	}

	public void setMeasurement(String measurement) {
		this.measurement = measurement;
	}

	public Double getMeasuredValue() {
		return measuredValue;
	}

	public void setMeasuredValue(Double measuredValue) {
		this.measuredValue = measuredValue;
	}

	public Double getPredictedValue() {
		return predictedValue;
	}

	public void setPredictedValue(Double predictedValue) {
		this.predictedValue = predictedValue;
	}

	public String getUnit() {
		return unit;
	}

	public void setUnit(String unit) {
		this.unit = unit;
	}

	public Double getLln() {
		return lln;
	}

	public void setLln(Double lln) {
		this.lln = lln;
	}

	public Double getUln() {
		return uln;
	}

	public void setUln(Double uln) {
		this.uln = uln;
	}

	public Double getzScore() {
		return zScore;
	}

	public void setzScore(Double zScore) {
		this.zScore = zScore;
	}

	public Double getPredictedPer() {
		return predictedPer;
	}

	public void setPredictedPer(Double predictedPer) {
		this.predictedPer = predictedPer;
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
