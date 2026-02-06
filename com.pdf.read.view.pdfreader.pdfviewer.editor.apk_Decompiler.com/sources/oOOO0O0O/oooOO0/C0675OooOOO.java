package oOOO0O0O.OoooO0;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.o000Oo00.Wja3o2vx62;

/* renamed from: oOOO0O0O.OoooO0.OooOOO  reason: case insensitive filesystem */
public final class C0675OooOOO implements oo0o0Oo {
    private final int[] COLORFILTER_COLOR_BACKGROUND_MULTIPLY = {2131230880, R.drawable.abc_cab_background_internal_bg, 2131230879};
    private final int[] COLORFILTER_COLOR_CONTROL_ACTIVATED = {2131230904, 2131230906, 2131230848, R.drawable.abc_text_cursor_material, 2131230901, 2131230902, 2131230903};
    private final int[] COLORFILTER_TINT_COLOR_CONTROL_NORMAL = {2131230907, 2131230905, 2131230831};
    private final int[] TINT_CHECKABLE_BUTTON_LIST = {R.drawable.abc_btn_check_material, R.drawable.abc_btn_radio_material, R.drawable.abc_btn_check_material_anim, R.drawable.abc_btn_radio_material_anim};
    private final int[] TINT_COLOR_CONTROL_NORMAL = {2131230855, R.drawable.abc_seekbar_tick_mark_material, R.drawable.abc_ic_menu_share_mtrl_alpha, R.drawable.abc_ic_menu_copy_mtrl_am_alpha, R.drawable.abc_ic_menu_cut_mtrl_alpha, R.drawable.abc_ic_menu_selectall_mtrl_alpha, R.drawable.abc_ic_menu_paste_mtrl_am_alpha};
    private final int[] TINT_COLOR_CONTROL_STATE_LIST = {R.drawable.abc_tab_indicator_material, R.drawable.abc_textfield_search_material};

    public static void BsUTWEAMAI(Drawable drawable, int i, PorterDuff.Mode mode) {
        Drawable mutate = drawable.mutate();
        if (mode == null) {
            mode = C0677OooOOOO.DEFAULT_MODE;
        }
        mutate.setColorFilter(C0677OooOOOO.BsUTWEAMAI(i, mode));
    }

    public static boolean HISPj7KHQ7(int i, int[] iArr) {
        for (int i2 : iArr) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    public static ColorStateList Wja3o2vx62(int i, Context context) {
        int eyd3OXAZgV = o00000O.eyd3OXAZgV(R.attr.colorControlHighlight, context);
        int Wja3o2vx62 = o00000O.Wja3o2vx62(R.attr.colorButtonNormal, context);
        int[] iArr = o00000O.HISPj7KHQ7;
        int[] iArr2 = o00000O.eyd3OXAZgV;
        int eyd3OXAZgV2 = Wja3o2vx62.eyd3OXAZgV(eyd3OXAZgV, i);
        return new ColorStateList(new int[][]{iArr, iArr2, o00000O.Wja3o2vx62, o00000O.BsUTWEAMAI}, new int[]{Wja3o2vx62, eyd3OXAZgV2, Wja3o2vx62.eyd3OXAZgV(eyd3OXAZgV, i), i});
    }

    public static LayerDrawable eyd3OXAZgV(o0O0O00 o0o0o00, Context context, int i) {
        BitmapDrawable bitmapDrawable;
        BitmapDrawable bitmapDrawable2;
        BitmapDrawable bitmapDrawable3;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(i);
        Drawable BsUTWEAMAI = o0o0o00.BsUTWEAMAI(context, R.drawable.abc_star_black_48dp);
        Drawable BsUTWEAMAI2 = o0o0o00.BsUTWEAMAI(context, R.drawable.abc_star_half_black_48dp);
        if ((BsUTWEAMAI instanceof BitmapDrawable) && BsUTWEAMAI.getIntrinsicWidth() == dimensionPixelSize && BsUTWEAMAI.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable2 = (BitmapDrawable) BsUTWEAMAI;
            bitmapDrawable = new BitmapDrawable(bitmapDrawable2.getBitmap());
        } else {
            Bitmap createBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            BsUTWEAMAI.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            BsUTWEAMAI.draw(canvas);
            bitmapDrawable2 = new BitmapDrawable(createBitmap);
            bitmapDrawable = new BitmapDrawable(createBitmap);
        }
        bitmapDrawable.setTileModeX(Shader.TileMode.REPEAT);
        if ((BsUTWEAMAI2 instanceof BitmapDrawable) && BsUTWEAMAI2.getIntrinsicWidth() == dimensionPixelSize && BsUTWEAMAI2.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable3 = (BitmapDrawable) BsUTWEAMAI2;
        } else {
            Bitmap createBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(createBitmap2);
            BsUTWEAMAI2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            BsUTWEAMAI2.draw(canvas2);
            bitmapDrawable3 = new BitmapDrawable(createBitmap2);
        }
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable2, bitmapDrawable3, bitmapDrawable});
        layerDrawable.setId(0, 16908288);
        layerDrawable.setId(1, 16908303);
        layerDrawable.setId(2, 16908301);
        return layerDrawable;
    }

    public final ColorStateList DxDJysLV5r(int i, Context context) {
        if (i == R.drawable.abc_edit_text_material) {
            return oOOO0O0O.o000OOo0.Wja3o2vx62.getColorStateList(context, R.color.abc_tint_edittext);
        }
        if (i == 2131230897) {
            return oOOO0O0O.o000OOo0.Wja3o2vx62.getColorStateList(context, R.color.abc_tint_switch_track);
        }
        if (i == R.drawable.abc_switch_thumb_material) {
            int[][] iArr = new int[3][];
            int[] iArr2 = new int[3];
            ColorStateList DxDJysLV5r = o00000O.DxDJysLV5r(R.attr.colorSwitchThumbNormal, context);
            if (DxDJysLV5r == null || !DxDJysLV5r.isStateful()) {
                iArr[0] = o00000O.HISPj7KHQ7;
                iArr2[0] = o00000O.Wja3o2vx62(R.attr.colorSwitchThumbNormal, context);
                iArr[1] = o00000O.DxDJysLV5r;
                iArr2[1] = o00000O.eyd3OXAZgV(R.attr.colorControlActivated, context);
                iArr[2] = o00000O.BsUTWEAMAI;
                iArr2[2] = o00000O.eyd3OXAZgV(R.attr.colorSwitchThumbNormal, context);
            } else {
                int[] iArr3 = o00000O.HISPj7KHQ7;
                iArr[0] = iArr3;
                iArr2[0] = DxDJysLV5r.getColorForState(iArr3, 0);
                iArr[1] = o00000O.DxDJysLV5r;
                iArr2[1] = o00000O.eyd3OXAZgV(R.attr.colorControlActivated, context);
                iArr[2] = o00000O.BsUTWEAMAI;
                iArr2[2] = DxDJysLV5r.getDefaultColor();
            }
            return new ColorStateList(iArr, iArr2);
        } else if (i == R.drawable.abc_btn_default_mtrl_shape) {
            return Wja3o2vx62(o00000O.eyd3OXAZgV(R.attr.colorButtonNormal, context), context);
        } else {
            if (i == R.drawable.abc_btn_borderless_material) {
                return Wja3o2vx62(0, context);
            }
            if (i == R.drawable.abc_btn_colored_material) {
                return Wja3o2vx62(o00000O.eyd3OXAZgV(R.attr.colorAccent, context), context);
            }
            if (i == 2131230892 || i == R.drawable.abc_spinner_textfield_background_material) {
                return oOOO0O0O.o000OOo0.Wja3o2vx62.getColorStateList(context, R.color.abc_tint_spinner);
            }
            if (HISPj7KHQ7(i, this.TINT_COLOR_CONTROL_NORMAL)) {
                return o00000O.DxDJysLV5r(R.attr.colorControlNormal, context);
            }
            if (HISPj7KHQ7(i, this.TINT_COLOR_CONTROL_STATE_LIST)) {
                return oOOO0O0O.o000OOo0.Wja3o2vx62.getColorStateList(context, R.color.abc_tint_default);
            }
            if (HISPj7KHQ7(i, this.TINT_CHECKABLE_BUTTON_LIST)) {
                return oOOO0O0O.o000OOo0.Wja3o2vx62.getColorStateList(context, R.color.abc_tint_btn_checkable);
            }
            if (i == R.drawable.abc_seekbar_thumb_material) {
                return oOOO0O0O.o000OOo0.Wja3o2vx62.getColorStateList(context, R.color.abc_tint_seek_thumb);
            }
            return null;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x0055  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x006a A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean R7N8DF4OVS(android.content.Context r8, int r9, android.graphics.drawable.Drawable r10) {
        /*
            r7 = this;
            android.graphics.PorterDuff$Mode r0 = oOOO0O0O.OoooO0.C0677OooOOOO.DEFAULT_MODE
            int[] r1 = r7.COLORFILTER_TINT_COLOR_CONTROL_NORMAL
            boolean r1 = HISPj7KHQ7(r9, r1)
            r2 = 1
            r3 = 0
            r4 = -1
            if (r1 == 0) goto L_0x0016
            r9 = 2130968895(0x7f04013f, float:1.7546457E38)
        L_0x0012:
            r1 = r0
            r5 = r2
        L_0x0014:
            r0 = r4
            goto L_0x0053
        L_0x0016:
            int[] r1 = r7.COLORFILTER_COLOR_CONTROL_ACTIVATED
            boolean r1 = HISPj7KHQ7(r9, r1)
            if (r1 == 0) goto L_0x0022
            r9 = 2130968893(0x7f04013d, float:1.7546452E38)
            goto L_0x0012
        L_0x0022:
            int[] r1 = r7.COLORFILTER_COLOR_BACKGROUND_MULTIPLY
            boolean r1 = HISPj7KHQ7(r9, r1)
            r5 = 16842801(0x1010031, float:2.3693695E-38)
            if (r1 == 0) goto L_0x0034
            android.graphics.PorterDuff$Mode r0 = android.graphics.PorterDuff.Mode.MULTIPLY
        L_0x002f:
            r1 = r0
            r0 = r4
            r9 = r5
            r5 = r2
            goto L_0x0053
        L_0x0034:
            r1 = 2131230868(0x7f080094, float:1.80778E38)
            if (r9 != r1) goto L_0x0049
            r9 = 1109603123(0x42233333, float:40.8)
            int r9 = java.lang.Math.round(r9)
            r1 = 16842800(0x1010030, float:2.3693693E-38)
            r5 = r2
            r6 = r0
            r0 = r9
            r9 = r1
            r1 = r6
            goto L_0x0053
        L_0x0049:
            r1 = 2131230850(0x7f080082, float:1.8077764E38)
            if (r9 != r1) goto L_0x004f
            goto L_0x002f
        L_0x004f:
            r1 = r0
            r9 = r3
            r5 = r9
            goto L_0x0014
        L_0x0053:
            if (r5 == 0) goto L_0x006a
            android.graphics.drawable.Drawable r10 = r10.mutate()
            int r8 = oOOO0O0O.OoooO0.o00000O.eyd3OXAZgV(r9, r8)
            android.graphics.PorterDuffColorFilter r8 = oOOO0O0O.OoooO0.C0677OooOOOO.BsUTWEAMAI(r8, r1)
            r10.setColorFilter(r8)
            if (r0 == r4) goto L_0x0069
            r10.setAlpha(r0)
        L_0x0069:
            return r2
        L_0x006a:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.OoooO0.C0675OooOOO.R7N8DF4OVS(android.content.Context, int, android.graphics.drawable.Drawable):boolean");
    }
}
