package oOOO0O0O.Oooo000;

import android.content.res.Resources;
import kotlin.jvm.functions.Function1;

/* renamed from: oOOO0O0O.Oooo000.OooOoo0  reason: case insensitive filesystem */
public final class C0602OooOoo0 {
    private final int darkScrim;
    private final Function1<Resources, Boolean> detectDarkMode;
    private final int lightScrim;
    private final int nightMode = 0;

    public C0602OooOoo0(int i, int i2, Function1 function1) {
        this.lightScrim = i;
        this.darkScrim = i2;
        this.detectDarkMode = function1;
    }

    public final int DxDJysLV5r(boolean z) {
        if (this.nightMode == 0) {
            return 0;
        }
        return z ? this.darkScrim : this.lightScrim;
    }

    public final Function1 HISPj7KHQ7() {
        return this.detectDarkMode;
    }

    public final int Wja3o2vx62() {
        return this.nightMode;
    }

    public final int eyd3OXAZgV(boolean z) {
        return z ? this.darkScrim : this.lightScrim;
    }
}
