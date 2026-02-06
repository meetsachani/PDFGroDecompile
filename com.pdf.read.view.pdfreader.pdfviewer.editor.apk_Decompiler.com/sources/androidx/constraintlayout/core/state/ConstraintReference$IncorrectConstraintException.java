package androidx.constraintlayout.core.state;

import java.util.ArrayList;

class ConstraintReference$IncorrectConstraintException extends Exception {
    private final ArrayList<String> mErrors;

    public ConstraintReference$IncorrectConstraintException(ArrayList<String> arrayList) {
        this.mErrors = arrayList;
    }

    public ArrayList<String> getErrors() {
        return this.mErrors;
    }

    public String getMessage() {
        return toString();
    }

    public String toString() {
        return "IncorrectConstraintException: " + this.mErrors.toString();
    }
}
