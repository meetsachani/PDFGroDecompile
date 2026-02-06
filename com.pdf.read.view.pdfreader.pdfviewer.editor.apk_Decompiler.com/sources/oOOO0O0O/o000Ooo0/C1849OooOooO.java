package oOOO0O0O.o000ooo0;

import android.util.Log;
import java.io.Writer;

/* renamed from: oOOO0O0O.o000ooo0.OooOooO  reason: case insensitive filesystem */
public final class C1849OooOooO extends Writer {
    private StringBuilder mBuilder = new StringBuilder(128);
    private final String mTag = "FragmentManager";

    public final void Wja3o2vx62() {
        if (this.mBuilder.length() > 0) {
            Log.d(this.mTag, this.mBuilder.toString());
            StringBuilder sb = this.mBuilder;
            sb.delete(0, sb.length());
        }
    }

    public final void close() {
        Wja3o2vx62();
    }

    public final void flush() {
        Wja3o2vx62();
    }

    public final void write(char[] cArr, int i, int i2) {
        for (int i3 = 0; i3 < i2; i3++) {
            char c = cArr[i + i3];
            if (c == 10) {
                Wja3o2vx62();
            } else {
                this.mBuilder.append(c);
            }
        }
    }
}
