package oOOO0O0O.o00oO0o;

import kotlin.Result;
import kotlin.Wja3o2vx62;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0oOoO0.C8347OooO0O0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

/* renamed from: oOOO0O0O.o00oO0o.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C2995BsUTWEAMAI {
    private final C9872eyd3OXAZgV<Object> continuation;
    private final Function1<Long, Object> onFrame;

    public C2995BsUTWEAMAI(Function1 function1, C8347OooO0O0 oooO0O0) {
        this.onFrame = function1;
        this.continuation = oooO0O0;
    }

    public final C9872eyd3OXAZgV HISPj7KHQ7() {
        return this.continuation;
    }

    public final void Wja3o2vx62(long j) {
        Object obj;
        C9872eyd3OXAZgV<Object> eyd3oxazgv = this.continuation;
        try {
            obj = Result.m4391constructorimpl(this.onFrame.invoke(Long.valueOf(j)));
        } catch (Throwable th) {
            obj = Result.m4391constructorimpl(Wja3o2vx62.HISPj7KHQ7(th));
        }
        eyd3oxazgv.resumeWith(obj);
    }
}
