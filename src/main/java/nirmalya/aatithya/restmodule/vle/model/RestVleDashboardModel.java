package nirmalya.aatithya.restmodule.vle.model;

import java.io.IOException;

import com.fasterxml.jackson.databind.ObjectMapper;

public class RestVleDashboardModel {
	private String totalCredit;
	private String totalDebit;
	private String creditPercentAmts;
	private String debitPercentAmts;
	private String avilblncss;
	private String bookingid;
	private String schemeAmt;
	private String cardno;
	private String month;
	private String year;
	private String cvv;
	private String userId;
	private String cash;
	public RestVleDashboardModel() {
		super();
		// TODO Auto-generated constructor stub
	}
	public RestVleDashboardModel(Object totalCredit, Object totalDebit, Object creditPercentAmts,
			Object debitPercentAmts, Object avilblncss, Object bookingid) {
		super();
		this.totalCredit = (String)totalCredit;
		this.totalDebit = (String)totalDebit;
		this.creditPercentAmts = (String)creditPercentAmts;
		this.debitPercentAmts = (String)debitPercentAmts;
		this.avilblncss = (String)avilblncss;
		this.bookingid = (String)bookingid;
	}
	public String getTotalCredit() {
		return totalCredit;
	}
	public void setTotalCredit(String totalCredit) {
		this.totalCredit = totalCredit;
	}
	public String getTotalDebit() {
		return totalDebit;
	}
	public void setTotalDebit(String totalDebit) {
		this.totalDebit = totalDebit;
	}
	public String getCreditPercentAmts() {
		return creditPercentAmts;
	}
	public void setCreditPercentAmts(String creditPercentAmts) {
		this.creditPercentAmts = creditPercentAmts;
	}
	public String getDebitPercentAmts() {
		return debitPercentAmts;
	}
	public void setDebitPercentAmts(String debitPercentAmts) {
		this.debitPercentAmts = debitPercentAmts;
	}
	public String getAvilblncss() {
		return avilblncss;
	}
	public void setAvilblncss(String avilblncss) {
		this.avilblncss = avilblncss;
	}
	public String getBookingid() {
		return bookingid;
	}
	public void setBookingid(String bookingid) {
		this.bookingid = bookingid;
	}
	
	
	public String getSchemeAmt() {
		return schemeAmt;
	}
	public void setSchemeAmt(String schemeAmt) {
		this.schemeAmt = schemeAmt;
	}
	
	public String getCardno() {
		return cardno;
	}
	public void setCardno(String cardno) {
		this.cardno = cardno;
	}
	public String getMonth() {
		return month;
	}
	public void setMonth(String month) {
		this.month = month;
	}
	public String getYear() {
		return year;
	}
	public void setYear(String year) {
		this.year = year;
	}
	public String getCvv() {
		return cvv;
	}
	public void setCvv(String cvv) {
		this.cvv = cvv;
	}
	
	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}
	
	public String getCash() {
		return cash;
	}
	public void setCash(String cash) {
		this.cash = cash;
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
