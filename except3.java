public class except3 {
    public static void main(String[] args) {
        int totalamount = 5000;
        int qty = 0;
        try {
            System.out.println("Order process started");
        try {
            int priceperitem = totalamount/qty;
             System.out.println("price for item:" + priceperitem);
            }
            catch(ArithmeticException e ){
               System.out.println("Error : qty cannot be zero");
            }
            System.out.println("Order details checked");
            int[] orderIds = {101,102,103};
            System.out.println("orderId:" + orderIds[5]);
        }
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Erroe : unable to process the order");
        }
        System.out.println("Program completed");
    }
}
         
        
         
