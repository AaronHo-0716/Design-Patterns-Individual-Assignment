public class ReportDistributor {
	private String data;

	public ReportDistributor(String data) {
		this.data = data;
	}

	public void distributeHTML() {
		System.out.println("<html><body>" + data + "</body></html>");
	}

	public void distributeJSON() {
		System.out.println("{ \"data\": \"" + data + "\" }");
	}
}

// Main execution
class Main {
	public static void main(String[] args) {
		ReportDistributor dist = new ReportDistributor("Monthly Sales");
		dist.distributeHTML();
		dist.distributeJSON();
	}
}
