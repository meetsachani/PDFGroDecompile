package oOOO0O0O.o00OOO;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import oOOO0O0O.o0OO.SJowARcXwM;

/* renamed from: oOOO0O0O.o00OOO.Oooo0OO  reason: case insensitive filesystem */
public final class C2318Oooo0OO {
    public final Object DxDJysLV5r;
    public final int HISPj7KHQ7;
    public final String Wja3o2vx62;
    public final Object eyd3OXAZgV;

    public C2318Oooo0OO(int i, String str, String str2, String str3) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = str;
        this.eyd3OXAZgV = str2;
        this.DxDJysLV5r = str3;
    }

    public int HISPj7KHQ7() {
        int i = this.HISPj7KHQ7;
        if (i != 2) {
            return i != 3 ? 0 : 512;
        }
        return 2048;
    }

    public C2318Oooo0OO(int i, SJowARcXwM sJowARcXwM, SJowARcXwM sJowARcXwM2, String str) {
        this.HISPj7KHQ7 = i;
        this.eyd3OXAZgV = sJowARcXwM;
        this.DxDJysLV5r = sJowARcXwM2;
        this.Wja3o2vx62 = str;
    }

    public C2318Oooo0OO(int i, String str, int i2, ArrayList arrayList, byte[] bArr) {
        List list;
        this.Wja3o2vx62 = str;
        this.HISPj7KHQ7 = i2;
        if (arrayList == null) {
            list = Collections.emptyList();
        } else {
            list = Collections.unmodifiableList(arrayList);
        }
        this.eyd3OXAZgV = list;
        this.DxDJysLV5r = bArr;
    }
}
