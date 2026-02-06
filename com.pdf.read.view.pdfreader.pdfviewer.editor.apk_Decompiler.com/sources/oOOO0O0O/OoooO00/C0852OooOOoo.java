package oOOO0O0O.Ooooo00;

import com.google.logging.type.LogSeverity;
import java.util.LinkedHashMap;
import java.util.Map;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.Ooooo00.OooOOoo  reason: case insensitive filesystem */
public final class C0852OooOOoo {
    private int delayMillis;
    private int durationMillis = LogSeverity.NOTICE_VALUE;
    private final Map<Integer, C0850OooOOo> keyframes = new LinkedHashMap();

    public final void BsUTWEAMAI(int i) {
        this.durationMillis = i;
    }

    public final Map DxDJysLV5r() {
        return this.keyframes;
    }

    public final C0850OooOOo HISPj7KHQ7(int i, Float f) {
        C0850OooOOo oooOOo = new C0850OooOOo(f);
        this.keyframes.put(Integer.valueOf(i), oooOOo);
        return oooOOo;
    }

    public final int Wja3o2vx62() {
        return this.delayMillis;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0852OooOOoo) {
            C0852OooOOoo oooOOoo = (C0852OooOOoo) obj;
            return this.delayMillis == oooOOoo.delayMillis && this.durationMillis == oooOOoo.durationMillis && C8255OooO0o0.OooO0o(this.keyframes, oooOOoo.keyframes);
        }
    }

    public final int eyd3OXAZgV() {
        return this.durationMillis;
    }

    public final int hashCode() {
        return this.keyframes.hashCode() + (((this.durationMillis * 31) + this.delayMillis) * 31);
    }
}
