package oOOO0O0O.o00oOOOO;

import android.content.Context;
import android.net.Uri;
import android.webkit.MimeTypeMap;
import coil.decode.DataSource;
import com.google.firebase.sessions.settings.RemoteSettings;
import java.io.File;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.o00oOO.C3074HISPj7KHQ7;
import oOOO0O0O.o00oOO.C3082OooO0oo;
import oOOO0O0O.o00oOo0O.OooO0OO;
import oOOO0O0O.o00oOoOO.C3167R7N8DF4OVS;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oooOO.C8794OooOoOO;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

/* renamed from: oOOO0O0O.o00oOOOO.Wja3o2vx62  reason: case insensitive filesystem */
public final class C3110Wja3o2vx62 implements C3102OooO00o {
    private final Uri data;
    private final OooO0OO options;

    public C3110Wja3o2vx62(Uri uri, OooO0OO oooO0OO) {
        this.data = uri;
        this.options = oooO0OO;
    }

    public final Object HISPj7KHQ7(C9872eyd3OXAZgV eyd3oxazgv) {
        String o0000O0O = OooOO0.o0000O0O(OooOO0.o00000OO(this.data.getPathSegments(), 1), RemoteSettings.FORWARD_SLASH_STRING, (String) null, (String) null, (Function1) null, 62);
        C8794OooOoOO OooO0Oo = SJowARcXwM.OooO0Oo(SJowARcXwM.OooOooo(this.options.R7N8DF4OVS().getAssets().open(o0000O0O)));
        Context R7N8DF4OVS = this.options.R7N8DF4OVS();
        C3074HISPj7KHQ7 hISPj7KHQ7 = new C3074HISPj7KHQ7(o0000O0O);
        int i = C3167R7N8DF4OVS.HISPj7KHQ7;
        File cacheDir = R7N8DF4OVS.getCacheDir();
        cacheDir.mkdirs();
        return new C3106OooO0o0(new C3082OooO0oo(OooO0Oo, cacheDir, hISPj7KHQ7), C3167R7N8DF4OVS.eyd3OXAZgV(MimeTypeMap.getSingleton(), o0000O0O), DataSource.DISK);
    }
}
