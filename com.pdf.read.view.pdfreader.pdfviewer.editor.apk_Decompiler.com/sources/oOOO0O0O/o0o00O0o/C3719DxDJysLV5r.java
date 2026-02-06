package oOOO0O0O.o0O00o0o;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.util.Log;
import com.ironsource.d9;
import oOOO0O0O.o00OO0o.C2264OooO0o0;
import oOOO0O0O.o0O00OOO.DxDJysLV5r;
import oOOO0O0O.o0O00o0O.C3716Wja3o2vx62;
import oOOO0O0O.o0OoO00O.C4729OyIbF7L6XB;
import oOOO0O0O.o0OoO00O.C4731SJowARcXwM;

/* renamed from: oOOO0O0O.o0O00o0o.DxDJysLV5r  reason: case insensitive filesystem */
public final class C3719DxDJysLV5r implements C4729OyIbF7L6XB {
    private static final String TAG = "BitmapImageDecoder";
    private final DxDJysLV5r bitmapPool = new C2264OooO0o0(24);

    public final /* bridge */ /* synthetic */ boolean Wja3o2vx62(Object obj, C4731SJowARcXwM sJowARcXwM) {
        ImageDecoder.Source source = (ImageDecoder.Source) obj;
        return true;
    }

    /* renamed from: eyd3OXAZgV */
    public final C3718BsUTWEAMAI HISPj7KHQ7(ImageDecoder.Source source, int i, int i2, C4731SJowARcXwM sJowARcXwM) {
        Bitmap decodeBitmap = ImageDecoder.decodeBitmap(source, new C3716Wja3o2vx62(i, i2, sJowARcXwM));
        if (Log.isLoggable(TAG, 2)) {
            Log.v(TAG, "Decoded [" + decodeBitmap.getWidth() + "x" + decodeBitmap.getHeight() + "] for [" + i + "x" + i2 + d9.i.e);
        }
        return new C3718BsUTWEAMAI(decodeBitmap, this.bitmapPool);
    }
}
