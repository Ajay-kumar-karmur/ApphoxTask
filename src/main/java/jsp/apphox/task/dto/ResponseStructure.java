package jsp.apphox.task.dto;

public class ResponseStructure <t>{
	private Integer statusCode;
	private String message;
	private t data;
	public Integer getStatusCode() {
		return statusCode;
	}
	public void setStatusCode(Integer statusCode) {
		this.statusCode = statusCode;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public t getData() {
		return data;
	}
	public void setData(t data) {
		this.data = data;
	}
	
}
