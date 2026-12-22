package Model;

public class MapPoint {
    int x;
    int y;
    boolean occupied;
    Targetable target;

    public MapPoint(int x, int y, boolean occupied, Targetable target){
        this.x = x;
        this.y = y;
        this.occupied = occupied;
        if(occupied) this.target = target;
    }

    public MapPoint(int x, int y){
        this(x, y, false, null);
    }

    public MapPoint(){
        this(0, 0);
    }


    int getX(){
        return x;
    }

    int getY(){
        return y;
    }

    boolean getStatus(){
        return occupied;
    }

    // Returns a copy of the targetable object that is currently occupying the Map Point does not release the point.
    // Throws a OccupancyException if the Map Point isn't occupied
    Targetable getTarget() throws OccupancyException{
        if(occupied) return target.clone();
        else throw new OccupancyException("This Map Point isn't Occupied");
    }

    // Returns the actual Targetable object that os occupying the Map Point and releases the point by setting the occupied flag to false and the reference to the object to null
    // Throws a OccupancyException if the Map Point isn't occupied
    Targetable release() throws OccupancyException{
        Targetable target = getTarget();
        occupied = false;
        this.target = null;
        return target;
    }

    // Saves the reference tot the Targetable object on the current Map Point and sets the occupied flag to true
    // Throws a OccupancyException if the Map Point is occupied
    void occupy(Targetable target) throws OccupancyException{
        if(occupied) throw new OccupancyException("This Map Point is already occupied");
        occupied = true;
        this.target = target;
    }


}
