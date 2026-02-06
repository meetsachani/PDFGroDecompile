package androidx.window.embedding;

import android.app.Activity;
import android.content.Context;
import android.util.Log;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.HISPj7KHQ7;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import oOOO0O0O.OoooO0O.C0758HISPj7KHQ7;
import oOOO0O0O.o000OooO.C1505Wja3o2vx62;
import oOOO0O0O.o00o0O0.C2773OooO0Oo;
import oOOO0O0O.o00o0O0.C2775OooO0oO;
import oOOO0O0O.o00o0O0.C2776OooO0oo;
import oOOO0O0O.o00o0O0.C2782eyd3OXAZgV;
import oOOO0O0O.o00o0O0.OooO;
import oOOO0O0O.o00o0O0.SJowARcXwM;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class DxDJysLV5r implements SJowARcXwM {
    private static final String TAG = "EmbeddingBackend";
    /* access modifiers changed from: private */
    public static volatile DxDJysLV5r globalInstance;
    /* access modifiers changed from: private */
    public static final ReentrantLock globalLock = new ReentrantLock();
    /* access modifiers changed from: private */
    public final Context applicationContext;
    private C2773OooO0Oo embeddingExtension;
    private final C2776OooO0oo ruleTracker;
    private final CopyOnWriteArrayList<OooO> splitChangeCallbacks = new CopyOnWriteArrayList<>();
    private final C2775OooO0oO splitInfoEmbeddingCallback;
    private final C8218SJowARcXwM splitSupportStatus$delegate;

    public DxDJysLV5r(Context context, eyd3OXAZgV eyd3oxazgv) {
        this.applicationContext = context;
        this.embeddingExtension = eyd3oxazgv;
        C2775OooO0oO oooO0oO = new C2775OooO0oO(this);
        this.splitInfoEmbeddingCallback = oooO0oO;
        C2773OooO0Oo oooO0Oo = this.embeddingExtension;
        if (oooO0Oo != null) {
            ((eyd3OXAZgV) oooO0Oo).eyd3OXAZgV(oooO0oO);
        }
        this.ruleTracker = new C2776OooO0oo();
        this.splitSupportStatus$delegate = HISPj7KHQ7.Wja3o2vx62(new ExtensionEmbeddingBackend$splitSupportStatus$2(this));
    }

    public static final boolean HISPj7KHQ7(DxDJysLV5r dxDJysLV5r) {
        return dxDJysLV5r.embeddingExtension != null;
    }

    public final void OyIbF7L6XB(C1505Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "consumer");
        ReentrantLock reentrantLock = globalLock;
        reentrantLock.lock();
        try {
            Iterator<OooO> it2 = this.splitChangeCallbacks.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                OooO next = it2.next();
                if (C8255OooO0o0.OooO0o(next.eyd3OXAZgV(), wja3o2vx62)) {
                    this.splitChangeCallbacks.remove(next);
                    break;
                }
            }
            Unit unit = Unit.INSTANCE;
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final void R7N8DF4OVS(C2782eyd3OXAZgV eyd3oxazgv) {
        ReentrantLock reentrantLock = globalLock;
        reentrantLock.lock();
        try {
            if (!this.ruleTracker.Wja3o2vx62(eyd3oxazgv)) {
                C2776OooO0oo.HISPj7KHQ7(this.ruleTracker, eyd3oxazgv);
                C2773OooO0Oo oooO0Oo = this.embeddingExtension;
                if (oooO0Oo != null) {
                    reentrantLock.lock();
                    Set o000OoO = OooOO0.o000OoO(this.ruleTracker.eyd3OXAZgV());
                    reentrantLock.unlock();
                    ((eyd3OXAZgV) oooO0Oo).DxDJysLV5r(o000OoO);
                }
            }
            Unit unit = Unit.INSTANCE;
        } catch (Throwable th) {
            throw th;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final CopyOnWriteArrayList SJowARcXwM() {
        return this.splitChangeCallbacks;
    }

    public final void cWbN6pumKk(Activity activity, C0758HISPj7KHQ7 hISPj7KHQ7, cWbN6pumKk cwbn6pumkk) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        ReentrantLock reentrantLock = globalLock;
        reentrantLock.lock();
        try {
            if (this.embeddingExtension == null) {
                Log.v(TAG, "Extension not loaded, skipping callback registration.");
                cwbn6pumkk.accept(EmptyList.INSTANCE);
                return;
            }
            OooO oooO = new OooO(activity, hISPj7KHQ7, cwbn6pumkk);
            this.splitChangeCallbacks.add(oooO);
            if (this.splitInfoEmbeddingCallback.HISPj7KHQ7() != null) {
                List HISPj7KHQ7 = this.splitInfoEmbeddingCallback.HISPj7KHQ7();
                C8255OooO0o0.OooOO0(HISPj7KHQ7);
                oooO.Wja3o2vx62(HISPj7KHQ7);
            } else {
                oooO.Wja3o2vx62(EmptyList.INSTANCE);
            }
            Unit unit = Unit.INSTANCE;
            reentrantLock.unlock();
        } finally {
            reentrantLock.unlock();
        }
    }
}
