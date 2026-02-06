package oOOO0O0O.o00oOoOO;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.net.Uri;
import android.webkit.MimeTypeMap;
import coil.size.Scale;
import java.io.Closeable;
import kotlin.NoWhenBranchMatchedException;
import oOOO0O0O.o00oOo0o.C3147HISPj7KHQ7;
import oOOO0O0O.o00oOo0o.C3154eyd3OXAZgV;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import okhttp3.Headers;

/* renamed from: oOOO0O0O.o00oOoOO.R7N8DF4OVS  reason: case insensitive filesystem */
public abstract class C3167R7N8DF4OVS {
    private static final Bitmap.Config DEFAULT_BITMAP_CONFIG = Bitmap.Config.HARDWARE;
    private static final int DEFAULT_MEMORY_CLASS_MEGABYTES = 256;
    private static final Headers EMPTY_HEADERS = new Headers.Builder().build();
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static final double LOW_MEMORY_MULTIPLIER = 0.15d;
    private static final ColorSpace NULL_COLOR_SPACE = null;
    private static final double STANDARD_MEMORY_MULTIPLIER = 0.2d;
    private static final Bitmap.Config[] VALID_TRANSFORMATION_CONFIGS = {Bitmap.Config.ARGB_8888, Bitmap.Config.RGBA_F16};

    public static final boolean BsUTWEAMAI(Uri uri) {
        return C8255OooO0o0.OooO0o(uri.getScheme(), "file") && C8255OooO0o0.OooO0o((String) OooOO0.o0000(uri.getPathSegments()), "android_asset");
    }

    public static final Bitmap.Config[] DxDJysLV5r() {
        return VALID_TRANSFORMATION_CONFIGS;
    }

    public static final void HISPj7KHQ7(Closeable closeable) {
        try {
            closeable.close();
        } catch (RuntimeException e) {
            throw e;
        } catch (Exception unused) {
        }
    }

    public static final Headers R7N8DF4OVS(Headers headers) {
        return headers == null ? EMPTY_HEADERS : headers;
    }

    public static final Bitmap.Config Wja3o2vx62() {
        return DEFAULT_BITMAP_CONFIG;
    }

    public static final int cWbN6pumKk(C3154eyd3OXAZgV eyd3oxazgv, Scale scale) {
        if (eyd3oxazgv instanceof C3147HISPj7KHQ7) {
            return ((C3147HISPj7KHQ7) eyd3oxazgv).HISPj7KHQ7;
        }
        int i = C3158BsUTWEAMAI.Wja3o2vx62[scale.ordinal()];
        if (i == 1) {
            return Integer.MIN_VALUE;
        }
        if (i == 2) {
            return Integer.MAX_VALUE;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final String eyd3OXAZgV(MimeTypeMap mimeTypeMap, String str) {
        if (str == null || oOOO0O0O.oO0oOo00.OooOO0.o0000Ooo(str)) {
            return null;
        }
        String o0000oO0 = oOOO0O0O.oO0oOo00.OooOO0.o0000oO0(oOOO0O0O.oO0oOo00.OooOO0.o0000oO0(str, '#'), '?');
        return mimeTypeMap.getMimeTypeFromExtension(oOOO0O0O.oO0oOo00.OooOO0.o0000o0('.', oOOO0O0O.oO0oOo00.OooOO0.o0000o0('/', o0000oO0, o0000oO0), ""));
    }
}
