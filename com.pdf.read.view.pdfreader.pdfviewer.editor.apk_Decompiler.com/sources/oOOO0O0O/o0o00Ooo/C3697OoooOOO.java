package oOOO0O0O.o0O00Ooo;

import android.net.Uri;
import android.text.TextUtils;
import java.io.File;
import oOOO0O0O.o0OoO00O.C4731SJowARcXwM;

/* renamed from: oOOO0O0O.o0O00Ooo.OoooOOO  reason: case insensitive filesystem */
public final class C3697OoooOOO implements C3681OooOooO {
    private final C3681OooOooO uriLoader;

    public C3697OoooOOO(C3681OooOooO oooOooO) {
        this.uriLoader = oooOooO;
    }

    public final /* bridge */ /* synthetic */ boolean HISPj7KHQ7(Object obj) {
        String str = (String) obj;
        return true;
    }

    public final C3679OooOoo Wja3o2vx62(Object obj, int i, int i2, C4731SJowARcXwM sJowARcXwM) {
        Uri uri;
        String str = (String) obj;
        if (TextUtils.isEmpty(str)) {
            uri = null;
        } else if (str.charAt(0) == '/') {
            uri = Uri.fromFile(new File(str));
        } else {
            Uri parse = Uri.parse(str);
            uri = parse.getScheme() == null ? Uri.fromFile(new File(str)) : parse;
        }
        if (uri == null || !this.uriLoader.HISPj7KHQ7(uri)) {
            return null;
        }
        return this.uriLoader.Wja3o2vx62(uri, i, i2, sJowARcXwM);
    }
}
