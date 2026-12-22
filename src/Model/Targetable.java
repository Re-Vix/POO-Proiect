package Model;

import java.util.Map;

public interface Targetable {
    // Will implement the calculation and management of the damaging of targetable objects
    void takeDamage(int damage);
    // Forces implementation of action preformed on destruction of a targetable object
    void getDestroyed();
    // will return the current data of targetable objects in a key : value format
    Map<String, Object> getData();
    // will create and return a clone of a targetable object
    Targetable clone();
}
