package oOOO0O0O.o0O00o0o;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import java.io.File;
import oOOO0O0O.o0O00OO.C3627OooOoo;
import oOOO0O0O.o0O00oO0.R7N8DF4OVS;
import oOOO0O0O.o0O0O0O.HISPj7KHQ7;
import oOOO0O0O.o0OoO00O.C4729OyIbF7L6XB;
import oOOO0O0O.o0OoO00O.C4731SJowARcXwM;

/* renamed from: oOOO0O0O.o0O00o0o.OooOooO  reason: case insensitive filesystem */
public final class C3743OooOooO implements C4729OyIbF7L6XB {
    public final /* synthetic */ int HISPj7KHQ7;

    public /* synthetic */ C3743OooOooO(int i) {
        this.HISPj7KHQ7 = i;
    }

    public final C3627OooOoo HISPj7KHQ7(Object obj, int i, int i2, C4731SJowARcXwM sJowARcXwM) {
        switch (this.HISPj7KHQ7) {
            case 0:
                return new C3741OooOoo((Bitmap) obj);
            case 1:
                Drawable drawable = (Drawable) obj;
                if (drawable != null) {
                    return new R7N8DF4OVS(drawable, 0);
                }
                return null;
            default:
                return new HISPj7KHQ7((File) obj);
        }
    }

    public final /* bridge */ /* synthetic */ boolean Wja3o2vx62(Object obj, C4731SJowARcXwM sJowARcXwM) {
        switch (this.HISPj7KHQ7) {
            case 0:
                Bitmap bitmap = (Bitmap) obj;
                return true;
            case 1:
                Drawable drawable = (Drawable) obj;
                return true;
            default:
                File file = (File) obj;
                return true;
        }
    }
}
