package kotlin;

import kotlin.Result;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public abstract class Wja3o2vx62 {
    public static final Result.Failure HISPj7KHQ7(Throwable th) {
        C8255OooO0o0.OooOOO0(th, "exception");
        return new Result.Failure(th);
    }

    public static final void Wja3o2vx62(Object obj) {
        if (obj instanceof Result.Failure) {
            throw ((Result.Failure) obj).exception;
        }
    }
}
