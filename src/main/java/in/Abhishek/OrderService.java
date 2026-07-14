package in.Abhishek;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class OrderService {
    @Autowired
    private  PaymentService paymentService;
//    public  OrderService(PaymentService paymentService){
//        this.paymentService=paymentService;
//    }
    public  void  PlacedOrder(){
        paymentService.pay();
        getOrderDetail();
        System.out.println("Order is Placed");
    }
    public  void  getOrderDetail(){
        System.out.println("Order Details");
    }
}
