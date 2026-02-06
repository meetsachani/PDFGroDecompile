package oOOO0O0O.o00oOOOO;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.VectorDrawable;
import android.net.Uri;
import android.util.TypedValue;
import android.webkit.MimeTypeMap;
import coil.decode.DataSource;
import java.io.File;
import oOOO0O0O.HISPj7KHQ7.Wja3o2vx62;
import oOOO0O0O.o000OOoO.C1447OooO0oO;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00o000.C2657OooO0oo;
import oOOO0O0O.o00oOO.C3081OooO0oO;
import oOOO0O0O.o00oOO.C3082OooO0oo;
import oOOO0O0O.o00oOo0O.OooO0OO;
import oOOO0O0O.o00oOoOO.C3167R7N8DF4OVS;
import oOOO0O0O.o00oOoOO.C3168SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import oOOO0O0O.oO0oOo00.OooOO0;
import oOOO0O0O.oO0oooOO.C8794OooOoOO;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.xmlpull.v1.XmlPullParserException;

/* renamed from: oOOO0O0O.o00oOOOO.OooO0Oo  reason: case insensitive filesystem */
public final class C3105OooO0Oo implements C3102OooO00o {
    private static final String MIME_TYPE_XML = "text/xml";
    private final Uri data;
    private final OooO0OO options;

    public C3105OooO0Oo(Uri uri, OooO0OO oooO0OO) {
        this.data = uri;
        this.options = oooO0OO;
    }

    public final Object HISPj7KHQ7(C9872eyd3OXAZgV eyd3oxazgv) {
        Integer o0ooOoO;
        BitmapDrawable bitmapDrawable;
        String authority = this.data.getAuthority();
        if (authority != null) {
            boolean z = true;
            if (!(!OooOO0.o0000Ooo(authority))) {
                authority = null;
            }
            if (authority != null) {
                String str = (String) oOOO0O0O.oO0oO0.OooOO0.o0000O(this.data.getPathSegments());
                if (str == null || (o0ooOoO = C8337OooOOo0.o0ooOoO(str)) == null) {
                    throw new IllegalStateException("Invalid android.resource URI: " + this.data);
                }
                int intValue = o0ooOoO.intValue();
                Context R7N8DF4OVS = this.options.R7N8DF4OVS();
                Resources resources = authority.equals(R7N8DF4OVS.getPackageName()) ? R7N8DF4OVS.getResources() : R7N8DF4OVS.getPackageManager().getResourcesForApplication(authority);
                TypedValue typedValue = new TypedValue();
                resources.getValue(intValue, typedValue, true);
                CharSequence charSequence = typedValue.string;
                String eyd3OXAZgV = C3167R7N8DF4OVS.eyd3OXAZgV(MimeTypeMap.getSingleton(), charSequence.subSequence(OooOO0.o00000oo(charSequence, '/', 0, 6), charSequence.length()).toString());
                if (C8255OooO0o0.OooO0o(eyd3OXAZgV, MIME_TYPE_XML)) {
                    if (authority.equals(R7N8DF4OVS.getPackageName())) {
                        bitmapDrawable = Wja3o2vx62.OooOoo0(R7N8DF4OVS, intValue);
                        if (bitmapDrawable == null) {
                            throw new IllegalStateException(C2371HISPj7KHQ7.cWbN6pumKk(intValue, "Invalid resource ID: ").toString());
                        }
                    } else {
                        XmlResourceParser xml = resources.getXml(intValue);
                        int next = xml.next();
                        while (next != 2 && next != 1) {
                            next = xml.next();
                        }
                        if (next == 2) {
                            Resources.Theme theme = R7N8DF4OVS.getTheme();
                            int i = C1447OooO0oO.HISPj7KHQ7;
                            bitmapDrawable = resources.getDrawable(intValue, theme);
                            if (bitmapDrawable == null) {
                                throw new IllegalStateException(C2371HISPj7KHQ7.cWbN6pumKk(intValue, "Invalid resource ID: ").toString());
                            }
                        } else {
                            throw new XmlPullParserException("No start tag found.");
                        }
                    }
                    if (!(bitmapDrawable instanceof VectorDrawable) && !(bitmapDrawable instanceof C2657OooO0oo)) {
                        z = false;
                    }
                    if (z) {
                        bitmapDrawable = new BitmapDrawable(R7N8DF4OVS.getResources(), C3168SJowARcXwM.HISPj7KHQ7(bitmapDrawable, this.options.BsUTWEAMAI(), this.options.OooO0Oo(), this.options.OooO0OO(), this.options.Wja3o2vx62()));
                    }
                    return new C3111cWbN6pumKk(bitmapDrawable, z, DataSource.DISK);
                }
                TypedValue typedValue2 = new TypedValue();
                C8794OooOoOO OooO0Oo = SJowARcXwM.OooO0Oo(SJowARcXwM.OooOooo(resources.openRawResource(intValue, typedValue2)));
                C3081OooO0oO oooO0oO = new C3081OooO0oO(authority, intValue, typedValue2.density);
                File cacheDir = R7N8DF4OVS.getCacheDir();
                cacheDir.mkdirs();
                return new C3106OooO0o0(new C3082OooO0oo(OooO0Oo, cacheDir, oooO0oO), eyd3OXAZgV, DataSource.DISK);
            }
        }
        throw new IllegalStateException("Invalid android.resource URI: " + this.data);
    }
}
