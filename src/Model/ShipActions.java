package Model;

public interface ShipActions extends Targetable {
    // moves and ocupies a MapPoint if its vacant
    void move(MapPoint destination) throws ActionException;
    // Attacks a target on a MapPoint the ship can reach if the MapPoint is occupied
    void attack(MapPoint target) throws ActionException;
    // Defends itself for the next enemy hit, will probably last a couple of turns?
    void defend() throws ActionException;
    // Heals the ship that called the method depending on ship type
    void heal() throws ActionException;
    // Will return a number of parts back to the ships team base after it self-destructs
    int selfDestruct();
}
