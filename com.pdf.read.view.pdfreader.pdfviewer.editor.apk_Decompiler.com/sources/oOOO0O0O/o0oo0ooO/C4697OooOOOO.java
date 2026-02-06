package oOOO0O0O.o0Oo0OoO;

import android.os.Bundle;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import oOOO0O0O.o0OOo0O.C4143OooO0O0;

/* renamed from: oOOO0O0O.o0Oo0OoO.OooOOOO  reason: case insensitive filesystem */
public final class C4697OooOOOO implements C4143OooO0O0 {
    private static final int DEFAULT_HEIGHT = 0;
    private static final float DEFAULT_PIXEL_WIDTH_HEIGHT_RATIO = 1.0f;
    private static final int DEFAULT_UNAPPLIED_ROTATION_DEGREES = 0;
    private static final int DEFAULT_WIDTH = 0;
    private static final int FIELD_HEIGHT = 1;
    private static final int FIELD_PIXEL_WIDTH_HEIGHT_RATIO = 3;
    private static final int FIELD_UNAPPLIED_ROTATION_DEGREES = 2;
    private static final int FIELD_WIDTH = 0;
    public static final C4697OooOOOO o0000Oo0 = new C4697OooOOOO(0, 1.0f, 0, 0);
    public final int o0000OO;
    public final int o0000OO0;
    public final int o0000OOO;
    public final float o0000OOo;

    public C4697OooOOOO(int i, float f, int i2, int i3) {
        this.o0000OO0 = i;
        this.o0000OO = i2;
        this.o0000OOO = i3;
        this.o0000OOo = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4697OooOOOO)) {
            return false;
        }
        C4697OooOOOO oooOOOO = (C4697OooOOOO) obj;
        return this.o0000OO0 == oooOOOO.o0000OO0 && this.o0000OO == oooOOOO.o0000OO && this.o0000OOO == oooOOOO.o0000OOO && this.o0000OOo == oooOOOO.o0000OOo;
    }

    public final int hashCode() {
        return Float.floatToRawIntBits(this.o0000OOo) + ((((((Sdk$SDKError.Reason.AD_RESPONSE_TIMED_OUT_VALUE + this.o0000OO0) * 31) + this.o0000OO) * 31) + this.o0000OOO) * 31);
    }

    public final Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(Integer.toString(0, 36), this.o0000OO0);
        bundle.putInt(Integer.toString(1, 36), this.o0000OO);
        bundle.putInt(Integer.toString(2, 36), this.o0000OOO);
        bundle.putFloat(Integer.toString(3, 36), this.o0000OOo);
        return bundle;
    }
}
