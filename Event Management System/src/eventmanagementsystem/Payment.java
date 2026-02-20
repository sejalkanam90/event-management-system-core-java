package eventmanagementsystem;

public class Payment {

	private final String paymentId;
	private final boolean success;

	public Payment(String paymentId, boolean success) {
		this.paymentId = paymentId;
		this.success = success;
	}

	public String getPaymentId() {
		return paymentId;
	}

	public boolean isSuccess() {
		return success;
	}
}
