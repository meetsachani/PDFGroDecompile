package oOOO0O0O.o0O00Ooo;

import android.net.Uri;
import com.facebook.gamingservices.internal.TournamentShareDialogURIBuilder;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import oOOO0O0O.o0OoO00O.C4731SJowARcXwM;

/* renamed from: oOOO0O0O.o0O00Ooo.OooooOo  reason: case insensitive filesystem */
public final class C3706OooooOo implements C3681OooOooO {
    private static final Set<String> SCHEMES = Collections.unmodifiableSet(new HashSet(Arrays.asList(new String[]{"http", TournamentShareDialogURIBuilder.scheme})));
    private final C3681OooOooO urlLoader;

    public C3706OooooOo(C3681OooOooO oooOooO) {
        this.urlLoader = oooOooO;
    }

    public final boolean HISPj7KHQ7(Object obj) {
        return SCHEMES.contains(((Uri) obj).getScheme());
    }

    public final C3679OooOoo Wja3o2vx62(Object obj, int i, int i2, C4731SJowARcXwM sJowARcXwM) {
        return this.urlLoader.Wja3o2vx62(new C3670OooOOo(((Uri) obj).toString(), C3672OooOOoo.HISPj7KHQ7), i, i2, sJowARcXwM);
    }
}
