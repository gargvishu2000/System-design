package ObserverPattern.Observer;

import ObserverPattern.Observable.StockObservable;

public class EmailAlertObserver implements NotificationAlertObserver{

    String EmailId;
    StockObservable observable;

    public EmailAlertObserver(String EmailId, StockObservable observable){
        this.observable = observable;
        this.EmailId = EmailId;
    }

    @Override
    public void update() {
        sendMail(EmailId, "Product is in stock hurry up!");
    }
    private void sendMail(String EmailId, String msg){
        System.out.println("mail sent to: "+ EmailId);
    }
}
