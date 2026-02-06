package oOOO0O0O.o0O000oo;

import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import java.util.List;
import java.util.Map;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00OO0o.C2264OooO0o0;
import oOOO0O0O.o0O00OO.OooOOO;
import oOOO0O0O.o0O00OOO.Wja3o2vx62;
import oOOO0O0O.o0O0O0oO.C3761BsUTWEAMAI;
import oOOO0O0O.o0O0O0oO.C3763HISPj7KHQ7;
import oOOO0O0O.o0O0O0oO.C3764R7N8DF4OVS;
import oOOO0O0O.o0O0O0oo.C3769BsUTWEAMAI;
import oOOO0O0O.o0O0O0oo.C3770DxDJysLV5r;
import oOOO0O0O.o0O0O0oo.C3776Wja3o2vx62;
import oOOO0O0O.o0O0OO0O.SJowARcXwM;
import oOOO0O0O.o0O0OO0O.cWbN6pumKk;

/* renamed from: oOOO0O0O.o0O000oo.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C3603R7N8DF4OVS extends ContextWrapper {
    public static final C3596HISPj7KHQ7 HISPj7KHQ7 = new OooO0o();
    private final Wja3o2vx62 arrayPool;
    private final List<C3761BsUTWEAMAI> defaultRequestListeners;
    @Nullable
    private C3764R7N8DF4OVS defaultRequestOptions;
    private final C3605Wja3o2vx62 defaultRequestOptionsFactory;
    private final Map<Class<?>, OooO0o> defaultTransitionOptions;
    private final OooOOO engine;
    private final C3604SJowARcXwM experiments;
    private final C3769BsUTWEAMAI imageViewTargetFactory;
    private final int logLevel;
    private final SJowARcXwM registry;

    public C3603R7N8DF4OVS(Context context, Wja3o2vx62 wja3o2vx62, C3597OooO00o oooO00o, C3769BsUTWEAMAI bsUTWEAMAI, C3605Wja3o2vx62 wja3o2vx622, Map map, List list, OooOOO oooOOO, C3604SJowARcXwM sJowARcXwM, int i) {
        super(context.getApplicationContext());
        this.arrayPool = wja3o2vx62;
        this.imageViewTargetFactory = bsUTWEAMAI;
        this.defaultRequestOptionsFactory = wja3o2vx622;
        this.defaultRequestListeners = list;
        this.defaultTransitionOptions = map;
        this.engine = oooOOO;
        this.experiments = sJowARcXwM;
        this.logLevel = i;
        this.registry = new cWbN6pumKk(oooO00o);
    }

    public final OooO0o BsUTWEAMAI(Class cls) {
        OooO0o oooO0o = this.defaultTransitionOptions.get(cls);
        if (oooO0o == null) {
            for (Map.Entry next : this.defaultTransitionOptions.entrySet()) {
                if (((Class) next.getKey()).isAssignableFrom(cls)) {
                    oooO0o = (OooO0o) next.getValue();
                }
            }
        }
        return oooO0o == null ? HISPj7KHQ7 : oooO0o;
    }

    /* JADX WARNING: type inference failed for: r0v5, types: [oOOO0O0O.o0O0O0oO.R7N8DF4OVS, oOOO0O0O.o0O0O0oO.HISPj7KHQ7] */
    public final synchronized C3764R7N8DF4OVS DxDJysLV5r() {
        try {
            if (this.defaultRequestOptions == null) {
                ((C2264OooO0o0) this.defaultRequestOptionsFactory).getClass();
                ? hISPj7KHQ7 = new C3763HISPj7KHQ7();
                hISPj7KHQ7.OooOoOO();
                this.defaultRequestOptions = hISPj7KHQ7;
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.defaultRequestOptions;
    }

    public final C3770DxDJysLV5r HISPj7KHQ7(ImageView imageView, Class cls) {
        this.imageViewTargetFactory.getClass();
        if (Bitmap.class.equals(cls)) {
            return new C3776Wja3o2vx62(0, imageView);
        }
        if (Drawable.class.isAssignableFrom(cls)) {
            return new C3776Wja3o2vx62(1, imageView);
        }
        throw new IllegalArgumentException(C0810OooO0o.OooO00o(cls, "Unhandled class: ", ", try .as*(Class).transcode(ResourceTranscoder)"));
    }

    public final C3602OyIbF7L6XB OyIbF7L6XB() {
        return (C3602OyIbF7L6XB) this.registry.get();
    }

    public final OooOOO R7N8DF4OVS() {
        return this.engine;
    }

    public final int SJowARcXwM() {
        return this.logLevel;
    }

    public final Wja3o2vx62 Wja3o2vx62() {
        return this.arrayPool;
    }

    public final C3604SJowARcXwM cWbN6pumKk() {
        return this.experiments;
    }

    public final List eyd3OXAZgV() {
        return this.defaultRequestListeners;
    }
}
