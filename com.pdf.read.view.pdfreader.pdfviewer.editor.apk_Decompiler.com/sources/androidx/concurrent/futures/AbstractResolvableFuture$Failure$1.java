package androidx.concurrent.futures;

class AbstractResolvableFuture$Failure$1 extends Throwable {
    public AbstractResolvableFuture$Failure$1(String str) {
        super(str);
    }

    public synchronized Throwable fillInStackTrace() {
        return this;
    }
}
