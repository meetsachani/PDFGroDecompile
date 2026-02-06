package zendesk.support.request;

import java.io.Serializable;
import zendesk.a.o;

class StateError implements Serializable {
    private final String message;
    private final ErrorType state;

    public enum ErrorType {
        InitialGetComments,
        InputFormSubmission,
        NoAccess,
        NoError
    }

    public StateError() {
        this(ErrorType.NoError, "=)");
    }

    public static StateError fromState(o oVar) {
        StateError stateError = (StateError) oVar.b(StateError.class);
        return stateError != null ? stateError : new StateError();
    }

    public String getMessage() {
        return this.message;
    }

    public ErrorType getState() {
        return this.state;
    }

    public StateError(ErrorType errorType, String str) {
        this.state = errorType;
        this.message = str;
    }
}
