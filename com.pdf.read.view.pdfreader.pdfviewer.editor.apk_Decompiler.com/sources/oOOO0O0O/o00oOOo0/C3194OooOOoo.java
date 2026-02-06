package oOOO0O0O.o00oOoo0;

import android.os.Handler;
import android.os.Looper;
import com.facebook.appevents.DxDJysLV5r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import oOOO0O0O.OoooO0O.C0758HISPj7KHQ7;
import oOOO0O0O.o00ooO00.C3315BsUTWEAMAI;
import oOOO0O0O.o00ooO00.C3316DxDJysLV5r;

/* renamed from: oOOO0O0O.o00oOoo0.OooOOoo  reason: case insensitive filesystem */
public final class C3194OooOOoo {
    public static final Executor HISPj7KHQ7;
    private final Set<C3188OooOOO> failureListeners = new LinkedHashSet(1);
    private final Handler handler = new Handler(Looper.getMainLooper());
    private volatile C3193OooOOo0 result = null;
    private final Set<C3188OooOOO> successListeners = new LinkedHashSet(1);

    static {
        if ("true".equals(System.getProperty("lottie.testing.directExecutor"))) {
            HISPj7KHQ7 = new C0758HISPj7KHQ7(2);
        } else {
            HISPj7KHQ7 = Executors.newCachedThreadPool(new C3315BsUTWEAMAI());
        }
    }

    public C3194OooOOoo(C3203cWbN6pumKk cwbn6pumkk) {
        cWbN6pumKk(new C3193OooOOo0(cwbn6pumkk));
    }

    public final synchronized void BsUTWEAMAI(C3188OooOOO oooOOO) {
        this.failureListeners.remove(oooOOO);
    }

    public final void DxDJysLV5r() {
        C3193OooOOo0 oooOOo0 = this.result;
        if (oooOOo0 != null) {
            if (oooOOo0.Wja3o2vx62() != null) {
                Object Wja3o2vx62 = oooOOo0.Wja3o2vx62();
                synchronized (this) {
                    Iterator it2 = new ArrayList(this.successListeners).iterator();
                    while (it2.hasNext()) {
                        ((C3188OooOOO) it2.next()).onResult(Wja3o2vx62);
                    }
                }
                return;
            }
            Throwable HISPj7KHQ72 = oooOOo0.HISPj7KHQ7();
            synchronized (this) {
                ArrayList arrayList = new ArrayList(this.failureListeners);
                if (arrayList.isEmpty()) {
                    C3316DxDJysLV5r.DxDJysLV5r("Lottie encountered an error but no failure listener was added:", HISPj7KHQ72);
                    return;
                }
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    ((C3188OooOOO) it3.next()).onResult(HISPj7KHQ72);
                }
            }
        }
    }

    public final synchronized void HISPj7KHQ7(C3188OooOOO oooOOO) {
        try {
            C3193OooOOo0 oooOOo0 = this.result;
            if (!(oooOOo0 == null || oooOOo0.HISPj7KHQ7() == null)) {
                oooOOO.onResult(oooOOo0.HISPj7KHQ7());
            }
            this.failureListeners.add(oooOOO);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void R7N8DF4OVS(C3188OooOOO oooOOO) {
        this.successListeners.remove(oooOOO);
    }

    public final synchronized void Wja3o2vx62(C3188OooOOO oooOOO) {
        try {
            C3193OooOOo0 oooOOo0 = this.result;
            if (!(oooOOo0 == null || oooOOo0.Wja3o2vx62() == null)) {
                oooOOO.onResult(oooOOo0.Wja3o2vx62());
            }
            this.successListeners.add(oooOOO);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void cWbN6pumKk(C3193OooOOo0 oooOOo0) {
        if (this.result == null) {
            this.result = oooOOo0;
            if (Looper.myLooper() == Looper.getMainLooper()) {
                DxDJysLV5r();
            } else {
                this.handler.post(new DxDJysLV5r(this, 28));
            }
        } else {
            throw new IllegalStateException("A task may only be set once.");
        }
    }

    public final C3193OooOOo0 eyd3OXAZgV() {
        return this.result;
    }

    public C3194OooOOoo(Callable callable, boolean z) {
        if (z) {
            try {
                cWbN6pumKk((C3193OooOOo0) callable.call());
            } catch (Throwable th) {
                cWbN6pumKk(new C3193OooOOo0(th));
            }
        } else {
            HISPj7KHQ7.execute(new C3192OooOOo(this, callable));
        }
    }
}
