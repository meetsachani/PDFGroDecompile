package oOOO0O0O.R7N8DF4OVS;

import oOOO0O0O.BsUTWEAMAI.BsUTWEAMAI;
import oOOO0O0O.OooOO0.C0404OooO0Oo;

public abstract class HISPj7KHQ7 {
    /* access modifiers changed from: private */
    public static final Object NOT_SET = new Object();
    private int mActiveCount = 0;
    private volatile Object mData;
    /* access modifiers changed from: private */
    public final Object mDataLock = new Object();
    private boolean mDispatchInvalidated;
    private boolean mDispatchingValue;
    private BsUTWEAMAI mObservers = new BsUTWEAMAI();
    /* access modifiers changed from: private */
    public volatile Object mPendingData;
    private final Runnable mPostValueRunnable;
    private int mVersion;

    public HISPj7KHQ7() {
        Object obj = NOT_SET;
        this.mData = obj;
        this.mPendingData = obj;
        this.mVersion = -1;
        this.mPostValueRunnable = new C0404OooO0Oo((Object) this, 10);
    }

    public void BsUTWEAMAI(Object obj) {
        if (oOOO0O0O.DxDJysLV5r.HISPj7KHQ7.DxDJysLV5r().eyd3OXAZgV()) {
            this.mVersion++;
            this.mData = obj;
            if (this.mDispatchingValue) {
                this.mDispatchInvalidated = true;
                return;
            }
            this.mDispatchingValue = true;
            do {
                this.mDispatchInvalidated = false;
                this.mObservers.Wja3o2vx62().hasNext();
            } while (this.mDispatchInvalidated);
            this.mDispatchingValue = false;
            return;
        }
        throw new IllegalStateException("Cannot invoke setValue on a background thread");
    }
}
