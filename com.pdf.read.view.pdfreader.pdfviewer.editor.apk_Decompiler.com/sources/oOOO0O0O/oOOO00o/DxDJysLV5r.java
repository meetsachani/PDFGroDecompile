package oOOO0O0O.Oooo00O;

import androidx.activity.compose.BsUTWEAMAI;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.Oooo000.OooOo00;
import oOOO0O0O.Oooo000.Wja3o2vx62;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoo0.C8507R7N8DF4OVS;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class DxDJysLV5r extends OooOo00 {
    private Function2<? super C8507R7N8DF4OVS, ? super C9872eyd3OXAZgV<? super Unit>, ? extends Object> currentOnBack;
    private boolean isActive;
    private BsUTWEAMAI onBackInstance;
    private C8365OooOo0 onBackScope;

    public DxDJysLV5r(boolean z, C8365OooOo0 oooOo0, Function2 function2) {
        super(z);
        this.onBackScope = oooOo0;
        this.currentOnBack = function2;
    }

    public final void BsUTWEAMAI(Wja3o2vx62 wja3o2vx62) {
        super.BsUTWEAMAI(wja3o2vx62);
        BsUTWEAMAI bsUTWEAMAI = this.onBackInstance;
        if (bsUTWEAMAI != null) {
            bsUTWEAMAI.BsUTWEAMAI(wja3o2vx62);
        }
    }

    public final void DxDJysLV5r() {
        BsUTWEAMAI bsUTWEAMAI = this.onBackInstance;
        if (bsUTWEAMAI != null && !bsUTWEAMAI.DxDJysLV5r()) {
            bsUTWEAMAI.HISPj7KHQ7();
            this.onBackInstance = null;
        }
        if (this.onBackInstance == null) {
            this.onBackInstance = new BsUTWEAMAI(this.onBackScope, false, this.currentOnBack, this);
        }
        BsUTWEAMAI bsUTWEAMAI2 = this.onBackInstance;
        if (bsUTWEAMAI2 != null) {
            bsUTWEAMAI2.Wja3o2vx62();
        }
        BsUTWEAMAI bsUTWEAMAI3 = this.onBackInstance;
        if (bsUTWEAMAI3 != null) {
            bsUTWEAMAI3.R7N8DF4OVS();
        }
        this.isActive = false;
    }

    public final void OooO0OO(Function2 function2) {
        this.currentOnBack = function2;
    }

    public final void OooO0Oo(boolean z) {
        BsUTWEAMAI bsUTWEAMAI;
        if (!z && !this.isActive && cWbN6pumKk() && (bsUTWEAMAI = this.onBackInstance) != null) {
            bsUTWEAMAI.HISPj7KHQ7();
        }
        OooO00o(z);
    }

    public final void OooO0o0(C8365OooOo0 oooOo0) {
        this.onBackScope = oooOo0;
    }

    public final void R7N8DF4OVS(Wja3o2vx62 wja3o2vx62) {
        super.R7N8DF4OVS(wja3o2vx62);
        BsUTWEAMAI bsUTWEAMAI = this.onBackInstance;
        if (bsUTWEAMAI != null) {
            bsUTWEAMAI.HISPj7KHQ7();
        }
        if (cWbN6pumKk()) {
            this.onBackInstance = new BsUTWEAMAI(this.onBackScope, true, this.currentOnBack, this);
        }
        this.isActive = true;
    }

    public final void eyd3OXAZgV() {
        BsUTWEAMAI bsUTWEAMAI = this.onBackInstance;
        if (bsUTWEAMAI != null) {
            bsUTWEAMAI.HISPj7KHQ7();
        }
        BsUTWEAMAI bsUTWEAMAI2 = this.onBackInstance;
        if (bsUTWEAMAI2 != null) {
            bsUTWEAMAI2.R7N8DF4OVS();
        }
        this.isActive = false;
    }
}
