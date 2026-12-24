package Model;

public abstract class Ship implements ShipActions{
    int health;
    int attack;
    int defence;
    int healAmount;
    String name;
    Base ownedBy;
    int EnergyCostPerMove;
    boolean moved;
}
