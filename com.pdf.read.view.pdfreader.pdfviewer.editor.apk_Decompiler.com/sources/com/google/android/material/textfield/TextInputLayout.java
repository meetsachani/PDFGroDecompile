package com.google.android.material.textfield;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.internal.Wja3o2vx62;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.util.Iterator;
import java.util.LinkedHashSet;
import oOOO0O0O.OoooO0.C0677OooOOOO;
import oOOO0O0O.OoooO0.C0713Ooooo00;
import oOOO0O0O.o000Ooo0.C1496HISPj7KHQ7;
import oOOO0O0O.o000Ooo0.C1500eyd3OXAZgV;
import oOOO0O0O.o000Ooo0.OooO00o;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00OoO.C2397OooOo;
import oOOO0O0O.o00o0000.C2673OooOOo0;
import oOOO0O0O.o00o0000.C2689Oooo0o0;
import oOOO0O0O.o00o0000.SJowARcXwM;
import oOOO0O0O.o0OOo0o.C4299cWbN6pumKk;
import oOOO0O0O.o0OoO0.C5010HISPj7KHQ7;
import oOOO0O0O.o0OoOO.C5032HISPj7KHQ7;
import oOOO0O0O.o0OoOo00.C5101HISPj7KHQ7;
import oOOO0O0O.o0OoOoO0.C5137eyd3OXAZgV;
import oOOO0O0O.o0OoOooO.C5143DxDJysLV5r;
import oOOO0O0O.o0OoOooO.C5147OooO0O0;
import oOOO0O0O.o0OoOooO.C5148OooO0OO;
import oOOO0O0O.o0OoOooO.C5165SJowARcXwM;
import oOOO0O0O.o0o00OOO.C4776OooO00o;
import oOOO0O0O.o0oOoOoo.C5622BsUTWEAMAI;
import oOOO0O0O.o0oOoOoo.C5627OooO0O0;
import oOOO0O0O.o0oOoOoo.C5629OooO0Oo;
import oOOO0O0O.o0oOoOoo.C5633OooO0oo;
import oOOO0O0O.o0oOoOoo.C5634OooOO0;
import oOOO0O0O.o0oOoOoo.C5636OooOO0o;
import oOOO0O0O.o0oOoOoo.C5637OooOOO;
import oOOO0O0O.o0oOoOoo.C5639OooOOOO;
import oOOO0O0O.o0oOoOoo.C5640OooOOOo;
import oOOO0O0O.o0oOoOoo.C5641OooOOo0;
import oOOO0O0O.o0oOoOoo.C5643R7N8DF4OVS;
import oOOO0O0O.o0ooOOoo.C5654OooO0O0;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public class TextInputLayout extends LinearLayout implements ViewTreeObserver.OnGlobalLayoutListener {
    private static final int DEFAULT_PLACEHOLDER_FADE_DURATION = 87;
    private static final int DEF_STYLE_RES = 2132018239;
    private static final int[][] EDIT_TEXT_BACKGROUND_RIPPLE_STATE = {new int[]{16842919}, new int[0]};
    private static final int INVALID_MAX_LENGTH = -1;
    private static final int LABEL_SCALE_ANIMATION_DURATION = 167;
    private static final String LOG_TAG = "TextInputLayout";
    private static final int NO_WIDTH = -1;
    private static final int PLACEHOLDER_START_DELAY = 67;
    private ValueAnimator animator;
    private boolean areCornerRadiiRtl;
    @Nullable
    private C5165SJowARcXwM boxBackground;
    private boolean boxBackgroundApplied;
    private int boxBackgroundColor;
    private int boxBackgroundMode;
    private int boxCollapsedPaddingTopPx;
    private final int boxLabelCutoutPaddingPx;
    private int boxStrokeColor;
    private int boxStrokeWidthDefaultPx;
    private int boxStrokeWidthFocusedPx;
    private int boxStrokeWidthPx;
    @Nullable
    private C5165SJowARcXwM boxUnderlineDefault;
    @Nullable
    private C5165SJowARcXwM boxUnderlineFocused;
    private int counterMaxLength;
    private int counterOverflowTextAppearance;
    @Nullable
    private ColorStateList counterOverflowTextColor;
    private boolean counterOverflowed;
    private int counterTextAppearance;
    @Nullable
    private ColorStateList counterTextColor;
    @Nullable
    private TextView counterView;
    @Nullable
    private ColorStateList cursorColor;
    @Nullable
    private ColorStateList cursorErrorColor;
    private int defaultFilledBackgroundColor;
    private ColorStateList defaultHintTextColor;
    private int defaultStrokeColor;
    private int disabledColor;
    private int disabledFilledBackgroundColor;
    private final LinkedHashSet<C5641OooOOo0> editTextAttachedListeners = new LinkedHashSet<>();
    @Nullable
    private Drawable endDummyDrawable;
    private int endDummyDrawableWidth;
    /* access modifiers changed from: private */
    @NonNull
    public final C5629OooO0Oo endLayout;
    private boolean expandedHintEnabled;
    private StateListDrawable filledDropDownMenuBackground;
    private int focusedFilledBackgroundColor;
    private int focusedStrokeColor;
    private ColorStateList focusedTextColor;
    private boolean globalLayoutListenerAdded;
    private CharSequence hint;
    private boolean hintAnimationEnabled;
    private boolean hintEnabled;
    private boolean hintExpanded;
    private int hoveredFilledBackgroundColor;
    private int hoveredStrokeColor;
    private boolean inDrawableStateChanged;
    /* access modifiers changed from: private */
    public final C5633OooO0oo indicatorViewController = new C5633OooO0oo(this);
    @NonNull
    private final FrameLayout inputFrame;
    private boolean isProvidingHint;
    @NonNull
    private C5640OooOOOo lengthCounter = new C4776OooO00o(22);
    private int maxEms = -1;
    private int maxWidth = -1;
    private int minEms = -1;
    private int minWidth = -1;
    public boolean o0000OO;
    public EditText o0000OO0;
    public int o0000OOO;
    public final Wja3o2vx62 o0000OOo;
    private Drawable originalEditTextEndDrawable;
    private CharSequence originalHint;
    private C5165SJowARcXwM outlinedDropDownMenuBackground;
    /* access modifiers changed from: private */
    public boolean placeholderEnabled;
    @Nullable
    private SJowARcXwM placeholderFadeIn;
    @Nullable
    private SJowARcXwM placeholderFadeOut;
    private CharSequence placeholderText;
    private int placeholderTextAppearance;
    @Nullable
    private ColorStateList placeholderTextColor;
    private TextView placeholderTextView;
    /* access modifiers changed from: private */
    public boolean restoringSavedState;
    @NonNull
    private C5148OooO0OO shapeAppearanceModel;
    @Nullable
    private Drawable startDummyDrawable;
    private int startDummyDrawableWidth;
    /* access modifiers changed from: private */
    @NonNull
    public final C5636OooOO0o startLayout;
    private ColorStateList strokeErrorColor;
    private final Rect tmpBoundsRect = new Rect();
    private final Rect tmpRect = new Rect();
    private final RectF tmpRectF = new RectF();
    private Typeface typeface;

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Object();
        public CharSequence o0000OO;
        public boolean o0000OOO;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.o0000OO = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.o0000OOO = parcel.readInt() != 1 ? false : true;
        }

        public final String toString() {
            return "TextInputLayout.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " error=" + this.o0000OO + "}";
        }

        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            TextUtils.writeToParcel(this.o0000OO, parcel, i);
            parcel.writeInt(this.o0000OOO ? 1 : 0);
        }
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public TextInputLayout(@androidx.annotation.NonNull android.content.Context r18, @androidx.annotation.Nullable android.util.AttributeSet r19) {
        /*
            r17 = this;
            r0 = r17
            r7 = r19
            r8 = 22
            int r9 = DEF_STYLE_RES
            r10 = 2130970116(0x7f040604, float:1.7548933E38)
            r1 = r18
            android.content.Context r1 = oOOO0O0O.o0Ooo00o.C5324HISPj7KHQ7.HISPj7KHQ7(r1, r7, r10, r9)
            r0.<init>(r1, r7, r10)
            r11 = -1
            r0.minEms = r11
            r0.maxEms = r11
            r0.minWidth = r11
            r0.maxWidth = r11
            oOOO0O0O.o0oOoOoo.OooO0oo r1 = new oOOO0O0O.o0oOoOoo.OooO0oo
            r1.<init>(r0)
            r0.indicatorViewController = r1
            oOOO0O0O.o0o00OOO.OooO00o r1 = new oOOO0O0O.o0o00OOO.OooO00o
            r1.<init>(r8)
            r0.lengthCounter = r1
            android.graphics.Rect r1 = new android.graphics.Rect
            r1.<init>()
            r0.tmpRect = r1
            android.graphics.Rect r1 = new android.graphics.Rect
            r1.<init>()
            r0.tmpBoundsRect = r1
            android.graphics.RectF r1 = new android.graphics.RectF
            r1.<init>()
            r0.tmpRectF = r1
            java.util.LinkedHashSet r1 = new java.util.LinkedHashSet
            r1.<init>()
            r0.editTextAttachedListeners = r1
            com.google.android.material.internal.Wja3o2vx62 r1 = new com.google.android.material.internal.Wja3o2vx62
            r1.<init>(r0)
            r0.o0000OOo = r1
            r12 = 0
            r0.globalLayoutListenerAdded = r12
            android.content.Context r13 = r17.getContext()
            r14 = 1
            r0.setOrientation(r14)
            r0.setWillNotDraw(r12)
            r0.setAddStatesFromChildren(r14)
            android.widget.FrameLayout r15 = new android.widget.FrameLayout
            r15.<init>(r13)
            r0.inputFrame = r15
            r15.setAddStatesFromChildren(r14)
            android.view.animation.LinearInterpolator r2 = oOOO0O0O.o0OoO0.C5010HISPj7KHQ7.HISPj7KHQ7
            r1.OooOo0O(r2)
            r1.OooOOoo(r2)
            r2 = 8388659(0x800033, float:1.1755015E-38)
            r1.OooOO0O(r2)
            int[] r6 = oOOO0O0O.o0OoO000.C5011HISPj7KHQ7.OooOoo0
            r5 = 20
            r4 = 40
            r3 = 45
            r2 = 49
            int[] r16 = new int[]{r8, r5, r4, r3, r2}
            oOOO0O0O.o0OoOo00.C5117OooOOOo.Wja3o2vx62(r13, r7, r10, r9)
            r1 = r13
            r8 = r2
            r2 = r19
            r3 = r6
            r4 = r10
            r5 = r9
            r8 = r6
            r6 = r16
            oOOO0O0O.o0OoOo00.C5117OooOOOo.DxDJysLV5r(r1, r2, r3, r4, r5, r6)
            oOOO0O0O.OoooO0.o0000Ooo r1 = new oOOO0O0O.OoooO0.o0000Ooo
            android.content.res.TypedArray r2 = r13.obtainStyledAttributes(r7, r8, r10, r9)
            r1.<init>(r13, r2)
            oOOO0O0O.o0oOoOoo.OooOO0o r2 = new oOOO0O0O.o0oOoOoo.OooOO0o
            r2.<init>(r0, r1)
            r0.startLayout = r2
            r3 = 48
            boolean r3 = r1.HISPj7KHQ7(r3, r14)
            r0.hintEnabled = r3
            r3 = 4
            java.lang.CharSequence r3 = r1.OooO0oO(r3)
            r0.setHint((java.lang.CharSequence) r3)
            r3 = 47
            boolean r3 = r1.HISPj7KHQ7(r3, r14)
            r0.hintAnimationEnabled = r3
            r3 = 42
            boolean r3 = r1.HISPj7KHQ7(r3, r14)
            r0.expandedHintEnabled = r3
            r3 = 6
            boolean r4 = r1.OooOO0(r3)
            if (r4 == 0) goto L_0x00d4
            int r3 = r1.OooO0O0(r3, r11)
            r0.setMinEms(r3)
            goto L_0x00e2
        L_0x00d4:
            r3 = 3
            boolean r4 = r1.OooOO0(r3)
            if (r4 == 0) goto L_0x00e2
            int r3 = r1.R7N8DF4OVS(r3, r11)
            r0.setMinWidth(r3)
        L_0x00e2:
            r3 = 5
            boolean r4 = r1.OooOO0(r3)
            r5 = 2
            if (r4 == 0) goto L_0x00f2
            int r3 = r1.OooO0O0(r3, r11)
            r0.setMaxEms(r3)
            goto L_0x00ff
        L_0x00f2:
            boolean r3 = r1.OooOO0(r5)
            if (r3 == 0) goto L_0x00ff
            int r3 = r1.R7N8DF4OVS(r5, r11)
            r0.setMaxWidth(r3)
        L_0x00ff:
            oOOO0O0O.o0OoOooO.OooO0O0 r3 = oOOO0O0O.o0OoOooO.C5148OooO0OO.Wja3o2vx62(r13, r7, r10, r9)
            oOOO0O0O.o0OoOooO.OooO0OO r3 = r3.HISPj7KHQ7()
            r0.shapeAppearanceModel = r3
            android.content.res.Resources r3 = r13.getResources()
            r4 = 2131166843(0x7f07067b, float:1.7947943E38)
            int r3 = r3.getDimensionPixelOffset(r4)
            r0.boxLabelCutoutPaddingPx = r3
            r3 = 9
            int r3 = r1.BsUTWEAMAI(r3, r12)
            r0.boxCollapsedPaddingTopPx = r3
            android.content.res.Resources r3 = r13.getResources()
            r4 = 2131166845(0x7f07067d, float:1.7947947E38)
            int r3 = r3.getDimensionPixelSize(r4)
            r4 = 16
            int r3 = r1.R7N8DF4OVS(r4, r3)
            r0.boxStrokeWidthDefaultPx = r3
            android.content.res.Resources r3 = r13.getResources()
            r4 = 2131166846(0x7f07067e, float:1.7947949E38)
            int r3 = r3.getDimensionPixelSize(r4)
            r4 = 17
            int r3 = r1.R7N8DF4OVS(r4, r3)
            r0.boxStrokeWidthFocusedPx = r3
            int r3 = r0.boxStrokeWidthDefaultPx
            r0.boxStrokeWidthPx = r3
            r3 = 13
            float r3 = r1.DxDJysLV5r(r3)
            r4 = 12
            float r4 = r1.DxDJysLV5r(r4)
            r6 = 10
            float r6 = r1.DxDJysLV5r(r6)
            r7 = 11
            float r7 = r1.DxDJysLV5r(r7)
            oOOO0O0O.o0OoOooO.OooO0OO r8 = r0.shapeAppearanceModel
            r8.getClass()
            oOOO0O0O.o0OoOooO.OooO0O0 r9 = new oOOO0O0O.o0OoOooO.OooO0O0
            r9.<init>(r8)
            r8 = 0
            int r10 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
            if (r10 < 0) goto L_0x0172
            r9.OooO0o(r3)
        L_0x0172:
            int r3 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
            if (r3 < 0) goto L_0x0179
            r9.OooOO0(r4)
        L_0x0179:
            int r3 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r3 < 0) goto L_0x0180
            r9.OooO0O0(r6)
        L_0x0180:
            int r3 = (r7 > r8 ? 1 : (r7 == r8 ? 0 : -1))
            if (r3 < 0) goto L_0x0187
            r9.cWbN6pumKk(r7)
        L_0x0187:
            oOOO0O0O.o0OoOooO.OooO0OO r3 = r9.HISPj7KHQ7()
            r0.shapeAppearanceModel = r3
            r3 = 7
            android.content.res.ColorStateList r3 = oOOO0O0O.o0OoOoO0.C5137eyd3OXAZgV.Wja3o2vx62(r13, r1, r3)
            if (r3 == 0) goto L_0x01ed
            int r4 = r3.getDefaultColor()
            r0.defaultFilledBackgroundColor = r4
            r0.boxBackgroundColor = r4
            boolean r4 = r3.isStateful()
            r6 = 16843623(0x1010367, float:2.3696E-38)
            r7 = -16842910(0xfffffffffefeff62, float:-1.6947497E38)
            if (r4 == 0) goto L_0x01cd
            int[] r4 = new int[]{r7}
            int r4 = r3.getColorForState(r4, r11)
            r0.disabledFilledBackgroundColor = r4
            r4 = 16842908(0x101009c, float:2.3693995E-38)
            r7 = 16842910(0x101009e, float:2.3694E-38)
            int[] r4 = new int[]{r4, r7}
            int r4 = r3.getColorForState(r4, r11)
            r0.focusedFilledBackgroundColor = r4
            int[] r4 = new int[]{r6, r7}
            int r3 = r3.getColorForState(r4, r11)
            r0.hoveredFilledBackgroundColor = r3
            goto L_0x01f7
        L_0x01cd:
            int r3 = r0.defaultFilledBackgroundColor
            r0.focusedFilledBackgroundColor = r3
            r3 = 2131100850(0x7f0604b2, float:1.7814093E38)
            android.content.res.ColorStateList r3 = oOOO0O0O.o000OOo0.Wja3o2vx62.getColorStateList(r13, r3)
            int[] r4 = new int[]{r7}
            int r4 = r3.getColorForState(r4, r11)
            r0.disabledFilledBackgroundColor = r4
            int[] r4 = new int[]{r6}
            int r3 = r3.getColorForState(r4, r11)
            r0.hoveredFilledBackgroundColor = r3
            goto L_0x01f7
        L_0x01ed:
            r0.boxBackgroundColor = r12
            r0.defaultFilledBackgroundColor = r12
            r0.disabledFilledBackgroundColor = r12
            r0.focusedFilledBackgroundColor = r12
            r0.hoveredFilledBackgroundColor = r12
        L_0x01f7:
            boolean r3 = r1.OooOO0(r14)
            if (r3 == 0) goto L_0x0205
            android.content.res.ColorStateList r3 = r1.eyd3OXAZgV(r14)
            r0.focusedTextColor = r3
            r0.defaultHintTextColor = r3
        L_0x0205:
            r3 = 14
            android.content.res.ColorStateList r4 = oOOO0O0O.o0OoOoO0.C5137eyd3OXAZgV.Wja3o2vx62(r13, r1, r3)
            int r3 = r1.Wja3o2vx62(r3)
            r0.focusedStrokeColor = r3
            r3 = 2131100877(0x7f0604cd, float:1.7814148E38)
            int r3 = oOOO0O0O.o000OOo0.Wja3o2vx62.getColor(r13, r3)
            r0.defaultStrokeColor = r3
            r3 = 2131100878(0x7f0604ce, float:1.781415E38)
            int r3 = oOOO0O0O.o000OOo0.Wja3o2vx62.getColor(r13, r3)
            r0.disabledColor = r3
            r3 = 2131100881(0x7f0604d1, float:1.7814156E38)
            int r3 = oOOO0O0O.o000OOo0.Wja3o2vx62.getColor(r13, r3)
            r0.hoveredStrokeColor = r3
            if (r4 == 0) goto L_0x0231
            r0.setBoxStrokeColorStateList(r4)
        L_0x0231:
            r3 = 15
            boolean r4 = r1.OooOO0(r3)
            if (r4 == 0) goto L_0x0240
            android.content.res.ColorStateList r3 = oOOO0O0O.o0OoOoO0.C5137eyd3OXAZgV.Wja3o2vx62(r13, r1, r3)
            r0.setBoxStrokeErrorColor(r3)
        L_0x0240:
            r3 = 49
            int r4 = r1.OooO0o0(r3, r11)
            if (r4 == r11) goto L_0x024f
            int r3 = r1.OooO0o0(r3, r12)
            r0.setHintTextAppearance(r3)
        L_0x024f:
            r3 = 24
            android.content.res.ColorStateList r3 = r1.eyd3OXAZgV(r3)
            r0.cursorColor = r3
            r3 = 25
            android.content.res.ColorStateList r3 = r1.eyd3OXAZgV(r3)
            r0.cursorErrorColor = r3
            r3 = 40
            int r3 = r1.OooO0o0(r3, r12)
            r4 = 35
            java.lang.CharSequence r4 = r1.OooO0oO(r4)
            r6 = 34
            int r6 = r1.OooO0O0(r6, r14)
            r7 = 36
            boolean r7 = r1.HISPj7KHQ7(r7, r12)
            r8 = 45
            int r8 = r1.OooO0o0(r8, r12)
            r9 = 44
            boolean r9 = r1.HISPj7KHQ7(r9, r12)
            r10 = 43
            java.lang.CharSequence r10 = r1.OooO0oO(r10)
            r13 = 57
            int r13 = r1.OooO0o0(r13, r12)
            r5 = 56
            java.lang.CharSequence r5 = r1.OooO0oO(r5)
            r14 = 18
            boolean r14 = r1.HISPj7KHQ7(r14, r12)
            r12 = 19
            int r11 = r1.OooO0O0(r12, r11)
            r0.setCounterMaxLength(r11)
            r11 = 0
            r12 = 22
            int r12 = r1.OooO0o0(r12, r11)
            r0.counterTextAppearance = r12
            r12 = 20
            int r12 = r1.OooO0o0(r12, r11)
            r0.counterOverflowTextAppearance = r12
            r12 = 8
            int r12 = r1.OooO0O0(r12, r11)
            r0.setBoxBackgroundMode(r12)
            r0.setErrorContentDescription(r4)
            r0.setErrorAccessibilityLiveRegion(r6)
            int r4 = r0.counterOverflowTextAppearance
            r0.setCounterOverflowTextAppearance(r4)
            r0.setHelperTextTextAppearance(r8)
            r0.setErrorTextAppearance(r3)
            int r3 = r0.counterTextAppearance
            r0.setCounterTextAppearance(r3)
            r0.setPlaceholderText(r5)
            r0.setPlaceholderTextAppearance(r13)
            r3 = 41
            boolean r4 = r1.OooOO0(r3)
            if (r4 == 0) goto L_0x02e9
            android.content.res.ColorStateList r3 = r1.eyd3OXAZgV(r3)
            r0.setErrorTextColor(r3)
        L_0x02e9:
            r3 = 46
            boolean r4 = r1.OooOO0(r3)
            if (r4 == 0) goto L_0x02f8
            android.content.res.ColorStateList r3 = r1.eyd3OXAZgV(r3)
            r0.setHelperTextColor(r3)
        L_0x02f8:
            r3 = 50
            boolean r4 = r1.OooOO0(r3)
            if (r4 == 0) goto L_0x0307
            android.content.res.ColorStateList r3 = r1.eyd3OXAZgV(r3)
            r0.setHintTextColor(r3)
        L_0x0307:
            r3 = 23
            boolean r4 = r1.OooOO0(r3)
            if (r4 == 0) goto L_0x0316
            android.content.res.ColorStateList r3 = r1.eyd3OXAZgV(r3)
            r0.setCounterTextColor(r3)
        L_0x0316:
            r3 = 21
            boolean r4 = r1.OooOO0(r3)
            if (r4 == 0) goto L_0x0325
            android.content.res.ColorStateList r3 = r1.eyd3OXAZgV(r3)
            r0.setCounterOverflowTextColor(r3)
        L_0x0325:
            r3 = 58
            boolean r4 = r1.OooOO0(r3)
            if (r4 == 0) goto L_0x0334
            android.content.res.ColorStateList r3 = r1.eyd3OXAZgV(r3)
            r0.setPlaceholderTextColor(r3)
        L_0x0334:
            oOOO0O0O.o0oOoOoo.OooO0Oo r3 = new oOOO0O0O.o0oOoOoo.OooO0Oo
            r3.<init>(r0, r1)
            r0.endLayout = r3
            r4 = 0
            r5 = 1
            boolean r4 = r1.HISPj7KHQ7(r4, r5)
            r1.OooOOO0()
            int r1 = oOOO0O0O.o000Oooo.C1550OoooOo0.HISPj7KHQ7
            r1 = 2
            r0.setImportantForAccessibility(r1)
            oOOO0O0O.o000Oooo.C1543OoooO.Wja3o2vx62(r0, r5)
            r15.addView(r2)
            r15.addView(r3)
            r0.addView(r15)
            r0.setEnabled(r4)
            r0.setHelperTextEnabled(r9)
            r0.setErrorEnabled(r7)
            r0.setCounterEnabled(r14)
            r0.setHelperText(r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    public static void OooOO0O(ViewGroup viewGroup, boolean z) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            childAt.setEnabled(z);
            if (childAt instanceof ViewGroup) {
                OooOO0O((ViewGroup) childAt, z);
            }
        }
    }

    @Nullable
    private Drawable getEditTextBoxBackground() {
        EditText editText = this.o0000OO0;
        if (!(editText instanceof AutoCompleteTextView) || C8253OooO0Oo.OooOo0O(editText)) {
            return this.boxBackground;
        }
        int Wja3o2vx62 = C5032HISPj7KHQ7.Wja3o2vx62(R.attr.colorControlHighlight, this.o0000OO0);
        int i = this.boxBackgroundMode;
        if (i == 2) {
            Context context = getContext();
            C5165SJowARcXwM sJowARcXwM = this.boxBackground;
            int[][] iArr = EDIT_TEXT_BACKGROUND_RIPPLE_STATE;
            TypedValue OoooOO0 = C8255OooO0o0.OoooOO0(context, R.attr.colorSurface, LOG_TAG);
            int i2 = OoooOO0.resourceId;
            int color = i2 != 0 ? oOOO0O0O.o000OOo0.Wja3o2vx62.getColor(context, i2) : OoooOO0.data;
            C5165SJowARcXwM sJowARcXwM2 = new C5165SJowARcXwM(sJowARcXwM.OooOO0O());
            int BsUTWEAMAI = C5032HISPj7KHQ7.BsUTWEAMAI(0.1f, Wja3o2vx62, color);
            sJowARcXwM2.OooOo0(new ColorStateList(iArr, new int[]{BsUTWEAMAI, 0}));
            sJowARcXwM2.setTint(color);
            ColorStateList colorStateList = new ColorStateList(iArr, new int[]{BsUTWEAMAI, color});
            C5165SJowARcXwM sJowARcXwM3 = new C5165SJowARcXwM(sJowARcXwM.OooOO0O());
            sJowARcXwM3.setTint(-1);
            return new LayerDrawable(new Drawable[]{new RippleDrawable(colorStateList, sJowARcXwM2, sJowARcXwM3), sJowARcXwM});
        } else if (i != 1) {
            return null;
        } else {
            C5165SJowARcXwM sJowARcXwM4 = this.boxBackground;
            int i3 = this.boxBackgroundColor;
            return new RippleDrawable(new ColorStateList(EDIT_TEXT_BACKGROUND_RIPPLE_STATE, new int[]{C5032HISPj7KHQ7.BsUTWEAMAI(0.1f, Wja3o2vx62, i3), i3}), sJowARcXwM4, sJowARcXwM4);
        }
    }

    private Drawable getOrCreateFilledDropDownMenuBackground() {
        if (this.filledDropDownMenuBackground == null) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            this.filledDropDownMenuBackground = stateListDrawable;
            stateListDrawable.addState(new int[]{16842922}, getOrCreateOutlinedDropDownMenuBackground());
            this.filledDropDownMenuBackground.addState(new int[0], OooO0OO(false));
        }
        return this.filledDropDownMenuBackground;
    }

    private Drawable getOrCreateOutlinedDropDownMenuBackground() {
        if (this.outlinedDropDownMenuBackground == null) {
            this.outlinedDropDownMenuBackground = OooO0OO(true);
        }
        return this.outlinedDropDownMenuBackground;
    }

    private void setEditText(EditText editText) {
        if (this.o0000OO0 == null) {
            if (getEndIconMode() != 3 && !(editText instanceof TextInputEditText)) {
                Log.i(LOG_TAG, "EditText added is not a TextInputEditText. Please switch to using that class instead.");
            }
            this.o0000OO0 = editText;
            int i = this.minEms;
            if (i != -1) {
                setMinEms(i);
            } else {
                setMinWidth(this.minWidth);
            }
            int i2 = this.maxEms;
            if (i2 != -1) {
                setMaxEms(i2);
            } else {
                setMaxWidth(this.maxWidth);
            }
            this.boxBackgroundApplied = false;
            OooO();
            setTextInputAccessibilityDelegate(new C5639OooOOOO(this));
            Typeface typeface2 = this.o0000OO0.getTypeface();
            Wja3o2vx62 wja3o2vx62 = this.o0000OOo;
            wja3o2vx62.OooOo0o(typeface2);
            wja3o2vx62.OooOOOo(this.o0000OO0.getTextSize());
            int i3 = Build.VERSION.SDK_INT;
            wja3o2vx62.OooOOO(this.o0000OO0.getLetterSpacing());
            int gravity = this.o0000OO0.getGravity();
            wja3o2vx62.OooOO0O((gravity & -113) | 48);
            wja3o2vx62.OooOOOO(gravity);
            int i4 = C1550OoooOo0.HISPj7KHQ7;
            this.o0000OOO = editText.getMinimumHeight();
            this.o0000OO0.addTextChangedListener(new C5637OooOOO(this, editText));
            if (this.defaultHintTextColor == null) {
                this.defaultHintTextColor = this.o0000OO0.getHintTextColors();
            }
            if (this.hintEnabled) {
                if (TextUtils.isEmpty(this.hint)) {
                    CharSequence hint2 = this.o0000OO0.getHint();
                    this.originalHint = hint2;
                    setHint(hint2);
                    this.o0000OO0.setHint((CharSequence) null);
                }
                this.isProvidingHint = true;
            }
            if (i3 >= 29) {
                OooOOOo();
            }
            if (this.counterView != null) {
                OooOOO(this.o0000OO0.getText());
            }
            OooOOo();
            this.indicatorViewController.R7N8DF4OVS();
            this.startLayout.bringToFront();
            this.endLayout.bringToFront();
            Iterator<C5641OooOOo0> it2 = this.editTextAttachedListeners.iterator();
            while (it2.hasNext()) {
                ((C5627OooO0O0) it2.next()).HISPj7KHQ7(this);
            }
            this.endLayout.OoooOOo();
            if (!isEnabled()) {
                editText.setEnabled(false);
            }
            OooOo0(false, true);
            return;
        }
        throw new IllegalArgumentException("We already have an EditText, can only have one");
    }

    private void setHintInternal(CharSequence charSequence) {
        if (!TextUtils.equals(charSequence, this.hint)) {
            this.hint = charSequence;
            this.o0000OOo.OooOo0(charSequence);
            if (!this.hintExpanded) {
                OooOO0();
            }
        }
    }

    private void setPlaceholderTextEnabled(boolean z) {
        if (this.placeholderEnabled != z) {
            if (z) {
                TextView textView = this.placeholderTextView;
                if (textView != null) {
                    this.inputFrame.addView(textView);
                    this.placeholderTextView.setVisibility(0);
                }
            } else {
                TextView textView2 = this.placeholderTextView;
                if (textView2 != null) {
                    textView2.setVisibility(8);
                }
                this.placeholderTextView = null;
            }
            this.placeholderEnabled = z;
        }
    }

    public final void OooO() {
        int i = this.boxBackgroundMode;
        if (i == 0) {
            this.boxBackground = null;
            this.boxUnderlineDefault = null;
            this.boxUnderlineFocused = null;
        } else if (i == 1) {
            this.boxBackground = new C5165SJowARcXwM(this.shapeAppearanceModel);
            this.boxUnderlineDefault = new C5165SJowARcXwM();
            this.boxUnderlineFocused = new C5165SJowARcXwM();
        } else if (i == 2) {
            if (!this.hintEnabled || (this.boxBackground instanceof C5643R7N8DF4OVS)) {
                this.boxBackground = new C5165SJowARcXwM(this.shapeAppearanceModel);
            } else {
                C5148OooO0OO oooO0OO = this.shapeAppearanceModel;
                int i2 = C5643R7N8DF4OVS.o0000OOO;
                if (oooO0OO == null) {
                    oooO0OO = new C5148OooO0OO();
                }
                this.boxBackground = new C5643R7N8DF4OVS(new C5622BsUTWEAMAI(oooO0OO, new RectF()));
            }
            this.boxUnderlineDefault = null;
            this.boxUnderlineFocused = null;
        } else {
            throw new IllegalArgumentException(C2371HISPj7KHQ7.OooO0o0(new StringBuilder(), this.boxBackgroundMode, " is illegal; only @BoxBackgroundMode constants are supported."));
        }
        OooOOoo();
        OooOo();
        if (this.boxBackgroundMode == 1) {
            if (getContext().getResources().getConfiguration().fontScale >= 2.0f) {
                this.boxCollapsedPaddingTopPx = getResources().getDimensionPixelSize(R.dimen.material_font_2_0_box_collapsed_padding_top);
            } else if (C5137eyd3OXAZgV.BsUTWEAMAI(getContext())) {
                this.boxCollapsedPaddingTopPx = getResources().getDimensionPixelSize(R.dimen.material_font_1_3_box_collapsed_padding_top);
            }
        }
        if (this.o0000OO0 != null && this.boxBackgroundMode == 1) {
            if (getContext().getResources().getConfiguration().fontScale >= 2.0f) {
                EditText editText = this.o0000OO0;
                int i3 = C1550OoooOo0.HISPj7KHQ7;
                editText.setPaddingRelative(editText.getPaddingStart(), getResources().getDimensionPixelSize(R.dimen.material_filled_edittext_font_2_0_padding_top), this.o0000OO0.getPaddingEnd(), getResources().getDimensionPixelSize(R.dimen.material_filled_edittext_font_2_0_padding_bottom));
            } else if (C5137eyd3OXAZgV.BsUTWEAMAI(getContext())) {
                EditText editText2 = this.o0000OO0;
                int i4 = C1550OoooOo0.HISPj7KHQ7;
                editText2.setPaddingRelative(editText2.getPaddingStart(), getResources().getDimensionPixelSize(R.dimen.material_filled_edittext_font_1_3_padding_top), this.o0000OO0.getPaddingEnd(), getResources().getDimensionPixelSize(R.dimen.material_filled_edittext_font_1_3_padding_bottom));
            }
        }
        if (this.boxBackgroundMode != 0) {
            OooOo00();
        }
        EditText editText3 = this.o0000OO0;
        if (editText3 instanceof AutoCompleteTextView) {
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText3;
            if (autoCompleteTextView.getDropDownBackground() == null) {
                int i5 = this.boxBackgroundMode;
                if (i5 == 2) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateOutlinedDropDownMenuBackground());
                } else if (i5 == 1) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateFilledDropDownMenuBackground());
                }
            }
        }
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.o00o0000.OooOOO, oOOO0O0O.o00o0000.Oooo0o0, oOOO0O0O.o00o0000.SJowARcXwM] */
    public final SJowARcXwM OooO00o() {
        ? oooo0o0 = new C2689Oooo0o0();
        oooo0o0.o0000OO0 = (long) C5654OooO0O0.eyd3OXAZgV(getContext(), R.attr.motionDurationShort2, 87);
        oooo0o0.OooOoo0(C5654OooO0O0.DxDJysLV5r(getContext(), R.attr.motionEasingLinearInterpolator, C5010HISPj7KHQ7.HISPj7KHQ7));
        return oooo0o0;
    }

    public final boolean OooO0O0() {
        return this.hintEnabled && !TextUtils.isEmpty(this.hint) && (this.boxBackground instanceof C5643R7N8DF4OVS);
    }

    public final C5165SJowARcXwM OooO0OO(boolean z) {
        float dimensionPixelOffset = (float) getResources().getDimensionPixelOffset(R.dimen.mtrl_shape_corner_size_small_component);
        float f = z ? dimensionPixelOffset : 0.0f;
        EditText editText = this.o0000OO0;
        float popupElevation = editText instanceof C5634OooOO0 ? ((C5634OooOO0) editText).getPopupElevation() : (float) getResources().getDimensionPixelOffset(R.dimen.m3_comp_outlined_autocomplete_menu_container_elevation);
        int dimensionPixelOffset2 = getResources().getDimensionPixelOffset(R.dimen.mtrl_exposed_dropdown_menu_popup_vertical_padding);
        C5147OooO0O0 oooO0O0 = new C5147OooO0O0();
        oooO0O0.OooO0o(f);
        oooO0O0.OooOO0(f);
        oooO0O0.cWbN6pumKk(dimensionPixelOffset);
        oooO0O0.OooO0O0(dimensionPixelOffset);
        C5148OooO0OO HISPj7KHQ7 = oooO0O0.HISPj7KHQ7();
        EditText editText2 = this.o0000OO0;
        ColorStateList dropDownBackgroundTintList = editText2 instanceof C5634OooOO0 ? ((C5634OooOO0) editText2).getDropDownBackgroundTintList() : null;
        Context context = getContext();
        if (dropDownBackgroundTintList == null) {
            int i = C5165SJowARcXwM.o0000OO0;
            TypedValue OoooOO0 = C8255OooO0o0.OoooOO0(context, R.attr.colorSurface, C5165SJowARcXwM.class.getSimpleName());
            int i2 = OoooOO0.resourceId;
            dropDownBackgroundTintList = ColorStateList.valueOf(i2 != 0 ? oOOO0O0O.o000OOo0.Wja3o2vx62.getColor(context, i2) : OoooOO0.data);
        }
        C5165SJowARcXwM sJowARcXwM = new C5165SJowARcXwM();
        sJowARcXwM.OooOOOO(context);
        sJowARcXwM.OooOo0(dropDownBackgroundTintList);
        sJowARcXwM.OooOo00(popupElevation);
        sJowARcXwM.setShapeAppearanceModel(HISPj7KHQ7);
        sJowARcXwM.OooOo0o(0, dimensionPixelOffset2, 0, dimensionPixelOffset2);
        return sJowARcXwM;
    }

    public final int OooO0Oo(int i, boolean z) {
        return ((z || getPrefixText() == null) ? (!z || getSuffixText() == null) ? this.o0000OO0.getCompoundPaddingLeft() : this.endLayout.OooOO0O() : this.startLayout.eyd3OXAZgV()) + i;
    }

    public final boolean OooO0o() {
        return this.indicatorViewController.OooOO0O();
    }

    public final int OooO0o0(int i, boolean z) {
        return i - ((z || getSuffixText() == null) ? (!z || getPrefixText() == null) ? this.o0000OO0.getCompoundPaddingRight() : this.startLayout.eyd3OXAZgV() : this.endLayout.OooOO0O());
    }

    public final boolean OooO0oO() {
        return this.hintExpanded;
    }

    public final boolean OooO0oo() {
        return this.isProvidingHint;
    }

    public final void OooOO0() {
        if (OooO0O0()) {
            RectF rectF = this.tmpRectF;
            this.o0000OOo.R7N8DF4OVS(rectF, this.o0000OO0.getWidth(), this.o0000OO0.getGravity());
            if (rectF.width() > 0.0f && rectF.height() > 0.0f) {
                float f = rectF.left;
                float f2 = (float) this.boxLabelCutoutPaddingPx;
                rectF.left = f - f2;
                rectF.right += f2;
                rectF.offset((float) (-getPaddingLeft()), (((float) (-getPaddingTop())) - (rectF.height() / 2.0f)) + ((float) this.boxStrokeWidthPx));
                C5643R7N8DF4OVS r7n8df4ovs = (C5643R7N8DF4OVS) this.boxBackground;
                r7n8df4ovs.getClass();
                r7n8df4ovs.Oooo000(rectF.left, rectF.top, rectF.right, rectF.bottom);
            }
        }
    }

    public final void OooOO0o(TextView textView, int i) {
        try {
            textView.setTextAppearance(i);
            if (textView.getTextColors().getDefaultColor() != -65281) {
                return;
            }
        } catch (Exception unused) {
        }
        textView.setTextAppearance(2132017788);
        textView.setTextColor(oOOO0O0O.o000OOo0.Wja3o2vx62.getColor(getContext(), R.color.design_error));
    }

    public final void OooOOO(Editable editable) {
        ((C4776OooO00o) this.lengthCounter).getClass();
        int length = editable != null ? editable.length() : 0;
        boolean z = this.counterOverflowed;
        int i = this.counterMaxLength;
        if (i == -1) {
            this.counterView.setText(String.valueOf(length));
            this.counterView.setContentDescription((CharSequence) null);
            this.counterOverflowed = false;
        } else {
            this.counterOverflowed = length > i;
            Context context = getContext();
            this.counterView.setContentDescription(context.getString(this.counterOverflowed ? R.string.character_counter_overflowed_content_description : R.string.character_counter_content_description, new Object[]{Integer.valueOf(length), Integer.valueOf(this.counterMaxLength)}));
            if (z != this.counterOverflowed) {
                OooOOOO();
            }
            OooO00o oooO00o = C1500eyd3OXAZgV.HISPj7KHQ7;
            this.counterView.setText(new C1496HISPj7KHQ7().HISPj7KHQ7().eyd3OXAZgV(getContext().getString(R.string.character_counter_pattern, new Object[]{Integer.valueOf(length), Integer.valueOf(this.counterMaxLength)})));
        }
        if (this.o0000OO0 != null && z != this.counterOverflowed) {
            OooOo0(false, false);
            OooOo();
            OooOOo();
        }
    }

    public final boolean OooOOO0() {
        return this.indicatorViewController.OyIbF7L6XB();
    }

    public final void OooOOOO() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        TextView textView = this.counterView;
        if (textView != null) {
            OooOO0o(textView, this.counterOverflowed ? this.counterOverflowTextAppearance : this.counterTextAppearance);
            if (!this.counterOverflowed && (colorStateList2 = this.counterTextColor) != null) {
                this.counterView.setTextColor(colorStateList2);
            }
            if (this.counterOverflowed && (colorStateList = this.counterOverflowTextColor) != null) {
                this.counterView.setTextColor(colorStateList);
            }
        }
    }

    public final void OooOOOo() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2 = this.cursorColor;
        if (colorStateList2 == null) {
            Context context = getContext();
            TypedValue OoooO0O = C8255OooO0o0.OoooO0O(R.attr.colorControlActivated, context);
            if (OoooO0O != null) {
                int i = OoooO0O.resourceId;
                if (i != 0) {
                    colorStateList2 = oOOO0O0O.o000OOo0.Wja3o2vx62.getColorStateList(context, i);
                } else {
                    int i2 = OoooO0O.data;
                    if (i2 != 0) {
                        colorStateList2 = ColorStateList.valueOf(i2);
                    }
                }
            }
            colorStateList2 = null;
        }
        EditText editText = this.o0000OO0;
        if (editText != null && editText.getTextCursorDrawable() != null) {
            Drawable mutate = this.o0000OO0.getTextCursorDrawable().mutate();
            if ((this.indicatorViewController.OyIbF7L6XB() || (this.counterView != null && this.counterOverflowed)) && (colorStateList = this.cursorErrorColor) != null) {
                colorStateList2 = colorStateList;
            }
            mutate.setTintList(colorStateList2);
        }
    }

    public final void OooOOo() {
        Drawable background;
        TextView textView;
        EditText editText = this.o0000OO0;
        if (editText != null && this.boxBackgroundMode == 0 && (background = editText.getBackground()) != null) {
            Rect rect = C0713Ooooo00.HISPj7KHQ7;
            Drawable mutate = background.mutate();
            if (this.indicatorViewController.OyIbF7L6XB()) {
                mutate.setColorFilter(C0677OooOOOO.BsUTWEAMAI(getErrorCurrentTextColors(), PorterDuff.Mode.SRC_IN));
            } else if (!this.counterOverflowed || (textView = this.counterView) == null) {
                mutate.clearColorFilter();
                this.o0000OO0.refreshDrawableState();
            } else {
                mutate.setColorFilter(C0677OooOOOO.BsUTWEAMAI(textView.getCurrentTextColor(), PorterDuff.Mode.SRC_IN));
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:34:0x00a3  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x0112  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean OooOOo0() {
        /*
            r10 = this;
            android.widget.EditText r0 = r10.o0000OO0
            r1 = 0
            if (r0 != 0) goto L_0x0006
            return r1
        L_0x0006:
            android.graphics.drawable.Drawable r0 = r10.getStartIconDrawable()
            r2 = 0
            r3 = 2
            r4 = 3
            r5 = 1
            if (r0 != 0) goto L_0x0020
            java.lang.CharSequence r0 = r10.getPrefixText()
            if (r0 == 0) goto L_0x0061
            android.widget.TextView r0 = r10.getPrefixTextView()
            int r0 = r0.getVisibility()
            if (r0 != 0) goto L_0x0061
        L_0x0020:
            oOOO0O0O.o0oOoOoo.OooOO0o r0 = r10.startLayout
            int r0 = r0.getMeasuredWidth()
            if (r0 <= 0) goto L_0x0061
            oOOO0O0O.o0oOoOoo.OooOO0o r0 = r10.startLayout
            int r0 = r0.getMeasuredWidth()
            android.widget.EditText r6 = r10.o0000OO0
            int r6 = r6.getPaddingLeft()
            int r0 = r0 - r6
            android.graphics.drawable.Drawable r6 = r10.startDummyDrawable
            if (r6 == 0) goto L_0x003d
            int r6 = r10.startDummyDrawableWidth
            if (r6 == r0) goto L_0x0049
        L_0x003d:
            android.graphics.drawable.ColorDrawable r6 = new android.graphics.drawable.ColorDrawable
            r6.<init>()
            r10.startDummyDrawable = r6
            r10.startDummyDrawableWidth = r0
            r6.setBounds(r1, r1, r0, r5)
        L_0x0049:
            android.widget.EditText r0 = r10.o0000OO0
            android.graphics.drawable.Drawable[] r0 = r0.getCompoundDrawablesRelative()
            r6 = r0[r1]
            android.graphics.drawable.Drawable r7 = r10.startDummyDrawable
            if (r6 == r7) goto L_0x007a
            android.widget.EditText r6 = r10.o0000OO0
            r8 = r0[r5]
            r9 = r0[r3]
            r0 = r0[r4]
            r6.setCompoundDrawablesRelative(r7, r8, r9, r0)
            goto L_0x0078
        L_0x0061:
            android.graphics.drawable.Drawable r0 = r10.startDummyDrawable
            if (r0 == 0) goto L_0x007a
            android.widget.EditText r0 = r10.o0000OO0
            android.graphics.drawable.Drawable[] r0 = r0.getCompoundDrawablesRelative()
            android.widget.EditText r6 = r10.o0000OO0
            r7 = r0[r5]
            r8 = r0[r3]
            r0 = r0[r4]
            r6.setCompoundDrawablesRelative(r2, r7, r8, r0)
            r10.startDummyDrawable = r2
        L_0x0078:
            r0 = r5
            goto L_0x007b
        L_0x007a:
            r0 = r1
        L_0x007b:
            oOOO0O0O.o0oOoOoo.OooO0Oo r6 = r10.endLayout
            boolean r6 = r6.OooOOOo()
            if (r6 != 0) goto L_0x009b
            oOOO0O0O.o0oOoOoo.OooO0Oo r6 = r10.endLayout
            boolean r6 = r6.OooOOO0()
            if (r6 == 0) goto L_0x0093
            oOOO0O0O.o0oOoOoo.OooO0Oo r6 = r10.endLayout
            boolean r6 = r6.OooOOOO()
            if (r6 != 0) goto L_0x009b
        L_0x0093:
            oOOO0O0O.o0oOoOoo.OooO0Oo r6 = r10.endLayout
            java.lang.CharSequence r6 = r6.OooO()
            if (r6 == 0) goto L_0x0112
        L_0x009b:
            oOOO0O0O.o0oOoOoo.OooO0Oo r6 = r10.endLayout
            int r6 = r6.getMeasuredWidth()
            if (r6 <= 0) goto L_0x0112
            oOOO0O0O.o0oOoOoo.OooO0Oo r2 = r10.endLayout
            android.widget.TextView r2 = r2.OooOO0o()
            int r2 = r2.getMeasuredWidth()
            android.widget.EditText r6 = r10.o0000OO0
            int r6 = r6.getPaddingRight()
            int r2 = r2 - r6
            oOOO0O0O.o0oOoOoo.OooO0Oo r6 = r10.endLayout
            com.google.android.material.internal.CheckableImageButton r6 = r6.cWbN6pumKk()
            if (r6 == 0) goto L_0x00cc
            int r7 = r6.getMeasuredWidth()
            int r7 = r7 + r2
            android.view.ViewGroup$LayoutParams r2 = r6.getLayoutParams()
            android.view.ViewGroup$MarginLayoutParams r2 = (android.view.ViewGroup.MarginLayoutParams) r2
            int r2 = r2.getMarginStart()
            int r2 = r2 + r7
        L_0x00cc:
            android.widget.EditText r6 = r10.o0000OO0
            android.graphics.drawable.Drawable[] r6 = r6.getCompoundDrawablesRelative()
            android.graphics.drawable.Drawable r7 = r10.endDummyDrawable
            if (r7 == 0) goto L_0x00ed
            int r8 = r10.endDummyDrawableWidth
            if (r8 == r2) goto L_0x00ed
            r10.endDummyDrawableWidth = r2
            r7.setBounds(r1, r1, r2, r5)
            android.widget.EditText r0 = r10.o0000OO0
            r1 = r6[r1]
            r2 = r6[r5]
            android.graphics.drawable.Drawable r3 = r10.endDummyDrawable
            r4 = r6[r4]
            r0.setCompoundDrawablesRelative(r1, r2, r3, r4)
            goto L_0x0110
        L_0x00ed:
            if (r7 != 0) goto L_0x00fb
            android.graphics.drawable.ColorDrawable r7 = new android.graphics.drawable.ColorDrawable
            r7.<init>()
            r10.endDummyDrawable = r7
            r10.endDummyDrawableWidth = r2
            r7.setBounds(r1, r1, r2, r5)
        L_0x00fb:
            r2 = r6[r3]
            android.graphics.drawable.Drawable r3 = r10.endDummyDrawable
            if (r2 == r3) goto L_0x010f
            r10.originalEditTextEndDrawable = r2
            android.widget.EditText r0 = r10.o0000OO0
            r1 = r6[r1]
            r2 = r6[r5]
            r4 = r6[r4]
            r0.setCompoundDrawablesRelative(r1, r2, r3, r4)
            goto L_0x0110
        L_0x010f:
            r5 = r0
        L_0x0110:
            r0 = r5
            goto L_0x0134
        L_0x0112:
            android.graphics.drawable.Drawable r6 = r10.endDummyDrawable
            if (r6 == 0) goto L_0x0134
            android.widget.EditText r6 = r10.o0000OO0
            android.graphics.drawable.Drawable[] r6 = r6.getCompoundDrawablesRelative()
            r3 = r6[r3]
            android.graphics.drawable.Drawable r7 = r10.endDummyDrawable
            if (r3 != r7) goto L_0x0130
            android.widget.EditText r0 = r10.o0000OO0
            r1 = r6[r1]
            r3 = r6[r5]
            android.graphics.drawable.Drawable r7 = r10.originalEditTextEndDrawable
            r4 = r6[r4]
            r0.setCompoundDrawablesRelative(r1, r3, r7, r4)
            goto L_0x0131
        L_0x0130:
            r5 = r0
        L_0x0131:
            r10.endDummyDrawable = r2
            goto L_0x0110
        L_0x0134:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.OooOOo0():boolean");
    }

    public final void OooOOoo() {
        EditText editText = this.o0000OO0;
        if (editText != null && this.boxBackground != null) {
            if ((this.boxBackgroundApplied || editText.getBackground() == null) && this.boxBackgroundMode != 0) {
                Drawable editTextBoxBackground = getEditTextBoxBackground();
                EditText editText2 = this.o0000OO0;
                int i = C1550OoooOo0.HISPj7KHQ7;
                editText2.setBackground(editTextBoxBackground);
                this.boxBackgroundApplied = true;
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0012, code lost:
        r0 = r5.o0000OO0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooOo() {
        /*
            r5 = this;
            oOOO0O0O.o0OoOooO.SJowARcXwM r0 = r5.boxBackground
            if (r0 == 0) goto L_0x00ec
            int r0 = r5.boxBackgroundMode
            if (r0 != 0) goto L_0x000a
            goto L_0x00ec
        L_0x000a:
            boolean r0 = r5.isFocused()
            r1 = 0
            r2 = 1
            if (r0 != 0) goto L_0x001f
            android.widget.EditText r0 = r5.o0000OO0
            if (r0 == 0) goto L_0x001d
            boolean r0 = r0.hasFocus()
            if (r0 == 0) goto L_0x001d
            goto L_0x001f
        L_0x001d:
            r0 = r1
            goto L_0x0020
        L_0x001f:
            r0 = r2
        L_0x0020:
            boolean r3 = r5.isHovered()
            if (r3 != 0) goto L_0x0030
            android.widget.EditText r3 = r5.o0000OO0
            if (r3 == 0) goto L_0x0031
            boolean r3 = r3.isHovered()
            if (r3 == 0) goto L_0x0031
        L_0x0030:
            r1 = r2
        L_0x0031:
            boolean r3 = r5.isEnabled()
            if (r3 != 0) goto L_0x003c
            int r3 = r5.disabledColor
            r5.boxStrokeColor = r3
            goto L_0x007c
        L_0x003c:
            oOOO0O0O.o0oOoOoo.OooO0oo r3 = r5.indicatorViewController
            boolean r3 = r3.OyIbF7L6XB()
            if (r3 == 0) goto L_0x0053
            android.content.res.ColorStateList r3 = r5.strokeErrorColor
            if (r3 == 0) goto L_0x004c
            r5.OooOo0o(r0, r1)
            goto L_0x007c
        L_0x004c:
            int r3 = r5.getErrorCurrentTextColors()
            r5.boxStrokeColor = r3
            goto L_0x007c
        L_0x0053:
            boolean r3 = r5.counterOverflowed
            if (r3 == 0) goto L_0x006a
            android.widget.TextView r3 = r5.counterView
            if (r3 == 0) goto L_0x006a
            android.content.res.ColorStateList r4 = r5.strokeErrorColor
            if (r4 == 0) goto L_0x0063
            r5.OooOo0o(r0, r1)
            goto L_0x007c
        L_0x0063:
            int r3 = r3.getCurrentTextColor()
            r5.boxStrokeColor = r3
            goto L_0x007c
        L_0x006a:
            if (r0 == 0) goto L_0x0071
            int r3 = r5.focusedStrokeColor
            r5.boxStrokeColor = r3
            goto L_0x007c
        L_0x0071:
            if (r1 == 0) goto L_0x0078
            int r3 = r5.hoveredStrokeColor
            r5.boxStrokeColor = r3
            goto L_0x007c
        L_0x0078:
            int r3 = r5.defaultStrokeColor
            r5.boxStrokeColor = r3
        L_0x007c:
            int r3 = android.os.Build.VERSION.SDK_INT
            r4 = 29
            if (r3 < r4) goto L_0x0085
            r5.OooOOOo()
        L_0x0085:
            oOOO0O0O.o0oOoOoo.OooO0Oo r3 = r5.endLayout
            r3.OooOOo()
            oOOO0O0O.o0oOoOoo.OooOO0o r3 = r5.startLayout
            r3.OooO00o()
            int r3 = r5.boxBackgroundMode
            r4 = 2
            if (r3 != r4) goto L_0x00c6
            int r3 = r5.boxStrokeWidthPx
            if (r0 == 0) goto L_0x00a3
            boolean r4 = r5.isEnabled()
            if (r4 == 0) goto L_0x00a3
            int r4 = r5.boxStrokeWidthFocusedPx
            r5.boxStrokeWidthPx = r4
            goto L_0x00a7
        L_0x00a3:
            int r4 = r5.boxStrokeWidthDefaultPx
            r5.boxStrokeWidthPx = r4
        L_0x00a7:
            int r4 = r5.boxStrokeWidthPx
            if (r4 == r3) goto L_0x00c6
            boolean r3 = r5.OooO0O0()
            if (r3 == 0) goto L_0x00c6
            boolean r3 = r5.hintExpanded
            if (r3 != 0) goto L_0x00c6
            boolean r3 = r5.OooO0O0()
            if (r3 == 0) goto L_0x00c3
            oOOO0O0O.o0OoOooO.SJowARcXwM r3 = r5.boxBackground
            oOOO0O0O.o0oOoOoo.R7N8DF4OVS r3 = (oOOO0O0O.o0oOoOoo.C5643R7N8DF4OVS) r3
            r4 = 0
            r3.Oooo000(r4, r4, r4, r4)
        L_0x00c3:
            r5.OooOO0()
        L_0x00c6:
            int r3 = r5.boxBackgroundMode
            if (r3 != r2) goto L_0x00e9
            boolean r2 = r5.isEnabled()
            if (r2 != 0) goto L_0x00d5
            int r0 = r5.disabledFilledBackgroundColor
            r5.boxBackgroundColor = r0
            goto L_0x00e9
        L_0x00d5:
            if (r1 == 0) goto L_0x00de
            if (r0 != 0) goto L_0x00de
            int r0 = r5.hoveredFilledBackgroundColor
            r5.boxBackgroundColor = r0
            goto L_0x00e9
        L_0x00de:
            if (r0 == 0) goto L_0x00e5
            int r0 = r5.focusedFilledBackgroundColor
            r5.boxBackgroundColor = r0
            goto L_0x00e9
        L_0x00e5:
            int r0 = r5.defaultFilledBackgroundColor
            r5.boxBackgroundColor = r0
        L_0x00e9:
            r5.SJowARcXwM()
        L_0x00ec:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.OooOo():void");
    }

    public final void OooOo0(boolean z, boolean z2) {
        ColorStateList colorStateList;
        TextView textView;
        boolean isEnabled = isEnabled();
        EditText editText = this.o0000OO0;
        boolean z3 = editText != null && !TextUtils.isEmpty(editText.getText());
        EditText editText2 = this.o0000OO0;
        boolean z4 = editText2 != null && editText2.hasFocus();
        ColorStateList colorStateList2 = this.defaultHintTextColor;
        Wja3o2vx62 wja3o2vx62 = this.o0000OOo;
        if (colorStateList2 != null) {
            wja3o2vx62.OooO0oO(colorStateList2);
        }
        if (!isEnabled) {
            ColorStateList colorStateList3 = this.defaultHintTextColor;
            wja3o2vx62.OooO0oO(ColorStateList.valueOf(colorStateList3 != null ? colorStateList3.getColorForState(new int[]{-16842910}, this.disabledColor) : this.disabledColor));
        } else if (this.indicatorViewController.OyIbF7L6XB()) {
            wja3o2vx62.OooO0oO(this.indicatorViewController.OooO0o());
        } else if (this.counterOverflowed && (textView = this.counterView) != null) {
            wja3o2vx62.OooO0oO(textView.getTextColors());
        } else if (z4 && (colorStateList = this.focusedTextColor) != null) {
            wja3o2vx62.OooOO0(colorStateList);
        }
        Editable editable = null;
        if (z3 || !this.expandedHintEnabled || (isEnabled() && z4)) {
            if (z2 || this.hintExpanded) {
                ValueAnimator valueAnimator = this.animator;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    this.animator.cancel();
                }
                if (!z || !this.hintAnimationEnabled) {
                    wja3o2vx62.OooOOo0(1.0f);
                } else {
                    cWbN6pumKk(1.0f);
                }
                this.hintExpanded = false;
                if (OooO0O0()) {
                    OooOO0();
                }
                EditText editText3 = this.o0000OO0;
                if (editText3 != null) {
                    editable = editText3.getText();
                }
                OooOo0O(editable);
                this.startLayout.OyIbF7L6XB(false);
                this.endLayout.OooOOo0(false);
            }
        } else if (z2 || !this.hintExpanded) {
            ValueAnimator valueAnimator2 = this.animator;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.animator.cancel();
            }
            if (!z || !this.hintAnimationEnabled) {
                wja3o2vx62.OooOOo0(0.0f);
            } else {
                cWbN6pumKk(0.0f);
            }
            if (OooO0O0() && (!((C5643R7N8DF4OVS) this.boxBackground).o0000OO.cutoutBounds.isEmpty()) && OooO0O0()) {
                ((C5643R7N8DF4OVS) this.boxBackground).Oooo000(0.0f, 0.0f, 0.0f, 0.0f);
            }
            this.hintExpanded = true;
            TextView textView2 = this.placeholderTextView;
            if (textView2 != null && this.placeholderEnabled) {
                textView2.setText((CharSequence) null);
                C2673OooOOo0.HISPj7KHQ7(this.inputFrame, this.placeholderFadeOut);
                this.placeholderTextView.setVisibility(4);
            }
            this.startLayout.OyIbF7L6XB(true);
            this.endLayout.OooOOo0(true);
        }
    }

    public final void OooOo00() {
        if (this.boxBackgroundMode != 1) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.inputFrame.getLayoutParams();
            int OyIbF7L6XB = OyIbF7L6XB();
            if (OyIbF7L6XB != layoutParams.topMargin) {
                layoutParams.topMargin = OyIbF7L6XB;
                this.inputFrame.requestLayout();
            }
        }
    }

    public final void OooOo0O(Editable editable) {
        ((C4776OooO00o) this.lengthCounter).getClass();
        if ((editable != null ? editable.length() : 0) != 0 || this.hintExpanded) {
            TextView textView = this.placeholderTextView;
            if (textView != null && this.placeholderEnabled) {
                textView.setText((CharSequence) null);
                C2673OooOOo0.HISPj7KHQ7(this.inputFrame, this.placeholderFadeOut);
                this.placeholderTextView.setVisibility(4);
            }
        } else if (this.placeholderTextView != null && this.placeholderEnabled && !TextUtils.isEmpty(this.placeholderText)) {
            this.placeholderTextView.setText(this.placeholderText);
            C2673OooOOo0.HISPj7KHQ7(this.inputFrame, this.placeholderFadeIn);
            this.placeholderTextView.setVisibility(0);
            this.placeholderTextView.bringToFront();
            announceForAccessibility(this.placeholderText);
        }
    }

    public final void OooOo0o(boolean z, boolean z2) {
        int defaultColor = this.strokeErrorColor.getDefaultColor();
        int colorForState = this.strokeErrorColor.getColorForState(new int[]{16843623, 16842910}, defaultColor);
        int colorForState2 = this.strokeErrorColor.getColorForState(new int[]{16843518, 16842910}, defaultColor);
        if (z) {
            this.boxStrokeColor = colorForState2;
        } else if (z2) {
            this.boxStrokeColor = colorForState;
        } else {
            this.boxStrokeColor = defaultColor;
        }
    }

    public final int OyIbF7L6XB() {
        float SJowARcXwM;
        if (!this.hintEnabled) {
            return 0;
        }
        int i = this.boxBackgroundMode;
        Wja3o2vx62 wja3o2vx62 = this.o0000OOo;
        if (i == 0) {
            SJowARcXwM = wja3o2vx62.SJowARcXwM();
        } else if (i != 2) {
            return 0;
        } else {
            SJowARcXwM = wja3o2vx62.SJowARcXwM() / 2.0f;
        }
        return (int) SJowARcXwM;
    }

    public final void R7N8DF4OVS(C5627OooO0O0 oooO0O0) {
        this.editTextAttachedListeners.add(oooO0O0);
        if (this.o0000OO0 != null) {
            oooO0O0.HISPj7KHQ7(this);
        }
    }

    public final void SJowARcXwM() {
        int i;
        int i2;
        C5165SJowARcXwM sJowARcXwM = this.boxBackground;
        if (sJowARcXwM != null) {
            C5148OooO0OO OooOO0O = sJowARcXwM.OooOO0O();
            C5148OooO0OO oooO0OO = this.shapeAppearanceModel;
            if (OooOO0O != oooO0OO) {
                this.boxBackground.setShapeAppearanceModel(oooO0OO);
            }
            if (this.boxBackgroundMode == 2 && (i = this.boxStrokeWidthPx) > -1 && (i2 = this.boxStrokeColor) != 0) {
                C5165SJowARcXwM sJowARcXwM2 = this.boxBackground;
                sJowARcXwM2.OooOoo0((float) i);
                sJowARcXwM2.OooOoOO(ColorStateList.valueOf(i2));
            }
            int i3 = this.boxBackgroundColor;
            if (this.boxBackgroundMode == 1) {
                i3 = oOOO0O0O.o000Oo00.Wja3o2vx62.eyd3OXAZgV(this.boxBackgroundColor, C5032HISPj7KHQ7.eyd3OXAZgV(getContext(), R.attr.colorSurface, 0));
            }
            this.boxBackgroundColor = i3;
            this.boxBackground.OooOo0(ColorStateList.valueOf(i3));
            C5165SJowARcXwM sJowARcXwM3 = this.boxUnderlineDefault;
            if (!(sJowARcXwM3 == null || this.boxUnderlineFocused == null)) {
                if (this.boxStrokeWidthPx > -1 && this.boxStrokeColor != 0) {
                    sJowARcXwM3.OooOo0(this.o0000OO0.isFocused() ? ColorStateList.valueOf(this.defaultStrokeColor) : ColorStateList.valueOf(this.boxStrokeColor));
                    this.boxUnderlineFocused.OooOo0(ColorStateList.valueOf(this.boxStrokeColor));
                }
                invalidate();
            }
            OooOOoo();
        }
    }

    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (view instanceof EditText) {
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
            layoutParams2.gravity = (layoutParams2.gravity & -113) | 16;
            this.inputFrame.addView(view, layoutParams2);
            this.inputFrame.setLayoutParams(layoutParams);
            OooOo00();
            setEditText((EditText) view);
            return;
        }
        super.addView(view, i, layoutParams);
    }

    public final void cWbN6pumKk(float f) {
        Wja3o2vx62 wja3o2vx62 = this.o0000OOo;
        if (wja3o2vx62.OooO0OO() != f) {
            if (this.animator == null) {
                ValueAnimator valueAnimator = new ValueAnimator();
                this.animator = valueAnimator;
                valueAnimator.setInterpolator(C5654OooO0O0.DxDJysLV5r(getContext(), R.attr.motionEasingEmphasizedInterpolator, C5010HISPj7KHQ7.Wja3o2vx62));
                this.animator.setDuration((long) C5654OooO0O0.eyd3OXAZgV(getContext(), R.attr.motionDurationMedium4, LABEL_SCALE_ANIMATION_DURATION));
                this.animator.addUpdateListener(new C2397OooOo(this, 4));
            }
            this.animator.setFloatValues(new float[]{wja3o2vx62.OooO0OO(), f});
            this.animator.start();
        }
    }

    public final void dispatchProvideAutofillStructure(ViewStructure viewStructure, int i) {
        EditText editText = this.o0000OO0;
        if (editText == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i);
            return;
        }
        if (this.originalHint != null) {
            boolean z = this.isProvidingHint;
            this.isProvidingHint = false;
            CharSequence hint2 = editText.getHint();
            this.o0000OO0.setHint(this.originalHint);
            try {
                super.dispatchProvideAutofillStructure(viewStructure, i);
            } finally {
                this.o0000OO0.setHint(hint2);
                this.isProvidingHint = z;
            }
        } else {
            viewStructure.setAutofillId(getAutofillId());
            onProvideAutofillStructure(viewStructure, i);
            onProvideAutofillVirtualStructure(viewStructure, i);
            viewStructure.setChildCount(this.inputFrame.getChildCount());
            for (int i2 = 0; i2 < this.inputFrame.getChildCount(); i2++) {
                View childAt = this.inputFrame.getChildAt(i2);
                ViewStructure newChild = viewStructure.newChild(i2);
                childAt.dispatchProvideAutofillStructure(newChild, i);
                if (childAt == this.o0000OO0) {
                    newChild.setHint(getHint());
                }
            }
        }
    }

    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        this.restoringSavedState = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.restoringSavedState = false;
    }

    public final void draw(Canvas canvas) {
        C5165SJowARcXwM sJowARcXwM;
        super.draw(canvas);
        boolean z = this.hintEnabled;
        Wja3o2vx62 wja3o2vx62 = this.o0000OOo;
        if (z) {
            wja3o2vx62.BsUTWEAMAI(canvas);
        }
        if (this.boxUnderlineFocused != null && (sJowARcXwM = this.boxUnderlineDefault) != null) {
            sJowARcXwM.draw(canvas);
            if (this.o0000OO0.isFocused()) {
                Rect bounds = this.boxUnderlineFocused.getBounds();
                Rect bounds2 = this.boxUnderlineDefault.getBounds();
                float OooO0OO = wja3o2vx62.OooO0OO();
                int centerX = bounds2.centerX();
                bounds.left = C5010HISPj7KHQ7.eyd3OXAZgV(OooO0OO, centerX, bounds2.left);
                bounds.right = C5010HISPj7KHQ7.eyd3OXAZgV(OooO0OO, centerX, bounds2.right);
                this.boxUnderlineFocused.draw(canvas);
            }
        }
    }

    public final void drawableStateChanged() {
        if (!this.inDrawableStateChanged) {
            boolean z = true;
            this.inDrawableStateChanged = true;
            super.drawableStateChanged();
            int[] drawableState = getDrawableState();
            Wja3o2vx62 wja3o2vx62 = this.o0000OOo;
            boolean OooOo00 = wja3o2vx62 != null ? wja3o2vx62.OooOo00(drawableState) : false;
            if (this.o0000OO0 != null) {
                int i = C1550OoooOo0.HISPj7KHQ7;
                if (!isLaidOut() || !isEnabled()) {
                    z = false;
                }
                OooOo0(z, false);
            }
            OooOOo();
            OooOo();
            if (OooOo00) {
                invalidate();
            }
            this.inDrawableStateChanged = false;
        }
    }

    public int getBaseline() {
        EditText editText = this.o0000OO0;
        if (editText == null) {
            return super.getBaseline();
        }
        return OyIbF7L6XB() + getPaddingTop() + editText.getBaseline();
    }

    @NonNull
    public C5165SJowARcXwM getBoxBackground() {
        int i = this.boxBackgroundMode;
        if (i == 1 || i == 2) {
            return this.boxBackground;
        }
        throw new IllegalStateException();
    }

    public int getBoxBackgroundColor() {
        return this.boxBackgroundColor;
    }

    public int getBoxBackgroundMode() {
        return this.boxBackgroundMode;
    }

    public int getBoxCollapsedPaddingTop() {
        return this.boxCollapsedPaddingTopPx;
    }

    public float getBoxCornerRadiusBottomEnd() {
        return C8252OooO0OO.OooOOo(this) ? this.shapeAppearanceModel.SJowARcXwM.HISPj7KHQ7(this.tmpRectF) : this.shapeAppearanceModel.cWbN6pumKk.HISPj7KHQ7(this.tmpRectF);
    }

    public float getBoxCornerRadiusBottomStart() {
        return C8252OooO0OO.OooOOo(this) ? this.shapeAppearanceModel.cWbN6pumKk.HISPj7KHQ7(this.tmpRectF) : this.shapeAppearanceModel.SJowARcXwM.HISPj7KHQ7(this.tmpRectF);
    }

    public float getBoxCornerRadiusTopEnd() {
        return C8252OooO0OO.OooOOo(this) ? this.shapeAppearanceModel.BsUTWEAMAI.HISPj7KHQ7(this.tmpRectF) : this.shapeAppearanceModel.R7N8DF4OVS.HISPj7KHQ7(this.tmpRectF);
    }

    public float getBoxCornerRadiusTopStart() {
        return C8252OooO0OO.OooOOo(this) ? this.shapeAppearanceModel.R7N8DF4OVS.HISPj7KHQ7(this.tmpRectF) : this.shapeAppearanceModel.BsUTWEAMAI.HISPj7KHQ7(this.tmpRectF);
    }

    public int getBoxStrokeColor() {
        return this.focusedStrokeColor;
    }

    @Nullable
    public ColorStateList getBoxStrokeErrorColor() {
        return this.strokeErrorColor;
    }

    public int getBoxStrokeWidth() {
        return this.boxStrokeWidthDefaultPx;
    }

    public int getBoxStrokeWidthFocused() {
        return this.boxStrokeWidthFocusedPx;
    }

    public int getCounterMaxLength() {
        return this.counterMaxLength;
    }

    @Nullable
    public CharSequence getCounterOverflowDescription() {
        TextView textView;
        if (!this.o0000OO || !this.counterOverflowed || (textView = this.counterView) == null) {
            return null;
        }
        return textView.getContentDescription();
    }

    @Nullable
    public ColorStateList getCounterOverflowTextColor() {
        return this.counterOverflowTextColor;
    }

    @Nullable
    public ColorStateList getCounterTextColor() {
        return this.counterTextColor;
    }

    @Nullable
    public ColorStateList getCursorColor() {
        return this.cursorColor;
    }

    @Nullable
    public ColorStateList getCursorErrorColor() {
        return this.cursorErrorColor;
    }

    @Nullable
    public ColorStateList getDefaultHintTextColor() {
        return this.defaultHintTextColor;
    }

    @Nullable
    public EditText getEditText() {
        return this.o0000OO0;
    }

    @Nullable
    public CharSequence getEndIconContentDescription() {
        return this.endLayout.SJowARcXwM();
    }

    @Nullable
    public Drawable getEndIconDrawable() {
        return this.endLayout.OooO00o();
    }

    public int getEndIconMinSize() {
        return this.endLayout.OooO0O0();
    }

    public int getEndIconMode() {
        return this.endLayout.OooO0OO();
    }

    @NonNull
    public ImageView.ScaleType getEndIconScaleType() {
        return this.endLayout.OooO0Oo();
    }

    @NonNull
    public CheckableImageButton getEndIconView() {
        return this.endLayout.OooO0o0();
    }

    @Nullable
    public CharSequence getError() {
        if (this.indicatorViewController.OooOO0O()) {
            return this.indicatorViewController.OooO0Oo();
        }
        return null;
    }

    public int getErrorAccessibilityLiveRegion() {
        return this.indicatorViewController.OooO0O0();
    }

    @Nullable
    public CharSequence getErrorContentDescription() {
        return this.indicatorViewController.OooO0OO();
    }

    public int getErrorCurrentTextColors() {
        return this.indicatorViewController.OooO0o0();
    }

    @Nullable
    public Drawable getErrorIconDrawable() {
        return this.endLayout.OooO0o();
    }

    @Nullable
    public CharSequence getHelperText() {
        if (this.indicatorViewController.OooOO0o()) {
            return this.indicatorViewController.OooO0oO();
        }
        return null;
    }

    public int getHelperTextCurrentTextColor() {
        return this.indicatorViewController.OooO();
    }

    @Nullable
    public CharSequence getHint() {
        if (this.hintEnabled) {
            return this.hint;
        }
        return null;
    }

    public final float getHintCollapsedTextHeight() {
        return this.o0000OOo.SJowARcXwM();
    }

    public final int getHintCurrentCollapsedTextColor() {
        return this.o0000OOo.OyIbF7L6XB();
    }

    @Nullable
    public ColorStateList getHintTextColor() {
        return this.focusedTextColor;
    }

    @NonNull
    public C5640OooOOOo getLengthCounter() {
        return this.lengthCounter;
    }

    public int getMaxEms() {
        return this.maxEms;
    }

    public int getMaxWidth() {
        return this.maxWidth;
    }

    public int getMinEms() {
        return this.minEms;
    }

    public int getMinWidth() {
        return this.minWidth;
    }

    @Deprecated
    @Nullable
    public CharSequence getPasswordVisibilityToggleContentDescription() {
        return this.endLayout.OooO0oO();
    }

    @Deprecated
    @Nullable
    public Drawable getPasswordVisibilityToggleDrawable() {
        return this.endLayout.OooO0oo();
    }

    @Nullable
    public CharSequence getPlaceholderText() {
        if (this.placeholderEnabled) {
            return this.placeholderText;
        }
        return null;
    }

    public int getPlaceholderTextAppearance() {
        return this.placeholderTextAppearance;
    }

    @Nullable
    public ColorStateList getPlaceholderTextColor() {
        return this.placeholderTextColor;
    }

    @Nullable
    public CharSequence getPrefixText() {
        return this.startLayout.HISPj7KHQ7();
    }

    @Nullable
    public ColorStateList getPrefixTextColor() {
        return this.startLayout.Wja3o2vx62();
    }

    @NonNull
    public TextView getPrefixTextView() {
        return this.startLayout.DxDJysLV5r();
    }

    @NonNull
    public C5148OooO0OO getShapeAppearanceModel() {
        return this.shapeAppearanceModel;
    }

    @Nullable
    public CharSequence getStartIconContentDescription() {
        return this.startLayout.BsUTWEAMAI();
    }

    @Nullable
    public Drawable getStartIconDrawable() {
        return this.startLayout.R7N8DF4OVS();
    }

    public int getStartIconMinSize() {
        return this.startLayout.cWbN6pumKk();
    }

    @NonNull
    public ImageView.ScaleType getStartIconScaleType() {
        return this.startLayout.SJowARcXwM();
    }

    @Nullable
    public CharSequence getSuffixText() {
        return this.endLayout.OooO();
    }

    @Nullable
    public ColorStateList getSuffixTextColor() {
        return this.endLayout.OooOO0();
    }

    @NonNull
    public TextView getSuffixTextView() {
        return this.endLayout.OooOO0o();
    }

    @Nullable
    public Typeface getTypeface() {
        return this.typeface;
    }

    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.o0000OOo.OooO0o0(configuration);
    }

    public final void onGlobalLayout() {
        int max;
        this.endLayout.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        boolean z = false;
        this.globalLayoutListenerAdded = false;
        if (this.o0000OO0 != null && this.o0000OO0.getMeasuredHeight() < (max = Math.max(this.endLayout.getMeasuredHeight(), this.startLayout.getMeasuredHeight()))) {
            this.o0000OO0.setMinimumHeight(max);
            z = true;
        }
        boolean OooOOo0 = OooOOo0();
        if (z || OooOOo0) {
            this.o0000OO0.post(new C4299cWbN6pumKk(this, 18));
        }
    }

    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        EditText editText = this.o0000OO0;
        if (editText != null) {
            Rect rect = this.tmpRect;
            C5101HISPj7KHQ7.HISPj7KHQ7(this, editText, rect);
            C5165SJowARcXwM sJowARcXwM = this.boxUnderlineDefault;
            if (sJowARcXwM != null) {
                int i5 = rect.bottom;
                sJowARcXwM.setBounds(rect.left, i5 - this.boxStrokeWidthDefaultPx, rect.right, i5);
            }
            C5165SJowARcXwM sJowARcXwM2 = this.boxUnderlineFocused;
            if (sJowARcXwM2 != null) {
                int i6 = rect.bottom;
                sJowARcXwM2.setBounds(rect.left, i6 - this.boxStrokeWidthFocusedPx, rect.right, i6);
            }
            if (this.hintEnabled) {
                float textSize = this.o0000OO0.getTextSize();
                Wja3o2vx62 wja3o2vx62 = this.o0000OOo;
                wja3o2vx62.OooOOOo(textSize);
                int gravity = this.o0000OO0.getGravity();
                wja3o2vx62.OooOO0O((gravity & -113) | 48);
                wja3o2vx62.OooOOOO(gravity);
                if (this.o0000OO0 != null) {
                    Rect rect2 = this.tmpBoundsRect;
                    boolean OooOOo = C8252OooO0OO.OooOOo(this);
                    rect2.bottom = rect.bottom;
                    int i7 = this.boxBackgroundMode;
                    if (i7 == 1) {
                        rect2.left = OooO0Oo(rect.left, OooOOo);
                        rect2.top = rect.top + this.boxCollapsedPaddingTopPx;
                        rect2.right = OooO0o0(rect.right, OooOOo);
                    } else if (i7 != 2) {
                        rect2.left = OooO0Oo(rect.left, OooOOo);
                        rect2.top = getPaddingTop();
                        rect2.right = OooO0o0(rect.right, OooOOo);
                    } else {
                        rect2.left = this.o0000OO0.getPaddingLeft() + rect.left;
                        rect2.top = rect.top - OyIbF7L6XB();
                        rect2.right = rect.right - this.o0000OO0.getPaddingRight();
                    }
                    wja3o2vx62.OooO0oo(rect2);
                    if (this.o0000OO0 != null) {
                        Rect rect3 = this.tmpBoundsRect;
                        float OooO0O0 = wja3o2vx62.OooO0O0();
                        rect3.left = this.o0000OO0.getCompoundPaddingLeft() + rect.left;
                        rect3.top = (this.boxBackgroundMode != 1 || this.o0000OO0.getMinLines() > 1) ? rect.top + this.o0000OO0.getCompoundPaddingTop() : (int) (((float) rect.centerY()) - (OooO0O0 / 2.0f));
                        rect3.right = rect.right - this.o0000OO0.getCompoundPaddingRight();
                        rect3.bottom = (this.boxBackgroundMode != 1 || this.o0000OO0.getMinLines() > 1) ? rect.bottom - this.o0000OO0.getCompoundPaddingBottom() : (int) (((float) rect3.top) + OooO0O0);
                        wja3o2vx62.OooOOO0(rect3);
                        wja3o2vx62.OooO0o(false);
                        if (OooO0O0() && !this.hintExpanded) {
                            OooOO0();
                            return;
                        }
                        return;
                    }
                    throw new IllegalStateException();
                }
                throw new IllegalStateException();
            }
        }
    }

    public final void onMeasure(int i, int i2) {
        EditText editText;
        super.onMeasure(i, i2);
        if (!this.globalLayoutListenerAdded) {
            this.endLayout.getViewTreeObserver().addOnGlobalLayoutListener(this);
            this.globalLayoutListenerAdded = true;
        }
        if (!(this.placeholderTextView == null || (editText = this.o0000OO0) == null)) {
            this.placeholderTextView.setGravity(editText.getGravity());
            this.placeholderTextView.setPadding(this.o0000OO0.getCompoundPaddingLeft(), this.o0000OO0.getCompoundPaddingTop(), this.o0000OO0.getCompoundPaddingRight(), this.o0000OO0.getCompoundPaddingBottom());
        }
        this.endLayout.OoooOOo();
    }

    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.HISPj7KHQ7());
        setError(savedState.o0000OO);
        if (savedState.o0000OOO) {
            post(new oOOO0O0O.o0OOO0O0.Wja3o2vx62(this, 5));
        }
        requestLayout();
    }

    public final void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
        boolean z = true;
        if (i != 1) {
            z = false;
        }
        if (z != this.areCornerRadiiRtl) {
            float HISPj7KHQ7 = this.shapeAppearanceModel.BsUTWEAMAI.HISPj7KHQ7(this.tmpRectF);
            float HISPj7KHQ72 = this.shapeAppearanceModel.R7N8DF4OVS.HISPj7KHQ7(this.tmpRectF);
            float HISPj7KHQ73 = this.shapeAppearanceModel.SJowARcXwM.HISPj7KHQ7(this.tmpRectF);
            float HISPj7KHQ74 = this.shapeAppearanceModel.cWbN6pumKk.HISPj7KHQ7(this.tmpRectF);
            C5148OooO0OO oooO0OO = this.shapeAppearanceModel;
            C5143DxDJysLV5r dxDJysLV5r = oooO0OO.HISPj7KHQ7;
            C5143DxDJysLV5r dxDJysLV5r2 = oooO0OO.Wja3o2vx62;
            C5143DxDJysLV5r dxDJysLV5r3 = oooO0OO.DxDJysLV5r;
            C5143DxDJysLV5r dxDJysLV5r4 = oooO0OO.eyd3OXAZgV;
            C5147OooO0O0 oooO0O0 = new C5147OooO0O0();
            oooO0O0.OooO0o0(dxDJysLV5r2);
            oooO0O0.OooO(dxDJysLV5r);
            oooO0O0.R7N8DF4OVS(dxDJysLV5r4);
            oooO0O0.OooO00o(dxDJysLV5r3);
            oooO0O0.OooO0o(HISPj7KHQ72);
            oooO0O0.OooOO0(HISPj7KHQ7);
            oooO0O0.cWbN6pumKk(HISPj7KHQ74);
            oooO0O0.OooO0O0(HISPj7KHQ73);
            C5148OooO0OO HISPj7KHQ75 = oooO0O0.HISPj7KHQ7();
            this.areCornerRadiiRtl = z;
            setShapeAppearanceModel(HISPj7KHQ75);
        }
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [com.google.android.material.textfield.TextInputLayout$SavedState, android.os.Parcelable, androidx.customview.view.AbsSavedState] */
    public final Parcelable onSaveInstanceState() {
        ? absSavedState = new AbsSavedState(super.onSaveInstanceState());
        if (this.indicatorViewController.OyIbF7L6XB()) {
            absSavedState.o0000OO = getError();
        }
        absSavedState.o0000OOO = this.endLayout.OooOOO();
        return absSavedState;
    }

    public void setBoxBackgroundColor(int i) {
        if (this.boxBackgroundColor != i) {
            this.boxBackgroundColor = i;
            this.defaultFilledBackgroundColor = i;
            this.focusedFilledBackgroundColor = i;
            this.hoveredFilledBackgroundColor = i;
            SJowARcXwM();
        }
    }

    public void setBoxBackgroundColorResource(int i) {
        setBoxBackgroundColor(oOOO0O0O.o000OOo0.Wja3o2vx62.getColor(getContext(), i));
    }

    public void setBoxBackgroundColorStateList(@NonNull ColorStateList colorStateList) {
        int defaultColor = colorStateList.getDefaultColor();
        this.defaultFilledBackgroundColor = defaultColor;
        this.boxBackgroundColor = defaultColor;
        this.disabledFilledBackgroundColor = colorStateList.getColorForState(new int[]{-16842910}, -1);
        this.focusedFilledBackgroundColor = colorStateList.getColorForState(new int[]{16842908, 16842910}, -1);
        this.hoveredFilledBackgroundColor = colorStateList.getColorForState(new int[]{16843623, 16842910}, -1);
        SJowARcXwM();
    }

    public void setBoxBackgroundMode(int i) {
        if (i != this.boxBackgroundMode) {
            this.boxBackgroundMode = i;
            if (this.o0000OO0 != null) {
                OooO();
            }
        }
    }

    public void setBoxCollapsedPaddingTop(int i) {
        this.boxCollapsedPaddingTopPx = i;
    }

    public void setBoxCornerFamily(int i) {
        C5148OooO0OO oooO0OO = this.shapeAppearanceModel;
        oooO0OO.getClass();
        C5147OooO0O0 oooO0O0 = new C5147OooO0O0(oooO0OO);
        oooO0O0.OooO0Oo(i, this.shapeAppearanceModel.BsUTWEAMAI);
        oooO0O0.OooO0oo(i, this.shapeAppearanceModel.R7N8DF4OVS);
        oooO0O0.BsUTWEAMAI(i, this.shapeAppearanceModel.SJowARcXwM);
        oooO0O0.OyIbF7L6XB(i, this.shapeAppearanceModel.cWbN6pumKk);
        this.shapeAppearanceModel = oooO0O0.HISPj7KHQ7();
        SJowARcXwM();
    }

    public void setBoxStrokeColor(int i) {
        if (this.focusedStrokeColor != i) {
            this.focusedStrokeColor = i;
            OooOo();
        }
    }

    public void setBoxStrokeColorStateList(@NonNull ColorStateList colorStateList) {
        if (colorStateList.isStateful()) {
            this.defaultStrokeColor = colorStateList.getDefaultColor();
            this.disabledColor = colorStateList.getColorForState(new int[]{-16842910}, -1);
            this.hoveredStrokeColor = colorStateList.getColorForState(new int[]{16843623, 16842910}, -1);
            this.focusedStrokeColor = colorStateList.getColorForState(new int[]{16842908, 16842910}, -1);
        } else if (this.focusedStrokeColor != colorStateList.getDefaultColor()) {
            this.focusedStrokeColor = colorStateList.getDefaultColor();
        }
        OooOo();
    }

    public void setBoxStrokeErrorColor(@Nullable ColorStateList colorStateList) {
        if (this.strokeErrorColor != colorStateList) {
            this.strokeErrorColor = colorStateList;
            OooOo();
        }
    }

    public void setBoxStrokeWidth(int i) {
        this.boxStrokeWidthDefaultPx = i;
        OooOo();
    }

    public void setBoxStrokeWidthFocused(int i) {
        this.boxStrokeWidthFocusedPx = i;
        OooOo();
    }

    public void setBoxStrokeWidthFocusedResource(int i) {
        setBoxStrokeWidthFocused(getResources().getDimensionPixelSize(i));
    }

    public void setBoxStrokeWidthResource(int i) {
        setBoxStrokeWidth(getResources().getDimensionPixelSize(i));
    }

    public void setCounterEnabled(boolean z) {
        if (this.o0000OO != z) {
            Editable editable = null;
            if (z) {
                AppCompatTextView appCompatTextView = new AppCompatTextView(getContext(), (AttributeSet) null);
                this.counterView = appCompatTextView;
                appCompatTextView.setId(R.id.textinput_counter);
                Typeface typeface2 = this.typeface;
                if (typeface2 != null) {
                    this.counterView.setTypeface(typeface2);
                }
                this.counterView.setMaxLines(1);
                this.indicatorViewController.BsUTWEAMAI(this.counterView, 2);
                ((ViewGroup.MarginLayoutParams) this.counterView.getLayoutParams()).setMarginStart(getResources().getDimensionPixelOffset(R.dimen.mtrl_textinput_counter_margin_start));
                OooOOOO();
                if (this.counterView != null) {
                    EditText editText = this.o0000OO0;
                    if (editText != null) {
                        editable = editText.getText();
                    }
                    OooOOO(editable);
                }
            } else {
                this.indicatorViewController.OooOOO0(this.counterView, 2);
                this.counterView = null;
            }
            this.o0000OO = z;
        }
    }

    public void setCounterMaxLength(int i) {
        if (this.counterMaxLength != i) {
            if (i > 0) {
                this.counterMaxLength = i;
            } else {
                this.counterMaxLength = -1;
            }
            if (this.o0000OO && this.counterView != null) {
                EditText editText = this.o0000OO0;
                OooOOO(editText == null ? null : editText.getText());
            }
        }
    }

    public void setCounterOverflowTextAppearance(int i) {
        if (this.counterOverflowTextAppearance != i) {
            this.counterOverflowTextAppearance = i;
            OooOOOO();
        }
    }

    public void setCounterOverflowTextColor(@Nullable ColorStateList colorStateList) {
        if (this.counterOverflowTextColor != colorStateList) {
            this.counterOverflowTextColor = colorStateList;
            OooOOOO();
        }
    }

    public void setCounterTextAppearance(int i) {
        if (this.counterTextAppearance != i) {
            this.counterTextAppearance = i;
            OooOOOO();
        }
    }

    public void setCounterTextColor(@Nullable ColorStateList colorStateList) {
        if (this.counterTextColor != colorStateList) {
            this.counterTextColor = colorStateList;
            OooOOOO();
        }
    }

    public void setCursorColor(@Nullable ColorStateList colorStateList) {
        if (this.cursorColor != colorStateList) {
            this.cursorColor = colorStateList;
            OooOOOo();
        }
    }

    public void setCursorErrorColor(@Nullable ColorStateList colorStateList) {
        if (this.cursorErrorColor != colorStateList) {
            this.cursorErrorColor = colorStateList;
            if (this.indicatorViewController.OyIbF7L6XB() || (this.counterView != null && this.counterOverflowed)) {
                OooOOOo();
            }
        }
    }

    public void setDefaultHintTextColor(@Nullable ColorStateList colorStateList) {
        this.defaultHintTextColor = colorStateList;
        this.focusedTextColor = colorStateList;
        if (this.o0000OO0 != null) {
            OooOo0(false, false);
        }
    }

    public void setEnabled(boolean z) {
        OooOO0O(this, z);
        super.setEnabled(z);
    }

    public void setEndIconActivated(boolean z) {
        this.endLayout.OooOo0O(z);
    }

    public void setEndIconCheckable(boolean z) {
        this.endLayout.OooOo0o(z);
    }

    public void setEndIconContentDescription(int i) {
        C5629OooO0Oo oooO0Oo = this.endLayout;
        oooO0Oo.OooOo(i != 0 ? oooO0Oo.getResources().getText(i) : null);
    }

    public void setEndIconDrawable(int i) {
        C5629OooO0Oo oooO0Oo = this.endLayout;
        oooO0Oo.OooOoO0(i != 0 ? oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.OooOoo0(oooO0Oo.getContext(), i) : null);
    }

    public void setEndIconMinSize(int i) {
        this.endLayout.OooOoO(i);
    }

    public void setEndIconMode(int i) {
        this.endLayout.OooOoOO(i);
    }

    public void setEndIconOnClickListener(@Nullable View.OnClickListener onClickListener) {
        this.endLayout.OooOoo0(onClickListener);
    }

    public void setEndIconOnLongClickListener(@Nullable View.OnLongClickListener onLongClickListener) {
        this.endLayout.OooOoo(onLongClickListener);
    }

    public void setEndIconScaleType(@NonNull ImageView.ScaleType scaleType) {
        this.endLayout.OooOooO(scaleType);
    }

    public void setEndIconTintList(@Nullable ColorStateList colorStateList) {
        this.endLayout.OooOooo(colorStateList);
    }

    public void setEndIconTintMode(@Nullable PorterDuff.Mode mode) {
        this.endLayout.Oooo000(mode);
    }

    public void setEndIconVisible(boolean z) {
        this.endLayout.Oooo00O(z);
    }

    public void setError(@Nullable CharSequence charSequence) {
        if (!this.indicatorViewController.OooOO0O()) {
            if (!TextUtils.isEmpty(charSequence)) {
                setErrorEnabled(true);
            } else {
                return;
            }
        }
        if (!TextUtils.isEmpty(charSequence)) {
            this.indicatorViewController.OooOo(charSequence);
        } else {
            this.indicatorViewController.OooOO0();
        }
    }

    public void setErrorAccessibilityLiveRegion(int i) {
        this.indicatorViewController.OooOOO(i);
    }

    public void setErrorContentDescription(@Nullable CharSequence charSequence) {
        this.indicatorViewController.OooOOOO(charSequence);
    }

    public void setErrorEnabled(boolean z) {
        this.indicatorViewController.OooOOOo(z);
    }

    public void setErrorIconDrawable(int i) {
        C5629OooO0Oo oooO0Oo = this.endLayout;
        oooO0Oo.Oooo00o(i != 0 ? oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.OooOoo0(oooO0Oo.getContext(), i) : null);
        oooO0Oo.OooOOoo();
    }

    public void setErrorIconOnClickListener(@Nullable View.OnClickListener onClickListener) {
        this.endLayout.Oooo0(onClickListener);
    }

    public void setErrorIconOnLongClickListener(@Nullable View.OnLongClickListener onLongClickListener) {
        this.endLayout.Oooo0O0(onLongClickListener);
    }

    public void setErrorIconTintList(@Nullable ColorStateList colorStateList) {
        this.endLayout.Oooo0OO(colorStateList);
    }

    public void setErrorIconTintMode(@Nullable PorterDuff.Mode mode) {
        this.endLayout.Oooo0o0(mode);
    }

    public void setErrorTextAppearance(int i) {
        this.indicatorViewController.OooOOo0(i);
    }

    public void setErrorTextColor(@Nullable ColorStateList colorStateList) {
        this.indicatorViewController.OooOOo(colorStateList);
    }

    public void setExpandedHintEnabled(boolean z) {
        if (this.expandedHintEnabled != z) {
            this.expandedHintEnabled = z;
            OooOo0(false, false);
        }
    }

    public void setHelperText(@Nullable CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            if (!this.indicatorViewController.OooOO0o()) {
                setHelperTextEnabled(true);
            }
            this.indicatorViewController.OooOoO0(charSequence);
        } else if (this.indicatorViewController.OooOO0o()) {
            setHelperTextEnabled(false);
        }
    }

    public void setHelperTextColor(@Nullable ColorStateList colorStateList) {
        this.indicatorViewController.OooOo0(colorStateList);
    }

    public void setHelperTextEnabled(boolean z) {
        this.indicatorViewController.OooOo00(z);
    }

    public void setHelperTextTextAppearance(int i) {
        this.indicatorViewController.OooOOoo(i);
    }

    public void setHint(@Nullable CharSequence charSequence) {
        if (this.hintEnabled) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(2048);
        }
    }

    public void setHintAnimationEnabled(boolean z) {
        this.hintAnimationEnabled = z;
    }

    public void setHintEnabled(boolean z) {
        if (z != this.hintEnabled) {
            this.hintEnabled = z;
            if (!z) {
                this.isProvidingHint = false;
                if (!TextUtils.isEmpty(this.hint) && TextUtils.isEmpty(this.o0000OO0.getHint())) {
                    this.o0000OO0.setHint(this.hint);
                }
                setHintInternal((CharSequence) null);
            } else {
                CharSequence hint2 = this.o0000OO0.getHint();
                if (!TextUtils.isEmpty(hint2)) {
                    if (TextUtils.isEmpty(this.hint)) {
                        setHint(hint2);
                    }
                    this.o0000OO0.setHint((CharSequence) null);
                }
                this.isProvidingHint = true;
            }
            if (this.o0000OO0 != null) {
                OooOo00();
            }
        }
    }

    public void setHintTextAppearance(int i) {
        Wja3o2vx62 wja3o2vx62 = this.o0000OOo;
        wja3o2vx62.OooO(i);
        this.focusedTextColor = wja3o2vx62.cWbN6pumKk();
        if (this.o0000OO0 != null) {
            OooOo0(false, false);
            OooOo00();
        }
    }

    public void setHintTextColor(@Nullable ColorStateList colorStateList) {
        if (this.focusedTextColor != colorStateList) {
            if (this.defaultHintTextColor == null) {
                this.o0000OOo.OooOO0(colorStateList);
            }
            this.focusedTextColor = colorStateList;
            if (this.o0000OO0 != null) {
                OooOo0(false, false);
            }
        }
    }

    public void setLengthCounter(@NonNull C5640OooOOOo oooOOOo) {
        this.lengthCounter = oooOOOo;
    }

    public void setMaxEms(int i) {
        this.maxEms = i;
        EditText editText = this.o0000OO0;
        if (editText != null && i != -1) {
            editText.setMaxEms(i);
        }
    }

    public void setMaxWidth(int i) {
        this.maxWidth = i;
        EditText editText = this.o0000OO0;
        if (editText != null && i != -1) {
            editText.setMaxWidth(i);
        }
    }

    public void setMaxWidthResource(int i) {
        setMaxWidth(getContext().getResources().getDimensionPixelSize(i));
    }

    public void setMinEms(int i) {
        this.minEms = i;
        EditText editText = this.o0000OO0;
        if (editText != null && i != -1) {
            editText.setMinEms(i);
        }
    }

    public void setMinWidth(int i) {
        this.minWidth = i;
        EditText editText = this.o0000OO0;
        if (editText != null && i != -1) {
            editText.setMinWidth(i);
        }
    }

    public void setMinWidthResource(int i) {
        setMinWidth(getContext().getResources().getDimensionPixelSize(i));
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(int i) {
        C5629OooO0Oo oooO0Oo = this.endLayout;
        oooO0Oo.Oooo0oO(i != 0 ? oooO0Oo.getResources().getText(i) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(int i) {
        C5629OooO0Oo oooO0Oo = this.endLayout;
        oooO0Oo.Oooo0oo(i != 0 ? oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.OooOoo0(oooO0Oo.getContext(), i) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleEnabled(boolean z) {
        this.endLayout.Oooo(z);
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintList(@Nullable ColorStateList colorStateList) {
        this.endLayout.OoooO00(colorStateList);
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintMode(@Nullable PorterDuff.Mode mode) {
        this.endLayout.OoooO0(mode);
    }

    public void setPlaceholderText(@Nullable CharSequence charSequence) {
        Editable editable = null;
        if (this.placeholderTextView == null) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(getContext(), (AttributeSet) null);
            this.placeholderTextView = appCompatTextView;
            appCompatTextView.setId(R.id.textinput_placeholder);
            TextView textView = this.placeholderTextView;
            int i = C1550OoooOo0.HISPj7KHQ7;
            textView.setImportantForAccessibility(2);
            SJowARcXwM OooO00o = OooO00o();
            this.placeholderFadeIn = OooO00o;
            OooO00o.OooOooo(67);
            this.placeholderFadeOut = OooO00o();
            setPlaceholderTextAppearance(this.placeholderTextAppearance);
            setPlaceholderTextColor(this.placeholderTextColor);
        }
        if (TextUtils.isEmpty(charSequence)) {
            setPlaceholderTextEnabled(false);
        } else {
            if (!this.placeholderEnabled) {
                setPlaceholderTextEnabled(true);
            }
            this.placeholderText = charSequence;
        }
        EditText editText = this.o0000OO0;
        if (editText != null) {
            editable = editText.getText();
        }
        OooOo0O(editable);
    }

    public void setPlaceholderTextAppearance(int i) {
        this.placeholderTextAppearance = i;
        TextView textView = this.placeholderTextView;
        if (textView != null) {
            textView.setTextAppearance(i);
        }
    }

    public void setPlaceholderTextColor(@Nullable ColorStateList colorStateList) {
        if (this.placeholderTextColor != colorStateList) {
            this.placeholderTextColor = colorStateList;
            TextView textView = this.placeholderTextView;
            if (textView != null && colorStateList != null) {
                textView.setTextColor(colorStateList);
            }
        }
    }

    public void setPrefixText(@Nullable CharSequence charSequence) {
        this.startLayout.OooO0O0(charSequence);
    }

    public void setPrefixTextAppearance(int i) {
        this.startLayout.OooO0OO(i);
    }

    public void setPrefixTextColor(@NonNull ColorStateList colorStateList) {
        this.startLayout.OooO0Oo(colorStateList);
    }

    public void setShapeAppearanceModel(@NonNull C5148OooO0OO oooO0OO) {
        C5165SJowARcXwM sJowARcXwM = this.boxBackground;
        if (sJowARcXwM != null && sJowARcXwM.OooOO0O() != oooO0OO) {
            this.shapeAppearanceModel = oooO0OO;
            SJowARcXwM();
        }
    }

    public void setStartIconCheckable(boolean z) {
        this.startLayout.OooO0o0(z);
    }

    public void setStartIconContentDescription(int i) {
        setStartIconContentDescription(i != 0 ? getResources().getText(i) : null);
    }

    public void setStartIconDrawable(int i) {
        setStartIconDrawable(i != 0 ? oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.OooOoo0(getContext(), i) : null);
    }

    public void setStartIconMinSize(int i) {
        this.startLayout.OooO0oo(i);
    }

    public void setStartIconOnClickListener(@Nullable View.OnClickListener onClickListener) {
        this.startLayout.OooO(onClickListener);
    }

    public void setStartIconOnLongClickListener(@Nullable View.OnLongClickListener onLongClickListener) {
        this.startLayout.OooOO0(onLongClickListener);
    }

    public void setStartIconScaleType(@NonNull ImageView.ScaleType scaleType) {
        this.startLayout.OooOO0O(scaleType);
    }

    public void setStartIconTintList(@Nullable ColorStateList colorStateList) {
        this.startLayout.OooOO0o(colorStateList);
    }

    public void setStartIconTintMode(@Nullable PorterDuff.Mode mode) {
        this.startLayout.OooOOO0(mode);
    }

    public void setStartIconVisible(boolean z) {
        this.startLayout.OooOOO(z);
    }

    public void setSuffixText(@Nullable CharSequence charSequence) {
        this.endLayout.OoooO0O(charSequence);
    }

    public void setSuffixTextAppearance(int i) {
        this.endLayout.OoooO(i);
    }

    public void setSuffixTextColor(@NonNull ColorStateList colorStateList) {
        this.endLayout.OoooOO0(colorStateList);
    }

    public void setTextInputAccessibilityDelegate(@Nullable C5639OooOOOO oooOOOO) {
        EditText editText = this.o0000OO0;
        if (editText != null) {
            C1550OoooOo0.OooO0o0(editText, oooOOOO);
        }
    }

    public void setTypeface(@Nullable Typeface typeface2) {
        if (typeface2 != this.typeface) {
            this.typeface = typeface2;
            this.o0000OOo.OooOo0o(typeface2);
            this.indicatorViewController.OooOo0O(typeface2);
            TextView textView = this.counterView;
            if (textView != null) {
                textView.setTypeface(typeface2);
            }
        }
    }

    public void setStartIconContentDescription(@Nullable CharSequence charSequence) {
        this.startLayout.OooO0o(charSequence);
    }

    public void setStartIconDrawable(@Nullable Drawable drawable) {
        this.startLayout.OooO0oO(drawable);
    }

    public void setHint(int i) {
        setHint(i != 0 ? getResources().getText(i) : null);
    }

    public void setEndIconContentDescription(@Nullable CharSequence charSequence) {
        this.endLayout.OooOo(charSequence);
    }

    public void setEndIconDrawable(@Nullable Drawable drawable) {
        this.endLayout.OooOoO0(drawable);
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(@Nullable CharSequence charSequence) {
        this.endLayout.Oooo0oO(charSequence);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(@Nullable Drawable drawable) {
        this.endLayout.Oooo0oo(drawable);
    }

    public void setErrorIconDrawable(@Nullable Drawable drawable) {
        this.endLayout.Oooo00o(drawable);
    }
}
