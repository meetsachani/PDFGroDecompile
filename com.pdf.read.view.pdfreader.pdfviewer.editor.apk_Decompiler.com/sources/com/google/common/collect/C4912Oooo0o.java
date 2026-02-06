package com.google.common.collect;

import java.util.Objects;
import oOOO0O0O.o0Ooo.C5255o000Oo0o;
import oOOO0O0O.oOOO0OO0.Wja3o2vx62;

/* renamed from: com.google.common.collect.Oooo0o  reason: case insensitive filesystem */
public class C4912Oooo0o extends Wja3o2vx62 {
    public C5255o000Oo0o HISPj7KHQ7;
    public boolean Wja3o2vx62 = false;

    public C4912Oooo0o(int i) {
        this.HISPj7KHQ7 = new C5255o000Oo0o(i, 0);
    }

    /* renamed from: Ooooo0o */
    public C4912Oooo0o OooO00o(Object obj) {
        return OooooOO(1, obj);
    }

    public C4912Oooo0o OooooO0(Object... objArr) {
        for (Object OooO00o : objArr) {
            OooO00o(OooO00o);
        }
        return this;
    }

    public C4912Oooo0o OooooOO(int i, Object obj) {
        Objects.requireNonNull(this.HISPj7KHQ7);
        if (i == 0) {
            return this;
        }
        if (this.Wja3o2vx62) {
            this.HISPj7KHQ7 = new C5255o000Oo0o(this.HISPj7KHQ7);
        }
        this.Wja3o2vx62 = false;
        obj.getClass();
        C5255o000Oo0o o000oo0o = this.HISPj7KHQ7;
        o000oo0o.OooO0OO(o000oo0o.DxDJysLV5r(obj) + i, obj);
        return this;
    }

    public ImmutableMultiset OooooOo() {
        Objects.requireNonNull(this.HISPj7KHQ7);
        if (this.HISPj7KHQ7.eyd3OXAZgV == 0) {
            return ImmutableMultiset.of();
        }
        this.Wja3o2vx62 = true;
        return new RegularImmutableMultiset(this.HISPj7KHQ7);
    }
}
