package oOOO0O0O.o0OoO0oO;

import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.button.MaterialButton;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o0OoOO.C5032HISPj7KHQ7;
import oOOO0O0O.o0OoOoO0.C5137eyd3OXAZgV;
import oOOO0O0O.o0OoOoo0.C5140Wja3o2vx62;
import oOOO0O0O.o0OoOoo0.C5141eyd3OXAZgV;
import oOOO0O0O.o0OoOooO.C5148OooO0OO;
import oOOO0O0O.o0OoOooO.C5159OooOOOO;
import oOOO0O0O.o0OoOooO.C5165SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;

/* renamed from: oOOO0O0O.o0OoO0oO.Wja3o2vx62  reason: case insensitive filesystem */
public final class C5027Wja3o2vx62 {
    private static final boolean IS_LOLLIPOP = false;
    private static final boolean IS_MIN_LOLLIPOP = true;
    private boolean backgroundOverwritten = false;
    @Nullable
    private ColorStateList backgroundTint;
    @Nullable
    private PorterDuff.Mode backgroundTintMode;
    private boolean checkable;
    private int cornerRadius;
    private boolean cornerRadiusSet = false;
    private int elevation;
    private int insetBottom;
    private int insetLeft;
    private int insetRight;
    private int insetTop;
    @Nullable
    private Drawable maskDrawable;
    private final MaterialButton materialButton;
    @Nullable
    private ColorStateList rippleColor;
    private LayerDrawable rippleDrawable;
    @NonNull
    private C5148OooO0OO shapeAppearanceModel;
    private boolean shouldDrawSurfaceColorStroke = false;
    @Nullable
    private ColorStateList strokeColor;
    private int strokeWidth;
    private boolean toggleCheckedStateOnClick = true;

    public C5027Wja3o2vx62(MaterialButton materialButton2, C5148OooO0OO oooO0OO) {
        this.materialButton = materialButton2;
        this.shapeAppearanceModel = oooO0OO;
    }

    public final C5165SJowARcXwM BsUTWEAMAI(boolean z) {
        LayerDrawable layerDrawable = this.rippleDrawable;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 0) {
            return null;
        }
        return IS_MIN_LOLLIPOP ? (C5165SJowARcXwM) ((LayerDrawable) ((InsetDrawable) this.rippleDrawable.getDrawable(0)).getDrawable()).getDrawable(z ^ true ? 1 : 0) : (C5165SJowARcXwM) this.rippleDrawable.getDrawable(z ^ true ? 1 : 0);
    }

    public final C5159OooOOOO DxDJysLV5r() {
        LayerDrawable layerDrawable = this.rippleDrawable;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 1) {
            return null;
        }
        return this.rippleDrawable.getNumberOfLayers() > 2 ? (C5159OooOOOO) this.rippleDrawable.getDrawable(2) : (C5159OooOOOO) this.rippleDrawable.getDrawable(1);
    }

    public final int HISPj7KHQ7() {
        return this.cornerRadius;
    }

    public final void OooO(int i) {
        if (!this.cornerRadiusSet || this.cornerRadius != i) {
            this.cornerRadius = i;
            this.cornerRadiusSet = true;
            OooOOO0(this.shapeAppearanceModel.BsUTWEAMAI((float) i));
        }
    }

    public final ColorStateList OooO00o() {
        return this.backgroundTint;
    }

    public final PorterDuff.Mode OooO0O0() {
        return this.backgroundTintMode;
    }

    public final boolean OooO0OO() {
        return this.backgroundOverwritten;
    }

    public final boolean OooO0Oo() {
        return this.checkable;
    }

    public final void OooO0o(TypedArray typedArray) {
        this.insetLeft = typedArray.getDimensionPixelOffset(1, 0);
        this.insetRight = typedArray.getDimensionPixelOffset(2, 0);
        this.insetTop = typedArray.getDimensionPixelOffset(3, 0);
        this.insetBottom = typedArray.getDimensionPixelOffset(4, 0);
        if (typedArray.hasValue(8)) {
            int dimensionPixelSize = typedArray.getDimensionPixelSize(8, -1);
            this.cornerRadius = dimensionPixelSize;
            OooOOO0(this.shapeAppearanceModel.BsUTWEAMAI((float) dimensionPixelSize));
            this.cornerRadiusSet = true;
        }
        this.strokeWidth = typedArray.getDimensionPixelSize(20, 0);
        this.backgroundTintMode = C8252OooO0OO.OooOo0O(typedArray.getInt(7, -1), PorterDuff.Mode.SRC_IN);
        this.backgroundTint = C5137eyd3OXAZgV.HISPj7KHQ7(this.materialButton.getContext(), typedArray, 6);
        this.strokeColor = C5137eyd3OXAZgV.HISPj7KHQ7(this.materialButton.getContext(), typedArray, 19);
        this.rippleColor = C5137eyd3OXAZgV.HISPj7KHQ7(this.materialButton.getContext(), typedArray, 16);
        this.checkable = typedArray.getBoolean(5, false);
        this.elevation = typedArray.getDimensionPixelSize(9, 0);
        this.toggleCheckedStateOnClick = typedArray.getBoolean(21, true);
        MaterialButton materialButton2 = this.materialButton;
        int i = C1550OoooOo0.HISPj7KHQ7;
        int paddingStart = materialButton2.getPaddingStart();
        int paddingTop = this.materialButton.getPaddingTop();
        int paddingEnd = this.materialButton.getPaddingEnd();
        int paddingBottom = this.materialButton.getPaddingBottom();
        if (typedArray.hasValue(0)) {
            OooO0oO();
        } else {
            OooOo0();
        }
        this.materialButton.setPaddingRelative(paddingStart + this.insetLeft, paddingTop + this.insetTop, paddingEnd + this.insetRight, paddingBottom + this.insetBottom);
    }

    public final boolean OooO0o0() {
        return this.toggleCheckedStateOnClick;
    }

    public final void OooO0oO() {
        this.backgroundOverwritten = true;
        this.materialButton.setSupportBackgroundTintList(this.backgroundTint);
        this.materialButton.setSupportBackgroundTintMode(this.backgroundTintMode);
    }

    public final void OooO0oo(boolean z) {
        this.checkable = z;
    }

    public final void OooOO0(int i) {
        OooOo00(this.insetTop, i);
    }

    public final void OooOO0O(int i) {
        OooOo00(i, this.insetBottom);
    }

    public final void OooOO0o(ColorStateList colorStateList) {
        if (this.rippleColor != colorStateList) {
            this.rippleColor = colorStateList;
            boolean z = IS_MIN_LOLLIPOP;
            if (z && (this.materialButton.getBackground() instanceof RippleDrawable)) {
                ((RippleDrawable) this.materialButton.getBackground()).setColor(C5141eyd3OXAZgV.eyd3OXAZgV(colorStateList));
            } else if (!z && (this.materialButton.getBackground() instanceof C5140Wja3o2vx62)) {
                ((C5140Wja3o2vx62) this.materialButton.getBackground()).setTintList(C5141eyd3OXAZgV.eyd3OXAZgV(colorStateList));
            }
        }
    }

    public final void OooOOO(boolean z) {
        this.shouldDrawSurfaceColorStroke = z;
        OooOo0O();
    }

    public final void OooOOO0(C5148OooO0OO oooO0OO) {
        this.shapeAppearanceModel = oooO0OO;
        if (!IS_LOLLIPOP || this.backgroundOverwritten) {
            if (BsUTWEAMAI(false) != null) {
                BsUTWEAMAI(false).setShapeAppearanceModel(oooO0OO);
            }
            if (BsUTWEAMAI(true) != null) {
                BsUTWEAMAI(true).setShapeAppearanceModel(oooO0OO);
            }
            if (DxDJysLV5r() != null) {
                DxDJysLV5r().setShapeAppearanceModel(oooO0OO);
                return;
            }
            return;
        }
        MaterialButton materialButton2 = this.materialButton;
        int i = C1550OoooOo0.HISPj7KHQ7;
        int paddingStart = materialButton2.getPaddingStart();
        int paddingTop = this.materialButton.getPaddingTop();
        int paddingEnd = this.materialButton.getPaddingEnd();
        int paddingBottom = this.materialButton.getPaddingBottom();
        OooOo0();
        this.materialButton.setPaddingRelative(paddingStart, paddingTop, paddingEnd, paddingBottom);
    }

    public final void OooOOOO(ColorStateList colorStateList) {
        if (this.strokeColor != colorStateList) {
            this.strokeColor = colorStateList;
            OooOo0O();
        }
    }

    public final void OooOOOo(int i) {
        if (this.strokeWidth != i) {
            this.strokeWidth = i;
            OooOo0O();
        }
    }

    public final void OooOOo(PorterDuff.Mode mode) {
        if (this.backgroundTintMode != mode) {
            this.backgroundTintMode = mode;
            if (BsUTWEAMAI(false) != null && this.backgroundTintMode != null) {
                BsUTWEAMAI(false).setTintMode(this.backgroundTintMode);
            }
        }
    }

    public final void OooOOo0(ColorStateList colorStateList) {
        if (this.backgroundTint != colorStateList) {
            this.backgroundTint = colorStateList;
            if (BsUTWEAMAI(false) != null) {
                BsUTWEAMAI(false).setTintList(this.backgroundTint);
            }
        }
    }

    public final void OooOOoo(boolean z) {
        this.toggleCheckedStateOnClick = z;
    }

    /* JADX WARNING: type inference failed for: r8v0, types: [oOOO0O0O.o0OoOoo0.HISPj7KHQ7, android.graphics.drawable.Drawable$ConstantState] */
    /* JADX WARNING: type inference failed for: r6v11, types: [android.graphics.drawable.LayerDrawable, android.graphics.drawable.RippleDrawable] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooOo0() {
        /*
            r14 = this;
            r0 = 1
            r1 = 2
            r2 = 0
            com.google.android.material.button.MaterialButton r3 = r14.materialButton
            oOOO0O0O.o0OoOooO.SJowARcXwM r4 = new oOOO0O0O.o0OoOooO.SJowARcXwM
            oOOO0O0O.o0OoOooO.OooO0OO r5 = r14.shapeAppearanceModel
            r4.<init>((oOOO0O0O.o0OoOooO.C5148OooO0OO) r5)
            com.google.android.material.button.MaterialButton r5 = r14.materialButton
            android.content.Context r5 = r5.getContext()
            r4.OooOOOO(r5)
            android.content.res.ColorStateList r5 = r14.backgroundTint
            r4.setTintList(r5)
            android.graphics.PorterDuff$Mode r5 = r14.backgroundTintMode
            if (r5 == 0) goto L_0x0021
            r4.setTintMode(r5)
        L_0x0021:
            int r5 = r14.strokeWidth
            float r5 = (float) r5
            android.content.res.ColorStateList r6 = r14.strokeColor
            r4.OooOoo0(r5)
            r4.OooOoOO(r6)
            oOOO0O0O.o0OoOooO.SJowARcXwM r5 = new oOOO0O0O.o0OoOooO.SJowARcXwM
            oOOO0O0O.o0OoOooO.OooO0OO r6 = r14.shapeAppearanceModel
            r5.<init>((oOOO0O0O.o0OoOooO.C5148OooO0OO) r6)
            r5.setTint(r2)
            int r6 = r14.strokeWidth
            float r6 = (float) r6
            boolean r7 = r14.shouldDrawSurfaceColorStroke
            if (r7 == 0) goto L_0x0047
            com.google.android.material.button.MaterialButton r7 = r14.materialButton
            r8 = 2130968935(0x7f040167, float:1.7546538E38)
            int r7 = oOOO0O0O.o0OoOO.C5032HISPj7KHQ7.Wja3o2vx62(r8, r7)
            goto L_0x0048
        L_0x0047:
            r7 = r2
        L_0x0048:
            r5.OooOoo0(r6)
            android.content.res.ColorStateList r6 = android.content.res.ColorStateList.valueOf(r7)
            r5.OooOoOO(r6)
            boolean r6 = IS_MIN_LOLLIPOP
            if (r6 == 0) goto L_0x008c
            oOOO0O0O.o0OoOooO.SJowARcXwM r6 = new oOOO0O0O.o0OoOooO.SJowARcXwM
            oOOO0O0O.o0OoOooO.OooO0OO r7 = r14.shapeAppearanceModel
            r6.<init>((oOOO0O0O.o0OoOooO.C5148OooO0OO) r7)
            r14.maskDrawable = r6
            r7 = -1
            r6.setTint(r7)
            android.graphics.drawable.RippleDrawable r6 = new android.graphics.drawable.RippleDrawable
            android.content.res.ColorStateList r7 = r14.rippleColor
            android.content.res.ColorStateList r7 = oOOO0O0O.o0OoOoo0.C5141eyd3OXAZgV.eyd3OXAZgV(r7)
            android.graphics.drawable.LayerDrawable r9 = new android.graphics.drawable.LayerDrawable
            android.graphics.drawable.Drawable[] r1 = new android.graphics.drawable.Drawable[r1]
            r1[r2] = r5
            r1[r0] = r4
            r9.<init>(r1)
            android.graphics.drawable.InsetDrawable r0 = new android.graphics.drawable.InsetDrawable
            int r10 = r14.insetLeft
            int r11 = r14.insetTop
            int r12 = r14.insetRight
            int r13 = r14.insetBottom
            r8 = r0
            r8.<init>(r9, r10, r11, r12, r13)
            android.graphics.drawable.Drawable r1 = r14.maskDrawable
            r6.<init>(r7, r0, r1)
            r14.rippleDrawable = r6
            goto L_0x00cc
        L_0x008c:
            oOOO0O0O.o0OoOoo0.Wja3o2vx62 r6 = new oOOO0O0O.o0OoOoo0.Wja3o2vx62
            oOOO0O0O.o0OoOooO.OooO0OO r7 = r14.shapeAppearanceModel
            oOOO0O0O.o0OoOoo0.HISPj7KHQ7 r8 = new oOOO0O0O.o0OoOoo0.HISPj7KHQ7
            oOOO0O0O.o0OoOooO.SJowARcXwM r9 = new oOOO0O0O.o0OoOooO.SJowARcXwM
            r9.<init>((oOOO0O0O.o0OoOooO.C5148OooO0OO) r7)
            r8.<init>()
            r8.HISPj7KHQ7 = r9
            r8.Wja3o2vx62 = r2
            r6.<init>(r8)
            r14.maskDrawable = r6
            android.content.res.ColorStateList r7 = r14.rippleColor
            android.content.res.ColorStateList r7 = oOOO0O0O.o0OoOoo0.C5141eyd3OXAZgV.eyd3OXAZgV(r7)
            r6.setTintList(r7)
            android.graphics.drawable.LayerDrawable r9 = new android.graphics.drawable.LayerDrawable
            android.graphics.drawable.Drawable r6 = r14.maskDrawable
            r7 = 3
            android.graphics.drawable.Drawable[] r7 = new android.graphics.drawable.Drawable[r7]
            r7[r2] = r5
            r7[r0] = r4
            r7[r1] = r6
            r9.<init>(r7)
            r14.rippleDrawable = r9
            android.graphics.drawable.InsetDrawable r6 = new android.graphics.drawable.InsetDrawable
            int r10 = r14.insetLeft
            int r11 = r14.insetTop
            int r12 = r14.insetRight
            int r13 = r14.insetBottom
            r8 = r6
            r8.<init>(r9, r10, r11, r12, r13)
        L_0x00cc:
            r3.setInternalBackground(r6)
            oOOO0O0O.o0OoOooO.SJowARcXwM r0 = r14.BsUTWEAMAI(r2)
            if (r0 == 0) goto L_0x00e4
            int r1 = r14.elevation
            float r1 = (float) r1
            r0.OooOo00(r1)
            com.google.android.material.button.MaterialButton r1 = r14.materialButton
            int[] r1 = r1.getDrawableState()
            r0.setState(r1)
        L_0x00e4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OoO0oO.C5027Wja3o2vx62.OooOo0():void");
    }

    public final void OooOo00(int i, int i2) {
        MaterialButton materialButton2 = this.materialButton;
        int i3 = C1550OoooOo0.HISPj7KHQ7;
        int paddingStart = materialButton2.getPaddingStart();
        int paddingTop = this.materialButton.getPaddingTop();
        int paddingEnd = this.materialButton.getPaddingEnd();
        int paddingBottom = this.materialButton.getPaddingBottom();
        int i4 = this.insetTop;
        int i5 = this.insetBottom;
        this.insetBottom = i2;
        this.insetTop = i;
        if (!this.backgroundOverwritten) {
            OooOo0();
        }
        this.materialButton.setPaddingRelative(paddingStart, (paddingTop + i) - i4, paddingEnd, (paddingBottom + i2) - i5);
    }

    public final void OooOo0O() {
        int i = 0;
        C5165SJowARcXwM BsUTWEAMAI = BsUTWEAMAI(false);
        C5165SJowARcXwM BsUTWEAMAI2 = BsUTWEAMAI(true);
        if (BsUTWEAMAI != null) {
            ColorStateList colorStateList = this.strokeColor;
            BsUTWEAMAI.OooOoo0((float) this.strokeWidth);
            BsUTWEAMAI.OooOoOO(colorStateList);
            if (BsUTWEAMAI2 != null) {
                float f = (float) this.strokeWidth;
                if (this.shouldDrawSurfaceColorStroke) {
                    i = C5032HISPj7KHQ7.Wja3o2vx62(R.attr.colorSurface, this.materialButton);
                }
                BsUTWEAMAI2.OooOoo0(f);
                BsUTWEAMAI2.OooOoOO(ColorStateList.valueOf(i));
            }
        }
    }

    public final int OyIbF7L6XB() {
        return this.strokeWidth;
    }

    public final ColorStateList R7N8DF4OVS() {
        return this.rippleColor;
    }

    public final ColorStateList SJowARcXwM() {
        return this.strokeColor;
    }

    public final int Wja3o2vx62() {
        return this.insetBottom;
    }

    public final C5148OooO0OO cWbN6pumKk() {
        return this.shapeAppearanceModel;
    }

    public final int eyd3OXAZgV() {
        return this.insetTop;
    }
}
