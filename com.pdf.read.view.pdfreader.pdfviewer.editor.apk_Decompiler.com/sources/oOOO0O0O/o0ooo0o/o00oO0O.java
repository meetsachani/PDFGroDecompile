package oOOO0O0O.o0OOo0O;

import android.os.Bundle;
import java.util.Arrays;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;

public final class o00oO0O implements C4143OooO0O0 {
    private static final int FIELD_AD_GROUP_INDEX = 5;
    private static final int FIELD_AD_INDEX_IN_AD_GROUP = 6;
    private static final int FIELD_CONTENT_POSITION_MS = 4;
    private static final int FIELD_MEDIA_ITEM = 1;
    private static final int FIELD_MEDIA_ITEM_INDEX = 0;
    private static final int FIELD_PERIOD_INDEX = 2;
    private static final int FIELD_POSITION_MS = 3;
    public final int o0000OO;
    public final Object o0000OO0;
    public final C4184OoooOoO o0000OOO;
    public final Object o0000OOo;
    public final long o0000Oo;
    public final int o0000Oo0;
    public final long o0000OoO;
    public final int o0000o0;
    public final int o0000o0O;

    public o00oO0O(Object obj, int i, C4184OoooOoO ooooOoO, Object obj2, int i2, long j, long j2, int i3, int i4) {
        this.o0000OO0 = obj;
        this.o0000OO = i;
        this.o0000OOO = ooooOoO;
        this.o0000OOo = obj2;
        this.o0000Oo0 = i2;
        this.o0000Oo = j;
        this.o0000OoO = j2;
        this.o0000o0 = i3;
        this.o0000o0O = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || o00oO0O.class != obj.getClass()) {
            return false;
        }
        o00oO0O o00oo0o = (o00oO0O) obj;
        return this.o0000OO == o00oo0o.o0000OO && this.o0000Oo0 == o00oo0o.o0000Oo0 && this.o0000Oo == o00oo0o.o0000Oo && this.o0000OoO == o00oo0o.o0000OoO && this.o0000o0 == o00oo0o.o0000o0 && this.o0000o0O == o00oo0o.o0000o0O && C4651Wja3o2vx62.OooOo00(this.o0000OO0, o00oo0o.o0000OO0) && C4651Wja3o2vx62.OooOo00(this.o0000OOo, o00oo0o.o0000OOo) && C4651Wja3o2vx62.OooOo00(this.o0000OOO, o00oo0o.o0000OOO);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.o0000OO0, Integer.valueOf(this.o0000OO), this.o0000OOO, this.o0000OOo, Integer.valueOf(this.o0000Oo0), Long.valueOf(this.o0000Oo), Long.valueOf(this.o0000OoO), Integer.valueOf(this.o0000o0), Integer.valueOf(this.o0000o0O)});
    }

    public final Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(Integer.toString(0, 36), this.o0000OO);
        C4184OoooOoO ooooOoO = this.o0000OOO;
        if (ooooOoO != null) {
            bundle.putBundle(Integer.toString(1, 36), ooooOoO.toBundle());
        }
        bundle.putInt(Integer.toString(2, 36), this.o0000Oo0);
        bundle.putLong(Integer.toString(3, 36), this.o0000Oo);
        bundle.putLong(Integer.toString(4, 36), this.o0000OoO);
        bundle.putInt(Integer.toString(5, 36), this.o0000o0);
        bundle.putInt(Integer.toString(6, 36), this.o0000o0O);
        return bundle;
    }
}
