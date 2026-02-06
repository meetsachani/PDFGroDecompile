package oOOO0O0O.o00oOo0O;

import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import coil.memory.MemoryCache$Key;
import coil.request.CachePolicy;
import coil.size.Precision;
import coil.size.Scale;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.collections.HISPj7KHQ7;
import kotlinx.coroutines.eyd3OXAZgV;
import oOOO0O0O.o00oOO.C3087cWbN6pumKk;
import oOOO0O0O.o00oOOOO.C3107OyIbF7L6XB;
import oOOO0O0O.o00oOo0o.C3146DxDJysLV5r;
import oOOO0O0O.o00oOo0o.C3148OooO00o;
import oOOO0O0O.o00oOo0o.C3150R7N8DF4OVS;
import oOOO0O0O.o00oOo0o.C3151SJowARcXwM;
import oOOO0O0O.o00oOoO.C3156Wja3o2vx62;
import oOOO0O0O.o00oOoO0.C3157HISPj7KHQ7;
import oOOO0O0O.o00oOoOO.C3158BsUTWEAMAI;
import oOOO0O0O.o00oOoOO.C3159DxDJysLV5r;
import oOOO0O0O.o00oOoOO.C3167R7N8DF4OVS;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.o0ooOO.C3471R7N8DF4OVS;
import okhttp3.Headers;

/* renamed from: oOOO0O0O.o00oOo0O.cWbN6pumKk  reason: case insensitive filesystem */
public final class C3143cWbN6pumKk {
    private boolean allowConversionToBitmap;
    private Boolean allowHardware;
    private Boolean allowRgb565;
    private Bitmap.Config bitmapConfig;
    private ColorSpace colorSpace;
    private final Context context;
    private Object data;
    private eyd3OXAZgV decoderDispatcher;
    private C3087cWbN6pumKk decoderFactory;
    private C3142Wja3o2vx62 defaults;
    private String diskCacheKey;
    private CachePolicy diskCachePolicy;
    private Drawable errorDrawable;
    private Integer errorResId;
    private Drawable fallbackDrawable;
    private Integer fallbackResId;
    private eyd3OXAZgV fetcherDispatcher;
    private Pair<? extends C3107OyIbF7L6XB, ? extends Class<?>> fetcherFactory;
    private Headers.Builder headers;
    private eyd3OXAZgV interceptorDispatcher;
    private Lifecycle lifecycle;
    private C3141SJowARcXwM listener;
    private MemoryCache$Key memoryCacheKey;
    private CachePolicy memoryCachePolicy;
    private CachePolicy networkCachePolicy;
    private C3135OooO0Oo parameters;
    private Drawable placeholderDrawable;
    private MemoryCache$Key placeholderMemoryCacheKey;
    private Integer placeholderResId;
    private Precision precision;
    private boolean premultipliedAlpha;
    private Lifecycle resolvedLifecycle;
    private Scale resolvedScale;
    private C3151SJowARcXwM resolvedSizeResolver;
    private Scale scale;
    private C3151SJowARcXwM sizeResolver;
    private Map<Class<?>, Object> tags;
    private C3157HISPj7KHQ7 target;
    private eyd3OXAZgV transformationDispatcher;
    private List<Object> transformations;
    private C3156Wja3o2vx62 transitionFactory;

    public C3143cWbN6pumKk(Context context2) {
        this.context = context2;
        this.defaults = C3159DxDJysLV5r.Wja3o2vx62();
        this.data = null;
        this.target = null;
        this.listener = null;
        this.memoryCacheKey = null;
        this.diskCacheKey = null;
        this.bitmapConfig = null;
        this.colorSpace = null;
        this.precision = null;
        this.fetcherFactory = null;
        this.decoderFactory = null;
        this.transformations = EmptyList.INSTANCE;
        this.transitionFactory = null;
        this.headers = null;
        this.tags = null;
        this.allowConversionToBitmap = true;
        this.allowHardware = null;
        this.allowRgb565 = null;
        this.premultipliedAlpha = true;
        this.memoryCachePolicy = null;
        this.diskCachePolicy = null;
        this.networkCachePolicy = null;
        this.interceptorDispatcher = null;
        this.fetcherDispatcher = null;
        this.decoderDispatcher = null;
        this.transformationDispatcher = null;
        this.parameters = null;
        this.placeholderMemoryCacheKey = null;
        this.placeholderResId = null;
        this.placeholderDrawable = null;
        this.errorResId = null;
        this.errorDrawable = null;
        this.fallbackResId = null;
        this.fallbackDrawable = null;
        this.lifecycle = null;
        this.sizeResolver = null;
        this.scale = null;
        this.resolvedLifecycle = null;
        this.resolvedSizeResolver = null;
        this.resolvedScale = null;
    }

    public final void BsUTWEAMAI(Scale scale2) {
        this.scale = scale2;
    }

    public final void DxDJysLV5r(Precision precision2) {
        this.precision = precision2;
    }

    public final C3139OyIbF7L6XB HISPj7KHQ7() {
        Lifecycle lifecycle2;
        boolean z;
        C3151SJowARcXwM sJowARcXwM;
        C3156Wja3o2vx62 wja3o2vx62;
        Scale scale2;
        View view;
        Scale scale3;
        Context context2 = this.context;
        Object obj = this.data;
        if (obj == null) {
            obj = OooO0O0.HISPj7KHQ7;
        }
        Object obj2 = obj;
        C3157HISPj7KHQ7 hISPj7KHQ7 = this.target;
        C3141SJowARcXwM sJowARcXwM2 = this.listener;
        MemoryCache$Key memoryCache$Key = this.memoryCacheKey;
        String str = this.diskCacheKey;
        Bitmap.Config config = this.bitmapConfig;
        if (config == null) {
            config = this.defaults.eyd3OXAZgV();
        }
        Bitmap.Config config2 = config;
        ColorSpace colorSpace2 = this.colorSpace;
        Precision precision2 = this.precision;
        if (precision2 == null) {
            precision2 = this.defaults.OooO0Oo();
        }
        Precision precision3 = precision2;
        Pair<? extends C3107OyIbF7L6XB, ? extends Class<?>> pair = this.fetcherFactory;
        C3087cWbN6pumKk cwbn6pumkk = this.decoderFactory;
        List<Object> list = this.transformations;
        C3156Wja3o2vx62 wja3o2vx622 = this.transitionFactory;
        if (wja3o2vx622 == null) {
            wja3o2vx622 = this.defaults.OooO0o();
        }
        C3156Wja3o2vx62 wja3o2vx623 = wja3o2vx622;
        Headers.Builder builder = this.headers;
        Headers R7N8DF4OVS = C3167R7N8DF4OVS.R7N8DF4OVS(builder != null ? builder.build() : null);
        Map<Class<?>, Object> map = this.tags;
        C3138OooO0oo oooO0oo = map != null ? new C3138OooO0oo(C4651Wja3o2vx62.Ooooo00(map)) : null;
        C3138OooO0oo oooO0oo2 = oooO0oo == null ? C3138OooO0oo.HISPj7KHQ7 : oooO0oo;
        boolean z2 = this.allowConversionToBitmap;
        Boolean bool = this.allowHardware;
        boolean booleanValue = bool != null ? bool.booleanValue() : this.defaults.HISPj7KHQ7();
        Boolean bool2 = this.allowRgb565;
        boolean booleanValue2 = bool2 != null ? bool2.booleanValue() : this.defaults.Wja3o2vx62();
        boolean z3 = this.premultipliedAlpha;
        CachePolicy cachePolicy = this.memoryCachePolicy;
        if (cachePolicy == null) {
            cachePolicy = this.defaults.OooO00o();
        }
        CachePolicy cachePolicy2 = cachePolicy;
        CachePolicy cachePolicy3 = this.diskCachePolicy;
        if (cachePolicy3 == null) {
            cachePolicy3 = this.defaults.BsUTWEAMAI();
        }
        CachePolicy cachePolicy4 = cachePolicy3;
        CachePolicy cachePolicy5 = this.networkCachePolicy;
        if (cachePolicy5 == null) {
            cachePolicy5 = this.defaults.OooO0O0();
        }
        CachePolicy cachePolicy6 = cachePolicy5;
        eyd3OXAZgV eyd3oxazgv = this.interceptorDispatcher;
        if (eyd3oxazgv == null) {
            eyd3oxazgv = this.defaults.OyIbF7L6XB();
        }
        eyd3OXAZgV eyd3oxazgv2 = eyd3oxazgv;
        eyd3OXAZgV eyd3oxazgv3 = this.fetcherDispatcher;
        if (eyd3oxazgv3 == null) {
            eyd3oxazgv3 = this.defaults.SJowARcXwM();
        }
        eyd3OXAZgV eyd3oxazgv4 = eyd3oxazgv3;
        eyd3OXAZgV eyd3oxazgv5 = this.decoderDispatcher;
        if (eyd3oxazgv5 == null) {
            eyd3oxazgv5 = this.defaults.DxDJysLV5r();
        }
        eyd3OXAZgV eyd3oxazgv6 = eyd3oxazgv5;
        eyd3OXAZgV eyd3oxazgv7 = this.transformationDispatcher;
        if (eyd3oxazgv7 == null) {
            eyd3oxazgv7 = this.defaults.OooO0o0();
        }
        eyd3OXAZgV eyd3oxazgv8 = eyd3oxazgv7;
        Lifecycle lifecycle3 = this.lifecycle;
        if (lifecycle3 == null && (lifecycle3 = this.resolvedLifecycle) == null) {
            Context context3 = this.context;
            z = z2;
            while (true) {
                if (context3 instanceof LifecycleOwner) {
                    lifecycle2 = ((LifecycleOwner) context3).getLifecycle();
                    break;
                } else if (!(context3 instanceof ContextWrapper)) {
                    lifecycle2 = null;
                    break;
                } else {
                    context3 = ((ContextWrapper) context3).getBaseContext();
                }
            }
            if (lifecycle2 == null) {
                lifecycle2 = C3140R7N8DF4OVS.HISPj7KHQ7;
            }
        } else {
            z = z2;
        }
        Lifecycle lifecycle4 = lifecycle2;
        C3151SJowARcXwM sJowARcXwM3 = this.sizeResolver;
        if (sJowARcXwM3 == null) {
            C3151SJowARcXwM sJowARcXwM4 = this.resolvedSizeResolver;
            if (sJowARcXwM4 == null) {
                wja3o2vx62 = wja3o2vx623;
                sJowARcXwM4 = new C3146DxDJysLV5r(this.context);
            } else {
                wja3o2vx62 = wja3o2vx623;
            }
            sJowARcXwM = sJowARcXwM4;
        } else {
            wja3o2vx62 = wja3o2vx623;
            sJowARcXwM = sJowARcXwM3;
        }
        Scale scale4 = this.scale;
        if (scale4 == null && (scale4 = this.resolvedScale) == null) {
            C3148OooO00o oooO00o = sJowARcXwM3 instanceof C3148OooO00o ? (C3148OooO00o) sJowARcXwM3 : null;
            if (oooO00o == null || (view = ((C3150R7N8DF4OVS) oooO00o).HISPj7KHQ7()) == null) {
                view = null;
            }
            if (view instanceof ImageView) {
                int i = C3167R7N8DF4OVS.HISPj7KHQ7;
                ImageView.ScaleType scaleType = ((ImageView) view).getScaleType();
                int i2 = scaleType == null ? -1 : C3158BsUTWEAMAI.HISPj7KHQ7[scaleType.ordinal()];
                scale3 = (i2 == 1 || i2 == 2 || i2 == 3 || i2 == 4) ? Scale.FIT : Scale.FILL;
            } else {
                scale3 = Scale.FIT;
            }
            scale2 = scale3;
        } else {
            scale2 = scale4;
        }
        C3135OooO0Oo oooO0Oo = this.parameters;
        C3136OooO0o0 HISPj7KHQ7 = oooO0Oo != null ? oooO0Oo.HISPj7KHQ7() : null;
        C3136OooO0o0 oooO0o0 = HISPj7KHQ7 == null ? C3136OooO0o0.o0000OO0 : HISPj7KHQ7;
        MemoryCache$Key memoryCache$Key2 = this.placeholderMemoryCacheKey;
        Integer num = this.placeholderResId;
        Drawable drawable = this.placeholderDrawable;
        Integer num2 = this.errorResId;
        Drawable drawable2 = this.errorDrawable;
        Integer num3 = this.fallbackResId;
        Drawable drawable3 = this.fallbackDrawable;
        C3144eyd3OXAZgV eyd3oxazgv9 = r44;
        List<Object> list2 = list;
        C3087cWbN6pumKk cwbn6pumkk2 = cwbn6pumkk;
        Pair<? extends C3107OyIbF7L6XB, ? extends Class<?>> pair2 = pair;
        Precision precision4 = precision3;
        ColorSpace colorSpace3 = colorSpace2;
        Bitmap.Config config3 = config2;
        String str2 = str;
        MemoryCache$Key memoryCache$Key3 = memoryCache$Key;
        C3141SJowARcXwM sJowARcXwM5 = sJowARcXwM2;
        C3157HISPj7KHQ7 hISPj7KHQ72 = hISPj7KHQ7;
        Object obj3 = obj2;
        C3144eyd3OXAZgV eyd3oxazgv10 = new C3144eyd3OXAZgV(this.lifecycle, this.sizeResolver, this.scale, this.interceptorDispatcher, this.fetcherDispatcher, this.decoderDispatcher, this.transformationDispatcher, this.transitionFactory, this.precision, this.bitmapConfig, this.allowHardware, this.allowRgb565, this.memoryCachePolicy, this.diskCachePolicy, this.networkCachePolicy);
        return new C3139OyIbF7L6XB(context2, obj3, hISPj7KHQ72, sJowARcXwM5, memoryCache$Key3, str2, config3, colorSpace3, precision4, pair2, cwbn6pumkk2, list2, wja3o2vx62, R7N8DF4OVS, oooO0oo2, z, booleanValue, booleanValue2, z3, cachePolicy2, cachePolicy4, cachePolicy6, eyd3oxazgv2, eyd3oxazgv4, eyd3oxazgv6, eyd3oxazgv8, lifecycle4, sJowARcXwM, scale2, oooO0o0, memoryCache$Key2, num, drawable, num2, drawable2, num3, drawable3, eyd3oxazgv9, this.defaults);
    }

    public final void R7N8DF4OVS(C3151SJowARcXwM sJowARcXwM) {
        this.sizeResolver = sJowARcXwM;
        this.resolvedLifecycle = null;
        this.resolvedSizeResolver = null;
        this.resolvedScale = null;
    }

    public final void Wja3o2vx62(Object obj) {
        this.data = obj;
    }

    public final void cWbN6pumKk(C3471R7N8DF4OVS r7n8df4ovs) {
        this.target = r7n8df4ovs;
        this.resolvedLifecycle = null;
        this.resolvedSizeResolver = null;
        this.resolvedScale = null;
    }

    public final void eyd3OXAZgV(C3142Wja3o2vx62 wja3o2vx62) {
        this.defaults = wja3o2vx62;
        this.resolvedScale = null;
    }

    public C3143cWbN6pumKk(C3139OyIbF7L6XB oyIbF7L6XB, Context context2) {
        this.context = context2;
        this.defaults = oyIbF7L6XB.OooO0oO();
        this.data = oyIbF7L6XB.OooO0Oo();
        this.target = oyIbF7L6XB.OooOooO();
        this.listener = oyIbF7L6XB.OooOOo();
        this.memoryCacheKey = oyIbF7L6XB.OooOOoo();
        this.diskCacheKey = oyIbF7L6XB.OooO();
        this.bitmapConfig = oyIbF7L6XB.OooO0oo().eyd3OXAZgV();
        this.colorSpace = oyIbF7L6XB.OooO0O0();
        this.precision = oyIbF7L6XB.OooO0oo().OooO0O0();
        this.fetcherFactory = oyIbF7L6XB.OooOOO();
        this.decoderFactory = oyIbF7L6XB.OooO0o();
        this.transformations = oyIbF7L6XB.Oooo000();
        this.transitionFactory = oyIbF7L6XB.OooO0oo().OooO0o();
        this.headers = oyIbF7L6XB.OooOOOO().newBuilder();
        this.tags = HISPj7KHQ7.OooO0o(oyIbF7L6XB.OooOoo().HISPj7KHQ7());
        this.allowConversionToBitmap = oyIbF7L6XB.cWbN6pumKk();
        this.allowHardware = oyIbF7L6XB.OooO0oo().HISPj7KHQ7();
        this.allowRgb565 = oyIbF7L6XB.OooO0oo().Wja3o2vx62();
        this.premultipliedAlpha = oyIbF7L6XB.OooOoO();
        this.memoryCachePolicy = oyIbF7L6XB.OooO0oo().OyIbF7L6XB();
        this.diskCachePolicy = oyIbF7L6XB.OooO0oo().BsUTWEAMAI();
        this.networkCachePolicy = oyIbF7L6XB.OooO0oo().OooO00o();
        this.interceptorDispatcher = oyIbF7L6XB.OooO0oo().cWbN6pumKk();
        this.fetcherDispatcher = oyIbF7L6XB.OooO0oo().R7N8DF4OVS();
        this.decoderDispatcher = oyIbF7L6XB.OooO0oo().DxDJysLV5r();
        this.transformationDispatcher = oyIbF7L6XB.OooO0oo().OooO0o0();
        C3136OooO0o0 OooOo0O = oyIbF7L6XB.OooOo0O();
        OooOo0O.getClass();
        this.parameters = new C3135OooO0Oo(OooOo0O);
        this.placeholderMemoryCacheKey = oyIbF7L6XB.OooOo();
        this.placeholderResId = oyIbF7L6XB.placeholderResId;
        this.placeholderDrawable = oyIbF7L6XB.placeholderDrawable;
        this.errorResId = oyIbF7L6XB.errorResId;
        this.errorDrawable = oyIbF7L6XB.errorDrawable;
        this.fallbackResId = oyIbF7L6XB.fallbackResId;
        this.fallbackDrawable = oyIbF7L6XB.fallbackDrawable;
        this.lifecycle = oyIbF7L6XB.OooO0oo().SJowARcXwM();
        this.sizeResolver = oyIbF7L6XB.OooO0oo().OooO0Oo();
        this.scale = oyIbF7L6XB.OooO0oo().OooO0OO();
        if (oyIbF7L6XB.OooO0OO() == context2) {
            this.resolvedLifecycle = oyIbF7L6XB.OooOOo0();
            this.resolvedSizeResolver = oyIbF7L6XB.OooOoo0();
            this.resolvedScale = oyIbF7L6XB.OooOoOO();
            return;
        }
        this.resolvedLifecycle = null;
        this.resolvedSizeResolver = null;
        this.resolvedScale = null;
    }
}
