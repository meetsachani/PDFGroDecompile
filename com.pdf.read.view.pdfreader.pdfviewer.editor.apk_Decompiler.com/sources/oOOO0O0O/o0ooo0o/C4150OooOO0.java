package oOOO0O0O.o0OOo0O;

import android.os.Bundle;
import com.ironsource.mediationsdk.logger.IronSourceError;

/* renamed from: oOOO0O0O.o0OOo0O.OooOO0  reason: case insensitive filesystem */
public final class C4150OooOO0 implements C4143OooO0O0 {
    private static final int FIELD_MAX_VOLUME = 2;
    private static final int FIELD_MIN_VOLUME = 1;
    private static final int FIELD_PLAYBACK_TYPE = 0;
    public final int o0000OO;
    public final int o0000OO0;
    public final int o0000OOO;

    public C4150OooOO0(int i, int i2, int i3) {
        this.o0000OO0 = i;
        this.o0000OO = i2;
        this.o0000OOO = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4150OooOO0)) {
            return false;
        }
        C4150OooOO0 oooOO0 = (C4150OooOO0) obj;
        return this.o0000OO0 == oooOO0.o0000OO0 && this.o0000OO == oooOO0.o0000OO && this.o0000OOO == oooOO0.o0000OOO;
    }

    public final int hashCode() {
        return ((((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.o0000OO0) * 31) + this.o0000OO) * 31) + this.o0000OOO;
    }

    public final Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(Integer.toString(0, 36), this.o0000OO0);
        bundle.putInt(Integer.toString(1, 36), this.o0000OO);
        bundle.putInt(Integer.toString(2, 36), this.o0000OOO);
        return bundle;
    }
}
