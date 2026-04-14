class Order
{
    int orderId;
    String orderStatus;
    String paymentMethod;
    String deliveryType;
    int deliveryDays;

    public void getOrderDetails()
    {
        System.out.println("\nOrder Details....");
        System.out.println("Order Id : " + orderId);
        System.out.println("Order Status : " + orderStatus);
        System.out.println("Payment Method : " + paymentMethod);
        System.out.println("Delivery Type : " + deliveryType);
        System.out.println("Delivery Days : " + deliveryDays);
    }
}