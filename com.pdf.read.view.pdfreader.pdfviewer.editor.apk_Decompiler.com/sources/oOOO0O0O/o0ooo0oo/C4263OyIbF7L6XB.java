package oOOO0O0O.o0OOo0Oo;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.ironsource.mediationsdk.logger.IronSourceError;
import oOOO0O0O.o0OOo0O.C4143OooO0O0;

/* renamed from: oOOO0O0O.o0OOo0Oo.OyIbF7L6XB  reason: case insensitive filesystem */
public final class C4263OyIbF7L6XB implements C4143OooO0O0 {
    private static final int FIELD_ALLOWED_CAPTURE_POLICY = 3;
    private static final int FIELD_CONTENT_TYPE = 0;
    private static final int FIELD_FLAGS = 1;
    private static final int FIELD_SPATIALIZATION_BEHAVIOR = 4;
    private static final int FIELD_USAGE = 2;
    public static final C4263OyIbF7L6XB o0000Oo = new C4265SJowARcXwM().HISPj7KHQ7();
    @Nullable
    private C4267cWbN6pumKk audioAttributesV21;
    public final int o0000OO;
    public final int o0000OO0;
    public final int o0000OOO;
    public final int o0000OOo;
    public final int o0000Oo0;

    public C4263OyIbF7L6XB(int i, int i2, int i3, int i4, int i5) {
        this.o0000OO0 = i;
        this.o0000OO = i2;
        this.o0000OOO = i3;
        this.o0000OOo = i4;
        this.o0000Oo0 = i5;
    }

    public final C4267cWbN6pumKk HISPj7KHQ7() {
        if (this.audioAttributesV21 == null) {
            this.audioAttributesV21 = new C4267cWbN6pumKk(this);
        }
        return this.audioAttributesV21;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C4263OyIbF7L6XB.class != obj.getClass()) {
            return false;
        }
        C4263OyIbF7L6XB oyIbF7L6XB = (C4263OyIbF7L6XB) obj;
        return this.o0000OO0 == oyIbF7L6XB.o0000OO0 && this.o0000OO == oyIbF7L6XB.o0000OO && this.o0000OOO == oyIbF7L6XB.o0000OOO && this.o0000OOo == oyIbF7L6XB.o0000OOo && this.o0000Oo0 == oyIbF7L6XB.o0000Oo0;
    }

    public final int hashCode() {
        return ((((((((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.o0000OO0) * 31) + this.o0000OO) * 31) + this.o0000OOO) * 31) + this.o0000OOo) * 31) + this.o0000Oo0;
    }

    public final Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(Integer.toString(0, 36), this.o0000OO0);
        bundle.putInt(Integer.toString(1, 36), this.o0000OO);
        bundle.putInt(Integer.toString(2, 36), this.o0000OOO);
        bundle.putInt(Integer.toString(3, 36), this.o0000OOo);
        bundle.putInt(Integer.toString(4, 36), this.o0000Oo0);
        return bundle;
    }
}
