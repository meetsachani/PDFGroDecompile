package oOOO0O0O.OooOooo;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.supportv1.v7.appcompat.R;
import android.util.Log;
import android.util.TypedValue;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import oOOO0O0O.OooO0Oo.C0397HISPj7KHQ7;
import oOOO0O0O.OooOOO0.HISPj7KHQ7;
import oOOO0O0O.OooOo0.C0438OooO;
import oOOO0O0O.OooOo0.C0450Wja3o2vx62;
import oOOO0O0O.OooOo0.C0451cWbN6pumKk;

/* renamed from: oOOO0O0O.OooOooo.OooO0oO  reason: case insensitive filesystem */
public final class C0512OooO0oO {
    private static final int[] COLORFILTER_COLOR_BACKGROUND_MULTIPLY = {R.drawable.abc_popup_background_mtrl_mult, R.drawable.abc_cab_background_internal_bg, R.drawable.abc_menu_hardkey_panel_mtrl_mult};
    private static final int[] COLORFILTER_COLOR_CONTROL_ACTIVATED = {R.drawable.abc_textfield_activated_mtrl_alpha, R.drawable.abc_textfield_search_activated_mtrl_alpha, R.drawable.abc_cab_background_top_mtrl_alpha, R.drawable.abc_text_cursor_material, R.drawable.abc_text_select_handle_left_mtrl_dark, R.drawable.abc_text_select_handle_middle_mtrl_dark, R.drawable.abc_text_select_handle_right_mtrl_dark, R.drawable.abc_text_select_handle_left_mtrl_light, R.drawable.abc_text_select_handle_middle_mtrl_light, R.drawable.abc_text_select_handle_right_mtrl_light};
    private static final int[] COLORFILTER_TINT_COLOR_CONTROL_NORMAL = {R.drawable.abc_textfield_search_default_mtrl_alpha, R.drawable.abc_textfield_default_mtrl_alpha, R.drawable.abc_ab_share_pack_mtrl_alpha};
    private static final C0511OooO0o0 COLOR_FILTER_CACHE = new C0511OooO0o0();
    private static final boolean DEBUG = false;
    private static final PorterDuff.Mode DEFAULT_MODE = PorterDuff.Mode.SRC_IN;
    private static C0512OooO0oO INSTANCE = null;
    private static final String PLATFORM_VD_CLAZZ = "android.graphics.drawable.VectorDrawable";
    private static final String SKIP_DRAWABLE_TAG = "appcompat_skip_skip";
    private static final String TAG = "AppCompatDrawableManag";
    private static final int[] TINT_CHECKABLE_BUTTON_LIST = {R.drawable.abc_btn_check_material, R.drawable.abc_btn_radio_material};
    private static final int[] TINT_COLOR_CONTROL_NORMAL = {R.drawable.abc_ic_commit_search_api_mtrl_alpha, R.drawable.abc_seekbar_tick_mark_material, R.drawable.abc_ic_menu_share_mtrl_alpha, R.drawable.abc_ic_menu_copy_mtrl_am_alpha, R.drawable.abc_ic_menu_cut_mtrl_alpha, R.drawable.abc_ic_menu_selectall_mtrl_alpha, R.drawable.abc_ic_menu_paste_mtrl_am_alpha};
    private static final int[] TINT_COLOR_CONTROL_STATE_LIST = {R.drawable.abc_tab_indicator_material, R.drawable.abc_textfield_search_material};
    private C0450Wja3o2vx62 mDelegates;
    private final WeakHashMap<Context, C0451cWbN6pumKk> mDrawableCaches = new WeakHashMap<>(0);
    private boolean mHasCheckedVectorDrawableSetup;
    private C0438OooO mKnownDrawableIdTags;
    private WeakHashMap<Context, C0438OooO> mTintLists;
    private TypedValue mTypedValue;

    public static ColorStateList BsUTWEAMAI(Context context) {
        return DxDJysLV5r(o00Oo0.Wja3o2vx62(R.attr.colorAccent, context), context);
    }

    public static ColorStateList DxDJysLV5r(int i, Context context) {
        int Wja3o2vx62 = o00Oo0.Wja3o2vx62(R.attr.colorControlHighlight, context);
        int HISPj7KHQ7 = o00Oo0.HISPj7KHQ7(R.attr.colorButtonNormal, context);
        int[] iArr = o00Oo0.Wja3o2vx62;
        int[] iArr2 = o00Oo0.BsUTWEAMAI;
        int HISPj7KHQ72 = HISPj7KHQ7.HISPj7KHQ7(Wja3o2vx62, i);
        return new ColorStateList(new int[][]{iArr, iArr2, o00Oo0.DxDJysLV5r, o00Oo0.eyd3OXAZgV}, new int[]{HISPj7KHQ7, HISPj7KHQ72, HISPj7KHQ7.HISPj7KHQ7(Wja3o2vx62, i), i});
    }

    public static PorterDuffColorFilter OooO0OO(int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilter;
        synchronized (C0512OooO0oO.class) {
            try {
                C0511OooO0o0 oooO0o0 = COLOR_FILTER_CACHE;
                oooO0o0.getClass();
                int i2 = (i + 31) * 31;
                porterDuffColorFilter = (PorterDuffColorFilter) oooO0o0.HISPj7KHQ7(Integer.valueOf(mode.hashCode() + i2));
                if (porterDuffColorFilter == null) {
                    porterDuffColorFilter = new PorterDuffColorFilter(i, mode);
                    PorterDuffColorFilter porterDuffColorFilter2 = (PorterDuffColorFilter) oooO0o0.Wja3o2vx62(Integer.valueOf(mode.hashCode() + i2), porterDuffColorFilter);
                }
            } catch (Throwable th) {
                Class<C0512OooO0oO> cls = C0512OooO0oO.class;
                throw th;
            }
        }
        return porterDuffColorFilter;
    }

    public static PorterDuff.Mode OooO0o0(int i) {
        if (i == R.drawable.abc_switch_thumb_material) {
            return PorterDuff.Mode.MULTIPLY;
        }
        return null;
    }

    public static void OooO0oo(Drawable drawable, int i, PorterDuff.Mode mode) {
        if (C0533Oooo00o.HISPj7KHQ7(drawable)) {
            drawable = drawable.mutate();
        }
        if (mode == null) {
            mode = DEFAULT_MODE;
        }
        drawable.setColorFilter(OooO0OO(i, mode));
    }

    public static void OooOO0(Drawable drawable, C0565o00o0O o00o0o, int[] iArr) {
        if (!C0533Oooo00o.HISPj7KHQ7(drawable) || drawable.mutate() == drawable) {
            boolean z = o00o0o.HISPj7KHQ7;
            if (z || o00o0o.Wja3o2vx62) {
                PorterDuffColorFilter porterDuffColorFilter = null;
                ColorStateList colorStateList = z ? o00o0o.eyd3OXAZgV : null;
                PorterDuff.Mode mode = o00o0o.Wja3o2vx62 ? o00o0o.DxDJysLV5r : DEFAULT_MODE;
                if (!(colorStateList == null || mode == null)) {
                    porterDuffColorFilter = OooO0OO(colorStateList.getColorForState(iArr, 0), mode);
                }
                drawable.setColorFilter(porterDuffColorFilter);
                return;
            }
            drawable.clearColorFilter();
            return;
        }
        Log.d(TAG, "Mutated drawable is not the same instance as the input.");
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x0047  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0062 A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean OooOO0O(android.content.Context r6, int r7, android.graphics.drawable.Drawable r8) {
        /*
            android.graphics.PorterDuff$Mode r0 = DEFAULT_MODE
            int[] r1 = COLORFILTER_TINT_COLOR_CONTROL_NORMAL
            boolean r1 = Wja3o2vx62(r7, r1)
            r2 = 1
            r3 = 0
            r4 = -1
            if (r1 == 0) goto L_0x0010
            int r7 = android.supportv1.v7.appcompat.R.attr.colorControlNormal
            goto L_0x003e
        L_0x0010:
            int[] r1 = COLORFILTER_COLOR_CONTROL_ACTIVATED
            boolean r1 = Wja3o2vx62(r7, r1)
            if (r1 == 0) goto L_0x001b
            int r7 = android.supportv1.v7.appcompat.R.attr.colorControlActivated
            goto L_0x003e
        L_0x001b:
            int[] r1 = COLORFILTER_COLOR_BACKGROUND_MULTIPLY
            boolean r1 = Wja3o2vx62(r7, r1)
            r5 = 16842801(0x1010031, float:2.3693695E-38)
            if (r1 == 0) goto L_0x002a
            android.graphics.PorterDuff$Mode r0 = android.graphics.PorterDuff.Mode.MULTIPLY
        L_0x0028:
            r7 = r5
            goto L_0x003e
        L_0x002a:
            int r1 = android.supportv1.v7.appcompat.R.drawable.abc_list_divider_mtrl_alpha
            if (r7 != r1) goto L_0x0039
            r7 = 1109603123(0x42233333, float:40.8)
            int r7 = java.lang.Math.round(r7)
            r1 = 16842800(0x1010030, float:2.3693693E-38)
            goto L_0x0040
        L_0x0039:
            int r1 = android.supportv1.v7.appcompat.R.drawable.abc_dialog_material_background
            if (r7 != r1) goto L_0x0042
            goto L_0x0028
        L_0x003e:
            r1 = r7
            r7 = r4
        L_0x0040:
            r5 = r2
            goto L_0x0045
        L_0x0042:
            r1 = r3
            r5 = r1
            r7 = r4
        L_0x0045:
            if (r5 == 0) goto L_0x0062
            boolean r3 = oOOO0O0O.OooOooo.C0533Oooo00o.HISPj7KHQ7(r8)
            if (r3 == 0) goto L_0x0051
            android.graphics.drawable.Drawable r8 = r8.mutate()
        L_0x0051:
            int r6 = oOOO0O0O.OooOooo.o00Oo0.Wja3o2vx62(r1, r6)
            android.graphics.PorterDuffColorFilter r6 = OooO0OO(r6, r0)
            r8.setColorFilter(r6)
            if (r7 == r4) goto L_0x0061
            r8.setAlpha(r7)
        L_0x0061:
            return r2
        L_0x0062:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.OooOooo.C0512OooO0oO.OooOO0O(android.content.Context, int, android.graphics.drawable.Drawable):boolean");
    }

    public static C0512OooO0oO OyIbF7L6XB() {
        C0512OooO0oO oooO0oO;
        synchronized (C0512OooO0oO.class) {
            try {
                if (INSTANCE == null) {
                    INSTANCE = new C0512OooO0oO();
                }
                oooO0oO = INSTANCE;
            } catch (Throwable th) {
                Class<C0512OooO0oO> cls = C0512OooO0oO.class;
                throw th;
            }
        }
        return oooO0oO;
    }

    public static ColorStateList R7N8DF4OVS(Context context) {
        return DxDJysLV5r(o00Oo0.Wja3o2vx62(R.attr.colorButtonNormal, context), context);
    }

    public static ColorStateList SJowARcXwM(Context context) {
        int[][] iArr = new int[3][];
        int[] iArr2 = new int[3];
        ColorStateList eyd3OXAZgV = o00Oo0.eyd3OXAZgV(R.attr.colorSwitchThumbNormal, context);
        if (eyd3OXAZgV == null || !eyd3OXAZgV.isStateful()) {
            iArr[0] = o00Oo0.Wja3o2vx62;
            iArr2[0] = o00Oo0.HISPj7KHQ7(R.attr.colorSwitchThumbNormal, context);
            iArr[1] = o00Oo0.HISPj7KHQ7;
            iArr2[1] = o00Oo0.Wja3o2vx62(R.attr.colorControlActivated, context);
            iArr[2] = o00Oo0.eyd3OXAZgV;
            iArr2[2] = o00Oo0.Wja3o2vx62(R.attr.colorSwitchThumbNormal, context);
        } else {
            int[] iArr3 = o00Oo0.Wja3o2vx62;
            iArr[0] = iArr3;
            iArr2[0] = eyd3OXAZgV.getColorForState(iArr3, 0);
            iArr[1] = o00Oo0.HISPj7KHQ7;
            iArr2[1] = o00Oo0.Wja3o2vx62(R.attr.colorControlActivated, context);
            iArr[2] = o00Oo0.eyd3OXAZgV;
            iArr2[2] = eyd3OXAZgV.getDefaultColor();
        }
        return new ColorStateList(iArr, iArr2);
    }

    public static boolean Wja3o2vx62(int i, int[] iArr) {
        for (int i2 : iArr) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    public final void HISPj7KHQ7(Context context, long j, Drawable drawable) {
        synchronized (this) {
            try {
                Drawable.ConstantState constantState = drawable.getConstantState();
                if (constantState != null) {
                    C0451cWbN6pumKk cwbn6pumkk = this.mDrawableCaches.get(context);
                    if (cwbn6pumkk == null) {
                        cwbn6pumkk = new C0451cWbN6pumKk();
                        this.mDrawableCaches.put(context, cwbn6pumkk);
                    }
                    cwbn6pumkk.OyIbF7L6XB(j, new WeakReference(constantState));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Drawable OooO(Context context, int i, boolean z, Drawable drawable) {
        Drawable drawable2;
        LayerDrawable layerDrawable;
        PorterDuff.Mode mode;
        int i2;
        ColorStateList OooO0Oo = OooO0Oo(i, context);
        if (OooO0Oo != null) {
            if (C0533Oooo00o.HISPj7KHQ7(drawable)) {
                drawable = drawable.mutate();
            }
            oOOO0O0O.OooOOO.HISPj7KHQ7.HISPj7KHQ7(drawable, OooO0Oo);
            PorterDuff.Mode OooO0o0 = OooO0o0(i);
            if (OooO0o0 == null) {
                return drawable;
            }
            oOOO0O0O.OooOOO.HISPj7KHQ7.Wja3o2vx62(drawable, OooO0o0);
            return drawable;
        }
        if (i == R.drawable.abc_seekbar_track_material) {
            layerDrawable = (LayerDrawable) drawable;
            Drawable findDrawableByLayerId = layerDrawable.findDrawableByLayerId(16908288);
            int Wja3o2vx62 = o00Oo0.Wja3o2vx62(R.attr.colorControlNormal, context);
            mode = DEFAULT_MODE;
            OooO0oo(findDrawableByLayerId, Wja3o2vx62, mode);
            drawable2 = layerDrawable.findDrawableByLayerId(16908303);
            i2 = R.attr.colorControlNormal;
        } else if (i == R.drawable.abc_ratingbar_material || i == R.drawable.abc_ratingbar_indicator_material || i == R.drawable.abc_ratingbar_small_material) {
            layerDrawable = (LayerDrawable) drawable;
            Drawable findDrawableByLayerId2 = layerDrawable.findDrawableByLayerId(16908288);
            int HISPj7KHQ7 = o00Oo0.HISPj7KHQ7(R.attr.colorControlNormal, context);
            mode = DEFAULT_MODE;
            OooO0oo(findDrawableByLayerId2, HISPj7KHQ7, mode);
            drawable2 = layerDrawable.findDrawableByLayerId(16908303);
            i2 = R.attr.colorControlActivated;
        } else if (OooOO0O(context, i, drawable) || !z) {
            return drawable;
        } else {
            return null;
        }
        OooO0oo(drawable2, o00Oo0.Wja3o2vx62(i2, context), mode);
        OooO0oo(layerDrawable.findDrawableByLayerId(16908301), o00Oo0.Wja3o2vx62(R.attr.colorControlActivated, context), mode);
        return drawable;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x002e, code lost:
        return null;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.graphics.drawable.Drawable OooO00o(android.content.Context r4, long r5) {
        /*
            r3 = this;
            monitor-enter(r3)
            java.util.WeakHashMap<android.content.Context, oOOO0O0O.OooOo0.cWbN6pumKk> r0 = r3.mDrawableCaches     // Catch:{ all -> 0x0028 }
            java.lang.Object r0 = r0.get(r4)     // Catch:{ all -> 0x0028 }
            oOOO0O0O.OooOo0.cWbN6pumKk r0 = (oOOO0O0O.OooOo0.C0451cWbN6pumKk) r0     // Catch:{ all -> 0x0028 }
            r1 = 0
            if (r0 != 0) goto L_0x000e
            monitor-exit(r3)
            return r1
        L_0x000e:
            java.lang.Object r2 = r0.R7N8DF4OVS(r1, r5)     // Catch:{ all -> 0x0028 }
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
            r0.eyd3OXAZgV(r5)     // Catch:{ all -> 0x0028 }
        L_0x002d:
            monitor-exit(r3)
            return r1
        L_0x002f:
            monitor-exit(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.OooOooo.C0512OooO0oO.OooO00o(android.content.Context, long):android.graphics.drawable.Drawable");
    }

    public final Drawable OooO0O0(Context context, int i, boolean z) {
        Drawable OooO0o;
        synchronized (this) {
            try {
                eyd3OXAZgV(context);
                OooO0o = OooO0o(i, context);
                if (OooO0o == null) {
                    OooO0o = cWbN6pumKk(i, context);
                }
                if (OooO0o == null) {
                    OooO0o = context.getDrawable(i);
                }
                if (OooO0o != null) {
                    OooO0o = OooO(context, i, z, OooO0o);
                }
                if (OooO0o != null) {
                    int i2 = C0533Oooo00o.HISPj7KHQ7;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return OooO0o;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v34, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v10, resolved type: android.content.res.ColorStateList} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x008b A[Catch:{ all -> 0x001f }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.content.res.ColorStateList OooO0Oo(int r4, android.content.Context r5) {
        /*
            r3 = this;
            monitor-enter(r3)
            java.util.WeakHashMap<android.content.Context, oOOO0O0O.OooOo0.OooO> r0 = r3.mTintLists     // Catch:{ all -> 0x001f }
            r1 = 0
            if (r0 == 0) goto L_0x0015
            java.lang.Object r0 = r0.get(r5)     // Catch:{ all -> 0x001f }
            oOOO0O0O.OooOo0.OooO r0 = (oOOO0O0O.OooOo0.C0438OooO) r0     // Catch:{ all -> 0x001f }
            if (r0 == 0) goto L_0x0015
            java.lang.Object r0 = r0.R7N8DF4OVS(r4, r1)     // Catch:{ all -> 0x001f }
            r1 = r0
            android.content.res.ColorStateList r1 = (android.content.res.ColorStateList) r1     // Catch:{ all -> 0x001f }
        L_0x0015:
            if (r1 != 0) goto L_0x00ad
            int r0 = android.supportv1.v7.appcompat.R.drawable.abc_edit_text_material     // Catch:{ all -> 0x001f }
            if (r4 != r0) goto L_0x0022
            int r0 = android.supportv1.v7.appcompat.R.color.abc_tint_edittext     // Catch:{ all -> 0x001f }
            goto L_0x0085
        L_0x001f:
            r4 = move-exception
            goto L_0x00af
        L_0x0022:
            int r0 = android.supportv1.v7.appcompat.R.drawable.abc_switch_track_mtrl_alpha     // Catch:{ all -> 0x001f }
            if (r4 != r0) goto L_0x0029
            int r0 = android.supportv1.v7.appcompat.R.color.abc_tint_switch_track     // Catch:{ all -> 0x001f }
            goto L_0x0085
        L_0x0029:
            int r0 = android.supportv1.v7.appcompat.R.drawable.abc_switch_thumb_material     // Catch:{ all -> 0x001f }
            if (r4 != r0) goto L_0x0032
            android.content.res.ColorStateList r1 = SJowARcXwM(r5)     // Catch:{ all -> 0x001f }
            goto L_0x0089
        L_0x0032:
            int r0 = android.supportv1.v7.appcompat.R.drawable.abc_btn_default_mtrl_shape     // Catch:{ all -> 0x001f }
            if (r4 != r0) goto L_0x003b
            android.content.res.ColorStateList r1 = R7N8DF4OVS(r5)     // Catch:{ all -> 0x001f }
            goto L_0x0089
        L_0x003b:
            int r0 = android.supportv1.v7.appcompat.R.drawable.abc_btn_borderless_material     // Catch:{ all -> 0x001f }
            if (r4 != r0) goto L_0x0045
            r0 = 0
            android.content.res.ColorStateList r1 = DxDJysLV5r(r0, r5)     // Catch:{ all -> 0x001f }
            goto L_0x0089
        L_0x0045:
            int r0 = android.supportv1.v7.appcompat.R.drawable.abc_btn_colored_material     // Catch:{ all -> 0x001f }
            if (r4 != r0) goto L_0x004e
            android.content.res.ColorStateList r1 = BsUTWEAMAI(r5)     // Catch:{ all -> 0x001f }
            goto L_0x0089
        L_0x004e:
            int r0 = android.supportv1.v7.appcompat.R.drawable.abc_spinner_mtrl_am_alpha     // Catch:{ all -> 0x001f }
            if (r4 == r0) goto L_0x0083
            int r0 = android.supportv1.v7.appcompat.R.drawable.abc_spinner_textfield_background_material     // Catch:{ all -> 0x001f }
            if (r4 != r0) goto L_0x0057
            goto L_0x0083
        L_0x0057:
            int[] r0 = TINT_COLOR_CONTROL_NORMAL     // Catch:{ all -> 0x001f }
            boolean r0 = Wja3o2vx62(r4, r0)     // Catch:{ all -> 0x001f }
            if (r0 == 0) goto L_0x0066
            int r0 = android.supportv1.v7.appcompat.R.attr.colorControlNormal     // Catch:{ all -> 0x001f }
            android.content.res.ColorStateList r1 = oOOO0O0O.OooOooo.o00Oo0.eyd3OXAZgV(r0, r5)     // Catch:{ all -> 0x001f }
            goto L_0x0089
        L_0x0066:
            int[] r0 = TINT_COLOR_CONTROL_STATE_LIST     // Catch:{ all -> 0x001f }
            boolean r0 = Wja3o2vx62(r4, r0)     // Catch:{ all -> 0x001f }
            if (r0 == 0) goto L_0x0071
            int r0 = android.supportv1.v7.appcompat.R.color.abc_tint_default     // Catch:{ all -> 0x001f }
            goto L_0x0085
        L_0x0071:
            int[] r0 = TINT_CHECKABLE_BUTTON_LIST     // Catch:{ all -> 0x001f }
            boolean r0 = Wja3o2vx62(r4, r0)     // Catch:{ all -> 0x001f }
            if (r0 == 0) goto L_0x007c
            int r0 = android.supportv1.v7.appcompat.R.color.abc_tint_btn_checkable     // Catch:{ all -> 0x001f }
            goto L_0x0085
        L_0x007c:
            int r0 = android.supportv1.v7.appcompat.R.drawable.abc_seekbar_thumb_material     // Catch:{ all -> 0x001f }
            if (r4 != r0) goto L_0x0089
            int r0 = android.supportv1.v7.appcompat.R.color.abc_tint_seek_thumb     // Catch:{ all -> 0x001f }
            goto L_0x0085
        L_0x0083:
            int r0 = android.supportv1.v7.appcompat.R.color.abc_tint_spinner     // Catch:{ all -> 0x001f }
        L_0x0085:
            android.content.res.ColorStateList r1 = oOOO0O0O.OooOoO.C0460HISPj7KHQ7.HISPj7KHQ7(r5, r0)     // Catch:{ all -> 0x001f }
        L_0x0089:
            if (r1 == 0) goto L_0x00ad
            java.util.WeakHashMap<android.content.Context, oOOO0O0O.OooOo0.OooO> r0 = r3.mTintLists     // Catch:{ all -> 0x001f }
            if (r0 != 0) goto L_0x0096
            java.util.WeakHashMap r0 = new java.util.WeakHashMap     // Catch:{ all -> 0x001f }
            r0.<init>()     // Catch:{ all -> 0x001f }
            r3.mTintLists = r0     // Catch:{ all -> 0x001f }
        L_0x0096:
            java.util.WeakHashMap<android.content.Context, oOOO0O0O.OooOo0.OooO> r0 = r3.mTintLists     // Catch:{ all -> 0x001f }
            java.lang.Object r0 = r0.get(r5)     // Catch:{ all -> 0x001f }
            oOOO0O0O.OooOo0.OooO r0 = (oOOO0O0O.OooOo0.C0438OooO) r0     // Catch:{ all -> 0x001f }
            if (r0 != 0) goto L_0x00aa
            oOOO0O0O.OooOo0.OooO r0 = new oOOO0O0O.OooOo0.OooO     // Catch:{ all -> 0x001f }
            r0.<init>()     // Catch:{ all -> 0x001f }
            java.util.WeakHashMap<android.content.Context, oOOO0O0O.OooOo0.OooO> r2 = r3.mTintLists     // Catch:{ all -> 0x001f }
            r2.put(r5, r0)     // Catch:{ all -> 0x001f }
        L_0x00aa:
            r0.HISPj7KHQ7(r4, r1)     // Catch:{ all -> 0x001f }
        L_0x00ad:
            monitor-exit(r3)
            return r1
        L_0x00af:
            monitor-exit(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.OooOooo.C0512OooO0oO.OooO0Oo(int, android.content.Context):android.content.res.ColorStateList");
    }

    /* JADX WARNING: Removed duplicated region for block: B:30:0x0079 A[Catch:{ Exception -> 0x0095 }] */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00a2 A[Catch:{ Exception -> 0x0095 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.graphics.drawable.Drawable OooO0o(int r11, android.content.Context r12) {
        /*
            r10 = this;
            oOOO0O0O.OooOo0.Wja3o2vx62 r0 = r10.mDelegates
            r1 = 0
            if (r0 == 0) goto L_0x00b9
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L_0x00b9
            oOOO0O0O.OooOo0.OooO r0 = r10.mKnownDrawableIdTags
            java.lang.String r2 = "appcompat_skip_skip"
            if (r0 == 0) goto L_0x0028
            java.lang.Object r0 = r0.BsUTWEAMAI(r11)
            java.lang.String r0 = (java.lang.String) r0
            boolean r3 = r2.equals(r0)
            if (r3 != 0) goto L_0x0027
            if (r0 == 0) goto L_0x002f
            oOOO0O0O.OooOo0.Wja3o2vx62 r3 = r10.mDelegates
            java.lang.Object r0 = r3.get(r0)
            if (r0 != 0) goto L_0x002f
        L_0x0027:
            return r1
        L_0x0028:
            oOOO0O0O.OooOo0.OooO r0 = new oOOO0O0O.OooOo0.OooO
            r0.<init>()
            r10.mKnownDrawableIdTags = r0
        L_0x002f:
            android.util.TypedValue r0 = r10.mTypedValue
            if (r0 != 0) goto L_0x003a
            android.util.TypedValue r0 = new android.util.TypedValue
            r0.<init>()
            r10.mTypedValue = r0
        L_0x003a:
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
            android.graphics.drawable.Drawable r6 = r10.OooO00o(r12, r4)
            if (r6 == 0) goto L_0x0055
            return r6
        L_0x0055:
            java.lang.CharSequence r7 = r0.string
            if (r7 == 0) goto L_0x00b1
            java.lang.String r7 = r7.toString()
            java.lang.String r8 = ".xml"
            boolean r7 = r7.endsWith(r8)
            if (r7 == 0) goto L_0x00b1
            android.content.res.XmlResourceParser r1 = r1.getXml(r11)     // Catch:{ Exception -> 0x0095 }
            android.util.AttributeSet r7 = android.util.Xml.asAttributeSet(r1)     // Catch:{ Exception -> 0x0095 }
        L_0x006d:
            int r8 = r1.next()     // Catch:{ Exception -> 0x0095 }
            r9 = 2
            if (r8 == r9) goto L_0x0077
            if (r8 == r3) goto L_0x0077
            goto L_0x006d
        L_0x0077:
            if (r8 != r9) goto L_0x00a2
            java.lang.String r3 = r1.getName()     // Catch:{ Exception -> 0x0095 }
            oOOO0O0O.OooOo0.OooO r8 = r10.mKnownDrawableIdTags     // Catch:{ Exception -> 0x0095 }
            r8.HISPj7KHQ7(r11, r3)     // Catch:{ Exception -> 0x0095 }
            oOOO0O0O.OooOo0.Wja3o2vx62 r8 = r10.mDelegates     // Catch:{ Exception -> 0x0095 }
            java.lang.Object r3 = r8.get(r3)     // Catch:{ Exception -> 0x0095 }
            oOOO0O0O.OooOooo.OooO0o r3 = (oOOO0O0O.OooOooo.C0510OooO0o) r3     // Catch:{ Exception -> 0x0095 }
            if (r3 == 0) goto L_0x0097
            android.content.res.Resources$Theme r8 = r12.getTheme()     // Catch:{ Exception -> 0x0095 }
            android.graphics.drawable.Drawable r6 = r3.HISPj7KHQ7(r12, r1, r7, r8)     // Catch:{ Exception -> 0x0095 }
            goto L_0x0097
        L_0x0095:
            r12 = move-exception
            goto L_0x00aa
        L_0x0097:
            if (r6 == 0) goto L_0x00b1
            int r0 = r0.changingConfigurations     // Catch:{ Exception -> 0x0095 }
            r6.setChangingConfigurations(r0)     // Catch:{ Exception -> 0x0095 }
            r10.HISPj7KHQ7(r12, r4, r6)     // Catch:{ Exception -> 0x0095 }
            goto L_0x00b1
        L_0x00a2:
            org.xmlpull.v1.XmlPullParserException r12 = new org.xmlpull.v1.XmlPullParserException     // Catch:{ Exception -> 0x0095 }
            java.lang.String r0 = "No start tag found"
            r12.<init>(r0)     // Catch:{ Exception -> 0x0095 }
            throw r12     // Catch:{ Exception -> 0x0095 }
        L_0x00aa:
            java.lang.String r0 = "AppCompatDrawableManag"
            java.lang.String r1 = "Exception while inflating drawable"
            android.util.Log.e(r0, r1, r12)
        L_0x00b1:
            if (r6 != 0) goto L_0x00b8
            oOOO0O0O.OooOo0.OooO r12 = r10.mKnownDrawableIdTags
            r12.HISPj7KHQ7(r11, r2)
        L_0x00b8:
            return r6
        L_0x00b9:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.OooOooo.C0512OooO0oO.OooO0o(int, android.content.Context):android.graphics.drawable.Drawable");
    }

    public final void OooO0oO(Context context) {
        synchronized (this) {
            C0451cWbN6pumKk cwbn6pumkk = this.mDrawableCaches.get(context);
            if (cwbn6pumkk != null) {
                cwbn6pumkk.HISPj7KHQ7();
            }
        }
    }

    public final Drawable cWbN6pumKk(int i, Context context) {
        Drawable OooO0O0;
        Drawable OooO0O02;
        if (this.mTypedValue == null) {
            this.mTypedValue = new TypedValue();
        }
        TypedValue typedValue = this.mTypedValue;
        context.getResources().getValue(i, typedValue, true);
        long j = (((long) typedValue.assetCookie) << 32) | ((long) typedValue.data);
        Drawable OooO00o = OooO00o(context, j);
        if (OooO00o != null) {
            return OooO00o;
        }
        if (i == R.drawable.abc_cab_background_top_material) {
            int i2 = R.drawable.abc_cab_background_internal_bg;
            synchronized (this) {
                OooO0O0 = OooO0O0(context, i2, false);
            }
            int i3 = R.drawable.abc_cab_background_top_mtrl_alpha;
            synchronized (this) {
                OooO0O02 = OooO0O0(context, i3, false);
            }
            OooO00o = new LayerDrawable(new Drawable[]{OooO0O0, OooO0O02});
        }
        if (OooO00o != null) {
            OooO00o.setChangingConfigurations(typedValue.changingConfigurations);
            HISPj7KHQ7(context, j, OooO00o);
        }
        return OooO00o;
    }

    public final void eyd3OXAZgV(Context context) {
        Drawable OooO0O0;
        if (!this.mHasCheckedVectorDrawableSetup) {
            this.mHasCheckedVectorDrawableSetup = true;
            int i = R.drawable.abc_vector_test;
            synchronized (this) {
                OooO0O0 = OooO0O0(context, i, false);
            }
            if (OooO0O0 == null || (!(OooO0O0 instanceof C0397HISPj7KHQ7) && !PLATFORM_VD_CLAZZ.equals(OooO0O0.getClass().getName()))) {
                this.mHasCheckedVectorDrawableSetup = false;
                throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
            }
        }
    }
}
