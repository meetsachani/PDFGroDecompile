package io.reactivex.rxjava3.internal.util;

final class ExceptionHelper$Termination extends Throwable {
    private static final long serialVersionUID = -4649703670690200604L;

    public ExceptionHelper$Termination() {
        super("No further exceptions");
    }

    public Throwable fillInStackTrace() {
        return this;
    }
}
