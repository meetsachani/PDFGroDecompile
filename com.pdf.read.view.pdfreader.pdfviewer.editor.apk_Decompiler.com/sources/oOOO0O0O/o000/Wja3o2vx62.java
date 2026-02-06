package oOOO0O0O.o000;

import android.graphics.Shader;
import android.text.TextPaint;
import oOOO0O0O.o00000OO.R7N8DF4OVS;
import oOOO0O0O.o00000OO.eyd3OXAZgV;
import oOOO0O0O.o00000Oo.C1089OooO0Oo;
import oOOO0O0O.o00000Oo.C1090OooO0o0;
import oOOO0O0O.o00000Oo.C1112Oooo0OO;
import oOOO0O0O.o00000Oo.C1114Oooo0o0;
import oOOO0O0O.o00000Oo.C1115Oooo0oO;
import oOOO0O0O.o00000Oo.OooOO0O;
import oOOO0O0O.o000O0o.SJowARcXwM;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class Wja3o2vx62 extends TextPaint {
    private C1089OooO0Oo brush;
    private R7N8DF4OVS brushSize;
    private C1114Oooo0o0 shadow = C1114Oooo0o0.None;
    private SJowARcXwM textDecoration = SJowARcXwM.None;

    public Wja3o2vx62(float f) {
        super(1);
        this.density = f;
    }

    public final void DxDJysLV5r(SJowARcXwM sJowARcXwM) {
        if (sJowARcXwM == null) {
            sJowARcXwM = SJowARcXwM.None;
        }
        if (!C8255OooO0o0.OooO0o(this.textDecoration, sJowARcXwM)) {
            this.textDecoration = sJowARcXwM;
            setUnderlineText(sJowARcXwM.DxDJysLV5r(SJowARcXwM.Underline));
            setStrikeThruText(this.textDecoration.DxDJysLV5r(SJowARcXwM.LineThrough));
        }
    }

    public final void HISPj7KHQ7(C1089OooO0Oo oooO0Oo, long j) {
        if (oooO0Oo == null) {
            setShader((Shader) null);
            return;
        }
        boolean z = false;
        if (C8255OooO0o0.OooO0o(this.brush, oooO0Oo)) {
            R7N8DF4OVS r7n8df4ovs = this.brushSize;
            if (r7n8df4ovs == null ? false : R7N8DF4OVS.DxDJysLV5r(r7n8df4ovs.OooO00o(), j)) {
                return;
            }
        }
        this.brush = oooO0Oo;
        this.brushSize = new R7N8DF4OVS(j);
        if (oooO0Oo instanceof C1115Oooo0oO) {
            setShader((Shader) null);
            Wja3o2vx62(((C1115Oooo0oO) oooO0Oo).Wja3o2vx62());
        } else if (oooO0Oo instanceof C1112Oooo0OO) {
            int i = R7N8DF4OVS.HISPj7KHQ7;
            if (j != R7N8DF4OVS.Unspecified) {
                z = true;
            }
            if (z) {
                setShader(((C1090OooO0o0) ((C1112Oooo0OO) oooO0Oo)).HISPj7KHQ7);
            }
        }
    }

    public final void Wja3o2vx62(long j) {
        int o0000O00;
        int i = OooOO0O.HISPj7KHQ7;
        if (j != OooOO0O.Unspecified && getColor() != (o0000O00 = C6676OooO0o.o0000O00(j))) {
            setColor(o0000O00);
        }
    }

    public final void eyd3OXAZgV(C1114Oooo0o0 oooo0o0) {
        if (oooo0o0 == null) {
            int i = C1114Oooo0o0.HISPj7KHQ7;
            oooo0o0 = C1114Oooo0o0.None;
        }
        if (!C8255OooO0o0.OooO0o(this.shadow, oooo0o0)) {
            this.shadow = oooo0o0;
            int i2 = C1114Oooo0o0.HISPj7KHQ7;
            if (C8255OooO0o0.OooO0o(oooo0o0, C1114Oooo0o0.None)) {
                clearShadowLayer();
            } else {
                setShadowLayer(this.shadow.Wja3o2vx62(), eyd3OXAZgV.R7N8DF4OVS(this.shadow.DxDJysLV5r()), eyd3OXAZgV.cWbN6pumKk(this.shadow.DxDJysLV5r()), C6676OooO0o.o0000O00(this.shadow.eyd3OXAZgV()));
            }
        }
    }
}
