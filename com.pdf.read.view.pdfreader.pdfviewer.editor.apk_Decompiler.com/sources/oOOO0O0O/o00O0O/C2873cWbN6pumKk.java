package oOOO0O0O.o00o0o;

import android.content.Context;
import com.facebook.HISPj7KHQ7;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Unit;
import oOOO0O0O.o00o0Oo0.C2830OooO0oo;
import oOOO0O0O.o00o0o0o.C2889eyd3OXAZgV;
import oOOO0O0O.o00o0oo0.C2950HISPj7KHQ7;
import oOOO0O0O.o00o0oo0.C2951Wja3o2vx62;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00o0o.cWbN6pumKk  reason: case insensitive filesystem */
public abstract class C2873cWbN6pumKk {
    private final Context appContext;
    private Object currentState;
    private final LinkedHashSet<C2889eyd3OXAZgV> listeners = new LinkedHashSet<>();
    private final Object lock = new Object();
    private final C2950HISPj7KHQ7 taskExecutor;

    public C2873cWbN6pumKk(Context context, C2951Wja3o2vx62 wja3o2vx62) {
        this.taskExecutor = wja3o2vx62;
        Context applicationContext = context.getApplicationContext();
        C8255OooO0o0.OooOO0o(applicationContext, "context.applicationContext");
        this.appContext = applicationContext;
    }

    public static void HISPj7KHQ7(List list, C2873cWbN6pumKk cwbn6pumkk) {
        C8255OooO0o0.OooOOO0(list, "$listenersList");
        C8255OooO0o0.OooOOO0(cwbn6pumkk, "this$0");
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            ((C2889eyd3OXAZgV) it2.next()).DxDJysLV5r(cwbn6pumkk.currentState);
        }
    }

    public final void BsUTWEAMAI(C2889eyd3OXAZgV eyd3oxazgv) {
        C8255OooO0o0.OooOOO0(eyd3oxazgv, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        synchronized (this.lock) {
            try {
                if (this.listeners.remove(eyd3oxazgv) && this.listeners.isEmpty()) {
                    SJowARcXwM();
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract Object DxDJysLV5r();

    public final void R7N8DF4OVS(Object obj) {
        synchronized (this.lock) {
            Object obj2 = this.currentState;
            if (obj2 == null || !obj2.equals(obj)) {
                this.currentState = obj;
                ((C2951Wja3o2vx62) this.taskExecutor).Wja3o2vx62().execute(new HISPj7KHQ7(26, OooOO0.o0000oo0(this.listeners), this));
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    public abstract void SJowARcXwM();

    public final void Wja3o2vx62(C2889eyd3OXAZgV eyd3oxazgv) {
        C8255OooO0o0.OooOOO0(eyd3oxazgv, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        synchronized (this.lock) {
            try {
                if (this.listeners.add(eyd3oxazgv)) {
                    if (this.listeners.size() == 1) {
                        this.currentState = DxDJysLV5r();
                        C2830OooO0oo BsUTWEAMAI = C2830OooO0oo.BsUTWEAMAI();
                        String HISPj7KHQ7 = C2871SJowARcXwM.TAG;
                        BsUTWEAMAI.HISPj7KHQ7(HISPj7KHQ7, getClass().getSimpleName() + ": initial state = " + this.currentState);
                        cWbN6pumKk();
                    }
                    eyd3oxazgv.DxDJysLV5r(this.currentState);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract void cWbN6pumKk();

    public final Context eyd3OXAZgV() {
        return this.appContext;
    }
}
