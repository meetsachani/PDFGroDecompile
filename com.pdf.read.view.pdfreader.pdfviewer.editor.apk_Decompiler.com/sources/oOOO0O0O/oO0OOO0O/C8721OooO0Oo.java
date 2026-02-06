package oOOO0O0O.oO0ooO0O;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0ooO0.C8639Wja3o2vx62;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0ooO0O.OooO0Oo  reason: case insensitive filesystem */
public final class C8721OooO0Oo extends C8718OooO00o {
    @NotNull
    private final C8639Wja3o2vx62 json;
    private int level;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C8721OooO0Oo(C8728OooOO0o oooOO0o, C8639Wja3o2vx62 wja3o2vx62) {
        super(oooOO0o);
        C8255OooO0o0.OooOOO0(wja3o2vx62, "json");
        this.json = wja3o2vx62;
    }

    public final void DxDJysLV5r() {
        if (HISPj7KHQ7()) {
            OooO0OO(false);
        } else {
            eyd3OXAZgV();
        }
    }

    public final void OooO0Oo() {
        R7N8DF4OVS(' ');
    }

    public final void OooO0o0() {
        this.level--;
    }

    public final void Wja3o2vx62() {
        OooO0OO(true);
        this.level++;
    }

    public final void eyd3OXAZgV() {
        OooO0OO(false);
        OyIbF7L6XB("\n");
        int i = this.level;
        for (int i2 = 0; i2 < i; i2++) {
            OyIbF7L6XB(this.json.eyd3OXAZgV().OooO0OO());
        }
    }
}
