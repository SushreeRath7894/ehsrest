package nirmalya.aatithya.restmodule.api.model;

import java.io.IOException;

import com.fasterxml.jackson.databind.ObjectMapper;

public class HealthDaysApiModel {
	private String hiddenId;
	private String dueDateId;
	private String description;
	private String attachment;
	private String createdBy;
	private String createdOn;
	
	
	
	
	public HealthDaysApiModel(Object hiddenId, Object dueDateId, Object description, Object attachment,Object createdBy) {
		super();
		this.hiddenId = (String) hiddenId;
		this.dueDateId = (String) dueDateId;
		this.description = (String) description;
		this.attachment = (String) attachment;
		this.createdBy = (String) createdBy;
		
	}

	public HealthDaysApiModel() {
		super();
		// TODO Auto-generated constructor stub
	}

	public String getHiddenId() {
		return hiddenId;
	}

	public void setHiddenId(String hiddenId) {
		this.hiddenId = hiddenId;
	}

	public String getDueDateId() {
		return dueDateId;
	}

	public void setDueDateId(String dueDateId) {
		this.dueDateId = dueDateId;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getAttachment() {
		return attachment;
	}

	public void setAttachment(String attachment) {
		this.attachment = attachment;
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
