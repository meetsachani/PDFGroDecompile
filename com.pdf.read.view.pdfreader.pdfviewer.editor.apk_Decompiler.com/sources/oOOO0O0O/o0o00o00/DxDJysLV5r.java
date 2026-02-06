package oOOO0O0O.o0O00o00;

import android.content.Context;
import android.net.Uri;
import oOOO0O0O.o0O00O.BsUTWEAMAI;
import oOOO0O0O.o0O00O.Wja3o2vx62;
import oOOO0O0O.o0O00O.eyd3OXAZgV;
import oOOO0O0O.o0O00Ooo.C3679OooOoo;
import oOOO0O0O.o0O00Ooo.C3681OooOooO;
import oOOO0O0O.o0OoO00O.C4731SJowARcXwM;

public final class DxDJysLV5r implements C3681OooOooO {
    private final Context context;

    public DxDJysLV5r(Context context2) {
        this.context = context2.getApplicationContext();
    }

    public final boolean HISPj7KHQ7(Object obj) {
        Uri uri = (Uri) obj;
        return Wja3o2vx62.HISPj7KHQ7(uri) && !uri.getPathSegments().contains("video");
    }

    public final C3679OooOoo Wja3o2vx62(Object obj, int i, int i2, C4731SJowARcXwM sJowARcXwM) {
        Uri uri = (Uri) obj;
        if (i == Integer.MIN_VALUE || i2 == Integer.MIN_VALUE || i > 512 || i2 > 384) {
            return null;
        }
        oOOO0O0O.o0O0OO0.DxDJysLV5r dxDJysLV5r = new oOOO0O0O.o0O0OO0.DxDJysLV5r(uri);
        Context context2 = this.context;
        return new C3679OooOoo(dxDJysLV5r, BsUTWEAMAI.DxDJysLV5r(context2, uri, new eyd3OXAZgV(context2.getContentResolver())));
    }
}
