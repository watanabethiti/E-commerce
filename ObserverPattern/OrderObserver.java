package ObserverPattern;
import DataModels.*;

/**
 * Concrete Observer: สำหรับผู้สังเกตการณ์
 */
public interface OrderObserver {
    void update(Order order);
}
