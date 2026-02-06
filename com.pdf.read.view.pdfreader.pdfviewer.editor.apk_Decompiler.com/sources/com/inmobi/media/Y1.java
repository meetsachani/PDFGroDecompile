package com.inmobi.media;

import android.util.Base64;
import androidx.core.app.NotificationCompat;
import java.util.BitSet;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class Y1 {
    public BitSet a;

    public final void a(String str) {
        byte[] bArr;
        BitSet bitSet;
        C8255OooO0o0.OooOOO0(str, "b64String");
        try {
            bArr = Base64.decode(str, 0);
        } catch (Exception e) {
            C6058w5 w5Var = C6058w5.a;
            C6058w5.d.a(C5765c5.a(e, NotificationCompat.CATEGORY_EVENT));
            bArr = null;
        }
        if (bArr != null) {
            if (E3.a.F()) {
                bitSet = BitSet.valueOf(bArr);
            } else {
                BitSet bitSet2 = new BitSet(bArr.length * 8);
                int i = 0;
                for (byte b2 : bArr) {
                    int i2 = 0;
                    while (i2 < 8) {
                        int i3 = i + 1;
                        bitSet2.set(i, ((b2 >> ((byte) i2)) & 1) == 1);
                        i2++;
                        i = i3;
                    }
                }
                bitSet = bitSet2;
            }
            this.a = bitSet;
        }
    }
}
