package Model;

// This exception gets thrown when actions cant be performed cause of different circumstances,
// like when a ship type cant perform a certain action
// Ex: kamikaze can't attack defend or heal, only self-destruct
public class ActionException extends RuntimeException {
    public ActionException(String message) {
        super(message);
    }
}
