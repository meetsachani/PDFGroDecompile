package oOOO0O0O.o00oOo0O;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import coil.request.CachePolicy;
import coil.size.Precision;
import kotlinx.coroutines.eyd3OXAZgV;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00oOoO.C3155HISPj7KHQ7;
import oOOO0O0O.o00oOoO.C3156Wja3o2vx62;
import oOOO0O0O.o00oOoOO.C3167R7N8DF4OVS;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8374OooOooO;
import oOOO0O0O.oO0oOoO0.o00O0O;
import oOOO0O0O.oO0oo00O.C8562OooO0oo;

/* renamed from: oOOO0O0O.o00oOo0O.Wja3o2vx62  reason: case insensitive filesystem */
public final class C3142Wja3o2vx62 {
    private final boolean allowHardware = true;
    private final boolean allowRgb565 = false;
    private final Bitmap.Config bitmapConfig;
    private final eyd3OXAZgV decoderDispatcher;
    private final CachePolicy diskCachePolicy;
    private final Drawable error = null;
    private final Drawable fallback = null;
    private final eyd3OXAZgV fetcherDispatcher;
    private final eyd3OXAZgV interceptorDispatcher;
    private final CachePolicy memoryCachePolicy;
    private final CachePolicy networkCachePolicy;
    private final Drawable placeholder = null;
    private final Precision precision;
    private final eyd3OXAZgV transformationDispatcher;
    private final C3156Wja3o2vx62 transitionFactory;

    public C3142Wja3o2vx62() {
        int i = C8374OooOooO.HISPj7KHQ7;
        o00O0O OooO0O0 = C8562OooO0oo.HISPj7KHQ7.OooO0O0();
        eyd3OXAZgV Wja3o2vx62 = C8374OooOooO.Wja3o2vx62();
        eyd3OXAZgV Wja3o2vx622 = C8374OooOooO.Wja3o2vx62();
        eyd3OXAZgV Wja3o2vx623 = C8374OooOooO.Wja3o2vx62();
        C3155HISPj7KHQ7 hISPj7KHQ7 = C3156Wja3o2vx62.HISPj7KHQ7;
        Precision precision2 = Precision.AUTOMATIC;
        Bitmap.Config Wja3o2vx624 = C3167R7N8DF4OVS.Wja3o2vx62();
        CachePolicy cachePolicy = CachePolicy.ENABLED;
        this.interceptorDispatcher = OooO0O0;
        this.fetcherDispatcher = Wja3o2vx62;
        this.decoderDispatcher = Wja3o2vx622;
        this.transformationDispatcher = Wja3o2vx623;
        this.transitionFactory = hISPj7KHQ7;
        this.precision = precision2;
        this.bitmapConfig = Wja3o2vx624;
        this.memoryCachePolicy = cachePolicy;
        this.diskCachePolicy = cachePolicy;
        this.networkCachePolicy = cachePolicy;
    }

    public final CachePolicy BsUTWEAMAI() {
        return this.diskCachePolicy;
    }

    public final eyd3OXAZgV DxDJysLV5r() {
        return this.decoderDispatcher;
    }

    public final boolean HISPj7KHQ7() {
        return this.allowHardware;
    }

    public final CachePolicy OooO00o() {
        return this.memoryCachePolicy;
    }

    public final CachePolicy OooO0O0() {
        return this.networkCachePolicy;
    }

    public final Drawable OooO0OO() {
        return this.placeholder;
    }

    public final Precision OooO0Oo() {
        return this.precision;
    }

    public final C3156Wja3o2vx62 OooO0o() {
        return this.transitionFactory;
    }

    public final eyd3OXAZgV OooO0o0() {
        return this.transformationDispatcher;
    }

    public final eyd3OXAZgV OyIbF7L6XB() {
        return this.interceptorDispatcher;
    }

    public final Drawable R7N8DF4OVS() {
        return this.error;
    }

    public final eyd3OXAZgV SJowARcXwM() {
        return this.fetcherDispatcher;
    }

    public final boolean Wja3o2vx62() {
        return this.allowRgb565;
    }

    public final Drawable cWbN6pumKk() {
        return this.fallback;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C3142Wja3o2vx62) {
            C3142Wja3o2vx62 wja3o2vx62 = (C3142Wja3o2vx62) obj;
            return C8255OooO0o0.OooO0o(this.interceptorDispatcher, wja3o2vx62.interceptorDispatcher) && C8255OooO0o0.OooO0o(this.fetcherDispatcher, wja3o2vx62.fetcherDispatcher) && C8255OooO0o0.OooO0o(this.decoderDispatcher, wja3o2vx62.decoderDispatcher) && C8255OooO0o0.OooO0o(this.transformationDispatcher, wja3o2vx62.transformationDispatcher) && C8255OooO0o0.OooO0o(this.transitionFactory, wja3o2vx62.transitionFactory) && this.precision == wja3o2vx62.precision && this.bitmapConfig == wja3o2vx62.bitmapConfig && this.allowHardware == wja3o2vx62.allowHardware && this.allowRgb565 == wja3o2vx62.allowRgb565 && C8255OooO0o0.OooO0o(this.placeholder, wja3o2vx62.placeholder) && C8255OooO0o0.OooO0o(this.error, wja3o2vx62.error) && C8255OooO0o0.OooO0o(this.fallback, wja3o2vx62.fallback) && this.memoryCachePolicy == wja3o2vx62.memoryCachePolicy && this.diskCachePolicy == wja3o2vx62.diskCachePolicy && this.networkCachePolicy == wja3o2vx62.networkCachePolicy;
        }
    }

    public final Bitmap.Config eyd3OXAZgV() {
        return this.bitmapConfig;
    }

    public final int hashCode() {
        int hashCode = this.fetcherDispatcher.hashCode();
        int hashCode2 = this.decoderDispatcher.hashCode();
        int hashCode3 = this.transformationDispatcher.hashCode();
        int R7N8DF4OVS = C0810OooO0o.R7N8DF4OVS(C0810OooO0o.R7N8DF4OVS((this.bitmapConfig.hashCode() + ((this.precision.hashCode() + ((this.transitionFactory.hashCode() + ((hashCode3 + ((hashCode2 + ((hashCode + (this.interceptorDispatcher.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31, 31, this.allowHardware), 31, this.allowRgb565);
        Drawable drawable = this.placeholder;
        int i = 0;
        int hashCode4 = (R7N8DF4OVS + (drawable != null ? drawable.hashCode() : 0)) * 31;
        Drawable drawable2 = this.error;
        int hashCode5 = (hashCode4 + (drawable2 != null ? drawable2.hashCode() : 0)) * 31;
        Drawable drawable3 = this.fallback;
        if (drawable3 != null) {
            i = drawable3.hashCode();
        }
        return this.networkCachePolicy.hashCode() + ((this.diskCachePolicy.hashCode() + ((this.memoryCachePolicy.hashCode() + ((hashCode5 + i) * 31)) * 31)) * 31);
    }
}
