package bai4;

public class LabResult {
	private int patientId;
	private String testName;
	private double resultValue;

	public LabResult() {
	}

	public LabResult(int patientId, String testName, double resultValue) {
		this.patientId = patientId;
		this.testName = testName;
		this.resultValue = resultValue;
	}

	public int getPatientId() {
		return patientId;
	}

	public void setPatientId(int patientId) {
		this.patientId = patientId;
	}

	public String getTestName() {
		return testName;
	}

	public void setTestName(String testName) {
		this.testName = testName;
	}

	public double getResultValue() {
		return resultValue;
	}

	public void setResultValue(double resultValue) {
		this.resultValue = resultValue;
	}
}
