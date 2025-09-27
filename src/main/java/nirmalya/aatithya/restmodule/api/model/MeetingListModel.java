package nirmalya.aatithya.restmodule.api.model;

import java.io.IOException;

import com.fasterxml.jackson.databind.ObjectMapper;

public class MeetingListModel {
	private String authentication_exception;
	private String email;
	private String name;
	private String auto_recording;
	private String join_before_host;
	private String meeting_invitees;
	private String meeting_inviteesemail;
	private String meeting_inviteesemail1;
	private String alternative_hosts;
	public MeetingListModel() {
		super();
		// TODO Auto-generated constructor stub
	}
	public String getAuthentication_exception() {
		return authentication_exception;
	}
	public void setAuthentication_exception(String authentication_exception) {
		this.authentication_exception = authentication_exception;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getAuto_recording() {
		return auto_recording;
	}
	public void setAuto_recording(String auto_recording) {
		this.auto_recording = auto_recording;
	}
	public String getJoin_before_host() {
		return join_before_host;
	}
	public void setJoin_before_host(String join_before_host) {
		this.join_before_host = join_before_host;
	}
	public String getMeeting_invitees() {
		return meeting_invitees;
	}
	public void setMeeting_invitees(String meeting_invitees) {
		this.meeting_invitees = meeting_invitees;
	}
	public String getMeeting_inviteesemail() {
		return meeting_inviteesemail;
	}
	public void setMeeting_inviteesemail(String meeting_inviteesemail) {
		this.meeting_inviteesemail = meeting_inviteesemail;
	}
	public String getMeeting_inviteesemail1() {
		return meeting_inviteesemail1;
	}
	public void setMeeting_inviteesemail1(String meeting_inviteesemail1) {
		this.meeting_inviteesemail1 = meeting_inviteesemail1;
	}
	public String getAlternative_hosts() {
		return alternative_hosts;
	}
	public void setAlternative_hosts(String alternative_hosts) {
		this.alternative_hosts = alternative_hosts;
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
