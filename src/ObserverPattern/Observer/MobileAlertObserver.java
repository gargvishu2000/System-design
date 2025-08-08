package ObserverPattern.Observer;

import ObserverPattern.Observable.StockObservable;

public class MobileAlertObserver  implements NotificationAlertObserver{
    String userName;
    StockObservable observable;

    public MobileAlertObserver(String userName,StockObservable observable) {
        this.observable = observable;
        this.userName = userName;
    }
    @Override
    public void update() {
        sendMessageOnMobile(userName, "Product is in stock hurry up!");
    }
    private void sendMessageOnMobile(String userName,String msg){
        System.out.println("msg sent to: "+ userName);
    }
}
