package oOOO0O0O.o00o0oOO;

import android.content.Context;
import android.os.Build;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.utils.futures.Wja3o2vx62;
import com.facebook.HISPj7KHQ7;
import oOOO0O0O.OooOO0o.R7N8DF4OVS;
import oOOO0O0O.o00o0Oo0.C2827OooO0o;
import oOOO0O0O.o00o0Oo0.C2830OooO0oo;
import oOOO0O0O.o00o0Oo0.C2843OyIbF7L6XB;
import oOOO0O0O.o00o0oo0.C2950HISPj7KHQ7;
import oOOO0O0O.o00o0oo0.C2951Wja3o2vx62;

/* renamed from: oOOO0O0O.o00o0oOO.OooOO0o  reason: case insensitive filesystem */
public final class C2929OooOO0o implements Runnable {
    public static final String o0000OoO = C2830OooO0oo.OyIbF7L6XB("WorkForegroundRunnable");
    public final Context o0000OO;
    public final Wja3o2vx62 o0000OO0 = new Object();
    public final WorkSpec o0000OOO;
    public final C2827OooO0o o0000OOo;
    public final C2950HISPj7KHQ7 o0000Oo;
    public final C2843OyIbF7L6XB o0000Oo0;

    /* JADX WARNING: type inference failed for: r0v0, types: [androidx.work.impl.utils.futures.Wja3o2vx62, java.lang.Object] */
    public C2929OooOO0o(Context context, WorkSpec workSpec, C2827OooO0o oooO0o, C2843OyIbF7L6XB oyIbF7L6XB, C2950HISPj7KHQ7 hISPj7KHQ7) {
        this.o0000OO = context;
        this.o0000OOO = workSpec;
        this.o0000OOo = oooO0o;
        this.o0000Oo0 = oyIbF7L6XB;
        this.o0000Oo = hISPj7KHQ7;
    }

    /* JADX WARNING: type inference failed for: r0v4, types: [java.lang.Object, oOOO0O0O.o00o0oOo.cWbN6pumKk] */
    public final void run() {
        if (!this.o0000OOO.OooO0oo || Build.VERSION.SDK_INT >= 31) {
            this.o0000OO0.OooO00o((Object) null);
            return;
        }
        ? obj = new Object();
        C2950HISPj7KHQ7 hISPj7KHQ7 = this.o0000Oo;
        ((C2951Wja3o2vx62) hISPj7KHQ7).Wja3o2vx62().execute(new HISPj7KHQ7(27, this, obj));
        obj.addListener(new R7N8DF4OVS(this, 12, obj, false), ((C2951Wja3o2vx62) hISPj7KHQ7).Wja3o2vx62());
    }
}
