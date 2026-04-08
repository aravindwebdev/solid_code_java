package SRP;

public class Invoice {
    private double amount;

    public Invoice(double amount){
        this.amount = amount;
    }

    //Additional Functionality
    public void generateInvoice(){
        System.out.println("Invoice generated & printed for amount "+amount);
    }

//    //Bad code - Solution: Move to different class
//    //Saving invoice to database
//    public void saveInvoice(){
//        System.out.println("Saving Invoice to database");
//    }
//
//    //Sending notification
//    public void sendEmailNotification(){
//        System.out.println("Sending Email Notification");
//    }

}
