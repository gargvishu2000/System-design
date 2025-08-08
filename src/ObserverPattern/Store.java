package ObserverPattern;

import ObserverPattern.Observable.IphoneObservaleImp;
import ObserverPattern.Observable.StockObservable;
import ObserverPattern.Observer.EmailAlertObserver;
import ObserverPattern.Observer.MobileAlertObserver;
import ObserverPattern.Observer.NotificationAlertObserver;

public class Store {
    public static void main(String[] args) {
        StockObservable iphoneStockObservable= new IphoneObservaleImp();

        NotificationAlertObserver observer1= new EmailAlertObserver("xyz_email.com", iphoneStockObservable);
        NotificationAlertObserver observer2= new EmailAlertObserver("yz_email.com", iphoneStockObservable);
        NotificationAlertObserver observer3=new MobileAlertObserver("user1", iphoneStockObservable);

        iphoneStockObservable.add(observer1);
        iphoneStockObservable.add(observer2);
        iphoneStockObservable.add(observer3);

        iphoneStockObservable.setCount(10);
    }
}
