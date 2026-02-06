package oOOO0O0O.o0OOo0O;

import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0OOo0OO.C4219HISPj7KHQ7;
import oOOO0O0O.o0OOo0OO.C4223OooO0oo;
import oOOO0O0O.o0OOo0o.C4277OooO0o;
import oOOO0O0O.o0Oo0.C4505HISPj7KHQ7;
import oOOO0O0O.o0Oo0.C4510OooOO0o;
import oOOO0O0O.o0Oo0.C4513OooOOo0;
import oOOO0O0O.o0Oo0.C4519OooOoO0;
import oOOO0O0O.o0Oo0.C4543OoooOoo;
import oOOO0O0O.o0Oo0.C4544Ooooo00;
import oOOO0O0O.o0Oo0.OooOOOO;
import oOOO0O0O.o0Oo0.OooOo00;
import oOOO0O0O.o0Oo0Oo.C4632OooOOOo;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;
import oOOO0O0O.o0Oo0Oo0.C4659OooO0oo;
import oOOO0O0O.o0Oo0Oo0.C4676Oooo00o;

/* renamed from: oOOO0O0O.o0OOo0O.ooOO  reason: case insensitive filesystem */
public final class C4211ooOO {
    private static final String TAG = "MediaSourceList";
    private final HashMap<C4194Ooooooo, C4193OoooooO> childSources;
    /* access modifiers changed from: private */
    public final C4277OooO0o drmEventDispatcher;
    private final Set<C4194Ooooooo> enabledMediaSourceHolders;
    private boolean isPrepared;
    private final IdentityHashMap<C4513OooOOo0, C4194Ooooooo> mediaSourceByMediaPeriod = new IdentityHashMap<>();
    private final Map<Object, C4194Ooooooo> mediaSourceByUid = new HashMap();
    /* access modifiers changed from: private */
    public final C4519OooOoO0 mediaSourceEventDispatcher;
    private final List<C4194Ooooooo> mediaSourceHolders = new ArrayList();
    private final o0OoOo0 mediaSourceListInfoListener;
    @Nullable
    private C4676Oooo00o mediaTransferListener;
    private final C4223OooO0oo playerId;
    private C4544Ooooo00 shuffleOrder = new C4543OoooOoo();

    public C4211ooOO(o0OoOo0 o0oooo0, C4219HISPj7KHQ7 hISPj7KHQ7, Handler handler, C4223OooO0oo oooO0oo) {
        this.playerId = oooO0oo;
        this.mediaSourceListInfoListener = o0oooo0;
        C4519OooOoO0 oooOoO0 = new C4519OooOoO0();
        this.mediaSourceEventDispatcher = oooOoO0;
        C4277OooO0o oooO0o = new C4277OooO0o();
        this.drmEventDispatcher = oooO0o;
        this.childSources = new HashMap<>();
        this.enabledMediaSourceHolders = new HashSet();
        oooOoO0.HISPj7KHQ7(handler, hISPj7KHQ7);
        oooO0o.HISPj7KHQ7(handler, hISPj7KHQ7);
    }

    public final C4510OooOO0o BsUTWEAMAI(OooOo00 oooOo00, C4659OooO0oo oooO0oo, long j) {
        Pair pair = (Pair) oooOo00.HISPj7KHQ7;
        Object obj = pair.first;
        OooOo00 Wja3o2vx62 = oooOo00.Wja3o2vx62(pair.second);
        C4194Ooooooo ooooooo = this.mediaSourceByUid.get(obj);
        ooooooo.getClass();
        this.enabledMediaSourceHolders.add(ooooooo);
        C4193OoooooO ooooooO = this.childSources.get(ooooooo);
        if (ooooooO != null) {
            ((C4505HISPj7KHQ7) ooooooO.HISPj7KHQ7).OooO0o0(ooooooO.Wja3o2vx62);
        }
        ooooooo.eyd3OXAZgV.add(Wja3o2vx62);
        C4510OooOO0o OooOoO0 = ooooooo.HISPj7KHQ7.BsUTWEAMAI(Wja3o2vx62, oooO0oo, j);
        this.mediaSourceByMediaPeriod.put(OooOoO0, ooooooo);
        cWbN6pumKk();
        return OooOoO0;
    }

    public final C4204o00000oO DxDJysLV5r(int i, List list, C4544Ooooo00 ooooo00) {
        if (!list.isEmpty()) {
            this.shuffleOrder = ooooo00;
            for (int i2 = i; i2 < list.size() + i; i2++) {
                C4194Ooooooo ooooooo = (C4194Ooooooo) list.get(i2 - i);
                if (i2 > 0) {
                    C4194Ooooooo ooooooo2 = this.mediaSourceHolders.get(i2 - 1);
                    ooooooo.DxDJysLV5r = ooooooo2.HISPj7KHQ7.OooOoO().o0000OO.OooO0oO() + ooooooo2.DxDJysLV5r;
                    ooooooo.BsUTWEAMAI = false;
                    ooooooo.eyd3OXAZgV.clear();
                } else {
                    ooooooo.DxDJysLV5r = 0;
                    ooooooo.BsUTWEAMAI = false;
                    ooooooo.eyd3OXAZgV.clear();
                }
                int OooO0oO = ooooooo.HISPj7KHQ7.OooOoO().o0000OO.OooO0oO();
                for (int i3 = i2; i3 < this.mediaSourceHolders.size(); i3++) {
                    this.mediaSourceHolders.get(i3).DxDJysLV5r += OooO0oO;
                }
                this.mediaSourceHolders.add(i2, ooooooo);
                this.mediaSourceByUid.put(ooooooo.Wja3o2vx62, ooooooo);
                if (this.isPrepared) {
                    OooO0OO(ooooooo);
                    if (this.mediaSourceByMediaPeriod.isEmpty()) {
                        this.enabledMediaSourceHolders.add(ooooooo);
                    } else {
                        C4193OoooooO ooooooO = this.childSources.get(ooooooo);
                        if (ooooooO != null) {
                            ((C4505HISPj7KHQ7) ooooooO.HISPj7KHQ7).OooO0OO(ooooooO.Wja3o2vx62);
                        }
                    }
                }
            }
        }
        return R7N8DF4OVS();
    }

    public final C4204o00000oO OooO(C4544Ooooo00 ooooo00) {
        int size = this.mediaSourceHolders.size();
        C4543OoooOoo ooooOoo = (C4543OoooOoo) ooooo00;
        if (ooooOoo.R7N8DF4OVS() != size) {
            ooooOoo = ooooOoo.HISPj7KHQ7().Wja3o2vx62(size);
        }
        this.shuffleOrder = ooooOoo;
        return R7N8DF4OVS();
    }

    public final void OooO00o(C4194Ooooooo ooooooo) {
        if (ooooooo.BsUTWEAMAI && ooooooo.eyd3OXAZgV.isEmpty()) {
            C4193OoooooO remove = this.childSources.remove(ooooooo);
            remove.getClass();
            C4505HISPj7KHQ7 hISPj7KHQ7 = (C4505HISPj7KHQ7) remove.HISPj7KHQ7;
            hISPj7KHQ7.OooOO0o(remove.Wja3o2vx62);
            C4191Oooooo oooooo = remove.eyd3OXAZgV;
            hISPj7KHQ7.OooOOOO(oooooo);
            hISPj7KHQ7.OooOOO(oooooo);
            this.enabledMediaSourceHolders.remove(ooooooo);
        }
    }

    public final void OooO0O0(C4676Oooo00o oooo00o) {
        C3607eyd3OXAZgV.OooO0Oo(!this.isPrepared);
        this.mediaTransferListener = oooo00o;
        for (int i = 0; i < this.mediaSourceHolders.size(); i++) {
            C4194Ooooooo ooooooo = this.mediaSourceHolders.get(i);
            OooO0OO(ooooooo);
            this.enabledMediaSourceHolders.add(ooooooo);
        }
        this.isPrepared = true;
    }

    public final void OooO0OO(C4194Ooooooo ooooooo) {
        OooOOOO oooOOOO = ooooooo.HISPj7KHQ7;
        C4192Oooooo0 oooooo0 = new C4192Oooooo0(this);
        C4191Oooooo oooooo = new C4191Oooooo(this, ooooooo);
        this.childSources.put(ooooooo, new C4193OoooooO(oooOOOO, oooooo0, oooooo));
        int i = C4650Oooo0o0.HISPj7KHQ7;
        Looper myLooper = Looper.myLooper();
        if (myLooper == null) {
            myLooper = Looper.getMainLooper();
        }
        oooOOOO.cWbN6pumKk(new Handler(myLooper, (Handler.Callback) null), oooooo);
        Looper myLooper2 = Looper.myLooper();
        if (myLooper2 == null) {
            myLooper2 = Looper.getMainLooper();
        }
        oooOOOO.R7N8DF4OVS(new Handler(myLooper2, (Handler.Callback) null), oooooo);
        oooOOOO.OooO(oooooo0, this.mediaTransferListener, this.playerId);
    }

    public final void OooO0Oo() {
        for (C4193OoooooO next : this.childSources.values()) {
            try {
                ((C4505HISPj7KHQ7) next.HISPj7KHQ7).OooOO0o(next.Wja3o2vx62);
            } catch (RuntimeException e) {
                C4632OooOOOo.DxDJysLV5r(TAG, "Failed to release child source.", e);
            }
            C4191Oooooo oooooo = next.eyd3OXAZgV;
            ((C4505HISPj7KHQ7) next.HISPj7KHQ7).OooOOOO(oooooo);
            ((C4505HISPj7KHQ7) next.HISPj7KHQ7).OooOOO(oooooo);
        }
        this.childSources.clear();
        this.enabledMediaSourceHolders.clear();
        this.isPrepared = false;
    }

    public final C4204o00000oO OooO0o(int i, int i2, C4544Ooooo00 ooooo00) {
        C3607eyd3OXAZgV.OooO00o(i >= 0 && i <= i2 && i2 <= this.mediaSourceHolders.size());
        this.shuffleOrder = ooooo00;
        OooO0oO(i, i2);
        return R7N8DF4OVS();
    }

    public final void OooO0o0(C4513OooOOo0 oooOOo0) {
        C4194Ooooooo remove = this.mediaSourceByMediaPeriod.remove(oooOOo0);
        remove.getClass();
        remove.HISPj7KHQ7.DxDJysLV5r(oooOOo0);
        remove.eyd3OXAZgV.remove(((C4510OooOO0o) oooOOo0).o0000OO0);
        if (!this.mediaSourceByMediaPeriod.isEmpty()) {
            cWbN6pumKk();
        }
        OooO00o(remove);
    }

    public final void OooO0oO(int i, int i2) {
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            C4194Ooooooo remove = this.mediaSourceHolders.remove(i3);
            this.mediaSourceByUid.remove(remove.Wja3o2vx62);
            int i4 = -remove.HISPj7KHQ7.OooOoO().o0000OO.OooO0oO();
            for (int i5 = i3; i5 < this.mediaSourceHolders.size(); i5++) {
                this.mediaSourceHolders.get(i5).DxDJysLV5r += i4;
            }
            remove.BsUTWEAMAI = true;
            if (this.isPrepared) {
                OooO00o(remove);
            }
        }
    }

    public final C4204o00000oO OooO0oo(List list, C4544Ooooo00 ooooo00) {
        OooO0oO(0, this.mediaSourceHolders.size());
        return DxDJysLV5r(this.mediaSourceHolders.size(), list, ooooo00);
    }

    public final boolean OyIbF7L6XB() {
        return this.isPrepared;
    }

    public final C4204o00000oO R7N8DF4OVS() {
        if (this.mediaSourceHolders.isEmpty()) {
            return C4204o00000oO.o0000OO0;
        }
        int i = 0;
        for (int i2 = 0; i2 < this.mediaSourceHolders.size(); i2++) {
            C4194Ooooooo ooooooo = this.mediaSourceHolders.get(i2);
            ooooooo.DxDJysLV5r = i;
            i += ooooooo.HISPj7KHQ7.OooOoO().o0000OO.OooO0oO();
        }
        return new o0Oo0oo(this.mediaSourceHolders, this.shuffleOrder);
    }

    public final int SJowARcXwM() {
        return this.mediaSourceHolders.size();
    }

    public final void cWbN6pumKk() {
        Iterator<C4194Ooooooo> it2 = this.enabledMediaSourceHolders.iterator();
        while (it2.hasNext()) {
            C4194Ooooooo next = it2.next();
            if (next.eyd3OXAZgV.isEmpty()) {
                C4193OoooooO ooooooO = this.childSources.get(next);
                if (ooooooO != null) {
                    ((C4505HISPj7KHQ7) ooooooO.HISPj7KHQ7).OooO0OO(ooooooO.Wja3o2vx62);
                }
                it2.remove();
            }
        }
    }
}
