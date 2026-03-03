class InvalidCommandException extends Exception {
    public InvalidCommandException(String message) {
        super(message);
    }
}

class ImpossibleMove extends Exception {
    public ImpossibleMove(String message) {
        super(message);
    }
}
