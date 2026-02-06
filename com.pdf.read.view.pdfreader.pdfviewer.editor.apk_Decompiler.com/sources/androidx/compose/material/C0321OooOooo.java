package androidx.compose.material;

import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.HISPj7KHQ7;
import oOOO0O0O.OooooOO.C0933OooO0OO;
import oOOO0O0O.OooooOO.C0941Wja3o2vx62;
import oOOO0O0O.o00oO0o.o00000O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

/* renamed from: androidx.compose.material.OooOooo  reason: case insensitive filesystem */
public final class C0321OooOooo {
    private final C0933OooO0OO endInteractionSource;
    private final o00000O onDrag;
    private final o00000O rawOffsetEnd;
    private final o00000O rawOffsetStart;
    private final C0933OooO0OO startInteractionSource;

    public C0321OooOooo(C0933OooO0OO oooO0OO, C0933OooO0OO oooO0OO2, o00000O o00000o, o00000O o00000o2, o00000O o00000o3) {
        C8255OooO0o0.OooOOO0(oooO0OO, "startInteractionSource");
        C8255OooO0o0.OooOOO0(oooO0OO2, "endInteractionSource");
        C8255OooO0o0.OooOOO0(o00000o, "rawOffsetStart");
        C8255OooO0o0.OooOOO0(o00000o2, "rawOffsetEnd");
        C8255OooO0o0.OooOOO0(o00000o3, "onDrag");
        this.startInteractionSource = oooO0OO;
        this.endInteractionSource = oooO0OO2;
        this.rawOffsetStart = o00000o;
        this.rawOffsetEnd = o00000o2;
        this.onDrag = o00000o3;
    }

    public final C0933OooO0OO HISPj7KHQ7(boolean z) {
        return z ? this.startInteractionSource : this.endInteractionSource;
    }

    public final void Wja3o2vx62(boolean z, float f, C0941Wja3o2vx62 wja3o2vx62, C8365OooOo0 oooOo0) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "interaction");
        C8255OooO0o0.OooOOO0(oooOo0, "scope");
        ((Function2) this.onDrag.getValue()).invoke(Boolean.valueOf(z), Float.valueOf(f - ((Number) (z ? this.rawOffsetStart : this.rawOffsetEnd).getValue()).floatValue()));
        HISPj7KHQ7.SJowARcXwM(oooOo0, (C9869SJowARcXwM) null, (CoroutineStart) null, new RangeSliderLogic$captureThumb$1(this, z, wja3o2vx62, (C9872eyd3OXAZgV<? super RangeSliderLogic$captureThumb$1>) null), 3);
    }

    public final int eyd3OXAZgV(float f) {
        return Float.compare(Math.abs(((Number) this.rawOffsetStart.getValue()).floatValue() - f), Math.abs(((Number) this.rawOffsetEnd.getValue()).floatValue() - f));
    }
}
