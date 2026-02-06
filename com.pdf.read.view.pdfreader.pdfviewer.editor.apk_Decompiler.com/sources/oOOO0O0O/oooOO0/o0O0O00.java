package oOOO0O0O.OoooO0;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.Log;
import android.util.TypedValue;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import oOOO0O0O.OoooOo0.C0772OooO00o;
import oOOO0O0O.OoooOo0.C0787OooOOo;
import oOOO0O0O.OoooOo0.C0789OooOOoo;
import oOOO0O0O.OoooOo0.C0795SJowARcXwM;
import oOOO0O0O.o000OOo0.Wja3o2vx62;
import oOOO0O0O.o00o000.C2657OooO0oo;

public final class o0O0O00 {
    private static final o0Oo0oo COLOR_FILTER_CACHE = new C0772OooO00o(6);
    private static final boolean DEBUG = false;
    private static final PorterDuff.Mode DEFAULT_MODE = PorterDuff.Mode.SRC_IN;
    private static o0O0O00 INSTANCE = null;
    private static final String PLATFORM_VD_CLAZZ = "android.graphics.drawable.VectorDrawable";
    private static final String SKIP_DRAWABLE_TAG = "appcompat_skip_skip";
    private static final String TAG = "ResourceManagerInternal";
    private C0787OooOOo mDelegates;
    private final WeakHashMap<Context, C0795SJowARcXwM> mDrawableCaches = new WeakHashMap<>(0);
    private boolean mHasCheckedVectorDrawableSetup;
    private oo0o0Oo mHooks;
    private C0789OooOOoo mKnownDrawableIdTags;
    private WeakHashMap<Context, C0789OooOOoo> mTintLists;
    private TypedValue mTypedValue;

    public static void OooO0Oo(Drawable drawable, C0729o00000Oo o00000oo, int[] iArr) {
        int[] state = drawable.getState();
        if (drawable.mutate() == drawable) {
            if ((drawable instanceof LayerDrawable) && drawable.isStateful()) {
                drawable.setState(new int[0]);
                drawable.setState(state);
            }
            boolean z = o00000oo.DxDJysLV5r;
            if (z || o00000oo.eyd3OXAZgV) {
                PorterDuffColorFilter porterDuffColorFilter = null;
                ColorStateList colorStateList = z ? o00000oo.HISPj7KHQ7 : null;
                PorterDuff.Mode mode = o00000oo.eyd3OXAZgV ? o00000oo.Wja3o2vx62 : DEFAULT_MODE;
                if (!(colorStateList == null || mode == null)) {
                    porterDuffColorFilter = cWbN6pumKk(colorStateList.getColorForState(iArr, 0), mode);
                }
                drawable.setColorFilter(porterDuffColorFilter);
                return;
            }
            drawable.clearColorFilter();
            return;
        }
        Log.d(TAG, "Mutated drawable is not the same instance as the input.");
    }

    public static synchronized PorterDuffColorFilter cWbN6pumKk(int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilter;
        synchronized (o0O0O00.class) {
            o0Oo0oo o0oo0oo = COLOR_FILTER_CACHE;
            o0oo0oo.getClass();
            int i2 = (31 + i) * 31;
            porterDuffColorFilter = (PorterDuffColorFilter) o0oo0oo.get(Integer.valueOf(mode.hashCode() + i2));
            if (porterDuffColorFilter == null) {
                porterDuffColorFilter = new PorterDuffColorFilter(i, mode);
                PorterDuffColorFilter porterDuffColorFilter2 = (PorterDuffColorFilter) o0oo0oo.put(Integer.valueOf(mode.hashCode() + i2), porterDuffColorFilter);
            }
        }
        return porterDuffColorFilter;
    }

    public static synchronized o0O0O00 eyd3OXAZgV() {
        o0O0O00 o0o0o00;
        synchronized (o0O0O00.class) {
            try {
                if (INSTANCE == null) {
                    INSTANCE = new o0O0O00();
                }
                o0o0o00 = INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
        return o0o0o00;
    }

    public final synchronized Drawable BsUTWEAMAI(Context context, int i) {
        return R7N8DF4OVS(context, i, false);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x002e, code lost:
        return null;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized android.graphics.drawable.Drawable DxDJysLV5r(android.content.Context r4, long r5) {
        /*
            r3 = this;
            monitor-enter(r3)
            java.util.WeakHashMap<android.content.Context, oOOO0O0O.OoooOo0.SJowARcXwM> r0 = r3.mDrawableCaches     // Catch:{ all -> 0x0028 }
            java.lang.Object r0 = r0.get(r4)     // Catch:{ all -> 0x0028 }
            oOOO0O0O.OoooOo0.SJowARcXwM r0 = (oOOO0O0O.OoooOo0.C0795SJowARcXwM) r0     // Catch:{ all -> 0x0028 }
            r1 = 0
            if (r0 != 0) goto L_0x000e
            monitor-exit(r3)
            return r1
        L_0x000e:
            java.lang.Object r2 = r0.DxDJysLV5r(r5)     // Catch:{ all -> 0x0028 }
            java.lang.ref.WeakReference r2 = (java.lang.ref.WeakReference) r2     // Catch:{ all -> 0x0028 }
            if (r2 == 0) goto L_0x002d
            java.lang.Object r2 = r2.get()     // Catch:{ all -> 0x0028 }
            android.graphics.drawable.Drawable$ConstantState r2 = (android.graphics.drawable.Drawable.ConstantState) r2     // Catch:{ all -> 0x0028 }
            if (r2 == 0) goto L_0x002a
            android.content.res.Resources r4 = r4.getResources()     // Catch:{ all -> 0x0028 }
            android.graphics.drawable.Drawable r4 = r2.newDrawable(r4)     // Catch:{ all -> 0x0028 }
            monitor-exit(r3)
            return r4
        L_0x0028:
            r4 = move-exception
            goto L_0x002f
        L_0x002a:
            r0.SJowARcXwM(r5)     // Catch:{ all -> 0x0028 }
        L_0x002d:
            monitor-exit(r3)
            return r1
        L_0x002f:
            monitor-exit(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.OoooO0.o0O0O00.DxDJysLV5r(android.content.Context, long):android.graphics.drawable.Drawable");
    }

    public final synchronized void HISPj7KHQ7(Context context, long j, Drawable drawable) {
        try {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState != null) {
                C0795SJowARcXwM sJowARcXwM = this.mDrawableCaches.get(context);
                if (sJowARcXwM == null) {
                    sJowARcXwM = new C0795SJowARcXwM();
                    this.mDrawableCaches.put(context, sJowARcXwM);
                }
                sJowARcXwM.cWbN6pumKk(j, new WeakReference(constantState));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void OooO00o(Context context) {
        C0795SJowARcXwM sJowARcXwM = this.mDrawableCaches.get(context);
        if (sJowARcXwM != null) {
            sJowARcXwM.HISPj7KHQ7();
        }
    }

    public final synchronized void OooO0O0(C0675OooOOO oooOOO) {
        this.mHooks = oooOOO;
    }

    public final Drawable OooO0OO(Context context, int i, boolean z, Drawable drawable) {
        ColorStateList SJowARcXwM = SJowARcXwM(i, context);
        PorterDuff.Mode mode = null;
        if (SJowARcXwM != null) {
            Drawable mutate = drawable.mutate();
            mutate.setTintList(SJowARcXwM);
            if (this.mHooks != null && i == R.drawable.abc_switch_thumb_material) {
                mode = PorterDuff.Mode.MULTIPLY;
            }
            if (mode == null) {
                return mutate;
            }
            mutate.setTintMode(mode);
            return mutate;
        }
        if (this.mHooks != null) {
            if (i == R.drawable.abc_seekbar_track_material) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                C0675OooOOO.BsUTWEAMAI(layerDrawable.findDrawableByLayerId(16908288), o00000O.eyd3OXAZgV(R.attr.colorControlNormal, context), C0677OooOOOO.DEFAULT_MODE);
                C0675OooOOO.BsUTWEAMAI(layerDrawable.findDrawableByLayerId(16908303), o00000O.eyd3OXAZgV(R.attr.colorControlNormal, context), C0677OooOOOO.DEFAULT_MODE);
                C0675OooOOO.BsUTWEAMAI(layerDrawable.findDrawableByLayerId(16908301), o00000O.eyd3OXAZgV(R.attr.colorControlActivated, context), C0677OooOOOO.DEFAULT_MODE);
                return drawable;
            } else if (i == R.drawable.abc_ratingbar_material || i == R.drawable.abc_ratingbar_indicator_material || i == R.drawable.abc_ratingbar_small_material) {
                LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
                C0675OooOOO.BsUTWEAMAI(layerDrawable2.findDrawableByLayerId(16908288), o00000O.Wja3o2vx62(R.attr.colorControlNormal, context), C0677OooOOOO.DEFAULT_MODE);
                C0675OooOOO.BsUTWEAMAI(layerDrawable2.findDrawableByLayerId(16908303), o00000O.eyd3OXAZgV(R.attr.colorControlActivated, context), C0677OooOOOO.DEFAULT_MODE);
                C0675OooOOO.BsUTWEAMAI(layerDrawable2.findDrawableByLayerId(16908301), o00000O.eyd3OXAZgV(R.attr.colorControlActivated, context), C0677OooOOOO.DEFAULT_MODE);
                return drawable;
            }
        }
        if (OooO0o0(context, i, drawable) || !z) {
            return drawable;
        }
        return null;
    }

    public final boolean OooO0o0(Context context, int i, Drawable drawable) {
        oo0o0Oo oo0o0oo = this.mHooks;
        return oo0o0oo != null && ((C0675OooOOO) oo0o0oo).R7N8DF4OVS(context, i, drawable);
    }

    /* JADX WARNING: Removed duplicated region for block: B:30:0x007a A[Catch:{ Exception -> 0x0096 }] */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00a3 A[Catch:{ Exception -> 0x0096 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.graphics.drawable.Drawable OyIbF7L6XB(int r11, android.content.Context r12) {
        /*
            r10 = this;
            oOOO0O0O.OoooOo0.OooOOo r0 = r10.mDelegates
            r1 = 0
            if (r0 == 0) goto L_0x00ba
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L_0x00ba
            oOOO0O0O.OoooOo0.OooOOoo r0 = r10.mKnownDrawableIdTags
            java.lang.String r2 = "appcompat_skip_skip"
            if (r0 == 0) goto L_0x0028
            java.lang.Object r0 = oOOO0O0O.OoooOo0.C0791OooOo00.eyd3OXAZgV(r0, r11)
            java.lang.String r0 = (java.lang.String) r0
            boolean r3 = r2.equals(r0)
            if (r3 != 0) goto L_0x0027
            if (r0 == 0) goto L_0x0030
            oOOO0O0O.OoooOo0.OooOOo r3 = r10.mDelegates
            java.lang.Object r0 = r3.get(r0)
            if (r0 != 0) goto L_0x0030
        L_0x0027:
            return r1
        L_0x0028:
            oOOO0O0O.OoooOo0.OooOOoo r0 = new oOOO0O0O.OoooOo0.OooOOoo
            r1 = 0
            r0.<init>(r1)
            r10.mKnownDrawableIdTags = r0
        L_0x0030:
            android.util.TypedValue r0 = r10.mTypedValue
            if (r0 != 0) goto L_0x003b
            android.util.TypedValue r0 = new android.util.TypedValue
            r0.<init>()
            r10.mTypedValue = r0
        L_0x003b:
            android.util.TypedValue r0 = r10.mTypedValue
            android.content.res.Resources r1 = r12.getResources()
            r3 = 1
            r1.getValue(r11, r0, r3)
            int r4 = r0.assetCookie
            long r4 = (long) r4
            r6 = 32
            long r4 = r4 << r6
            int r6 = r0.data
            long r6 = (long) r6
            long r4 = r4 | r6
            android.graphics.drawable.Drawable r6 = r10.DxDJysLV5r(r12, r4)
            if (r6 == 0) goto L_0x0056
            return r6
        L_0x0056:
            java.lang.CharSequence r7 = r0.string
            if (r7 == 0) goto L_0x00b2
            java.lang.String r7 = r7.toString()
            java.lang.String r8 = ".xml"
            boolean r7 = r7.endsWith(r8)
            if (r7 == 0) goto L_0x00b2
            android.content.res.XmlResourceParser r1 = r1.getXml(r11)     // Catch:{ Exception -> 0x0096 }
            android.util.AttributeSet r7 = android.util.Xml.asAttributeSet(r1)     // Catch:{ Exception -> 0x0096 }
        L_0x006e:
            int r8 = r1.next()     // Catch:{ Exception -> 0x0096 }
            r9 = 2
            if (r8 == r9) goto L_0x0078
            if (r8 == r3) goto L_0x0078
            goto L_0x006e
        L_0x0078:
            if (r8 != r9) goto L_0x00a3
            java.lang.String r3 = r1.getName()     // Catch:{ Exception -> 0x0096 }
            oOOO0O0O.OoooOo0.OooOOoo r8 = r10.mKnownDrawableIdTags     // Catch:{ Exception -> 0x0096 }
            r8.HISPj7KHQ7(r11, r3)     // Catch:{ Exception -> 0x0096 }
            oOOO0O0O.OoooOo0.OooOOo r8 = r10.mDelegates     // Catch:{ Exception -> 0x0096 }
            java.lang.Object r3 = r8.get(r3)     // Catch:{ Exception -> 0x0096 }
            oOOO0O0O.OoooO0.o0OO00O r3 = (oOOO0O0O.OoooO0.o0OO00O) r3     // Catch:{ Exception -> 0x0096 }
            if (r3 == 0) goto L_0x0098
            android.content.res.Resources$Theme r8 = r12.getTheme()     // Catch:{ Exception -> 0x0096 }
            android.graphics.drawable.Drawable r6 = r3.HISPj7KHQ7(r12, r1, r7, r8)     // Catch:{ Exception -> 0x0096 }
            goto L_0x0098
        L_0x0096:
            r12 = move-exception
            goto L_0x00ab
        L_0x0098:
            if (r6 == 0) goto L_0x00b2
            int r0 = r0.changingConfigurations     // Catch:{ Exception -> 0x0096 }
            r6.setChangingConfigurations(r0)     // Catch:{ Exception -> 0x0096 }
            r10.HISPj7KHQ7(r12, r4, r6)     // Catch:{ Exception -> 0x0096 }
            goto L_0x00b2
        L_0x00a3:
            org.xmlpull.v1.XmlPullParserException r12 = new org.xmlpull.v1.XmlPullParserException     // Catch:{ Exception -> 0x0096 }
            java.lang.String r0 = "No start tag found"
            r12.<init>(r0)     // Catch:{ Exception -> 0x0096 }
            throw r12     // Catch:{ Exception -> 0x0096 }
        L_0x00ab:
            java.lang.String r0 = "ResourceManagerInternal"
            java.lang.String r1 = "Exception while inflating drawable"
            android.util.Log.e(r0, r1, r12)
        L_0x00b2:
            if (r6 != 0) goto L_0x00b9
            oOOO0O0O.OoooOo0.OooOOoo r12 = r10.mKnownDrawableIdTags
            r12.HISPj7KHQ7(r11, r2)
        L_0x00b9:
            return r6
        L_0x00ba:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.OoooO0.o0O0O00.OyIbF7L6XB(int, android.content.Context):android.graphics.drawable.Drawable");
    }

    public final synchronized Drawable R7N8DF4OVS(Context context, int i, boolean z) {
        Drawable OyIbF7L6XB;
        try {
            if (!this.mHasCheckedVectorDrawableSetup) {
                this.mHasCheckedVectorDrawableSetup = true;
                Drawable BsUTWEAMAI = BsUTWEAMAI(context, R.drawable.abc_vector_test);
                if (BsUTWEAMAI == null || (!(BsUTWEAMAI instanceof C2657OooO0oo) && !PLATFORM_VD_CLAZZ.equals(BsUTWEAMAI.getClass().getName()))) {
                    this.mHasCheckedVectorDrawableSetup = false;
                    throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
                }
            }
            OyIbF7L6XB = OyIbF7L6XB(i, context);
            if (OyIbF7L6XB == null) {
                OyIbF7L6XB = Wja3o2vx62(i, context);
            }
            if (OyIbF7L6XB == null) {
                OyIbF7L6XB = Wja3o2vx62.getDrawable(context, i);
            }
            if (OyIbF7L6XB != null) {
                OyIbF7L6XB = OooO0OO(context, i, z, OyIbF7L6XB);
            }
            if (OyIbF7L6XB != null) {
                C0713Ooooo00.HISPj7KHQ7(OyIbF7L6XB);
            }
        } catch (Throwable th) {
            throw th;
        }
        return OyIbF7L6XB;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0006, code lost:
        r0 = r0.get(r5);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized android.content.res.ColorStateList SJowARcXwM(int r4, android.content.Context r5) {
        /*
            r3 = this;
            monitor-enter(r3)
            java.util.WeakHashMap<android.content.Context, oOOO0O0O.OoooOo0.OooOOoo> r0 = r3.mTintLists     // Catch:{ all -> 0x0049 }
            r1 = 0
            if (r0 == 0) goto L_0x0015
            java.lang.Object r0 = r0.get(r5)     // Catch:{ all -> 0x0049 }
            oOOO0O0O.OoooOo0.OooOOoo r0 = (oOOO0O0O.OoooOo0.C0789OooOOoo) r0     // Catch:{ all -> 0x0049 }
            if (r0 == 0) goto L_0x0015
            java.lang.Object r0 = oOOO0O0O.OoooOo0.C0791OooOo00.eyd3OXAZgV(r0, r4)     // Catch:{ all -> 0x0049 }
            android.content.res.ColorStateList r0 = (android.content.res.ColorStateList) r0     // Catch:{ all -> 0x0049 }
            goto L_0x0016
        L_0x0015:
            r0 = r1
        L_0x0016:
            if (r0 != 0) goto L_0x004b
            oOOO0O0O.OoooO0.oo0o0Oo r0 = r3.mHooks     // Catch:{ all -> 0x0049 }
            if (r0 != 0) goto L_0x001d
            goto L_0x0023
        L_0x001d:
            oOOO0O0O.OoooO0.OooOOO r0 = (oOOO0O0O.OoooO0.C0675OooOOO) r0     // Catch:{ all -> 0x0049 }
            android.content.res.ColorStateList r1 = r0.DxDJysLV5r(r4, r5)     // Catch:{ all -> 0x0049 }
        L_0x0023:
            if (r1 == 0) goto L_0x0047
            java.util.WeakHashMap<android.content.Context, oOOO0O0O.OoooOo0.OooOOoo> r0 = r3.mTintLists     // Catch:{ all -> 0x0049 }
            if (r0 != 0) goto L_0x0030
            java.util.WeakHashMap r0 = new java.util.WeakHashMap     // Catch:{ all -> 0x0049 }
            r0.<init>()     // Catch:{ all -> 0x0049 }
            r3.mTintLists = r0     // Catch:{ all -> 0x0049 }
        L_0x0030:
            java.util.WeakHashMap<android.content.Context, oOOO0O0O.OoooOo0.OooOOoo> r0 = r3.mTintLists     // Catch:{ all -> 0x0049 }
            java.lang.Object r0 = r0.get(r5)     // Catch:{ all -> 0x0049 }
            oOOO0O0O.OoooOo0.OooOOoo r0 = (oOOO0O0O.OoooOo0.C0789OooOOoo) r0     // Catch:{ all -> 0x0049 }
            if (r0 != 0) goto L_0x0044
            oOOO0O0O.OoooOo0.OooOOoo r0 = new oOOO0O0O.OoooOo0.OooOOoo     // Catch:{ all -> 0x0049 }
            r0.<init>()     // Catch:{ all -> 0x0049 }
            java.util.WeakHashMap<android.content.Context, oOOO0O0O.OoooOo0.OooOOoo> r2 = r3.mTintLists     // Catch:{ all -> 0x0049 }
            r2.put(r5, r0)     // Catch:{ all -> 0x0049 }
        L_0x0044:
            r0.HISPj7KHQ7(r4, r1)     // Catch:{ all -> 0x0049 }
        L_0x0047:
            r0 = r1
            goto L_0x004b
        L_0x0049:
            r4 = move-exception
            goto L_0x004d
        L_0x004b:
            monitor-exit(r3)
            return r0
        L_0x004d:
            monitor-exit(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.OoooO0.o0O0O00.SJowARcXwM(int, android.content.Context):android.content.res.ColorStateList");
    }

    public final Drawable Wja3o2vx62(int i, Context context) {
        if (this.mTypedValue == null) {
            this.mTypedValue = new TypedValue();
        }
        TypedValue typedValue = this.mTypedValue;
        context.getResources().getValue(i, typedValue, true);
        long j = (((long) typedValue.assetCookie) << 32) | ((long) typedValue.data);
        Drawable DxDJysLV5r = DxDJysLV5r(context, j);
        if (DxDJysLV5r != null) {
            return DxDJysLV5r;
        }
        LayerDrawable layerDrawable = null;
        if (this.mHooks != null) {
            if (i == R.drawable.abc_cab_background_top_material) {
                layerDrawable = new LayerDrawable(new Drawable[]{BsUTWEAMAI(context, R.drawable.abc_cab_background_internal_bg), BsUTWEAMAI(context, 2131230848)});
            } else if (i == R.drawable.abc_ratingbar_material) {
                layerDrawable = C0675OooOOO.eyd3OXAZgV(this, context, R.dimen.abc_star_big);
            } else if (i == R.drawable.abc_ratingbar_indicator_material) {
                layerDrawable = C0675OooOOO.eyd3OXAZgV(this, context, R.dimen.abc_star_medium);
            } else if (i == R.drawable.abc_ratingbar_small_material) {
                layerDrawable = C0675OooOOO.eyd3OXAZgV(this, context, R.dimen.abc_star_small);
            }
        }
        if (layerDrawable != null) {
            layerDrawable.setChangingConfigurations(typedValue.changingConfigurations);
            HISPj7KHQ7(context, j, layerDrawable);
        }
        return layerDrawable;
    }
}
