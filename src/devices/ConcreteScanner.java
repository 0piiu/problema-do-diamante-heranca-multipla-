package devices;

public class ConcreteScanner extends Device implements Scanner {


	public ConcreteScanner(int serialNumber) {
		super(serialNumber);
	}

	@Override
	public String scan() {
		return "Scanned content";
	}
	
	@Override
	public void processDoc(String doc) {

	}
}
