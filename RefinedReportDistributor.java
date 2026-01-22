// Strategy Pattern
interface ReportStrategy {
	void format(String data);
}

// Strategy for HTML
class HTMLStrategy implements ReportStrategy {
	public void format(String data) {
		System.out.println("<html><body>" + data + "</body></html>");
	}
}

// Strategy for JSON
class JSONStrategy implements ReportStrategy {
	public void format(String data) {
		System.out.println("{ \"data\": \"" + data + "\" }");
	}
}

// Factory Pattern
class StrategyFactory {
	public static ReportStrategy getStrategy(String type) {
		if (type.equalsIgnoreCase("HTML")) {
			return new HTMLStrategy();
		} else if (type.equalsIgnoreCase("JSON")) {
			return new JSONStrategy();
		}
		throw new IllegalArgumentException("Unknown format");
	}
}

class RefinedReportDistributor {
	private ReportStrategy strategy;

	public void setStrategy(ReportStrategy strategy) {
		this.strategy = strategy;
	}

	public void distribute(String data) {
		if (strategy == null) {
			System.out.println("No strategy set!");
			return;
		}
		strategy.format(data);
	}
}

class MainRefined {
	public static void main(String[] args) {
		ReportDistributor distributor = new ReportDistributor();

		ReportStrategy html = StrategyFactory.getStrategy("HTML");

		distributor.setStrategy(html);
		distributor.distribute("Monthly Sales");

		distributor.setStrategy(StrategyFactory.getStrategy("JSON"));
		distributor.distribute("Monthly Sales");
	}
}
