package nirmalya.aatithya.restmodule.api.model;

import java.io.IOException;

import org.springframework.web.multipart.MultipartFile;

import com.fasterxml.jackson.databind.ObjectMapper;

public class APIAdminModel {

	private String title;
	private String subTitle;
	private String country;
	private String state;
	private String district;
	private String city;
	private String fromDate;
	private String toDate;
	private String status;
	private String vdoURL;
	private MultipartFile multipleFile;
	private String docType;
	private String docName;
	private String fileName;
	private String extension;
	private String fileType;
	private String admId;
	private String unqId;
	private byte[] bytes;
	private String type;
	
	
	private String liveId;
	private String videoDetails;
	private String videoTiming;
	private String livevdoUrl;
	private String islive;
	private String frmtime;
	private String totime;
	
	
	
	public APIAdminModel() {
		super();
		// TODO Auto-generated constructor stub
	}

	public APIAdminModel(Object title, Object subTitle, Object vdoURL, Object fileName, Object unqId) {
		super();
		this.title = (String) title;
		this.subTitle = (String) subTitle;
		this.vdoURL = (String) vdoURL;
		this.fileName = (String) fileName;
		this.unqId = (String) unqId;
	}
	
	

	public APIAdminModel(Object liveId, Object videoDetails, Object videoTiming, Object livevdoUrl, Object islive,Object frmtime,Object totime) {
		super();
		this.liveId = (String) liveId;
		this.videoDetails = (String) videoDetails;
		this.videoTiming = (String) videoTiming;
		this.livevdoUrl = (String) livevdoUrl;
		this.islive = (String) islive;
		this.frmtime = (String) frmtime;
		this.totime = (String) totime;
	}

	public String getFrmtime() {
		return frmtime;
	}

	public void setFrmtime(String frmtime) {
		this.frmtime = frmtime;
	}

	public String getTotime() {
		return totime;
	}

	public void setTotime(String totime) {
		this.totime = totime;
	}

	public String getUnqId() {
		return unqId;
	}

	public void setUnqId(String unqId) {
		this.unqId = unqId;
	}

	public String getVdoURL() {
		return vdoURL;
	}

	public void setVdoURL(String vdoURL) {
		this.vdoURL = vdoURL;
	}

	public String getFileType() {
		return fileType;
	}

	public void setFileType(String fileType) {
		this.fileType = fileType;
	}

	public String getAdmId() {
		return admId;
	}

	public void setAdmId(String admId) {
		this.admId = admId;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getSubTitle() {
		return subTitle;
	}

	public void setSubTitle(String subTitle) {
		this.subTitle = subTitle;
	}

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public String getDistrict() {
		return district;
	}

	public void setDistrict(String district) {
		this.district = district;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getFromDate() {
		return fromDate;
	}

	public void setFromDate(String fromDate) {
		this.fromDate = fromDate;
	}

	public String getToDate() {
		return toDate;
	}

	public void setToDate(String toDate) {
		this.toDate = toDate;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public MultipartFile getMultipleFile() {
		return multipleFile;
	}

	public void setMultipleFile(MultipartFile multipleFile) {
		this.multipleFile = multipleFile;
	}

	public String getDocType() {
		return docType;
	}

	public void setDocType(String docType) {
		this.docType = docType;
	}

	public String getDocName() {
		return docName;
	}

	public void setDocName(String docName) {
		this.docName = docName;
	}

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public String getExtension() {
		return extension;
	}

	public void setExtension(String extension) {
		this.extension = extension;
	}

	public byte[] getBytes() {
		return bytes;
	}

	public void setBytes(byte[] bytes) {
		this.bytes = bytes;
	}

	
	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getLiveId() {
		return liveId;
	}

	public void setLiveId(String liveId) {
		this.liveId = liveId;
	}

	public String getVideoDetails() {
		return videoDetails;
	}

	public void setVideoDetails(String videoDetails) {
		this.videoDetails = videoDetails;
	}

	public String getVideoTiming() {
		return videoTiming;
	}

	public void setVideoTiming(String videoTiming) {
		this.videoTiming = videoTiming;
	}

	public String getLivevdoUrl() {
		return livevdoUrl;
	}

	public void setLivevdoUrl(String livevdoUrl) {
		this.livevdoUrl = livevdoUrl;
	}

	public String getIslive() {
		return islive;
	}

	public void setIslive(String islive) {
		this.islive = islive;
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
