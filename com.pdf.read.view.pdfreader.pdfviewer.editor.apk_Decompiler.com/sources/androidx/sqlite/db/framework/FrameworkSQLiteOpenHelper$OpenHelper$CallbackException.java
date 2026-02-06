package androidx.sqlite.db.framework;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class FrameworkSQLiteOpenHelper$OpenHelper$CallbackException extends RuntimeException {
    private final FrameworkSQLiteOpenHelper$OpenHelper$CallbackName callbackName;
    private final Throwable cause;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public FrameworkSQLiteOpenHelper$OpenHelper$CallbackException(FrameworkSQLiteOpenHelper$OpenHelper$CallbackName frameworkSQLiteOpenHelper$OpenHelper$CallbackName, Throwable th) {
        super(th);
        C8255OooO0o0.OooOOO0(frameworkSQLiteOpenHelper$OpenHelper$CallbackName, "callbackName");
        C8255OooO0o0.OooOOO0(th, "cause");
        this.callbackName = frameworkSQLiteOpenHelper$OpenHelper$CallbackName;
        this.cause = th;
    }

    public final FrameworkSQLiteOpenHelper$OpenHelper$CallbackName getCallbackName() {
        return this.callbackName;
    }

    public Throwable getCause() {
        return this.cause;
    }
}
