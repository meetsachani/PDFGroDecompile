package oOOO0O0O.o0O00o0o;

import android.content.Context;
import android.graphics.Bitmap;
import com.bumptech.glide.HISPj7KHQ7;
import oOOO0O0O.o0O00OO.C3627OooOoo;
import oOOO0O0O.o0O00OOO.DxDJysLV5r;
import oOOO0O0O.o0O0OO0O.OooO0o;
import oOOO0O0O.o0OoO00O.C4728OooO0O0;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0O00o0o.R7N8DF4OVS  reason: case insensitive filesystem */
public abstract class C3748R7N8DF4OVS implements C4728OooO0O0 {
    public final C3627OooOoo Wja3o2vx62(Context context, C3627OooOoo oooOoo, int i, int i2) {
        if (OooO0o.OyIbF7L6XB(i, i2)) {
            DxDJysLV5r eyd3OXAZgV = HISPj7KHQ7.HISPj7KHQ7(context).eyd3OXAZgV();
            Bitmap bitmap = (Bitmap) oooOoo.get();
            if (i == Integer.MIN_VALUE) {
                i = bitmap.getWidth();
            }
            if (i2 == Integer.MIN_VALUE) {
                i2 = bitmap.getHeight();
            }
            Bitmap eyd3OXAZgV2 = eyd3OXAZgV(eyd3OXAZgV, bitmap, i, i2);
            return bitmap.equals(eyd3OXAZgV2) ? oooOoo : C3718BsUTWEAMAI.Wja3o2vx62(eyd3OXAZgV2, eyd3OXAZgV);
        }
        throw new IllegalArgumentException(C5436HISPj7KHQ7.BsUTWEAMAI(i, i2, "Cannot apply transformation on width: ", " or height: ", " less than or equal to zero and not Target.SIZE_ORIGINAL"));
    }

    public abstract Bitmap eyd3OXAZgV(DxDJysLV5r dxDJysLV5r, Bitmap bitmap, int i, int i2);
}
