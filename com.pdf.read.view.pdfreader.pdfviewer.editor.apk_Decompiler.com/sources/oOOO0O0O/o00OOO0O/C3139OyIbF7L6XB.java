package oOOO0O0O.o00oOo0O;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.graphics.drawable.Drawable;
import androidx.lifecycle.Lifecycle;
import coil.memory.MemoryCache$Key;
import coil.request.CachePolicy;
import coil.size.Precision;
import coil.size.Scale;
import java.util.List;
import kotlin.Pair;
import kotlinx.coroutines.eyd3OXAZgV;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00oOO.C3087cWbN6pumKk;
import oOOO0O0O.o00oOO.C3088eyd3OXAZgV;
import oOOO0O0O.o00oOOOO.C3107OyIbF7L6XB;
import oOOO0O0O.o00oOo0o.C3151SJowARcXwM;
import oOOO0O0O.o00oOoO.C3155HISPj7KHQ7;
import oOOO0O0O.o00oOoO.C3156Wja3o2vx62;
import oOOO0O0O.o00oOoO0.C3157HISPj7KHQ7;
import oOOO0O0O.o00oOoOO.C3159DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import okhttp3.Headers;

/* renamed from: oOOO0O0O.o00oOo0O.OyIbF7L6XB  reason: case insensitive filesystem */
public final class C3139OyIbF7L6XB {
    private final boolean allowConversionToBitmap;
    private final boolean allowHardware;
    private final boolean allowRgb565;
    private final Bitmap.Config bitmapConfig;
    private final ColorSpace colorSpace;
    private final Context context;
    private final Object data;
    private final eyd3OXAZgV decoderDispatcher;
    private final C3087cWbN6pumKk decoderFactory;
    private final C3142Wja3o2vx62 defaults;
    private final C3144eyd3OXAZgV defined;
    private final String diskCacheKey;
    private final CachePolicy diskCachePolicy;
    /* access modifiers changed from: private */
    public final Drawable errorDrawable;
    /* access modifiers changed from: private */
    public final Integer errorResId;
    /* access modifiers changed from: private */
    public final Drawable fallbackDrawable;
    /* access modifiers changed from: private */
    public final Integer fallbackResId;
    private final eyd3OXAZgV fetcherDispatcher;
    private final Pair<C3107OyIbF7L6XB, Class<?>> fetcherFactory;
    private final Headers headers;
    private final eyd3OXAZgV interceptorDispatcher;
    private final Lifecycle lifecycle;
    private final C3141SJowARcXwM listener;
    private final MemoryCache$Key memoryCacheKey;
    private final CachePolicy memoryCachePolicy;
    private final CachePolicy networkCachePolicy;
    private final C3136OooO0o0 parameters;
    /* access modifiers changed from: private */
    public final Drawable placeholderDrawable;
    private final MemoryCache$Key placeholderMemoryCacheKey;
    /* access modifiers changed from: private */
    public final Integer placeholderResId;
    private final Precision precision;
    private final boolean premultipliedAlpha;
    private final Scale scale;
    private final C3151SJowARcXwM sizeResolver;
    private final C3138OooO0oo tags;
    private final C3157HISPj7KHQ7 target;
    private final eyd3OXAZgV transformationDispatcher;
    private final List<Object> transformations;
    private final C3156Wja3o2vx62 transitionFactory;

    public C3139OyIbF7L6XB(Context context2, Object obj, C3157HISPj7KHQ7 hISPj7KHQ7, C3141SJowARcXwM sJowARcXwM, MemoryCache$Key memoryCache$Key, String str, Bitmap.Config config, ColorSpace colorSpace2, Precision precision2, Pair pair, C3087cWbN6pumKk cwbn6pumkk, List list, C3156Wja3o2vx62 wja3o2vx62, Headers headers2, C3138OooO0oo oooO0oo, boolean z, boolean z2, boolean z3, boolean z4, CachePolicy cachePolicy, CachePolicy cachePolicy2, CachePolicy cachePolicy3, eyd3OXAZgV eyd3oxazgv, eyd3OXAZgV eyd3oxazgv2, eyd3OXAZgV eyd3oxazgv3, eyd3OXAZgV eyd3oxazgv4, Lifecycle lifecycle2, C3151SJowARcXwM sJowARcXwM2, Scale scale2, C3136OooO0o0 oooO0o0, MemoryCache$Key memoryCache$Key2, Integer num, Drawable drawable, Integer num2, Drawable drawable2, Integer num3, Drawable drawable3, C3144eyd3OXAZgV eyd3oxazgv5, C3142Wja3o2vx62 wja3o2vx622) {
        this.context = context2;
        this.data = obj;
        this.target = hISPj7KHQ7;
        this.listener = sJowARcXwM;
        this.memoryCacheKey = memoryCache$Key;
        this.diskCacheKey = str;
        this.bitmapConfig = config;
        this.colorSpace = colorSpace2;
        this.precision = precision2;
        this.fetcherFactory = pair;
        this.decoderFactory = cwbn6pumkk;
        this.transformations = list;
        this.transitionFactory = wja3o2vx62;
        this.headers = headers2;
        this.tags = oooO0oo;
        this.allowConversionToBitmap = z;
        this.allowHardware = z2;
        this.allowRgb565 = z3;
        this.premultipliedAlpha = z4;
        this.memoryCachePolicy = cachePolicy;
        this.diskCachePolicy = cachePolicy2;
        this.networkCachePolicy = cachePolicy3;
        this.interceptorDispatcher = eyd3oxazgv;
        this.fetcherDispatcher = eyd3oxazgv2;
        this.decoderDispatcher = eyd3oxazgv3;
        this.transformationDispatcher = eyd3oxazgv4;
        this.lifecycle = lifecycle2;
        this.sizeResolver = sJowARcXwM2;
        this.scale = scale2;
        this.parameters = oooO0o0;
        this.placeholderMemoryCacheKey = memoryCache$Key2;
        this.placeholderResId = num;
        this.placeholderDrawable = drawable;
        this.errorResId = num2;
        this.errorDrawable = drawable2;
        this.fallbackResId = num3;
        this.fallbackDrawable = drawable3;
        this.defined = eyd3oxazgv5;
        this.defaults = wja3o2vx622;
    }

    public static C3143cWbN6pumKk Oooo00o(C3139OyIbF7L6XB oyIbF7L6XB) {
        Context context2 = oyIbF7L6XB.context;
        oyIbF7L6XB.getClass();
        return new C3143cWbN6pumKk(oyIbF7L6XB, context2);
    }

    public final String OooO() {
        return this.diskCacheKey;
    }

    public final Bitmap.Config OooO00o() {
        return this.bitmapConfig;
    }

    public final ColorSpace OooO0O0() {
        return this.colorSpace;
    }

    public final Context OooO0OO() {
        return this.context;
    }

    public final Object OooO0Oo() {
        return this.data;
    }

    public final C3087cWbN6pumKk OooO0o() {
        return this.decoderFactory;
    }

    public final eyd3OXAZgV OooO0o0() {
        return this.decoderDispatcher;
    }

    public final C3142Wja3o2vx62 OooO0oO() {
        return this.defaults;
    }

    public final C3144eyd3OXAZgV OooO0oo() {
        return this.defined;
    }

    public final CachePolicy OooOO0() {
        return this.diskCachePolicy;
    }

    public final Drawable OooOO0O() {
        return C3159DxDJysLV5r.eyd3OXAZgV(this, this.errorDrawable, this.errorResId, this.defaults.R7N8DF4OVS());
    }

    public final Drawable OooOO0o() {
        return C3159DxDJysLV5r.eyd3OXAZgV(this, this.fallbackDrawable, this.fallbackResId, this.defaults.cWbN6pumKk());
    }

    public final Pair OooOOO() {
        return this.fetcherFactory;
    }

    public final eyd3OXAZgV OooOOO0() {
        return this.fetcherDispatcher;
    }

    public final Headers OooOOOO() {
        return this.headers;
    }

    public final eyd3OXAZgV OooOOOo() {
        return this.interceptorDispatcher;
    }

    public final C3141SJowARcXwM OooOOo() {
        return this.listener;
    }

    public final Lifecycle OooOOo0() {
        return this.lifecycle;
    }

    public final MemoryCache$Key OooOOoo() {
        return this.memoryCacheKey;
    }

    public final MemoryCache$Key OooOo() {
        return this.placeholderMemoryCacheKey;
    }

    public final CachePolicy OooOo0() {
        return this.networkCachePolicy;
    }

    public final CachePolicy OooOo00() {
        return this.memoryCachePolicy;
    }

    public final C3136OooO0o0 OooOo0O() {
        return this.parameters;
    }

    public final Drawable OooOo0o() {
        return C3159DxDJysLV5r.eyd3OXAZgV(this, this.placeholderDrawable, this.placeholderResId, this.defaults.OooO0OO());
    }

    public final boolean OooOoO() {
        return this.premultipliedAlpha;
    }

    public final Precision OooOoO0() {
        return this.precision;
    }

    public final Scale OooOoOO() {
        return this.scale;
    }

    public final C3138OooO0oo OooOoo() {
        return this.tags;
    }

    public final C3151SJowARcXwM OooOoo0() {
        return this.sizeResolver;
    }

    public final C3157HISPj7KHQ7 OooOooO() {
        return this.target;
    }

    public final eyd3OXAZgV OooOooo() {
        return this.transformationDispatcher;
    }

    public final List Oooo000() {
        return this.transformations;
    }

    public final C3156Wja3o2vx62 Oooo00O() {
        return this.transitionFactory;
    }

    public final boolean OyIbF7L6XB() {
        return this.allowRgb565;
    }

    public final boolean SJowARcXwM() {
        return this.allowHardware;
    }

    public final boolean cWbN6pumKk() {
        return this.allowConversionToBitmap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C3139OyIbF7L6XB) {
            C3139OyIbF7L6XB oyIbF7L6XB = (C3139OyIbF7L6XB) obj;
            return C8255OooO0o0.OooO0o(this.context, oyIbF7L6XB.context) && C8255OooO0o0.OooO0o(this.data, oyIbF7L6XB.data) && C8255OooO0o0.OooO0o(this.target, oyIbF7L6XB.target) && C8255OooO0o0.OooO0o(this.listener, oyIbF7L6XB.listener) && C8255OooO0o0.OooO0o(this.memoryCacheKey, oyIbF7L6XB.memoryCacheKey) && C8255OooO0o0.OooO0o(this.diskCacheKey, oyIbF7L6XB.diskCacheKey) && this.bitmapConfig == oyIbF7L6XB.bitmapConfig && C8255OooO0o0.OooO0o(this.colorSpace, oyIbF7L6XB.colorSpace) && this.precision == oyIbF7L6XB.precision && C8255OooO0o0.OooO0o(this.fetcherFactory, oyIbF7L6XB.fetcherFactory) && C8255OooO0o0.OooO0o(this.decoderFactory, oyIbF7L6XB.decoderFactory) && C8255OooO0o0.OooO0o(this.transformations, oyIbF7L6XB.transformations) && C8255OooO0o0.OooO0o(this.transitionFactory, oyIbF7L6XB.transitionFactory) && C8255OooO0o0.OooO0o(this.headers, oyIbF7L6XB.headers) && C8255OooO0o0.OooO0o(this.tags, oyIbF7L6XB.tags) && this.allowConversionToBitmap == oyIbF7L6XB.allowConversionToBitmap && this.allowHardware == oyIbF7L6XB.allowHardware && this.allowRgb565 == oyIbF7L6XB.allowRgb565 && this.premultipliedAlpha == oyIbF7L6XB.premultipliedAlpha && this.memoryCachePolicy == oyIbF7L6XB.memoryCachePolicy && this.diskCachePolicy == oyIbF7L6XB.diskCachePolicy && this.networkCachePolicy == oyIbF7L6XB.networkCachePolicy && C8255OooO0o0.OooO0o(this.interceptorDispatcher, oyIbF7L6XB.interceptorDispatcher) && C8255OooO0o0.OooO0o(this.fetcherDispatcher, oyIbF7L6XB.fetcherDispatcher) && C8255OooO0o0.OooO0o(this.decoderDispatcher, oyIbF7L6XB.decoderDispatcher) && C8255OooO0o0.OooO0o(this.transformationDispatcher, oyIbF7L6XB.transformationDispatcher) && C8255OooO0o0.OooO0o(this.placeholderMemoryCacheKey, oyIbF7L6XB.placeholderMemoryCacheKey) && C8255OooO0o0.OooO0o(this.placeholderResId, oyIbF7L6XB.placeholderResId) && C8255OooO0o0.OooO0o(this.placeholderDrawable, oyIbF7L6XB.placeholderDrawable) && C8255OooO0o0.OooO0o(this.errorResId, oyIbF7L6XB.errorResId) && C8255OooO0o0.OooO0o(this.errorDrawable, oyIbF7L6XB.errorDrawable) && C8255OooO0o0.OooO0o(this.fallbackResId, oyIbF7L6XB.fallbackResId) && C8255OooO0o0.OooO0o(this.fallbackDrawable, oyIbF7L6XB.fallbackDrawable) && C8255OooO0o0.OooO0o(this.lifecycle, oyIbF7L6XB.lifecycle) && C8255OooO0o0.OooO0o(this.sizeResolver, oyIbF7L6XB.sizeResolver) && this.scale == oyIbF7L6XB.scale && C8255OooO0o0.OooO0o(this.parameters, oyIbF7L6XB.parameters) && C8255OooO0o0.OooO0o(this.defined, oyIbF7L6XB.defined) && C8255OooO0o0.OooO0o(this.defaults, oyIbF7L6XB.defaults);
        }
    }

    public final int hashCode() {
        int hashCode = (this.data.hashCode() + (this.context.hashCode() * 31)) * 31;
        C3157HISPj7KHQ7 hISPj7KHQ7 = this.target;
        int i = 0;
        int hashCode2 = (hashCode + (hISPj7KHQ7 != null ? hISPj7KHQ7.hashCode() : 0)) * 31;
        C3141SJowARcXwM sJowARcXwM = this.listener;
        int hashCode3 = (hashCode2 + (sJowARcXwM != null ? sJowARcXwM.hashCode() : 0)) * 31;
        MemoryCache$Key memoryCache$Key = this.memoryCacheKey;
        int hashCode4 = (hashCode3 + (memoryCache$Key != null ? memoryCache$Key.hashCode() : 0)) * 31;
        String str = this.diskCacheKey;
        int hashCode5 = (this.bitmapConfig.hashCode() + ((hashCode4 + (str != null ? str.hashCode() : 0)) * 31)) * 31;
        ColorSpace colorSpace2 = this.colorSpace;
        int hashCode6 = (this.precision.hashCode() + ((hashCode5 + (colorSpace2 != null ? colorSpace2.hashCode() : 0)) * 31)) * 31;
        Pair<C3107OyIbF7L6XB, Class<?>> pair = this.fetcherFactory;
        int BsUTWEAMAI = C0810OooO0o.BsUTWEAMAI((((hashCode6 + (pair != null ? pair.hashCode() : 0)) * 31) + (this.decoderFactory != null ? C3088eyd3OXAZgV.class.hashCode() : 0)) * 31, 31, this.transformations);
        ((C3155HISPj7KHQ7) this.transitionFactory).getClass();
        int hashCode7 = (this.parameters.hashCode() + ((this.scale.hashCode() + ((this.sizeResolver.hashCode() + ((this.lifecycle.hashCode() + ((this.transformationDispatcher.hashCode() + ((this.decoderDispatcher.hashCode() + ((this.fetcherDispatcher.hashCode() + ((this.interceptorDispatcher.hashCode() + ((this.networkCachePolicy.hashCode() + ((this.diskCachePolicy.hashCode() + ((this.memoryCachePolicy.hashCode() + C0810OooO0o.R7N8DF4OVS(C0810OooO0o.R7N8DF4OVS(C0810OooO0o.R7N8DF4OVS(C0810OooO0o.R7N8DF4OVS((this.tags.hashCode() + ((this.headers.hashCode() + ((C3155HISPj7KHQ7.class.hashCode() + BsUTWEAMAI) * 31)) * 31)) * 31, 31, this.allowConversionToBitmap), 31, this.allowHardware), 31, this.allowRgb565), 31, this.premultipliedAlpha)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31;
        MemoryCache$Key memoryCache$Key2 = this.placeholderMemoryCacheKey;
        int hashCode8 = (hashCode7 + (memoryCache$Key2 != null ? memoryCache$Key2.hashCode() : 0)) * 31;
        Integer num = this.placeholderResId;
        int hashCode9 = (hashCode8 + (num != null ? num.hashCode() : 0)) * 31;
        Drawable drawable = this.placeholderDrawable;
        int hashCode10 = (hashCode9 + (drawable != null ? drawable.hashCode() : 0)) * 31;
        Integer num2 = this.errorResId;
        int hashCode11 = (hashCode10 + (num2 != null ? num2.hashCode() : 0)) * 31;
        Drawable drawable2 = this.errorDrawable;
        int hashCode12 = (hashCode11 + (drawable2 != null ? drawable2.hashCode() : 0)) * 31;
        Integer num3 = this.fallbackResId;
        int hashCode13 = (hashCode12 + (num3 != null ? num3.hashCode() : 0)) * 31;
        Drawable drawable3 = this.fallbackDrawable;
        if (drawable3 != null) {
            i = drawable3.hashCode();
        }
        return this.defaults.hashCode() + ((this.defined.hashCode() + ((hashCode13 + i) * 31)) * 31);
    }
}
