package nirmalya.aatithya.restmodule.api.model;

import java.io.IOException;

import org.json.JSONObject;

import com.fasterxml.jackson.databind.ObjectMapper;

public class MeetingModel {
	private String agenda;
	private String default_password;
	private String duration;
	private String password;
	private String pre_schedule;
	private String start_time;
	private String timezone;
	private String topic;
	private String type;
	private JSONObject settings;
	
	public MeetingModel() {
		super();
		// TODO Auto-generated constructor stub
	}

	public String getAgenda() {
		return agenda;
	}

	public void setAgenda(String agenda) {
		this.agenda = agenda;
	}

	public String getDefault_password() {
		return default_password;
	}

	public void setDefault_password(String default_password) {
		this.default_password = default_password;
	}

	public String getDuration() {
		return duration;
	}

	public void setDuration(String duration) {
		this.duration = duration;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getPre_schedule() {
		return pre_schedule;
	}

	public void setPre_schedule(String pre_schedule) {
		this.pre_schedule = pre_schedule;
	}

	public String getStart_time() {
		return start_time;
	}

	public void setStart_time(String start_time) {
		this.start_time = start_time;
	}

	public String getTimezone() {
		return timezone;
	}

	public void setTimezone(String timezone) {
		this.timezone = timezone;
	}

	public String getTopic() {
		return topic;
	}

	public void setTopic(String topic) {
		this.topic = topic;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public JSONObject getSettings() {
		return settings;
	}

	public void setSettings(JSONObject settings) {
		this.settings = settings;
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
