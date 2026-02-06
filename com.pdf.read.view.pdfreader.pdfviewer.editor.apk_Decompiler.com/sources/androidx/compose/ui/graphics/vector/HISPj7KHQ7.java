package androidx.compose.ui.graphics.vector;

import java.util.List;
import kotlin.LazyThreadSafetyMode;
import oOOO0O0O.o00000Oo.C1089OooO0Oo;
import oOOO0O0O.o00000Oo.C1101OooOoO;
import oOOO0O0O.o00000Oo.C1104OooOoo;
import oOOO0O0O.o00000Oo.SJowARcXwM;
import oOOO0O0O.o00000Oo.cWbN6pumKk;
import oOOO0O0O.o00000oo.C1157OooOOo0;
import oOOO0O0O.o00000oo.C1160OooOo0;
import oOOO0O0O.o00000oo.C1161OooOo00;
import oOOO0O0O.o00000oo.C1164OooOoO;
import oOOO0O0O.o0000Ooo.C1283OooO0Oo;
import oOOO0O0O.o0000Ooo.C1286SJowARcXwM;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class HISPj7KHQ7 extends C1160OooOo0 {
    private C1089OooO0Oo fill;
    private float fillAlpha = 1.0f;
    private boolean isPathDirty = true;
    private boolean isStrokeDirty = true;
    private boolean isTrimPathDirty = true;
    private String name = "";
    private final C1161OooOo00 parser = new C1161OooOo00();
    private final C1101OooOoO path = C3595DxDJysLV5r.HISPj7KHQ7();
    private List<? extends C1157OooOOo0> pathData = C1164OooOoO.BsUTWEAMAI();
    private int pathFillType = C1164OooOoO.Wja3o2vx62();
    private final C8218SJowARcXwM pathMeasure$delegate = kotlin.HISPj7KHQ7.HISPj7KHQ7(LazyThreadSafetyMode.NONE, PathComponent$pathMeasure$2.INSTANCE);
    private final C1101OooOoO renderPath = C3595DxDJysLV5r.HISPj7KHQ7();
    private C1089OooO0Oo stroke;
    private float strokeAlpha = 1.0f;
    private int strokeLineCap = C1164OooOoO.eyd3OXAZgV();
    private int strokeLineJoin = C1164OooOoO.DxDJysLV5r();
    private float strokeLineMiter = 4.0f;
    private float strokeLineWidth;
    private C1283OooO0Oo strokeStyle;
    private float trimPathEnd = 1.0f;
    private float trimPathOffset;
    private float trimPathStart;

    public final void BsUTWEAMAI(C1089OooO0Oo oooO0Oo) {
        this.fill = oooO0Oo;
        eyd3OXAZgV();
    }

    public final void HISPj7KHQ7(C1286SJowARcXwM sJowARcXwM) {
        C8255OooO0o0.OooOOO0(sJowARcXwM, "<this>");
        if (this.isPathDirty) {
            this.parser.eyd3OXAZgV();
            ((cWbN6pumKk) this.path).OooOO0();
            C1161OooOo00 oooOo00 = this.parser;
            oooOo00.Wja3o2vx62(this.pathData);
            oooOo00.cWbN6pumKk(this.path);
            OooOO0();
        } else if (this.isTrimPathDirty) {
            OooOO0();
        }
        this.isPathDirty = false;
        this.isTrimPathDirty = false;
        C1089OooO0Oo oooO0Oo = this.fill;
        if (oooO0Oo != null) {
            C1286SJowARcXwM.OooOo0o(sJowARcXwM, this.renderPath, oooO0Oo, this.fillAlpha, (C1283OooO0Oo) null, 0, 56);
        }
        C1089OooO0Oo oooO0Oo2 = this.stroke;
        if (oooO0Oo2 != null) {
            C1283OooO0Oo oooO0Oo3 = this.strokeStyle;
            if (this.isStrokeDirty || oooO0Oo3 == null) {
                oooO0Oo3 = new C1283OooO0Oo(this.strokeLineCap, this.strokeLineJoin, this.strokeLineWidth, this.strokeLineMiter, 16);
                this.strokeStyle = oooO0Oo3;
                this.isStrokeDirty = false;
            }
            C1283OooO0Oo oooO0Oo4 = oooO0Oo3;
            C1286SJowARcXwM.OooOo0o(sJowARcXwM, this.renderPath, oooO0Oo2, this.strokeAlpha, oooO0Oo4, 0, 48);
        }
    }

    public final void OooO(float f) {
        if (this.trimPathStart != f) {
            this.trimPathStart = f;
            this.isTrimPathDirty = true;
            eyd3OXAZgV();
        }
    }

    public final void OooO00o(C1089OooO0Oo oooO0Oo) {
        this.stroke = oooO0Oo;
        eyd3OXAZgV();
    }

    public final void OooO0O0(float f) {
        this.strokeAlpha = f;
        eyd3OXAZgV();
    }

    public final void OooO0OO(int i) {
        this.strokeLineCap = i;
        this.isStrokeDirty = true;
        eyd3OXAZgV();
    }

    public final void OooO0Oo(int i) {
        this.strokeLineJoin = i;
        this.isStrokeDirty = true;
        eyd3OXAZgV();
    }

    public final void OooO0o(float f) {
        this.strokeLineWidth = f;
        eyd3OXAZgV();
    }

    public final void OooO0o0(float f) {
        this.strokeLineMiter = f;
        this.isStrokeDirty = true;
        eyd3OXAZgV();
    }

    public final void OooO0oO(float f) {
        if (this.trimPathEnd != f) {
            this.trimPathEnd = f;
            this.isTrimPathDirty = true;
            eyd3OXAZgV();
        }
    }

    public final void OooO0oo(float f) {
        if (this.trimPathOffset != f) {
            this.trimPathOffset = f;
            this.isTrimPathDirty = true;
            eyd3OXAZgV();
        }
    }

    public final void OooOO0() {
        ((cWbN6pumKk) this.renderPath).OooOO0();
        if (this.trimPathStart == 0.0f && this.trimPathEnd == 1.0f) {
            C1101OooOoO.HISPj7KHQ7(this.renderPath, this.path);
            return;
        }
        ((SJowARcXwM) ((C1104OooOoo) this.pathMeasure$delegate.getValue())).eyd3OXAZgV(this.path);
        float HISPj7KHQ7 = ((SJowARcXwM) ((C1104OooOoo) this.pathMeasure$delegate.getValue())).HISPj7KHQ7();
        float f = this.trimPathStart;
        float f2 = this.trimPathOffset;
        float f3 = ((f + f2) % 1.0f) * HISPj7KHQ7;
        float f4 = ((this.trimPathEnd + f2) % 1.0f) * HISPj7KHQ7;
        if (f3 > f4) {
            ((SJowARcXwM) ((C1104OooOoo) this.pathMeasure$delegate.getValue())).Wja3o2vx62(f3, HISPj7KHQ7, this.renderPath);
            ((SJowARcXwM) ((C1104OooOoo) this.pathMeasure$delegate.getValue())).Wja3o2vx62(0.0f, f4, this.renderPath);
            return;
        }
        ((SJowARcXwM) ((C1104OooOoo) this.pathMeasure$delegate.getValue())).Wja3o2vx62(f3, f4, this.renderPath);
    }

    public final void OyIbF7L6XB(int i) {
        this.pathFillType = i;
        ((cWbN6pumKk) this.renderPath).OooOO0O(i);
        eyd3OXAZgV();
    }

    public final void R7N8DF4OVS(float f) {
        this.fillAlpha = f;
        eyd3OXAZgV();
    }

    public final void SJowARcXwM(List list) {
        C8255OooO0o0.OooOOO0(list, "value");
        this.pathData = list;
        this.isPathDirty = true;
        eyd3OXAZgV();
    }

    public final void cWbN6pumKk(String str) {
        C8255OooO0o0.OooOOO0(str, "value");
        this.name = str;
        eyd3OXAZgV();
    }

    public final String toString() {
        return this.path.toString();
    }
}
