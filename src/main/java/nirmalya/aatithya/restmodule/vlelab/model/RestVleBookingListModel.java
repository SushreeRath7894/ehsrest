package nirmalya.aatithya.restmodule.vlelab.model;

import java.io.IOException;

import com.fasterxml.jackson.databind.ObjectMapper;

public class RestVleBookingListModel {
	private String bookingId;
	private String patientId;
	private String patientName;
	private String bookingDate;
	private String bookingTime;
	private String priceOne;
	private String priceTwo;
	private String totalprice;
	private String testWise;
	private String testName;
	
	public RestVleBookingListModel() {
		super();
		// TODO Auto-generated constructor stub
	}
	public RestVleBookingListModel(Object bookingId, Object patientId, Object patientName, Object bookingDate,
			Object bookingTime, Object priceOne, Object priceTwo, Object totalprice) {
		super();
		this.bookingId = (String) bookingId;
		this.patientId = (String) patientId;
		this.patientName = (String) patientName;
		this.bookingDate = (String) bookingDate;
		this.bookingTime = (String) bookingTime;
		this.priceOne = (String) priceOne;
		this.priceTwo = (String) priceTwo;
		this.totalprice = (String) totalprice;
	}
	
	public RestVleBookingListModel(Object bookingId,Object testName,Object testWise, Object priceOne) {
		super();
		this.bookingId = (String) bookingId;
		this.testName = (String) testName;
		this.testWise = (String) testWise;
		this.priceOne = (String) priceOne;
		
	}
	
	public String getTestWise() {
		return testWise;
	}
	public void setTestWise(String testWise) {
		this.testWise = testWise;
	}
	public String getTestName() {
		return testName;
	}
	public void setTestName(String testName) {
		this.testName = testName;
	}
	public String getBookingId() {
		return bookingId;
	}
	public void setBookingId(String bookingId) {
		this.bookingId = bookingId;
	}
	public String getPatientId() {
		return patientId;
	}
	public void setPatientId(String patientId) {
		this.patientId = patientId;
	}
	public String getPatientName() {
		return patientName;
	}
	public void setPatientName(String patientName) {
		this.patientName = patientName;
	}
	public String getBookingDate() {
		return bookingDate;
	}
	public void setBookingDate(String bookingDate) {
		this.bookingDate = bookingDate;
	}
	public String getBookingTime() {
		return bookingTime;
	}
	public void setBookingTime(String bookingTime) {
		this.bookingTime = bookingTime;
	}
	public String getPriceOne() {
		return priceOne;
	}
	public void setPriceOne(String priceOne) {
		this.priceOne = priceOne;
	}
	public String getPriceTwo() {
		return priceTwo;
	}
	public void setPriceTwo(String priceTwo) {
		this.priceTwo = priceTwo;
	}
	public String getTotalprice() {
		return totalprice;
	}
	public void setTotalprice(String totalprice) {
		this.totalprice = totalprice;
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
