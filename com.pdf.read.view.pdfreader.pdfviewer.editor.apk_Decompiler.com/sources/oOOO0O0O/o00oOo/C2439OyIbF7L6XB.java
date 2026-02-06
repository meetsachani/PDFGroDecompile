package oOOO0O0O.o00OoO;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

/* renamed from: oOOO0O0O.o00OoO.OyIbF7L6XB  reason: case insensitive filesystem */
public final class C2439OyIbF7L6XB {
    private static final Executor sMainThreadExecutor = new C2441SJowARcXwM(0);
    public final C2376DxDJysLV5r HISPj7KHQ7;
    public final Executor Wja3o2vx62;
    public int eyd3OXAZgV;
    private List<Object> mList;
    private final List<C2443cWbN6pumKk> mListeners = new CopyOnWriteArrayList();
    private List<Object> mReadOnlyList = Collections.emptyList();
    private final C2422OoooO00 mUpdateCallback;

    public C2439OyIbF7L6XB(C2442Wja3o2vx62 wja3o2vx62, C2376DxDJysLV5r dxDJysLV5r) {
        this.mUpdateCallback = wja3o2vx62;
        this.HISPj7KHQ7 = dxDJysLV5r;
        if (dxDJysLV5r.eyd3OXAZgV() != null) {
            this.Wja3o2vx62 = dxDJysLV5r.eyd3OXAZgV();
        } else {
            this.Wja3o2vx62 = sMainThreadExecutor;
        }
    }

    public final void BsUTWEAMAI(List list) {
        int i = this.eyd3OXAZgV + 1;
        this.eyd3OXAZgV = i;
        List<Object> list2 = this.mList;
        if (list != list2) {
            if (list == null) {
                int size = list2.size();
                this.mList = null;
                this.mReadOnlyList = Collections.emptyList();
                this.mUpdateCallback.Wja3o2vx62(0, size);
                DxDJysLV5r((Runnable) null);
            } else if (list2 == null) {
                this.mList = list;
                this.mReadOnlyList = Collections.unmodifiableList(list);
                this.mUpdateCallback.HISPj7KHQ7(0, list.size());
                DxDJysLV5r((Runnable) null);
            } else {
                this.HISPj7KHQ7.HISPj7KHQ7().execute(new C2440R7N8DF4OVS(this, list2, list, i));
            }
        }
    }

    public final void DxDJysLV5r(Runnable runnable) {
        Iterator<C2443cWbN6pumKk> it2 = this.mListeners.iterator();
        while (it2.hasNext()) {
            ((C2419Oooo0oo) it2.next()).HISPj7KHQ7.getClass();
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void HISPj7KHQ7(C2419Oooo0oo oooo0oo) {
        this.mListeners.add(oooo0oo);
    }

    public final List Wja3o2vx62() {
        return this.mReadOnlyList;
    }

    public final void eyd3OXAZgV(List list, C2395OooOOo0 oooOOo0, Runnable runnable) {
        this.mList = list;
        this.mReadOnlyList = Collections.unmodifiableList(list);
        oooOOo0.HISPj7KHQ7(this.mUpdateCallback);
        DxDJysLV5r(runnable);
    }
}
