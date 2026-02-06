package oOOO0O0O.o0ooO0O0;

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0OOo0O.C4143OooO0O0;
import oOOO0O0O.o0o00OOO.C4776OooO00o;

/* renamed from: oOOO0O0O.o0ooO0O0.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C4868HISPj7KHQ7 implements C4143OooO0O0 {
    private static final int FIELD_CONTENT_RESUME_OFFSET_US = 5;
    private static final int FIELD_COUNT = 1;
    private static final int FIELD_DURATIONS_US = 4;
    private static final int FIELD_IS_SERVER_SIDE_INSERTED = 6;
    private static final int FIELD_ORIGINAL_COUNT = 7;
    private static final int FIELD_STATES = 3;
    private static final int FIELD_TIME_US = 0;
    private static final int FIELD_URIS = 2;
    public static final C4776OooO00o o0000o0O = new C4776OooO00o(28);
    public final int o0000OO;
    public final long o0000OO0;
    public final int o0000OOO;
    public final Uri[] o0000OOo;
    public final long[] o0000Oo;
    public final int[] o0000Oo0;
    public final long o0000OoO;
    public final boolean o0000o0;

    public C4868HISPj7KHQ7(long j, int i, int i2, int[] iArr, Uri[] uriArr, long[] jArr, long j2, boolean z) {
        C3607eyd3OXAZgV.OooO00o(iArr.length == uriArr.length);
        this.o0000OO0 = j;
        this.o0000OO = i;
        this.o0000OOO = i2;
        this.o0000Oo0 = iArr;
        this.o0000OOo = uriArr;
        this.o0000Oo = jArr;
        this.o0000OoO = j2;
        this.o0000o0 = z;
    }

    public final int HISPj7KHQ7(int i) {
        int i2;
        int i3 = i + 1;
        while (true) {
            int[] iArr = this.o0000Oo0;
            if (i3 >= iArr.length || this.o0000o0 || (i2 = iArr[i3]) == 0 || i2 == 1) {
                return i3;
            }
            i3++;
        }
        return i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C4868HISPj7KHQ7.class != obj.getClass()) {
            return false;
        }
        C4868HISPj7KHQ7 hISPj7KHQ7 = (C4868HISPj7KHQ7) obj;
        return this.o0000OO0 == hISPj7KHQ7.o0000OO0 && this.o0000OO == hISPj7KHQ7.o0000OO && this.o0000OOO == hISPj7KHQ7.o0000OOO && Arrays.equals(this.o0000OOo, hISPj7KHQ7.o0000OOo) && Arrays.equals(this.o0000Oo0, hISPj7KHQ7.o0000Oo0) && Arrays.equals(this.o0000Oo, hISPj7KHQ7.o0000Oo) && this.o0000OoO == hISPj7KHQ7.o0000OoO && this.o0000o0 == hISPj7KHQ7.o0000o0;
    }

    public final int hashCode() {
        long j = this.o0000OO0;
        int hashCode = Arrays.hashCode(this.o0000Oo0);
        int hashCode2 = Arrays.hashCode(this.o0000Oo);
        long j2 = this.o0000OoO;
        return ((((hashCode2 + ((hashCode + (((((((this.o0000OO * 31) + this.o0000OOO) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + Arrays.hashCode(this.o0000OOo)) * 31)) * 31)) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + (this.o0000o0 ? 1 : 0);
    }

    public final Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putLong(Integer.toString(0, 36), this.o0000OO0);
        bundle.putInt(Integer.toString(1, 36), this.o0000OO);
        bundle.putInt(Integer.toString(7, 36), this.o0000OOO);
        bundle.putParcelableArrayList(Integer.toString(2, 36), new ArrayList(Arrays.asList(this.o0000OOo)));
        bundle.putIntArray(Integer.toString(3, 36), this.o0000Oo0);
        bundle.putLongArray(Integer.toString(4, 36), this.o0000Oo);
        bundle.putLong(Integer.toString(5, 36), this.o0000OoO);
        bundle.putBoolean(Integer.toString(6, 36), this.o0000o0);
        return bundle;
    }
}
