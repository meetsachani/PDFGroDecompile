package oOOO0O0O.o000oo0o;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.nio.ByteBuffer;
import oOOO0O0O.o000oo.C1755HISPj7KHQ7;

/* renamed from: oOOO0O0O.o000oo0o.OooOooo  reason: case insensitive filesystem */
public final class C1788OooOooo {
    private static final ThreadLocal<C1755HISPj7KHQ7> sMetadataItem = new ThreadLocal<>();
    private volatile int mCache = 0;
    private final int mIndex;
    private final C1786OooOoo0 mMetadataRepo;

    public C1788OooOooo(C1786OooOoo0 oooOoo0, int i) {
        this.mMetadataRepo = oooOoo0;
        this.mIndex = i;
    }

    /* JADX WARNING: type inference failed for: r1v3, types: [java.lang.Object, oOOO0O0O.o000oo.eyd3OXAZgV] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.o000oo.C1755HISPj7KHQ7 BsUTWEAMAI() {
        /*
            r5 = this;
            java.lang.ThreadLocal<oOOO0O0O.o000oo.HISPj7KHQ7> r0 = sMetadataItem
            java.lang.Object r1 = r0.get()
            oOOO0O0O.o000oo.HISPj7KHQ7 r1 = (oOOO0O0O.o000oo.C1755HISPj7KHQ7) r1
            if (r1 != 0) goto L_0x0012
            oOOO0O0O.o000oo.HISPj7KHQ7 r1 = new oOOO0O0O.o000oo.HISPj7KHQ7
            r1.<init>()
            r0.set(r1)
        L_0x0012:
            oOOO0O0O.o000oo0o.OooOoo0 r0 = r5.mMetadataRepo
            oOOO0O0O.o000oo.Wja3o2vx62 r0 = r0.Wja3o2vx62()
            int r2 = r5.mIndex
            r3 = 6
            int r3 = r0.HISPj7KHQ7(r3)
            if (r3 == 0) goto L_0x003c
            int r4 = r0.HISPj7KHQ7
            int r3 = r3 + r4
            java.nio.ByteBuffer r4 = r0.Wja3o2vx62
            int r4 = r4.getInt(r3)
            int r4 = r4 + r3
            int r4 = r4 + 4
            int r2 = r2 * 4
            int r2 = r2 + r4
            java.nio.ByteBuffer r3 = r0.Wja3o2vx62
            int r3 = r3.getInt(r2)
            int r3 = r3 + r2
            java.nio.ByteBuffer r0 = r0.Wja3o2vx62
            r1.Wja3o2vx62(r3, r0)
        L_0x003c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o000oo0o.C1788OooOooo.BsUTWEAMAI():oOOO0O0O.o000oo.HISPj7KHQ7");
    }

    public final int DxDJysLV5r() {
        return this.mCache & 3;
    }

    public final void HISPj7KHQ7(Canvas canvas, float f, float f2, Paint paint) {
        Typeface BsUTWEAMAI = this.mMetadataRepo.BsUTWEAMAI();
        Typeface typeface = paint.getTypeface();
        paint.setTypeface(BsUTWEAMAI);
        Canvas canvas2 = canvas;
        canvas2.drawText(this.mMetadataRepo.HISPj7KHQ7(), this.mIndex * 2, 2, f, f2, paint);
        paint.setTypeface(typeface);
    }

    public final boolean R7N8DF4OVS() {
        return (this.mCache & 4) > 0;
    }

    public final void SJowARcXwM(boolean z) {
        int i = this.mCache & 4;
        this.mCache = z ? i | 2 : i | 1;
    }

    public final int Wja3o2vx62(int i) {
        C1755HISPj7KHQ7 BsUTWEAMAI = BsUTWEAMAI();
        int HISPj7KHQ7 = BsUTWEAMAI.HISPj7KHQ7(16);
        if (HISPj7KHQ7 == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = BsUTWEAMAI.Wja3o2vx62;
        int i2 = HISPj7KHQ7 + BsUTWEAMAI.HISPj7KHQ7;
        return byteBuffer.getInt((i * 4) + byteBuffer.getInt(i2) + i2 + 4);
    }

    public final void cWbN6pumKk() {
        this.mCache = (this.mCache & 3) | 4;
    }

    public final int eyd3OXAZgV() {
        C1755HISPj7KHQ7 BsUTWEAMAI = BsUTWEAMAI();
        int HISPj7KHQ7 = BsUTWEAMAI.HISPj7KHQ7(16);
        if (HISPj7KHQ7 == 0) {
            return 0;
        }
        int i = HISPj7KHQ7 + BsUTWEAMAI.HISPj7KHQ7;
        return BsUTWEAMAI.Wja3o2vx62.getInt(BsUTWEAMAI.Wja3o2vx62.getInt(i) + i);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        C1755HISPj7KHQ7 BsUTWEAMAI = BsUTWEAMAI();
        int HISPj7KHQ7 = BsUTWEAMAI.HISPj7KHQ7(4);
        sb.append(Integer.toHexString(HISPj7KHQ7 != 0 ? BsUTWEAMAI.Wja3o2vx62.getInt(HISPj7KHQ7 + BsUTWEAMAI.HISPj7KHQ7) : 0));
        sb.append(", codepoints:");
        int eyd3OXAZgV = eyd3OXAZgV();
        for (int i = 0; i < eyd3OXAZgV; i++) {
            sb.append(Integer.toHexString(Wja3o2vx62(i)));
            sb.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        }
        return sb.toString();
    }
}
