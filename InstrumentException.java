package java_src;

public class InstrumentException extends Exception {
    public InstrumentException(String message) {
        super(message);
    }
}

class InstrumentNotFoundException extends InstrumentException {
    public InstrumentNotFoundException(String message) {
        super(message);
    }
}

class DuplicateInstrumentException extends InstrumentException {
    public DuplicateInstrumentException(String message) {
        super(message);
    }
}

class InvalidInputException extends InstrumentException {
    public InvalidInputException(String message) {
        super(message);
    }
}
