package oOOO0O0O.o00o0OoO;

import androidx.work.impl.model.WorkSpec;
import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.OooOO0o.R7N8DF4OVS;
import oOOO0O0O.o00o0Oo.C2818eyd3OXAZgV;
import oOOO0O0O.o00o0Oo0.C2830OooO0oo;
import oOOO0O0O.o00o0Oo0.C2837OooOOOo;

/* renamed from: oOOO0O0O.o00o0OoO.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C2849HISPj7KHQ7 {
    public static final String Wja3o2vx62 = C2830OooO0oo.OyIbF7L6XB("DelayedWorkTracker");
    public final C2850Wja3o2vx62 HISPj7KHQ7;
    private final C2837OooOOOo mRunnableScheduler;
    private final Map<String, Runnable> mRunnables = new HashMap();

    public C2849HISPj7KHQ7(C2850Wja3o2vx62 wja3o2vx62, C2818eyd3OXAZgV eyd3oxazgv) {
        this.HISPj7KHQ7 = wja3o2vx62;
        this.mRunnableScheduler = eyd3oxazgv;
    }

    public final void HISPj7KHQ7(WorkSpec workSpec) {
        Map<String, Runnable> map = this.mRunnables;
        String str = workSpec.HISPj7KHQ7;
        Runnable remove = map.remove(str);
        if (remove != null) {
            ((C2818eyd3OXAZgV) this.mRunnableScheduler).HISPj7KHQ7(remove);
        }
        R7N8DF4OVS r7n8df4ovs = new R7N8DF4OVS(this, 9, workSpec, false);
        this.mRunnables.put(str, r7n8df4ovs);
        long currentTimeMillis = System.currentTimeMillis();
        ((C2818eyd3OXAZgV) this.mRunnableScheduler).Wja3o2vx62(r7n8df4ovs, workSpec.HISPj7KHQ7() - currentTimeMillis);
    }

    public final void Wja3o2vx62(String str) {
        Runnable remove = this.mRunnables.remove(str);
        if (remove != null) {
            ((C2818eyd3OXAZgV) this.mRunnableScheduler).HISPj7KHQ7(remove);
        }
    }
}
