package oOOO0O0O.o00o0oOO;

import android.content.Context;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.utils.futures.Wja3o2vx62;
import java.util.UUID;
import oOOO0O0O.OooOOoo.OooO0O0;
import oOOO0O0O.o00o0Oo0.C2830OooO0oo;
import oOOO0O0O.o00o0Oo0.C2843OyIbF7L6XB;
import oOOO0O0O.o00o0Oo0.C2845SJowARcXwM;
import oOOO0O0O.o00o0oO.C2898OooO0o;
import oOOO0O0O.o00o0oO0.C2912HISPj7KHQ7;
import oOOO0O0O.o00o0oo0.C2950HISPj7KHQ7;

/* renamed from: oOOO0O0O.o00o0oOO.OooOOO0  reason: case insensitive filesystem */
public final class C2931OooOOO0 implements C2843OyIbF7L6XB {
    private static final String TAG = C2830OooO0oo.OyIbF7L6XB("WMFgUpdater");
    public final C2912HISPj7KHQ7 HISPj7KHQ7;
    public final C2898OooO0o Wja3o2vx62;
    private final C2950HISPj7KHQ7 mTaskExecutor;

    public C2931OooOOO0(WorkDatabase workDatabase, C2912HISPj7KHQ7 hISPj7KHQ7, C2950HISPj7KHQ7 hISPj7KHQ72) {
        this.HISPj7KHQ7 = hISPj7KHQ7;
        this.mTaskExecutor = hISPj7KHQ72;
        this.Wja3o2vx62 = workDatabase.OooOoo0();
    }

    /* JADX WARNING: type inference failed for: r7v0, types: [androidx.work.impl.utils.futures.Wja3o2vx62, java.lang.Object] */
    public final Wja3o2vx62 HISPj7KHQ7(Context context, UUID uuid, C2845SJowARcXwM sJowARcXwM) {
        ? obj = new Object();
        this.mTaskExecutor.HISPj7KHQ7(new OooO0O0(this, obj, uuid, sJowARcXwM, context, 1));
        return obj;
    }
}
