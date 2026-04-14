class Ecommerce
{
	Product productList[] = new Product[15];
	int index;

	public boolean addProduct(Product product){
		boolean isAdded = false;

		boolean isProductIdValid = false;
		boolean isProductNameValid = false;
		boolean isCategoryValid = false;
		boolean isPriceValid = false;
		boolean isQuantityValid = false;
		boolean isBrandValid = false;

		if(product.productId > 0){
			isProductIdValid = true;
		}else System.out.println("Product ID is not valid");

		if(product.productName != null && !product.productName.isEmpty()){
			isProductNameValid = true;
		}else System.out.println("Product name is not valid");

		if(product.category != null && !product.category.isEmpty()){
			isCategoryValid = true;
		}else System.out.println("Category is not valid");

		if(product.price > 0){
			isPriceValid = true;
		}else System.out.println("Price is not valid");

		if(product.quantity > 0){
			isQuantityValid = true;
		}else System.out.println("Quantity is not valid");

		if(product.brand != null && !product.brand.isEmpty()){
			isBrandValid = true;
		}else System.out.println("Brand is not valid");

		if(isProductIdValid && isProductNameValid && isCategoryValid 
			&& isPriceValid && isQuantityValid && isBrandValid){
			
			productList[index++] = product;
			isAdded = true;
		}

		return isAdded;
	}

	public void getProducts(){
		for(Product anyThing : productList){
			if(anyThing != null){
				System.out.println(anyThing.productId);
				System.out.println(anyThing.productName);
				System.out.println(anyThing.category);
				System.out.println(anyThing.price);
				System.out.println(anyThing.quantity);
				System.out.println(anyThing.brand);
				System.out.println("*********************\n");
			}
		}
	}
}