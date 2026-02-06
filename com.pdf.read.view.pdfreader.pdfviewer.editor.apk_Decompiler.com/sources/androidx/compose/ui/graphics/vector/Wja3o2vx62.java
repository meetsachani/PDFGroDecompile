package androidx.compose.ui.graphics.vector;

import androidx.compose.runtime.BsUTWEAMAI;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o00000OO.R7N8DF4OVS;
import oOOO0O0O.o00000Oo.C1093OooOO0o;
import oOOO0O0O.o00000oo.C1139HISPj7KHQ7;
import oOOO0O0O.o00000oo.C1160OooOo0;
import oOOO0O0O.o00000oo.C1171Wja3o2vx62;
import oOOO0O0O.o0000Ooo.C1286SJowARcXwM;
import oOOO0O0O.o00oO0o.C3031Oooo00o;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;

public final class Wja3o2vx62 extends C1160OooOo0 {
    private final C1139HISPj7KHQ7 cacheDrawScope = new C1139HISPj7KHQ7();
    private final Function1<C1286SJowARcXwM, Unit> drawVectorBlock = new VectorComponent$drawVectorBlock$1(this);
    private final C3036Oooo0oO intrinsicColorFilter$delegate = BsUTWEAMAI.cWbN6pumKk((Object) null, C3031Oooo00o.o0000Oo);
    private Function0<Unit> invalidateCallback = VectorComponent$invalidateCallback$1.INSTANCE;
    private boolean isDirty = true;
    private long previousDrawSize = R7N8DF4OVS.Unspecified;
    private final C1171Wja3o2vx62 root;
    private float viewportHeight;
    private float viewportWidth;

    public Wja3o2vx62() {
        C1171Wja3o2vx62 wja3o2vx62 = new C1171Wja3o2vx62();
        wja3o2vx62.OooO0OO(0.0f);
        wja3o2vx62.OooO0Oo(0.0f);
        wja3o2vx62.DxDJysLV5r(new VectorComponent$root$1$1(this));
        this.root = wja3o2vx62;
    }

    public final void BsUTWEAMAI() {
        this.isDirty = true;
        this.invalidateCallback.invoke();
    }

    public final void HISPj7KHQ7(C1286SJowARcXwM sJowARcXwM) {
        C8255OooO0o0.OooOOO0(sJowARcXwM, "<this>");
        R7N8DF4OVS(sJowARcXwM, 1.0f, (C1093OooOO0o) null);
    }

    public final float OooO00o() {
        return this.viewportWidth;
    }

    public final void OooO0O0(C1093OooOO0o oooOO0o) {
        this.intrinsicColorFilter$delegate.setValue(oooOO0o);
    }

    public final void OooO0OO(Function0 function0) {
        this.invalidateCallback = function0;
    }

    public final void OooO0Oo(String str) {
        C8255OooO0o0.OooOOO0(str, "value");
        this.root.OooO0O0(str);
    }

    public final void OooO0o(float f) {
        if (this.viewportWidth != f) {
            this.viewportWidth = f;
            BsUTWEAMAI();
        }
    }

    public final void OooO0o0(float f) {
        if (this.viewportHeight != f) {
            this.viewportHeight = f;
            BsUTWEAMAI();
        }
    }

    public final float OyIbF7L6XB() {
        return this.viewportHeight;
    }

    public final void R7N8DF4OVS(C1286SJowARcXwM sJowARcXwM, float f, C1093OooOO0o oooOO0o) {
        C8255OooO0o0.OooOOO0(sJowARcXwM, "<this>");
        if (oooOO0o == null) {
            oooOO0o = cWbN6pumKk();
        }
        if (this.isDirty || !R7N8DF4OVS.DxDJysLV5r(this.previousDrawSize, sJowARcXwM.SJowARcXwM())) {
            this.root.OooO0o(R7N8DF4OVS.cWbN6pumKk(sJowARcXwM.SJowARcXwM()) / this.viewportWidth);
            this.root.OooO0oO(R7N8DF4OVS.BsUTWEAMAI(sJowARcXwM.SJowARcXwM()) / this.viewportHeight);
            this.cacheDrawScope.HISPj7KHQ7(C9591OooOO0o.eyd3OXAZgV((int) ((float) Math.ceil((double) R7N8DF4OVS.cWbN6pumKk(sJowARcXwM.SJowARcXwM()))), (int) ((float) Math.ceil((double) R7N8DF4OVS.BsUTWEAMAI(sJowARcXwM.SJowARcXwM())))), sJowARcXwM, sJowARcXwM.getLayoutDirection(), this.drawVectorBlock);
            this.isDirty = false;
            this.previousDrawSize = sJowARcXwM.SJowARcXwM();
        }
        this.cacheDrawScope.Wja3o2vx62(sJowARcXwM, f, oooOO0o);
    }

    public final C1171Wja3o2vx62 SJowARcXwM() {
        return this.root;
    }

    public final C1093OooOO0o cWbN6pumKk() {
        return (C1093OooOO0o) this.intrinsicColorFilter$delegate.getValue();
    }

    public final String toString() {
        String str = "Params: \tname: " + this.root.BsUTWEAMAI() + "\n\tviewportWidth: " + this.viewportWidth + "\n\tviewportHeight: " + this.viewportHeight + "\n";
        C8255OooO0o0.OooOO0o(str, "StringBuilder().apply(builderAction).toString()");
        return str;
    }
}
