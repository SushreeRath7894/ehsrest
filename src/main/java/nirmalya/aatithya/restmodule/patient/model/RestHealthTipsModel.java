package nirmalya.aatithya.restmodule.patient.model;

import java.io.IOException;

import com.fasterxml.jackson.databind.ObjectMapper;

public class RestHealthTipsModel {
	private String id;
	private String title;
	private String description;
	private String startDate;
	private String endDate;
	private String createdBy;
	private String createdOn;
	private String attachment;
	private String language;
	
	public RestHealthTipsModel() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public RestHealthTipsModel(Object id, Object description, Object attachment) {
		super();
		this.id = (String) id;
		this.description = (String) description;
		this.attachment = (String) attachment;
	}

	public RestHealthTipsModel(Object id, Object title, Object description, Object startDate,
			Object endDate, Object attachment, Object language) {
		super();
		this.id = (String) id;
		this.title = (String) title;
		this.description = (String) description;
		this.startDate = (String) startDate;
		this.endDate = (String) endDate;
		this.attachment = (String) attachment;
		this.language = (String) language;
	}

	

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getStartDate() {
		return startDate;
	}

	public void setStartDate(String startDate) {
		this.startDate = startDate;
	}

	public String getEndDate() {
		return endDate;
	}

	public void setEndDate(String endDate) {
		this.endDate = endDate;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public String getCreatedOn() {
		return createdOn;
	}

	public void setCreatedOn(String createdOn) {
		this.createdOn = createdOn;
	}

	public String getAttachment() {
		return attachment;
	}

	public void setAttachment(String attachment) {
		this.attachment = attachment;
	}

	public String getLanguage() {
		return language;
	}

	public void setLanguage(String language) {
		this.language = language;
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
