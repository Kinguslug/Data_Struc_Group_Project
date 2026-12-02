class ProductNode {
	double rating;
	String productId;
	String productName;
	ProductNode left, right;
	
	public ProductNode(double rating, String productId, String productName) {
		this.rating = rating;
		this.productId = productId;
		this.productName = productName;
		this.left = null;	
		this.right = null;
	}

	public String getProductName(){
		return this.productName;
	}
	
	public double getRating(){
		return this.rating;
	}
	
	public String toString() {
		return "Product{id=" + productId + ", name='" + productName + "'," + "rating=" + rating + "}";
	}
}
