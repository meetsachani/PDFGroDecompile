package oOOO0O0O.o00oOOoO;

import android.content.res.Resources;
import android.net.Uri;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.List;
import oOOO0O0O.o00oOo0O.OooO0OO;
import oOOO0O0O.o00oOoOO.C3167R7N8DF4OVS;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.OooOO0;
import okhttp3.HttpUrl;

/* renamed from: oOOO0O0O.o00oOOoO.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C3119HISPj7KHQ7 {
    public final /* synthetic */ int HISPj7KHQ7;

    public /* synthetic */ C3119HISPj7KHQ7(int i) {
        this.HISPj7KHQ7 = i;
    }

    public final Object HISPj7KHQ7(Object obj, OooO0OO oooO0OO) {
        String authority;
        switch (this.HISPj7KHQ7) {
            case 0:
                return ByteBuffer.wrap((byte[]) obj);
            case 1:
                Uri uri = (Uri) obj;
                if (C3167R7N8DF4OVS.BsUTWEAMAI(uri)) {
                    return null;
                }
                String scheme = uri.getScheme();
                if (scheme != null && !scheme.equals("file")) {
                    return null;
                }
                String path = uri.getPath();
                if (path == null) {
                    path = "";
                }
                if (!OooOO0.o0000OOO(path, '/') || ((String) oOOO0O0O.oO0oO0.OooOO0.o0000(uri.getPathSegments())) == null) {
                    return null;
                }
                if (uri.getScheme() != null) {
                    uri = uri.buildUpon().scheme((String) null).build();
                }
                return new File(uri.toString());
            case 2:
                return ((HttpUrl) obj).toString();
            case 3:
                int intValue = ((Number) obj).intValue();
                try {
                    if (oooO0OO.R7N8DF4OVS().getResources().getResourceEntryName(intValue) != null) {
                        Uri parse = Uri.parse("android.resource://" + oooO0OO.R7N8DF4OVS().getPackageName() + '/' + intValue);
                        C8255OooO0o0.OooOO0o(parse, "parse(this)");
                        return parse;
                    }
                } catch (Resources.NotFoundException unused) {
                }
                return null;
            case 4:
                Uri uri2 = (Uri) obj;
                if (!C8255OooO0o0.OooO0o(uri2.getScheme(), "android.resource") || (authority = uri2.getAuthority()) == null || OooOO0.o0000Ooo(authority) || uri2.getPathSegments().size() != 2) {
                    return null;
                }
                String authority2 = uri2.getAuthority();
                if (authority2 == null) {
                    authority2 = "";
                }
                Resources resourcesForApplication = oooO0OO.R7N8DF4OVS().getPackageManager().getResourcesForApplication(authority2);
                List<String> pathSegments = uri2.getPathSegments();
                int identifier = resourcesForApplication.getIdentifier(pathSegments.get(1), pathSegments.get(0), authority2);
                if (identifier != 0) {
                    Uri parse2 = Uri.parse("android.resource://" + authority2 + '/' + identifier);
                    C8255OooO0o0.OooOO0o(parse2, "parse(this)");
                    return parse2;
                }
                throw new IllegalStateException(("Invalid android.resource URI: " + uri2).toString());
            default:
                Uri parse3 = Uri.parse((String) obj);
                C8255OooO0o0.OooOO0o(parse3, "parse(this)");
                return parse3;
        }
    }
}
