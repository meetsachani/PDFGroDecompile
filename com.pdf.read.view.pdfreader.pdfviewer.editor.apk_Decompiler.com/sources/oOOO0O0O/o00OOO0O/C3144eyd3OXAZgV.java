package oOOO0O0O.o00oOo0O;

import android.graphics.Bitmap;
import androidx.lifecycle.Lifecycle;
import coil.request.CachePolicy;
import coil.size.Precision;
import coil.size.Scale;
import kotlinx.coroutines.eyd3OXAZgV;
import oOOO0O0O.o00oOo0o.C3151SJowARcXwM;
import oOOO0O0O.o00oOoO.C3156Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00oOo0O.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C3144eyd3OXAZgV {
    private final Boolean allowHardware;
    private final Boolean allowRgb565;
    private final Bitmap.Config bitmapConfig;
    private final eyd3OXAZgV decoderDispatcher;
    private final CachePolicy diskCachePolicy;
    private final eyd3OXAZgV fetcherDispatcher;
    private final eyd3OXAZgV interceptorDispatcher;
    private final Lifecycle lifecycle;
    private final CachePolicy memoryCachePolicy;
    private final CachePolicy networkCachePolicy;
    private final Precision precision;
    private final Scale scale;
    private final C3151SJowARcXwM sizeResolver;
    private final eyd3OXAZgV transformationDispatcher;
    private final C3156Wja3o2vx62 transitionFactory;

    public C3144eyd3OXAZgV(Lifecycle lifecycle2, C3151SJowARcXwM sJowARcXwM, Scale scale2, eyd3OXAZgV eyd3oxazgv, eyd3OXAZgV eyd3oxazgv2, eyd3OXAZgV eyd3oxazgv3, eyd3OXAZgV eyd3oxazgv4, C3156Wja3o2vx62 wja3o2vx62, Precision precision2, Bitmap.Config config, Boolean bool, Boolean bool2, CachePolicy cachePolicy, CachePolicy cachePolicy2, CachePolicy cachePolicy3) {
        this.lifecycle = lifecycle2;
        this.sizeResolver = sJowARcXwM;
        this.scale = scale2;
        this.interceptorDispatcher = eyd3oxazgv;
        this.fetcherDispatcher = eyd3oxazgv2;
        this.decoderDispatcher = eyd3oxazgv3;
        this.transformationDispatcher = eyd3oxazgv4;
        this.transitionFactory = wja3o2vx62;
        this.precision = precision2;
        this.bitmapConfig = config;
        this.allowHardware = bool;
        this.allowRgb565 = bool2;
        this.memoryCachePolicy = cachePolicy;
        this.diskCachePolicy = cachePolicy2;
        this.networkCachePolicy = cachePolicy3;
    }

    public final CachePolicy BsUTWEAMAI() {
        return this.diskCachePolicy;
    }

    public final eyd3OXAZgV DxDJysLV5r() {
        return this.decoderDispatcher;
    }

    public final Boolean HISPj7KHQ7() {
        return this.allowHardware;
    }

    public final CachePolicy OooO00o() {
        return this.networkCachePolicy;
    }

    public final Precision OooO0O0() {
        return this.precision;
    }

    public final Scale OooO0OO() {
        return this.scale;
    }

    public final C3151SJowARcXwM OooO0Oo() {
        return this.sizeResolver;
    }

    public final C3156Wja3o2vx62 OooO0o() {
        return this.transitionFactory;
    }

    public final eyd3OXAZgV OooO0o0() {
        return this.transformationDispatcher;
    }

    public final CachePolicy OyIbF7L6XB() {
        return this.memoryCachePolicy;
    }

    public final eyd3OXAZgV R7N8DF4OVS() {
        return this.fetcherDispatcher;
    }

    public final Lifecycle SJowARcXwM() {
        return this.lifecycle;
    }

    public final Boolean Wja3o2vx62() {
        return this.allowRgb565;
    }

    public final eyd3OXAZgV cWbN6pumKk() {
        return this.interceptorDispatcher;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C3144eyd3OXAZgV) {
            C3144eyd3OXAZgV eyd3oxazgv = (C3144eyd3OXAZgV) obj;
            return C8255OooO0o0.OooO0o(this.lifecycle, eyd3oxazgv.lifecycle) && C8255OooO0o0.OooO0o(this.sizeResolver, eyd3oxazgv.sizeResolver) && this.scale == eyd3oxazgv.scale && C8255OooO0o0.OooO0o(this.interceptorDispatcher, eyd3oxazgv.interceptorDispatcher) && C8255OooO0o0.OooO0o(this.fetcherDispatcher, eyd3oxazgv.fetcherDispatcher) && C8255OooO0o0.OooO0o(this.decoderDispatcher, eyd3oxazgv.decoderDispatcher) && C8255OooO0o0.OooO0o(this.transformationDispatcher, eyd3oxazgv.transformationDispatcher) && C8255OooO0o0.OooO0o(this.transitionFactory, eyd3oxazgv.transitionFactory) && this.precision == eyd3oxazgv.precision && this.bitmapConfig == eyd3oxazgv.bitmapConfig && C8255OooO0o0.OooO0o(this.allowHardware, eyd3oxazgv.allowHardware) && C8255OooO0o0.OooO0o(this.allowRgb565, eyd3oxazgv.allowRgb565) && this.memoryCachePolicy == eyd3oxazgv.memoryCachePolicy && this.diskCachePolicy == eyd3oxazgv.diskCachePolicy && this.networkCachePolicy == eyd3oxazgv.networkCachePolicy;
        }
    }

    public final Bitmap.Config eyd3OXAZgV() {
        return this.bitmapConfig;
    }

    public final int hashCode() {
        Lifecycle lifecycle2 = this.lifecycle;
        int i = 0;
        int hashCode = (lifecycle2 != null ? lifecycle2.hashCode() : 0) * 31;
        C3151SJowARcXwM sJowARcXwM = this.sizeResolver;
        int hashCode2 = (hashCode + (sJowARcXwM != null ? sJowARcXwM.hashCode() : 0)) * 31;
        Scale scale2 = this.scale;
        int hashCode3 = (hashCode2 + (scale2 != null ? scale2.hashCode() : 0)) * 31;
        eyd3OXAZgV eyd3oxazgv = this.interceptorDispatcher;
        int hashCode4 = (hashCode3 + (eyd3oxazgv != null ? eyd3oxazgv.hashCode() : 0)) * 31;
        eyd3OXAZgV eyd3oxazgv2 = this.fetcherDispatcher;
        int hashCode5 = (hashCode4 + (eyd3oxazgv2 != null ? eyd3oxazgv2.hashCode() : 0)) * 31;
        eyd3OXAZgV eyd3oxazgv3 = this.decoderDispatcher;
        int hashCode6 = (hashCode5 + (eyd3oxazgv3 != null ? eyd3oxazgv3.hashCode() : 0)) * 31;
        eyd3OXAZgV eyd3oxazgv4 = this.transformationDispatcher;
        int hashCode7 = (hashCode6 + (eyd3oxazgv4 != null ? eyd3oxazgv4.hashCode() : 0)) * 31;
        C3156Wja3o2vx62 wja3o2vx62 = this.transitionFactory;
        int hashCode8 = (hashCode7 + (wja3o2vx62 != null ? wja3o2vx62.hashCode() : 0)) * 31;
        Precision precision2 = this.precision;
        int hashCode9 = (hashCode8 + (precision2 != null ? precision2.hashCode() : 0)) * 31;
        Bitmap.Config config = this.bitmapConfig;
        int hashCode10 = (hashCode9 + (config != null ? config.hashCode() : 0)) * 31;
        Boolean bool = this.allowHardware;
        int hashCode11 = (hashCode10 + (bool != null ? bool.hashCode() : 0)) * 31;
        Boolean bool2 = this.allowRgb565;
        int hashCode12 = (hashCode11 + (bool2 != null ? bool2.hashCode() : 0)) * 31;
        CachePolicy cachePolicy = this.memoryCachePolicy;
        int hashCode13 = (hashCode12 + (cachePolicy != null ? cachePolicy.hashCode() : 0)) * 31;
        CachePolicy cachePolicy2 = this.diskCachePolicy;
        int hashCode14 = (hashCode13 + (cachePolicy2 != null ? cachePolicy2.hashCode() : 0)) * 31;
        CachePolicy cachePolicy3 = this.networkCachePolicy;
        if (cachePolicy3 != null) {
            i = cachePolicy3.hashCode();
        }
        return hashCode14 + i;
    }
}
