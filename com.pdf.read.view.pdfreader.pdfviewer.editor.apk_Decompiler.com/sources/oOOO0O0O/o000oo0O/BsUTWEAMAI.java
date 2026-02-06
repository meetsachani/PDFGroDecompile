package oOOO0O0O.o000oo0O;

import android.os.SystemClock;
import java.util.ArrayList;
import oOOO0O0O.OoooOo0.C0787OooOOo;

public final class BsUTWEAMAI {
    private static final long FRAME_DELAY_MS = 10;
    public static final ThreadLocal Wja3o2vx62 = new ThreadLocal();
    public final ArrayList HISPj7KHQ7 = new ArrayList();
    private final C1762HISPj7KHQ7 mCallbackDispatcher = new C1762HISPj7KHQ7(this);
    private final C0787OooOOo mDelayedCallbackStartTime = new C0787OooOOo();
    private boolean mListDirty = false;
    private C1763Wja3o2vx62 mProvider;

    public final void DxDJysLV5r(SJowARcXwM sJowARcXwM) {
        this.mDelayedCallbackStartTime.remove(sJowARcXwM);
        ArrayList arrayList = this.HISPj7KHQ7;
        int indexOf = arrayList.indexOf(sJowARcXwM);
        if (indexOf >= 0) {
            arrayList.set(indexOf, (Object) null);
            this.mListDirty = true;
        }
    }

    public final void HISPj7KHQ7(OooO00o oooO00o) {
        ArrayList arrayList = this.HISPj7KHQ7;
        if (arrayList.size() == 0) {
            eyd3OXAZgV().HISPj7KHQ7();
        }
        if (!arrayList.contains(oooO00o)) {
            arrayList.add(oooO00o);
        }
    }

    public final void Wja3o2vx62(long j) {
        ArrayList arrayList;
        long uptimeMillis = SystemClock.uptimeMillis();
        int i = 0;
        while (true) {
            arrayList = this.HISPj7KHQ7;
            if (i >= arrayList.size()) {
                break;
            }
            SJowARcXwM sJowARcXwM = (SJowARcXwM) arrayList.get(i);
            if (sJowARcXwM != null) {
                Long l = (Long) this.mDelayedCallbackStartTime.get(sJowARcXwM);
                if (l != null) {
                    if (l.longValue() < uptimeMillis) {
                        this.mDelayedCallbackStartTime.remove(sJowARcXwM);
                    }
                }
                sJowARcXwM.HISPj7KHQ7(j);
            }
            i++;
        }
        if (this.mListDirty) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (arrayList.get(size) == null) {
                    arrayList.remove(size);
                }
            }
            this.mListDirty = false;
        }
    }

    public final C1763Wja3o2vx62 eyd3OXAZgV() {
        if (this.mProvider == null) {
            this.mProvider = new DxDJysLV5r(this.mCallbackDispatcher);
        }
        return this.mProvider;
    }
}
