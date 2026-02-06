package oOOO0O0O.oO0ooO0O;

import kotlin.Result;
import kotlin.Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;

/* renamed from: oOOO0O0O.oO0ooO0O.R7N8DF4OVS  reason: case insensitive filesystem */
public abstract class C8744R7N8DF4OVS {
    /* access modifiers changed from: private */
    public static final int MAX_CHARS_IN_POOL;

    static {
        Object obj;
        try {
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            C8255OooO0o0.OooOO0o(property, "getProperty(...)");
            obj = Result.m4391constructorimpl(C8337OooOOo0.o0ooOoO(property));
        } catch (Throwable th) {
            obj = Result.m4391constructorimpl(Wja3o2vx62.HISPj7KHQ7(th));
        }
        if (Result.m4397isFailureimpl(obj)) {
            obj = null;
        }
        Integer num = (Integer) obj;
        MAX_CHARS_IN_POOL = num != null ? num.intValue() : 2097152;
    }
}
