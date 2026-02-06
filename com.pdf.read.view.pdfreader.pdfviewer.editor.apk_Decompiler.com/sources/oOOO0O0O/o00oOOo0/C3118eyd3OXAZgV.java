package oOOO0O0O.o00oOOo0;

import android.content.res.Configuration;
import android.net.Uri;
import oOOO0O0O.o00oOo0O.OooO0OO;
import oOOO0O0O.o00oOoOO.C3167R7N8DF4OVS;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00oOOo0.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C3118eyd3OXAZgV implements C3117Wja3o2vx62 {
    public final String HISPj7KHQ7(Object obj, OooO0OO oooO0OO) {
        Uri uri = (Uri) obj;
        if (!C8255OooO0o0.OooO0o(uri.getScheme(), "android.resource")) {
            return uri.toString();
        }
        StringBuilder sb = new StringBuilder();
        sb.append(uri);
        sb.append('-');
        Configuration configuration = oooO0OO.R7N8DF4OVS().getResources().getConfiguration();
        int i = C3167R7N8DF4OVS.HISPj7KHQ7;
        sb.append(configuration.uiMode & 48);
        return sb.toString();
    }
}
