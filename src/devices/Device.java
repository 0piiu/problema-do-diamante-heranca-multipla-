package devices;

public abstract class Device {

	private Integer serialNumber;
	
	public Device() {
		
	}
	
	public Device(int serialNumber) {
		this.serialNumber = serialNumber;
	}

	public Integer getSerialNumber() {
		return serialNumber;
	}

	public void setSerialNumber(Integer serialNumber) {
		this.serialNumber = serialNumber;
	}
	
	public abstract void processDoc(String doc);
	   
}
