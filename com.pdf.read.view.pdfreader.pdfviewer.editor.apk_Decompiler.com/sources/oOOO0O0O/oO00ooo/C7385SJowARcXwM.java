package oOOO0O0O.oO00Ooo;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import oOOO0O0O.oO00OooO.C7398eyd3OXAZgV;
import oOOO0O0O.oOOoOOO0.C9556DxDJysLV5r;
import oOOO0O0O.oOOoOOO0.C9557HISPj7KHQ7;
import oOOO0O0O.oOOoOOO0.C9559OooO00o;
import oOOO0O0O.oOOoOOO0.C9574Wja3o2vx62;

/* renamed from: oOOO0O0O.oO00Ooo.SJowARcXwM  reason: case insensitive filesystem */
public final class C7385SJowARcXwM implements C7398eyd3OXAZgV, Iterable {
    /* access modifiers changed from: private */
    public final C7386Wja3o2vx62 document;
    private final Set<C9556DxDJysLV5r> pageSet = new HashSet();
    private final C9556DxDJysLV5r root;

    public C7385SJowARcXwM(C7386Wja3o2vx62 wja3o2vx62, C9556DxDJysLV5r dxDJysLV5r) {
        if (dxDJysLV5r != null) {
            if (C9559OooO00o.o00O0.equals(dxDJysLV5r.Oooo0o0(C9559OooO00o.o00OO0))) {
                C9557HISPj7KHQ7 hISPj7KHQ7 = new C9557HISPj7KHQ7();
                hISPj7KHQ7.OooOoOO(dxDJysLV5r);
                C9556DxDJysLV5r dxDJysLV5r2 = new C9556DxDJysLV5r();
                this.root = dxDJysLV5r2;
                dxDJysLV5r2.o000OO(C9559OooO00o.o000ooO, hISPj7KHQ7);
                dxDJysLV5r2.o0000O0(C9559OooO00o.o000OO0O, 1);
            } else {
                this.root = dxDJysLV5r;
            }
            this.document = wja3o2vx62;
            return;
        }
        throw new IllegalArgumentException("page tree root cannot be null");
    }

    public static C9574Wja3o2vx62 BsUTWEAMAI(C9559OooO00o oooO00o, C9556DxDJysLV5r dxDJysLV5r) {
        C9574Wja3o2vx62 o000oOoO = dxDJysLV5r.o000oOoO(oooO00o);
        if (o000oOoO != null) {
            return o000oOoO;
        }
        C9574Wja3o2vx62 OoooOoO = dxDJysLV5r.OoooOoO(C9559OooO00o.o00O0O0, C9559OooO00o.oo00o);
        if (!(OoooOoO instanceof C9556DxDJysLV5r)) {
            return null;
        }
        C9556DxDJysLV5r dxDJysLV5r2 = (C9556DxDJysLV5r) OoooOoO;
        if (C9559OooO00o.o00O0O00.equals(dxDJysLV5r2.o000oOoO(C9559OooO00o.o00OO0))) {
            return BsUTWEAMAI(oooO00o, dxDJysLV5r2);
        }
        return null;
    }

    public final C9574Wja3o2vx62 DxDJysLV5r() {
        return this.root;
    }

    public final void Wja3o2vx62(C7378BsUTWEAMAI bsUTWEAMAI) {
        C9556DxDJysLV5r HISPj7KHQ7 = bsUTWEAMAI.HISPj7KHQ7();
        HISPj7KHQ7.o000OO(C9559OooO00o.o00O0O0, this.root);
        ((C9557HISPj7KHQ7) this.root.o000oOoO(C9559OooO00o.o000ooO)).OooOoOO(HISPj7KHQ7);
        do {
            HISPj7KHQ7 = (C9556DxDJysLV5r) HISPj7KHQ7.OoooOoO(C9559OooO00o.o00O0O0, C9559OooO00o.oo00o);
            if (HISPj7KHQ7 != null) {
                C9559OooO00o oooO00o = C9559OooO00o.o000OO0O;
                HISPj7KHQ7.o0000O0(oooO00o, HISPj7KHQ7.o0OOO0o(oooO00o, (C9559OooO00o) null, -1) + 1);
                continue;
            }
        } while (HISPj7KHQ7 != null);
    }

    public final Iterator iterator() {
        return new C7387cWbN6pumKk(this, this.root);
    }
}
