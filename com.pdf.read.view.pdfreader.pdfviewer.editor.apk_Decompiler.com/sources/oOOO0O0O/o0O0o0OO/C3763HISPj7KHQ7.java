package oOOO0O0O.o0O0O0oO;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.Priority;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.util.Map;
import oOOO0O0O.OoooOo0.C0787OooOOo;
import oOOO0O0O.o0O00OO.OooO;
import oOOO0O0O.o0O00o0o.C3729OooO0oo;
import oOOO0O0O.o0O00o0o.C3748R7N8DF4OVS;
import oOOO0O0O.o0O00o0o.OooOOO0;
import oOOO0O0O.o0O00oO0.cWbN6pumKk;
import oOOO0O0O.o0O0OO0.eyd3OXAZgV;
import oOOO0O0O.o0O0OO0O.OooO0o;
import oOOO0O0O.o0OoO00O.C4724BsUTWEAMAI;
import oOOO0O0O.o0OoO00O.C4728OooO0O0;
import oOOO0O0O.o0OoO00O.C4731SJowARcXwM;
import oOOO0O0O.o0OoO00O.C4733cWbN6pumKk;
import oOOO0O0O.o0oO0O0o.C4809R7N8DF4OVS;
import oOOO0O0O.o0oO0O0o.C4810SJowARcXwM;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

/* renamed from: oOOO0O0O.o0O0O0oO.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C3763HISPj7KHQ7 implements Cloneable {
    private static final int DISK_CACHE_STRATEGY = 4;
    private static final int ERROR_ID = 32;
    private static final int ERROR_PLACEHOLDER = 16;
    private static final int FALLBACK = 8192;
    private static final int FALLBACK_ID = 16384;
    private static final int IS_CACHEABLE = 256;
    private static final int ONLY_RETRIEVE_FROM_CACHE = 524288;
    private static final int OVERRIDE = 512;
    private static final int PLACEHOLDER = 64;
    private static final int PLACEHOLDER_ID = 128;
    private static final int PRIORITY = 8;
    private static final int RESOURCE_CLASS = 4096;
    private static final int SIGNATURE = 1024;
    private static final int SIZE_MULTIPLIER = 2;
    private static final int THEME = 32768;
    private static final int TRANSFORMATION = 2048;
    private static final int TRANSFORMATION_ALLOWED = 65536;
    private static final int TRANSFORMATION_REQUIRED = 131072;
    private static final int UNSET = -1;
    private static final int USE_ANIMATION_POOL = 1048576;
    private static final int USE_UNLIMITED_SOURCE_GENERATORS_POOL = 262144;
    @NonNull
    private OooO diskCacheStrategy = OooO.DxDJysLV5r;
    private int errorId;
    @Nullable
    private Drawable errorPlaceholder;
    @Nullable
    private Drawable fallbackDrawable;
    private int fallbackId;
    private int fields;
    private boolean isAutoCloneEnabled;
    private boolean isCacheable = true;
    private boolean isLocked;
    private boolean isScaleOnlyOrNoTransform = true;
    private boolean isTransformationAllowed = true;
    private boolean isTransformationRequired;
    private boolean onlyRetrieveFromCache;
    @NonNull
    private C4731SJowARcXwM options = new C4731SJowARcXwM();
    private int overrideHeight = -1;
    private int overrideWidth = -1;
    @Nullable
    private Drawable placeholderDrawable;
    private int placeholderId;
    @NonNull
    private Priority priority = Priority.NORMAL;
    @NonNull
    private Class<?> resourceClass = Object.class;
    @NonNull
    private C4724BsUTWEAMAI signature = eyd3OXAZgV.eyd3OXAZgV();
    private float sizeMultiplier = 1.0f;
    @Nullable
    private Resources.Theme theme;
    @NonNull
    private Map<Class<?>, C4728OooO0O0> transformations = new C0787OooOOo(0);
    private boolean useAnimationPool;
    private boolean useUnlimitedSourceGeneratorsPool;

    public static boolean OooOo0O(int i, int i2) {
        return (i & i2) != 0;
    }

    public final C3763HISPj7KHQ7 BsUTWEAMAI(OooO oooO) {
        if (this.isAutoCloneEnabled) {
            return clone().BsUTWEAMAI(oooO);
        }
        this.diskCacheStrategy = oooO;
        this.fields |= 4;
        Oooo0OO();
        return this;
    }

    public final C3763HISPj7KHQ7 DxDJysLV5r(Class cls) {
        if (this.isAutoCloneEnabled) {
            return clone().DxDJysLV5r(cls);
        }
        this.resourceClass = cls;
        this.fields |= 4096;
        Oooo0OO();
        return this;
    }

    public C3763HISPj7KHQ7 HISPj7KHQ7(C3763HISPj7KHQ7 hISPj7KHQ7) {
        if (this.isAutoCloneEnabled) {
            return clone().HISPj7KHQ7(hISPj7KHQ7);
        }
        if (OooOo0O(hISPj7KHQ7.fields, 2)) {
            this.sizeMultiplier = hISPj7KHQ7.sizeMultiplier;
        }
        if (OooOo0O(hISPj7KHQ7.fields, 262144)) {
            this.useUnlimitedSourceGeneratorsPool = hISPj7KHQ7.useUnlimitedSourceGeneratorsPool;
        }
        if (OooOo0O(hISPj7KHQ7.fields, 1048576)) {
            this.useAnimationPool = hISPj7KHQ7.useAnimationPool;
        }
        if (OooOo0O(hISPj7KHQ7.fields, 4)) {
            this.diskCacheStrategy = hISPj7KHQ7.diskCacheStrategy;
        }
        if (OooOo0O(hISPj7KHQ7.fields, 8)) {
            this.priority = hISPj7KHQ7.priority;
        }
        if (OooOo0O(hISPj7KHQ7.fields, 16)) {
            this.errorPlaceholder = hISPj7KHQ7.errorPlaceholder;
            this.errorId = 0;
            this.fields &= -33;
        }
        if (OooOo0O(hISPj7KHQ7.fields, 32)) {
            this.errorId = hISPj7KHQ7.errorId;
            this.errorPlaceholder = null;
            this.fields &= -17;
        }
        if (OooOo0O(hISPj7KHQ7.fields, 64)) {
            this.placeholderDrawable = hISPj7KHQ7.placeholderDrawable;
            this.placeholderId = 0;
            this.fields &= -129;
        }
        if (OooOo0O(hISPj7KHQ7.fields, 128)) {
            this.placeholderId = hISPj7KHQ7.placeholderId;
            this.placeholderDrawable = null;
            this.fields &= -65;
        }
        if (OooOo0O(hISPj7KHQ7.fields, 256)) {
            this.isCacheable = hISPj7KHQ7.isCacheable;
        }
        if (OooOo0O(hISPj7KHQ7.fields, 512)) {
            this.overrideWidth = hISPj7KHQ7.overrideWidth;
            this.overrideHeight = hISPj7KHQ7.overrideHeight;
        }
        if (OooOo0O(hISPj7KHQ7.fields, 1024)) {
            this.signature = hISPj7KHQ7.signature;
        }
        if (OooOo0O(hISPj7KHQ7.fields, 4096)) {
            this.resourceClass = hISPj7KHQ7.resourceClass;
        }
        if (OooOo0O(hISPj7KHQ7.fields, 8192)) {
            this.fallbackDrawable = hISPj7KHQ7.fallbackDrawable;
            this.fallbackId = 0;
            this.fields &= -16385;
        }
        if (OooOo0O(hISPj7KHQ7.fields, 16384)) {
            this.fallbackId = hISPj7KHQ7.fallbackId;
            this.fallbackDrawable = null;
            this.fields &= -8193;
        }
        if (OooOo0O(hISPj7KHQ7.fields, 32768)) {
            this.theme = hISPj7KHQ7.theme;
        }
        if (OooOo0O(hISPj7KHQ7.fields, 65536)) {
            this.isTransformationAllowed = hISPj7KHQ7.isTransformationAllowed;
        }
        if (OooOo0O(hISPj7KHQ7.fields, 131072)) {
            this.isTransformationRequired = hISPj7KHQ7.isTransformationRequired;
        }
        if (OooOo0O(hISPj7KHQ7.fields, 2048)) {
            this.transformations.putAll(hISPj7KHQ7.transformations);
            this.isScaleOnlyOrNoTransform = hISPj7KHQ7.isScaleOnlyOrNoTransform;
        }
        if (OooOo0O(hISPj7KHQ7.fields, 524288)) {
            this.onlyRetrieveFromCache = hISPj7KHQ7.onlyRetrieveFromCache;
        }
        if (!this.isTransformationAllowed) {
            this.transformations.clear();
            int i = this.fields;
            this.isTransformationRequired = false;
            this.fields = i & -133121;
            this.isScaleOnlyOrNoTransform = true;
        }
        this.fields |= hISPj7KHQ7.fields;
        this.options.DxDJysLV5r(hISPj7KHQ7.options);
        Oooo0OO();
        return this;
    }

    public final Priority OooO() {
        return this.priority;
    }

    public final Drawable OooO00o() {
        return this.fallbackDrawable;
    }

    public final int OooO0O0() {
        return this.fallbackId;
    }

    public final boolean OooO0OO() {
        return this.onlyRetrieveFromCache;
    }

    public final C4731SJowARcXwM OooO0Oo() {
        return this.options;
    }

    public final int OooO0o() {
        return this.overrideWidth;
    }

    public final int OooO0o0() {
        return this.overrideHeight;
    }

    public final Drawable OooO0oO() {
        return this.placeholderDrawable;
    }

    public final int OooO0oo() {
        return this.placeholderId;
    }

    public final Class OooOO0() {
        return this.resourceClass;
    }

    public final C4724BsUTWEAMAI OooOO0O() {
        return this.signature;
    }

    public final float OooOO0o() {
        return this.sizeMultiplier;
    }

    public final Map OooOOO() {
        return this.transformations;
    }

    public final Resources.Theme OooOOO0() {
        return this.theme;
    }

    public final boolean OooOOOO() {
        return this.useAnimationPool;
    }

    public final boolean OooOOOo() {
        return this.useUnlimitedSourceGeneratorsPool;
    }

    public final boolean OooOOo(C3763HISPj7KHQ7 hISPj7KHQ7) {
        return Float.compare(hISPj7KHQ7.sizeMultiplier, this.sizeMultiplier) == 0 && this.errorId == hISPj7KHQ7.errorId && OooO0o.Wja3o2vx62(this.errorPlaceholder, hISPj7KHQ7.errorPlaceholder) && this.placeholderId == hISPj7KHQ7.placeholderId && OooO0o.Wja3o2vx62(this.placeholderDrawable, hISPj7KHQ7.placeholderDrawable) && this.fallbackId == hISPj7KHQ7.fallbackId && OooO0o.Wja3o2vx62(this.fallbackDrawable, hISPj7KHQ7.fallbackDrawable) && this.isCacheable == hISPj7KHQ7.isCacheable && this.overrideHeight == hISPj7KHQ7.overrideHeight && this.overrideWidth == hISPj7KHQ7.overrideWidth && this.isTransformationRequired == hISPj7KHQ7.isTransformationRequired && this.isTransformationAllowed == hISPj7KHQ7.isTransformationAllowed && this.useUnlimitedSourceGeneratorsPool == hISPj7KHQ7.useUnlimitedSourceGeneratorsPool && this.onlyRetrieveFromCache == hISPj7KHQ7.onlyRetrieveFromCache && this.diskCacheStrategy.equals(hISPj7KHQ7.diskCacheStrategy) && this.priority == hISPj7KHQ7.priority && this.options.equals(hISPj7KHQ7.options) && this.transformations.equals(hISPj7KHQ7.transformations) && this.resourceClass.equals(hISPj7KHQ7.resourceClass) && OooO0o.Wja3o2vx62(this.signature, hISPj7KHQ7.signature) && OooO0o.Wja3o2vx62(this.theme, hISPj7KHQ7.theme);
    }

    public final boolean OooOOo0() {
        return this.isAutoCloneEnabled;
    }

    public final boolean OooOOoo() {
        return this.isCacheable;
    }

    public final boolean OooOo() {
        return this.isTransformationRequired;
    }

    public final boolean OooOo0() {
        return this.isScaleOnlyOrNoTransform;
    }

    public final boolean OooOo00() {
        return OooOo0O(this.fields, 8);
    }

    public final boolean OooOo0o() {
        return this.isTransformationAllowed;
    }

    public final boolean OooOoO() {
        return OooO0o.OyIbF7L6XB(this.overrideWidth, this.overrideHeight);
    }

    public final boolean OooOoO0() {
        return OooOo0O(this.fields, 2048);
    }

    public final void OooOoOO() {
        this.isLocked = true;
    }

    public final C3763HISPj7KHQ7 OooOoo(int i, int i2) {
        if (this.isAutoCloneEnabled) {
            return clone().OooOoo(i, i2);
        }
        this.overrideWidth = i;
        this.overrideHeight = i2;
        this.fields |= 512;
        Oooo0OO();
        return this;
    }

    public final C3763HISPj7KHQ7 OooOoo0(C3729OooO0oo oooO0oo, C3748R7N8DF4OVS r7n8df4ovs) {
        if (this.isAutoCloneEnabled) {
            return clone().OooOoo0(oooO0oo, r7n8df4ovs);
        }
        Oooo0o0(C3729OooO0oo.R7N8DF4OVS, oooO0oo);
        return OoooO0O(r7n8df4ovs, false);
    }

    public final C3763HISPj7KHQ7 OooOooO(int i) {
        if (this.isAutoCloneEnabled) {
            return clone().OooOooO(i);
        }
        this.placeholderId = i;
        this.placeholderDrawable = null;
        this.fields = (this.fields | 128) & -65;
        Oooo0OO();
        return this;
    }

    public final C3763HISPj7KHQ7 OooOooo(Drawable drawable) {
        if (this.isAutoCloneEnabled) {
            return clone().OooOooo(drawable);
        }
        this.placeholderDrawable = drawable;
        this.placeholderId = 0;
        this.fields = (this.fields | 64) & -129;
        Oooo0OO();
        return this;
    }

    public final C3763HISPj7KHQ7 Oooo(Resources.Theme theme2) {
        if (this.isAutoCloneEnabled) {
            return clone().Oooo(theme2);
        }
        this.theme = theme2;
        if (theme2 != null) {
            this.fields |= 32768;
            return Oooo0o0(cWbN6pumKk.HISPj7KHQ7, theme2);
        }
        this.fields &= -32769;
        return Oooo0(cWbN6pumKk.HISPj7KHQ7);
    }

    public final C3763HISPj7KHQ7 Oooo0(C4733cWbN6pumKk cwbn6pumkk) {
        if (this.isAutoCloneEnabled) {
            return clone().Oooo0(cwbn6pumkk);
        }
        this.options.BsUTWEAMAI(cwbn6pumkk);
        Oooo0OO();
        return this;
    }

    public final C3763HISPj7KHQ7 Oooo00o(Priority priority2) {
        if (this.isAutoCloneEnabled) {
            return clone().Oooo00o(priority2);
        }
        C8368OooOo0o.OooOOo0(priority2, "Argument must not be null");
        this.priority = priority2;
        this.fields |= 8;
        Oooo0OO();
        return this;
    }

    public final C3763HISPj7KHQ7 Oooo0O0(C3729OooO0oo oooO0oo, C3748R7N8DF4OVS r7n8df4ovs, boolean z) {
        C3763HISPj7KHQ7 OoooO0 = z ? OoooO0(oooO0oo, r7n8df4ovs) : OooOoo0(oooO0oo, r7n8df4ovs);
        OoooO0.isScaleOnlyOrNoTransform = true;
        return OoooO0;
    }

    public final void Oooo0OO() {
        if (this.isLocked) {
            throw new IllegalStateException("You cannot modify locked T, consider clone()");
        }
    }

    public final C3763HISPj7KHQ7 Oooo0o(C4724BsUTWEAMAI bsUTWEAMAI) {
        if (this.isAutoCloneEnabled) {
            return clone().Oooo0o(bsUTWEAMAI);
        }
        this.signature = bsUTWEAMAI;
        this.fields |= 1024;
        Oooo0OO();
        return this;
    }

    public final C3763HISPj7KHQ7 Oooo0o0(C4733cWbN6pumKk cwbn6pumkk, Object obj) {
        if (this.isAutoCloneEnabled) {
            return clone().Oooo0o0(cwbn6pumkk, obj);
        }
        C8368OooOo0o.OooOOOo(cwbn6pumkk);
        C8368OooOo0o.OooOOOo(obj);
        this.options.R7N8DF4OVS(cwbn6pumkk, obj);
        Oooo0OO();
        return this;
    }

    public final C3763HISPj7KHQ7 Oooo0oO(float f) {
        if (this.isAutoCloneEnabled) {
            return clone().Oooo0oO(f);
        }
        if (f < 0.0f || f > 1.0f) {
            throw new IllegalArgumentException("sizeMultiplier must be between 0 and 1");
        }
        this.sizeMultiplier = f;
        this.fields |= 2;
        Oooo0OO();
        return this;
    }

    public final C3763HISPj7KHQ7 Oooo0oo() {
        if (this.isAutoCloneEnabled) {
            return clone().Oooo0oo();
        }
        this.isCacheable = false;
        this.fields |= 256;
        Oooo0OO();
        return this;
    }

    public final C3763HISPj7KHQ7 OoooO() {
        if (this.isAutoCloneEnabled) {
            return clone().OoooO();
        }
        this.useAnimationPool = true;
        this.fields |= 1048576;
        Oooo0OO();
        return this;
    }

    public final C3763HISPj7KHQ7 OoooO0(C3729OooO0oo oooO0oo, C3748R7N8DF4OVS r7n8df4ovs) {
        if (this.isAutoCloneEnabled) {
            return clone().OoooO0(oooO0oo, r7n8df4ovs);
        }
        Oooo0o0(C3729OooO0oo.R7N8DF4OVS, oooO0oo);
        return OoooO0O(r7n8df4ovs, true);
    }

    public final C3763HISPj7KHQ7 OoooO00(Class cls, C4728OooO0O0 oooO0O0, boolean z) {
        if (this.isAutoCloneEnabled) {
            return clone().OoooO00(cls, oooO0O0, z);
        }
        C8368OooOo0o.OooOOOo(oooO0O0);
        this.transformations.put(cls, oooO0O0);
        int i = this.fields;
        this.isTransformationAllowed = true;
        this.fields = 67584 | i;
        this.isScaleOnlyOrNoTransform = false;
        if (z) {
            this.fields = i | 198656;
            this.isTransformationRequired = true;
        }
        Oooo0OO();
        return this;
    }

    public final C3763HISPj7KHQ7 OoooO0O(C4728OooO0O0 oooO0O0, boolean z) {
        if (this.isAutoCloneEnabled) {
            return clone().OoooO0O(oooO0O0, z);
        }
        OooOOO0 oooOOO0 = new OooOOO0(oooO0O0, z);
        OoooO00(Bitmap.class, oooO0O0, z);
        OoooO00(Drawable.class, oooOOO0, z);
        OoooO00(BitmapDrawable.class, oooOOO0, z);
        OoooO00(C4809R7N8DF4OVS.class, new C4810SJowARcXwM(oooO0O0), z);
        Oooo0OO();
        return this;
    }

    public final Drawable OyIbF7L6XB() {
        return this.errorPlaceholder;
    }

    public final C3763HISPj7KHQ7 R7N8DF4OVS() {
        if (this.isAutoCloneEnabled) {
            return clone().R7N8DF4OVS();
        }
        this.errorId = R.drawable.ic_image_placeolder;
        this.errorPlaceholder = null;
        this.fields = (this.fields | 32) & -17;
        Oooo0OO();
        return this;
    }

    public final int SJowARcXwM() {
        return this.errorId;
    }

    public final void Wja3o2vx62() {
        if (!this.isLocked || this.isAutoCloneEnabled) {
            this.isAutoCloneEnabled = true;
            this.isLocked = true;
            return;
        }
        throw new IllegalStateException("You cannot auto lock an already locked options object, try clone() first");
    }

    public final OooO cWbN6pumKk() {
        return this.diskCacheStrategy;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C3763HISPj7KHQ7) {
            return OooOOo((C3763HISPj7KHQ7) obj);
        }
        return false;
    }

    /* JADX WARNING: type inference failed for: r1v2, types: [java.util.Map<java.lang.Class<?>, oOOO0O0O.o0OoO00O.OooO0O0>, oOOO0O0O.OoooOo0.OooOOo, java.util.Map] */
    /* renamed from: eyd3OXAZgV */
    public C3763HISPj7KHQ7 clone() {
        try {
            C3763HISPj7KHQ7 hISPj7KHQ7 = (C3763HISPj7KHQ7) super.clone();
            C4731SJowARcXwM sJowARcXwM = new C4731SJowARcXwM();
            hISPj7KHQ7.options = sJowARcXwM;
            sJowARcXwM.DxDJysLV5r(this.options);
            ? oooOOo = new C0787OooOOo();
            hISPj7KHQ7.transformations = oooOOo;
            oooOOo.putAll(this.transformations);
            hISPj7KHQ7.isLocked = false;
            hISPj7KHQ7.isAutoCloneEnabled = false;
            return hISPj7KHQ7;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    public int hashCode() {
        float f = this.sizeMultiplier;
        int i = OooO0o.HISPj7KHQ7;
        return OooO0o.SJowARcXwM(OooO0o.SJowARcXwM(OooO0o.SJowARcXwM(OooO0o.SJowARcXwM(OooO0o.SJowARcXwM(OooO0o.SJowARcXwM(OooO0o.SJowARcXwM(OooO0o.cWbN6pumKk(this.onlyRetrieveFromCache ? 1 : 0, OooO0o.cWbN6pumKk(this.useUnlimitedSourceGeneratorsPool ? 1 : 0, OooO0o.cWbN6pumKk(this.isTransformationAllowed ? 1 : 0, OooO0o.cWbN6pumKk(this.isTransformationRequired ? 1 : 0, OooO0o.cWbN6pumKk(this.overrideWidth, OooO0o.cWbN6pumKk(this.overrideHeight, OooO0o.cWbN6pumKk(this.isCacheable ? 1 : 0, OooO0o.SJowARcXwM(OooO0o.cWbN6pumKk(this.fallbackId, OooO0o.SJowARcXwM(OooO0o.cWbN6pumKk(this.placeholderId, OooO0o.SJowARcXwM(OooO0o.cWbN6pumKk(this.errorId, OooO0o.cWbN6pumKk(Float.floatToIntBits(f), 17)), this.errorPlaceholder)), this.placeholderDrawable)), this.fallbackDrawable)))))))), this.diskCacheStrategy), this.priority), this.options), this.transformations), this.resourceClass), this.signature), this.theme);
    }
}
