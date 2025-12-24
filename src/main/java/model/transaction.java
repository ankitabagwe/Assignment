package model;

public class transaction {
	 private String id;
	    private double amount;
	    private String description;
		public String getId() {
			return id;
		}
		public void setId(String id) {
			this.id = id;
		}
		public double getAmount() {
			return amount;
		}
		public void setAmount(double amount) {
			this.amount = amount;
		}
		public String getDescription() {
			return description;
		}
		public void setDescription(String description) {
			this.description = description;
		}
		@Override
		public String toString() {
			return "transaction [id=" + id + ", amount=" + amount + ", description=" + description + "]";
		}
		public transaction(String id, double amount, String description) {
			super();
			this.id = id;
			this.amount = amount;
			this.description = description;
		}
		public transaction() {
			super();
			// TODO Auto-generated constructor stub
		}
	    
	    
}
