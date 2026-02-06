package oOOO0O0O.o00oOOOO;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import java.io.File;
import java.nio.ByteBuffer;
import oOOO0O0O.o00oOo0O.OooO0OO;
import oOOO0O0O.o00oOoOO.C3167R7N8DF4OVS;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00oOOOO.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C3101HISPj7KHQ7 implements C3107OyIbF7L6XB {
    public final /* synthetic */ int HISPj7KHQ7;

    public /* synthetic */ C3101HISPj7KHQ7(int i) {
        this.HISPj7KHQ7 = i;
    }

    public final C3102OooO00o HISPj7KHQ7(Object obj, OooO0OO oooO0OO) {
        switch (this.HISPj7KHQ7) {
            case 0:
                Uri uri = (Uri) obj;
                if (!C3167R7N8DF4OVS.BsUTWEAMAI(uri)) {
                    return null;
                }
                return new C3110Wja3o2vx62(uri, oooO0OO);
            case 1:
                return new C3112eyd3OXAZgV((Bitmap) obj, oooO0OO);
            case 2:
                return new C3100DxDJysLV5r((ByteBuffer) obj, oooO0OO);
            case 3:
                Uri uri2 = (Uri) obj;
                if (!C8255OooO0o0.OooO0o(uri2.getScheme(), "content")) {
                    return null;
                }
                return new C3099BsUTWEAMAI(uri2, oooO0OO);
            case 4:
                return new C3108R7N8DF4OVS((Drawable) obj, oooO0OO);
            case 5:
                return new C3103OooO0O0((File) obj);
            default:
                Uri uri3 = (Uri) obj;
                if (!C8255OooO0o0.OooO0o(uri3.getScheme(), "android.resource")) {
                    return null;
                }
                return new C3105OooO0Oo(uri3, oooO0OO);
        }
    }
}
