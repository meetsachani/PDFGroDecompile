package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui;

import kotlin.Unit;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.oO0oOOoO.C8302SJowARcXwM;
import oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class eyd3OXAZgV implements C8510cWbN6pumKk {
    public final /* synthetic */ C3036Oooo0oO o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ eyd3OXAZgV(C3036Oooo0oO oooo0oO, int i) {
        this.o0000OO0 = i;
        this.o0000OO = oooo0oO;
    }

    public final Object emit(Object obj, C9872eyd3OXAZgV eyd3oxazgv) {
        switch (this.o0000OO0) {
            case 0:
                this.o0000OO.setValue(Integer.valueOf(((Number) obj).intValue()));
                return Unit.INSTANCE;
            case 1:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                this.o0000OO.setValue(bool);
                return Unit.INSTANCE;
            case 2:
                this.o0000OO.setValue((C8302SJowARcXwM) obj);
                return Unit.INSTANCE;
            default:
                this.o0000OO.setValue((C8302SJowARcXwM) obj);
                return Unit.INSTANCE;
        }
    }
}
