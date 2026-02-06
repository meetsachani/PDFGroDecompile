package oOOO0O0O.o0O00o00;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import oOOO0O0O.o0O00O.Wja3o2vx62;
import oOOO0O0O.o0O00Ooo.C3679OooOoo;
import oOOO0O0O.o0O00Ooo.C3681OooOooO;
import oOOO0O0O.o0O0OO0.DxDJysLV5r;
import oOOO0O0O.o0OoO00O.C4731SJowARcXwM;

public final class OooO00o implements C3681OooOooO {
    private final Context context;
    private final Class<Object> dataClass;
    private final C3681OooOooO fileDelegate;
    private final C3681OooOooO uriDelegate;

    public OooO00o(Context context2, C3681OooOooO oooOooO, C3681OooOooO oooOooO2, Class cls) {
        this.context = context2.getApplicationContext();
        this.fileDelegate = oooOooO;
        this.uriDelegate = oooOooO2;
        this.dataClass = cls;
    }

    public final boolean HISPj7KHQ7(Object obj) {
        return Build.VERSION.SDK_INT >= 29 && Wja3o2vx62.HISPj7KHQ7((Uri) obj);
    }

    public final C3679OooOoo Wja3o2vx62(Object obj, int i, int i2, C4731SJowARcXwM sJowARcXwM) {
        Uri uri = (Uri) obj;
        return new C3679OooOoo(new DxDJysLV5r(uri), new OyIbF7L6XB(this.context, this.fileDelegate, this.uriDelegate, uri, i, i2, sJowARcXwM, this.dataClass));
    }
}
