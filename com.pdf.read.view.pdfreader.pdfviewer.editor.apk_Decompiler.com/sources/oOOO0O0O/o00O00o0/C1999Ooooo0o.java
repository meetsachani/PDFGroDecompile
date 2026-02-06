package oOOO0O0O.o00O00o0;

import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import oOOO0O0O.o00O000.C1881OooOoo;
import oOOO0O0O.o00O000.C1898OoooOO0;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O00O.OooO;
import oOOO0O0O.o00O00O.OooO0O0;
import oOOO0O0O.o00O00O.OooOo00;
import oOOO0O0O.o00O00OO.OooOOO0;
import oOOO0O0O.o00O00o.C1937HISPj7KHQ7;
import oOOO0O0O.o00O00o.C1953OooOOOo;
import oOOO0O0O.o00O0OO0.C2085OooOOo0;
import oOOO0O0O.o00O0OO0.C2089OooOo0o;
import oOOO0O0O.o00O0OO0.C2091OooOoO0;
import oOOO0O0O.o00O0OO0.C2119OooooOO;
import oOOO0O0O.o00O0OO0.C2120OooooOo;
import oOOO0O0O.o00O0OO0.HISPj7KHQ7;
import oOOO0O0O.o00O0Oo0.C2163SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

/* renamed from: oOOO0O0O.o00O00o0.Ooooo0o  reason: case insensitive filesystem */
public final class C1999Ooooo0o {
    private static final String TAG = "MediaSourceList";
    private final HashMap<C1997OoooOoo, C1996OoooOoO> childSources;
    private final Set<C1997OoooOoo> enabledMediaSourceHolders;
    /* access modifiers changed from: private */
    public final OooO0O0 eventHandler;
    /* access modifiers changed from: private */
    public final C1937HISPj7KHQ7 eventListener;
    private boolean isPrepared;
    private final IdentityHashMap<C2089OooOo0o, C1997OoooOoo> mediaSourceByMediaPeriod = new IdentityHashMap<>();
    private final Map<Object, C1997OoooOoo> mediaSourceByUid = new HashMap();
    private final List<C1997OoooOoo> mediaSourceHolders = new ArrayList();
    private final C1998Ooooo00 mediaSourceListInfoListener;
    private OooOOO0 mediaTransferListener;
    private final C1953OooOOOo playerId;
    private C2120OooooOo shuffleOrder = new C2119OooooOO();

    public C1999Ooooo0o(C1998Ooooo00 ooooo00, C1937HISPj7KHQ7 hISPj7KHQ7, OooOo00 oooOo00, C1953OooOOOo oooOOOo) {
        this.playerId = oooOOOo;
        this.mediaSourceListInfoListener = ooooo00;
        this.eventListener = hISPj7KHQ7;
        this.eventHandler = oooOo00;
        this.childSources = new HashMap<>();
        this.enabledMediaSourceHolders = new HashSet();
    }

    public final C2085OooOOo0 BsUTWEAMAI(C2091OooOoO0 oooOoO0, C2163SJowARcXwM sJowARcXwM, long j) {
        Object obj = oooOoO0.HISPj7KHQ7;
        int i = HISPj7KHQ7.Wja3o2vx62;
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        C2091OooOoO0 HISPj7KHQ7 = oooOoO0.HISPj7KHQ7(pair.second);
        C1997OoooOoo ooooOoo = this.mediaSourceByUid.get(obj2);
        ooooOoo.getClass();
        this.enabledMediaSourceHolders.add(ooooOoo);
        C1996OoooOoO ooooOoO = this.childSources.get(ooooOoo);
        if (ooooOoO != null) {
            ((HISPj7KHQ7) ooooOoO.HISPj7KHQ7).OooO0o(ooooOoO.Wja3o2vx62);
        }
        ooooOoo.eyd3OXAZgV.add(HISPj7KHQ7);
        C2085OooOOo0 OooOoO = ooooOoo.HISPj7KHQ7.BsUTWEAMAI(HISPj7KHQ7, sJowARcXwM, j);
        this.mediaSourceByMediaPeriod.put(OooOoO, ooooOoo);
        cWbN6pumKk();
        return OooOoO;
    }

    public final C1898OoooOO0 DxDJysLV5r(int i, List list, C2120OooooOo oooooOo) {
        if (!list.isEmpty()) {
            this.shuffleOrder = oooooOo;
            for (int i2 = i; i2 < list.size() + i; i2++) {
                C1997OoooOoo ooooOoo = (C1997OoooOoo) list.get(i2 - i);
                if (i2 > 0) {
                    C1997OoooOoo ooooOoo2 = this.mediaSourceHolders.get(i2 - 1);
                    ooooOoo.DxDJysLV5r = ooooOoo2.HISPj7KHQ7.OooOoOO().Wja3o2vx62.OooO0oO() + ooooOoo2.DxDJysLV5r;
                    ooooOoo.BsUTWEAMAI = false;
                    ooooOoo.eyd3OXAZgV.clear();
                } else {
                    ooooOoo.DxDJysLV5r = 0;
                    ooooOoo.BsUTWEAMAI = false;
                    ooooOoo.eyd3OXAZgV.clear();
                }
                int OooO0oO = ooooOoo.HISPj7KHQ7.OooOoOO().Wja3o2vx62.OooO0oO();
                for (int i3 = i2; i3 < this.mediaSourceHolders.size(); i3++) {
                    this.mediaSourceHolders.get(i3).DxDJysLV5r += OooO0oO;
                }
                this.mediaSourceHolders.add(i2, ooooOoo);
                this.mediaSourceByUid.put(ooooOoo.Wja3o2vx62, ooooOoo);
                if (this.isPrepared) {
                    OooO0Oo(ooooOoo);
                    if (this.mediaSourceByMediaPeriod.isEmpty()) {
                        this.enabledMediaSourceHolders.add(ooooOoo);
                    } else {
                        C1996OoooOoO ooooOoO = this.childSources.get(ooooOoo);
                        if (ooooOoO != null) {
                            ((HISPj7KHQ7) ooooOoO.HISPj7KHQ7).OooO0Oo(ooooOoO.Wja3o2vx62);
                        }
                    }
                }
            }
        }
        return R7N8DF4OVS();
    }

    public final C1898OoooOO0 OooO(List list, C2120OooooOo oooooOo) {
        OooO0oo(0, this.mediaSourceHolders.size());
        return DxDJysLV5r(this.mediaSourceHolders.size(), list, oooooOo);
    }

    public final boolean OooO00o() {
        return this.isPrepared;
    }

    public final void OooO0O0(C1997OoooOoo ooooOoo) {
        if (ooooOoo.BsUTWEAMAI && ooooOoo.eyd3OXAZgV.isEmpty()) {
            C1996OoooOoO remove = this.childSources.remove(ooooOoo);
            remove.getClass();
            HISPj7KHQ7 hISPj7KHQ7 = (HISPj7KHQ7) remove.HISPj7KHQ7;
            hISPj7KHQ7.OooOOO0(remove.Wja3o2vx62);
            C1995OoooOo0 ooooOo0 = remove.eyd3OXAZgV;
            hISPj7KHQ7.OooOOOo(ooooOo0);
            hISPj7KHQ7.OooOOOO(ooooOo0);
            this.enabledMediaSourceHolders.remove(ooooOoo);
        }
    }

    public final void OooO0OO(OooOOO0 oooOOO0) {
        C8253OooO0Oo.OooOOO0(!this.isPrepared);
        this.mediaTransferListener = oooOOO0;
        for (int i = 0; i < this.mediaSourceHolders.size(); i++) {
            C1997OoooOoo ooooOoo = this.mediaSourceHolders.get(i);
            OooO0Oo(ooooOoo);
            this.enabledMediaSourceHolders.add(ooooOoo);
        }
        this.isPrepared = true;
    }

    public final void OooO0Oo(C1997OoooOoo ooooOoo) {
        oOOO0O0O.o00O0OO0.OooOo00 oooOo00 = ooooOoo.HISPj7KHQ7;
        C1992OoooOO0 ooooOO0 = new C1992OoooOO0(this);
        C1995OoooOo0 ooooOo0 = new C1995OoooOo0(this, ooooOoo);
        this.childSources.put(ooooOoo, new C1996OoooOoO(oooOo00, ooooOO0, ooooOo0));
        int i = C1919OooOo0o.HISPj7KHQ7;
        Looper myLooper = Looper.myLooper();
        if (myLooper == null) {
            myLooper = Looper.getMainLooper();
        }
        oooOo00.SJowARcXwM(new Handler(myLooper, (Handler.Callback) null), ooooOo0);
        Looper myLooper2 = Looper.myLooper();
        if (myLooper2 == null) {
            myLooper2 = Looper.getMainLooper();
        }
        oooOo00.cWbN6pumKk(new Handler(myLooper2, (Handler.Callback) null), ooooOo0);
        oooOo00.OooOO0(ooooOO0, this.mediaTransferListener, this.playerId);
    }

    public final void OooO0o(C2089OooOo0o oooOo0o) {
        C1997OoooOoo remove = this.mediaSourceByMediaPeriod.remove(oooOo0o);
        remove.getClass();
        remove.HISPj7KHQ7.DxDJysLV5r(oooOo0o);
        remove.eyd3OXAZgV.remove(((C2085OooOOo0) oooOo0o).o0000OO0);
        if (!this.mediaSourceByMediaPeriod.isEmpty()) {
            cWbN6pumKk();
        }
        OooO0O0(remove);
    }

    public final void OooO0o0() {
        for (C1996OoooOoO next : this.childSources.values()) {
            try {
                ((HISPj7KHQ7) next.HISPj7KHQ7).OooOOO0(next.Wja3o2vx62);
            } catch (RuntimeException e) {
                OooO.DxDJysLV5r(TAG, "Failed to release child source.", e);
            }
            C1995OoooOo0 ooooOo0 = next.eyd3OXAZgV;
            ((HISPj7KHQ7) next.HISPj7KHQ7).OooOOOo(ooooOo0);
            ((HISPj7KHQ7) next.HISPj7KHQ7).OooOOOO(ooooOo0);
        }
        this.childSources.clear();
        this.enabledMediaSourceHolders.clear();
        this.isPrepared = false;
    }

    public final C1898OoooOO0 OooO0oO(int i, int i2, C2120OooooOo oooooOo) {
        C8253OooO0Oo.OooO0oo(i >= 0 && i <= i2 && i2 <= this.mediaSourceHolders.size());
        this.shuffleOrder = oooooOo;
        OooO0oo(i, i2);
        return R7N8DF4OVS();
    }

    public final void OooO0oo(int i, int i2) {
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            C1997OoooOoo remove = this.mediaSourceHolders.remove(i3);
            this.mediaSourceByUid.remove(remove.Wja3o2vx62);
            int i4 = -remove.HISPj7KHQ7.OooOoOO().Wja3o2vx62.OooO0oO();
            for (int i5 = i3; i5 < this.mediaSourceHolders.size(); i5++) {
                this.mediaSourceHolders.get(i5).DxDJysLV5r += i4;
            }
            remove.BsUTWEAMAI = true;
            if (this.isPrepared) {
                OooO0O0(remove);
            }
        }
    }

    public final C1898OoooOO0 OooOO0(C2120OooooOo oooooOo) {
        int size = this.mediaSourceHolders.size();
        C2119OooooOO oooooOO = (C2119OooooOO) oooooOo;
        if (oooooOO.R7N8DF4OVS() != size) {
            oooooOO = oooooOO.HISPj7KHQ7().Wja3o2vx62(size);
        }
        this.shuffleOrder = oooooOO;
        return R7N8DF4OVS();
    }

    public final C1898OoooOO0 OooOO0O(int i, int i2, List list) {
        boolean z = false;
        C8253OooO0Oo.OooO0oo(i >= 0 && i <= i2 && i2 <= this.mediaSourceHolders.size());
        if (list.size() == i2 - i) {
            z = true;
        }
        C8253OooO0Oo.OooO0oo(z);
        for (int i3 = i; i3 < i2; i3++) {
            this.mediaSourceHolders.get(i3).HISPj7KHQ7.R7N8DF4OVS((C1881OooOoo) list.get(i3 - i));
        }
        return R7N8DF4OVS();
    }

    public final int OyIbF7L6XB() {
        return this.mediaSourceHolders.size();
    }

    public final C1898OoooOO0 R7N8DF4OVS() {
        if (this.mediaSourceHolders.isEmpty()) {
            return C1898OoooOO0.HISPj7KHQ7;
        }
        int i = 0;
        for (int i2 = 0; i2 < this.mediaSourceHolders.size(); i2++) {
            C1997OoooOoo ooooOoo = this.mediaSourceHolders.get(i2);
            ooooOoo.DxDJysLV5r = i;
            i += ooooOoo.HISPj7KHQ7.OooOoOO().Wja3o2vx62.OooO0oO();
        }
        return new C2005OoooooO(this.mediaSourceHolders, this.shuffleOrder);
    }

    public final C2120OooooOo SJowARcXwM() {
        return this.shuffleOrder;
    }

    public final void cWbN6pumKk() {
        Iterator<C1997OoooOoo> it2 = this.enabledMediaSourceHolders.iterator();
        while (it2.hasNext()) {
            C1997OoooOoo next = it2.next();
            if (next.eyd3OXAZgV.isEmpty()) {
                C1996OoooOoO ooooOoO = this.childSources.get(next);
                if (ooooOoO != null) {
                    ((HISPj7KHQ7) ooooOoO.HISPj7KHQ7).OooO0Oo(ooooOoO.Wja3o2vx62);
                }
                it2.remove();
            }
        }
    }
}
