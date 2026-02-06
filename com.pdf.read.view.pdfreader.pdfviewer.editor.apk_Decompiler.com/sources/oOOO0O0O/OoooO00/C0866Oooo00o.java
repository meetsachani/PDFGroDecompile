package oOOO0O0O.Ooooo00;

import com.google.logging.type.LogSeverity;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.Ooooo00.Oooo00o  reason: case insensitive filesystem */
public final class C0866Oooo00o implements C0841OooO0oO {
    private final int delay;
    private final int durationMillis;
    private final C0842OooO0oo easing;

    public C0866Oooo00o(int i, int i2, C0842OooO0oo oooO0oo) {
        C8255OooO0o0.OooOOO0(oooO0oo, "easing");
        this.durationMillis = i;
        this.delay = i2;
        this.easing = oooO0oo;
    }

    public final C0868Oooo0OO HISPj7KHQ7(Oooo0 oooo0) {
        C8255OooO0o0.OooOOO0(oooo0, "converter");
        return new C0878OoooOOO(this.durationMillis, this.delay, this.easing);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0866Oooo00o)) {
            return false;
        }
        C0866Oooo00o oooo00o = (C0866Oooo00o) obj;
        return oooo00o.durationMillis == this.durationMillis && oooo00o.delay == this.delay && C8255OooO0o0.OooO0o(oooo00o.easing, this.easing);
    }

    public final int hashCode() {
        return ((this.easing.hashCode() + (this.durationMillis * 31)) * 31) + this.delay;
    }

    /* renamed from: HISPj7KHQ7  reason: collision with other method in class */
    public final C0872Oooo0oo m226HISPj7KHQ7(Oooo0 oooo0) {
        C8255OooO0o0.OooOOO0(oooo0, "converter");
        return new C0878OoooOOO(this.durationMillis, this.delay, this.easing);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0866Oooo00o(int i, C0842OooO0oo oooO0oo, int i2) {
        this((i2 & 1) != 0 ? LogSeverity.NOTICE_VALUE : i, 0, (i2 & 4) != 0 ? C0843OooOO0.HISPj7KHQ7() : oooO0oo);
    }
}
