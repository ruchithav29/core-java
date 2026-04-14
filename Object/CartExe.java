class CartExe
{
    public static void main(String[] args)
    {
        
        Cart cart1 = new Cart();
        cart1.cartId = 1;
        cart1.customerName = "Ravi";
        cart1.totalItems = 3;
        cart1.totalPrice = 2500;

        Cart cart2 = new Cart();
        cart2.cartId = 2;
        cart2.customerName = "Sneha";
        cart2.totalItems = 5;
        cart2.totalPrice = 4200;

        Cart cart3 = new Cart();
        cart3.cartId = 3;
        cart3.customerName = "Amit";
        cart3.totalItems = 2;
        cart3.totalPrice = 1500;

        Cart cart4 = new Cart();
        cart4.cartId = 4;
        cart4.customerName = "Pooja";
        cart4.totalItems = 4;
        cart4.totalPrice = 3200;

        Cart cart5 = new Cart();
        cart5.cartId = 5;
        cart5.customerName = "Kiran";
        cart5.totalItems = 6;
        cart5.totalPrice = 5500;
		
		Cart cart6 = new Cart();
		cart6.cartId = 6;
		cart6.customerName = "Arjun";
		cart6.totalItems = 2;
		cart6.totalPrice = 1800;

		Cart cart7 = new Cart();
		cart7.cartId = 7;
		cart7.customerName = "Meena";
		cart7.totalItems = 7;
		cart7.totalPrice = 6200;

		Cart cart8 = new Cart();
		cart8.cartId = 8;
		cart8.customerName = "Rahul";
		cart8.totalItems = 1;
		cart8.totalPrice = 900;

		Cart cart9 = new Cart();
		cart9.cartId = 9;
		cart9.customerName = "Divya";
		cart9.totalItems = 4;
		cart9.totalPrice = 3500;

		Cart cart10 = new Cart();
		cart10.cartId = 10;
		cart10.customerName = "Karthik";
		cart10.totalItems = 3;
		cart10.totalPrice = 2700;

		Cart cart11 = new Cart();
		cart11.cartId = 11;
		cart11.customerName = "Anjali";
		cart11.totalItems = 5;
		cart11.totalPrice = 4100;

		Cart cart12 = new Cart();
		cart12.cartId = 12;
		cart12.customerName = "Vikram";
		cart12.totalItems = 6;
		cart12.totalPrice = 5300;

		Cart cart13 = new Cart();
		cart13.cartId = 13;
		cart13.customerName = "Neha";
		cart13.totalItems = 2;
		cart13.totalPrice = 1600;

		Cart cart14 = new Cart();
		cart14.cartId = 14;
		cart14.customerName = "Rohan";
		cart14.totalItems = 8;
		cart14.totalPrice = 7200;

		Cart cart15 = new Cart();
		cart15.cartId = 15;
		cart15.customerName = "Snehal";
		cart15.totalItems = 3;
		cart15.totalPrice = 2900;

		Cart cart16 = new Cart();
		cart16.cartId = 16;
		cart16.customerName = "Manoj";
		cart16.totalItems = 4;
		cart16.totalPrice = 3300;

		Cart cart17 = new Cart();
		cart17.cartId = 17;
		cart17.customerName = "Priya";
		cart17.totalItems = 2;
		cart17.totalPrice = 1400;

		Cart cart18 = new Cart();
		cart18.cartId = 18;
		cart18.customerName = "Suresh";
		cart18.totalItems = 5;
		cart18.totalPrice = 4500;

		Cart cart19 = new Cart();
		cart19.cartId = 19;
		cart19.customerName = "Lakshmi";
		cart19.totalItems = 6;
		cart19.totalPrice = 5600;

		Cart cart20 = new Cart();
		cart20.cartId = 20;
		cart20.customerName = "Naveen";
		cart20.totalItems = 7;
		cart20.totalPrice = 6100;

        
        Order order1 = new Order();
        order1.orderId = 1;
        order1.orderStatus = "Delivered";
        order1.paymentMethod = "UPI";
        order1.deliveryType = "Standard";
        order1.deliveryDays = 3;

        Order order2 = new Order();
        order2.orderId = 2;
        order2.orderStatus = "Shipped";
        order2.paymentMethod = "Credit Card";
        order2.deliveryType = "Express";
        order2.deliveryDays = 1;

        Order order3 = new Order();
        order3.orderId = 3;
        order3.orderStatus = "Processing";
        order3.paymentMethod = "Debit Card";
        order3.deliveryType = "Standard";
        order3.deliveryDays = 4;

        Order order4 = new Order();
        order4.orderId = 4;
        order4.orderStatus = "Cancelled";
        order4.paymentMethod = "Cash on Delivery";
        order4.deliveryType = "Standard";
        order4.deliveryDays = 0;

        Order order5 = new Order();
        order5.orderId = 5;
        order5.orderStatus = "Delivered";
        order5.paymentMethod = "UPI";
        order5.deliveryType = "Same Day";
        order5.deliveryDays = 0;
		
		Order order6 = new Order();
		order6.orderId = 6;
		order6.orderStatus = "Shipped";
		order6.paymentMethod = "UPI";
		order6.deliveryType = "Express";
		order6.deliveryDays = 2;

		Order order7 = new Order();
		order7.orderId = 7;
		order7.orderStatus = "Delivered";
		order7.paymentMethod = "Debit Card";
		order7.deliveryType = "Standard";
		order7.deliveryDays = 3;

		Order order8 = new Order();
		order8.orderId = 8;
		order8.orderStatus = "Processing";
		order8.paymentMethod = "Credit Card";
		order8.deliveryType = "Standard";
		order8.deliveryDays = 4;

		Order order9 = new Order();
		order9.orderId = 9;
		order9.orderStatus = "Cancelled";
		order9.paymentMethod = "UPI";
		order9.deliveryType = "Standard";
		order9.deliveryDays = 0;

		Order order10 = new Order();
		order10.orderId = 10;
		order10.orderStatus = "Delivered";
		order10.paymentMethod = "Cash on Delivery";
		order10.deliveryType = "Same Day";
		order10.deliveryDays = 0;

		Order order11 = new Order();
		order11.orderId = 11;
		order11.orderStatus = "Shipped";
		order11.paymentMethod = "UPI";
		order11.deliveryType = "Express";
		order11.deliveryDays = 1;

		Order order12 = new Order();
		order12.orderId = 12;
		order12.orderStatus = "Processing";
		order12.paymentMethod = "Debit Card";
		order12.deliveryType = "Standard";
		order12.deliveryDays = 5;

		Order order13 = new Order();
		order13.orderId = 13;
		order13.orderStatus = "Delivered";
		order13.paymentMethod = "Credit Card";
		order13.deliveryType = "Standard";
		order13.deliveryDays = 3;

		Order order14 = new Order();
		order14.orderId = 14;
		order14.orderStatus = "Shipped";
		order14.paymentMethod = "UPI";
		order14.deliveryType = "Express";
		order14.deliveryDays = 2;

		Order order15 = new Order();
		order15.orderId = 15;
		order15.orderStatus = "Delivered";
		order15.paymentMethod = "UPI";
		order15.deliveryType = "Same Day";
		order15.deliveryDays = 0;

		Order order16 = new Order();
		order16.orderId = 16;
		order16.orderStatus = "Processing";
		order16.paymentMethod = "Debit Card";
		order16.deliveryType = "Standard";
		order16.deliveryDays = 4;

		Order order17 = new Order();
		order17.orderId = 17;
		order17.orderStatus = "Cancelled";
		order17.paymentMethod = "Credit Card";
		order17.deliveryType = "Standard";
		order17.deliveryDays = 0;

		Order order18 = new Order();
		order18.orderId = 18;
		order18.orderStatus = "Delivered";
		order18.paymentMethod = "UPI";
		order18.deliveryType = "Express";
		order18.deliveryDays = 2;

		Order order19 = new Order();
		order19.orderId = 19;
		order19.orderStatus = "Shipped";
		order19.paymentMethod = "Cash on Delivery";
		order19.deliveryType = "Standard";
		order19.deliveryDays = 3;

		Order order20 = new Order();
		order20.orderId = 20;
		order20.orderStatus = "Delivered";
		order20.paymentMethod = "UPI";
		order20.deliveryType = "Standard";
		order20.deliveryDays = 3;
        
        cart1.order = order1;
        cart1.getCartDetails();

        cart2.order = order2;
        cart2.getCartDetails();

        cart3.order = order3;
        cart3.getCartDetails();

        cart4.order = order4;
        cart4.getCartDetails();

        cart5.order = order5;
        cart5.getCartDetails();
		
		cart6.order = order6;
		cart6.getCartDetails();

		cart7.order = order7;
		cart7.getCartDetails();

		cart8.order = order8;
		cart8.getCartDetails();

		cart9.order = order9;
		cart9.getCartDetails();

		cart10.order = order10;
		cart10.getCartDetails();

		cart11.order = order11;
		cart11.getCartDetails();

		cart12.order = order12;
		cart12.getCartDetails();

		cart13.order = order13;
		cart13.getCartDetails();

		cart14.order = order14;
		cart14.getCartDetails();

		cart15.order = order15;
		cart15.getCartDetails();

		cart16.order = order16;
		cart16.getCartDetails();

		cart17.order = order17;
		cart17.getCartDetails();

		cart18.order = order18;
		cart18.getCartDetails();

		cart19.order = order19;
		cart19.getCartDetails();

		cart20.order = order20;
		cart20.getCartDetails();
    }
}