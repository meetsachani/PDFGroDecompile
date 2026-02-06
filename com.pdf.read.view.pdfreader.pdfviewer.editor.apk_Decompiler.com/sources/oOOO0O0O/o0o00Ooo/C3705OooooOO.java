package oOOO0O0O.o0O00Ooo;

import android.net.Uri;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import oOOO0O0O.o0O0OO0.DxDJysLV5r;
import oOOO0O0O.o0OoO00O.C4731SJowARcXwM;

/* renamed from: oOOO0O0O.o0O00Ooo.OooooOO  reason: case insensitive filesystem */
public final class C3705OooooOO implements C3681OooOooO {
    private static final Set<String> SCHEMES = Collections.unmodifiableSet(new HashSet(Arrays.asList(new String[]{"file", "content", "android.resource"})));
    private final C3703Ooooo0o factory;

    public C3705OooooOO(C3703Ooooo0o ooooo0o) {
        this.factory = ooooo0o;
    }

    public final boolean HISPj7KHQ7(Object obj) {
        return SCHEMES.contains(((Uri) obj).getScheme());
    }

    public final C3679OooOoo Wja3o2vx62(Object obj, int i, int i2, C4731SJowARcXwM sJowARcXwM) {
        Uri uri = (Uri) obj;
        return new C3679OooOoo(new DxDJysLV5r(uri), this.factory.HISPj7KHQ7(uri));
    }
}
