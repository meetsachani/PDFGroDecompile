package oOOO0O0O.oO0oOoO;

import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import kotlin.Result;
import kotlin.Wja3o2vx62;
import kotlinx.coroutines.android.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO0oOoO.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C8341HISPj7KHQ7 {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static final long MAX_DELAY = 4611686018427387903L;
    @Nullable
    private static volatile Choreographer choreographer;

    static {
        Object obj;
        try {
            obj = Result.m4391constructorimpl(new HISPj7KHQ7(HISPj7KHQ7(Looper.getMainLooper())));
        } catch (Throwable th) {
            obj = Result.m4391constructorimpl(Wja3o2vx62.HISPj7KHQ7(th));
        }
        if (Result.m4397isFailureimpl(obj)) {
            obj = null;
        }
        HISPj7KHQ7 hISPj7KHQ7 = (HISPj7KHQ7) obj;
    }

    public static final Handler HISPj7KHQ7(Looper looper) {
        Object invoke = Handler.class.getDeclaredMethod("createAsync", new Class[]{Looper.class}).invoke((Object) null, new Object[]{looper});
        C8255OooO0o0.OooOO0O(invoke, "null cannot be cast to non-null type android.os.Handler");
        return (Handler) invoke;
    }
}
