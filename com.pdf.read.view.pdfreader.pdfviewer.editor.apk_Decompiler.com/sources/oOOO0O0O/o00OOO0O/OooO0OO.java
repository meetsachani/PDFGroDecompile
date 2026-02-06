package oOOO0O0O.o00oOo0O;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import coil.request.CachePolicy;
import coil.size.Scale;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00oOo0o.C3153cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import okhttp3.Headers;

public final class OooO0OO {
    private final boolean allowInexactSize;
    private final boolean allowRgb565;
    private final ColorSpace colorSpace;
    private final Bitmap.Config config;
    private final Context context;
    private final String diskCacheKey;
    private final CachePolicy diskCachePolicy;
    private final Headers headers;
    private final CachePolicy memoryCachePolicy;
    private final CachePolicy networkCachePolicy;
    private final C3136OooO0o0 parameters;
    private final boolean premultipliedAlpha;
    private final Scale scale;
    private final C3153cWbN6pumKk size;
    private final C3138OooO0oo tags;

    public OooO0OO(Context context2, Bitmap.Config config2, ColorSpace colorSpace2, C3153cWbN6pumKk cwbn6pumkk, Scale scale2, boolean z, boolean z2, boolean z3, String str, Headers headers2, C3138OooO0oo oooO0oo, C3136OooO0o0 oooO0o0, CachePolicy cachePolicy, CachePolicy cachePolicy2, CachePolicy cachePolicy3) {
        this.context = context2;
        this.config = config2;
        this.colorSpace = colorSpace2;
        this.size = cwbn6pumkk;
        this.scale = scale2;
        this.allowInexactSize = z;
        this.allowRgb565 = z2;
        this.premultipliedAlpha = z3;
        this.diskCacheKey = str;
        this.headers = headers2;
        this.tags = oooO0oo;
        this.parameters = oooO0o0;
        this.memoryCachePolicy = cachePolicy;
        this.diskCachePolicy = cachePolicy2;
        this.networkCachePolicy = cachePolicy3;
    }

    public static OooO0OO HISPj7KHQ7(OooO0OO oooO0OO, Bitmap.Config config2) {
        OooO0OO oooO0OO2 = oooO0OO;
        Context context2 = oooO0OO2.context;
        ColorSpace colorSpace2 = oooO0OO2.colorSpace;
        C3153cWbN6pumKk cwbn6pumkk = oooO0OO2.size;
        Scale scale2 = oooO0OO2.scale;
        boolean z = oooO0OO2.allowInexactSize;
        boolean z2 = oooO0OO2.allowRgb565;
        boolean z3 = oooO0OO2.premultipliedAlpha;
        String str = oooO0OO2.diskCacheKey;
        Headers headers2 = oooO0OO2.headers;
        C3138OooO0oo oooO0oo = oooO0OO2.tags;
        C3136OooO0o0 oooO0o0 = oooO0OO2.parameters;
        CachePolicy cachePolicy = oooO0OO2.memoryCachePolicy;
        CachePolicy cachePolicy2 = oooO0OO2.diskCachePolicy;
        CachePolicy cachePolicy3 = oooO0OO2.networkCachePolicy;
        oooO0OO.getClass();
        return new OooO0OO(context2, config2, colorSpace2, cwbn6pumkk, scale2, z, z2, z3, str, headers2, oooO0oo, oooO0o0, cachePolicy, cachePolicy2, cachePolicy3);
    }

    public final Bitmap.Config BsUTWEAMAI() {
        return this.config;
    }

    public final ColorSpace DxDJysLV5r() {
        return this.colorSpace;
    }

    public final CachePolicy OooO00o() {
        return this.networkCachePolicy;
    }

    public final boolean OooO0O0() {
        return this.premultipliedAlpha;
    }

    public final Scale OooO0OO() {
        return this.scale;
    }

    public final C3153cWbN6pumKk OooO0Oo() {
        return this.size;
    }

    public final C3138OooO0oo OooO0o0() {
        return this.tags;
    }

    public final Headers OyIbF7L6XB() {
        return this.headers;
    }

    public final Context R7N8DF4OVS() {
        return this.context;
    }

    public final CachePolicy SJowARcXwM() {
        return this.diskCachePolicy;
    }

    public final boolean Wja3o2vx62() {
        return this.allowInexactSize;
    }

    public final String cWbN6pumKk() {
        return this.diskCacheKey;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OooO0OO) {
            OooO0OO oooO0OO = (OooO0OO) obj;
            return C8255OooO0o0.OooO0o(this.context, oooO0OO.context) && this.config == oooO0OO.config && C8255OooO0o0.OooO0o(this.colorSpace, oooO0OO.colorSpace) && C8255OooO0o0.OooO0o(this.size, oooO0OO.size) && this.scale == oooO0OO.scale && this.allowInexactSize == oooO0OO.allowInexactSize && this.allowRgb565 == oooO0OO.allowRgb565 && this.premultipliedAlpha == oooO0OO.premultipliedAlpha && C8255OooO0o0.OooO0o(this.diskCacheKey, oooO0OO.diskCacheKey) && C8255OooO0o0.OooO0o(this.headers, oooO0OO.headers) && C8255OooO0o0.OooO0o(this.tags, oooO0OO.tags) && C8255OooO0o0.OooO0o(this.parameters, oooO0OO.parameters) && this.memoryCachePolicy == oooO0OO.memoryCachePolicy && this.diskCachePolicy == oooO0OO.diskCachePolicy && this.networkCachePolicy == oooO0OO.networkCachePolicy;
        }
    }

    public final boolean eyd3OXAZgV() {
        return this.allowRgb565;
    }

    public final int hashCode() {
        int hashCode = (this.config.hashCode() + (this.context.hashCode() * 31)) * 31;
        ColorSpace colorSpace2 = this.colorSpace;
        int i = 0;
        int hashCode2 = colorSpace2 != null ? colorSpace2.hashCode() : 0;
        int R7N8DF4OVS = C0810OooO0o.R7N8DF4OVS(C0810OooO0o.R7N8DF4OVS(C0810OooO0o.R7N8DF4OVS((this.scale.hashCode() + ((this.size.hashCode() + ((hashCode + hashCode2) * 31)) * 31)) * 31, 31, this.allowInexactSize), 31, this.allowRgb565), 31, this.premultipliedAlpha);
        String str = this.diskCacheKey;
        if (str != null) {
            i = str.hashCode();
        }
        int hashCode3 = this.headers.hashCode();
        int hashCode4 = this.tags.hashCode();
        int hashCode5 = this.parameters.hashCode();
        int hashCode6 = this.memoryCachePolicy.hashCode();
        return this.networkCachePolicy.hashCode() + ((this.diskCachePolicy.hashCode() + ((hashCode6 + ((hashCode5 + ((hashCode4 + ((hashCode3 + ((R7N8DF4OVS + i) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }
}
