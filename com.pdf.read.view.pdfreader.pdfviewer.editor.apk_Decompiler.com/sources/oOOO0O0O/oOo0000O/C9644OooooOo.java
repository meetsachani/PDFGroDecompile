package oOOO0O0O.oOo0000O;

import com.google.firebase.sessions.settings.RemoteSettings;
import io.grpc.internal.DxDJysLV5r;
import java.net.InetSocketAddress;
import java.net.URI;
import java.util.Collection;
import java.util.Collections;
import oOOO0O0O.o0Ooo0oO.C5386OooOo0o;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO00ooOo.o000000O;
import oOOO0O0O.oO00ooOo.o0000Ooo;

/* renamed from: oOOO0O0O.oOo0000O.OooooOo  reason: case insensitive filesystem */
public final class C9644OooooOo extends o0000Ooo {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static final boolean IS_ANDROID;
    private static final String SCHEME = "dns";

    static {
        boolean z = false;
        try {
            Class.forName("android.app.Application", false, C9644OooooOo.class.getClassLoader());
            z = true;
        } catch (Exception unused) {
        }
        IS_ANDROID = z;
    }

    public int DxDJysLV5r() {
        return 5;
    }

    public final DxDJysLV5r HISPj7KHQ7(URI uri, o000000O o000000o) {
        if (!SCHEME.equals(uri.getScheme())) {
            return null;
        }
        String path = uri.getPath();
        C5505OooOOO0.OoooO0O(path, "targetPath");
        C5505OooOOO0.OoooO00(path.startsWith(RemoteSettings.FORWARD_SLASH_STRING), "the path component (%s) of the target (%s) must start with '/'", path, uri);
        String substring = path.substring(1);
        uri.getAuthority();
        return new DxDJysLV5r(substring, o000000o, oo000o.OooO0Oo, new C5386OooOo0o(), IS_ANDROID);
    }

    public Collection Wja3o2vx62() {
        return Collections.singleton(InetSocketAddress.class);
    }

    public boolean eyd3OXAZgV() {
        return true;
    }
}
