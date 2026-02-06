package oOOO0O0O.o0oOO0Oo;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.tabs.TabLayout;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.OoooO0.o0000O;
import oOOO0O0O.o000Oooo.C1527OooOoO;
import oOOO0O0O.o000Oooo.C1546OoooO0O;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o000o000.BsUTWEAMAI;
import oOOO0O0O.o000o000.R7N8DF4OVS;
import oOOO0O0O.o0OoO0OO.C5012HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.oOOO0OO.C9206OooO00o;

/* renamed from: oOOO0O0O.o0oOO0Oo.OooO0Oo  reason: case insensitive filesystem */
public final class C5591OooO0Oo extends LinearLayout {
    public static final /* synthetic */ int o0000OO = 0;
    @Nullable
    private View badgeAnchorView;
    @Nullable
    private C5012HISPj7KHQ7 badgeDrawable;
    @Nullable
    private Drawable baseBackgroundDrawable;
    @Nullable
    private ImageView customIconView;
    @Nullable
    private TextView customTextView;
    @Nullable
    private View customView;
    private int defaultMaxLines = 2;
    private ImageView iconView;
    public final /* synthetic */ TabLayout o0000OO0;
    private C5588OooO00o tab;
    private TextView textView;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C5591OooO0Oo(TabLayout tabLayout, Context context) {
        super(context);
        this.o0000OO0 = tabLayout;
        cWbN6pumKk(context);
        int i = tabLayout.o0000OOO;
        int i2 = C1550OoooOo0.HISPj7KHQ7;
        setPaddingRelative(i, tabLayout.o0000OOo, tabLayout.o0000Oo0, tabLayout.o0000Oo);
        setGravity(17);
        setOrientation(tabLayout.o000O0o ^ true ? 1 : 0);
        setClickable(true);
        C1546OoooO0O.HISPj7KHQ7(this, new C1527OooOoO(PointerIcon.getSystemIcon(getContext(), 1002)).HISPj7KHQ7());
    }

    public static void HISPj7KHQ7(C5591OooO0Oo oooO0Oo, Canvas canvas) {
        Drawable drawable = oooO0Oo.baseBackgroundDrawable;
        if (drawable != null) {
            drawable.setBounds(oooO0Oo.getLeft(), oooO0Oo.getTop(), oooO0Oo.getRight(), oooO0Oo.getBottom());
            oooO0Oo.baseBackgroundDrawable.draw(canvas);
        }
    }

    @Nullable
    private C5012HISPj7KHQ7 getBadge() {
        return this.badgeDrawable;
    }

    @NonNull
    private C5012HISPj7KHQ7 getOrCreateBadge() {
        if (this.badgeDrawable == null) {
            this.badgeDrawable = C5012HISPj7KHQ7.Wja3o2vx62(getContext());
        }
        DxDJysLV5r();
        C5012HISPj7KHQ7 hISPj7KHQ7 = this.badgeDrawable;
        if (hISPj7KHQ7 != null) {
            return hISPj7KHQ7;
        }
        throw new IllegalStateException("Unable to create badge");
    }

    public final void BsUTWEAMAI(View view) {
        C5012HISPj7KHQ7 hISPj7KHQ7 = this.badgeDrawable;
        if (hISPj7KHQ7 != null && view == this.badgeAnchorView) {
            Rect rect = new Rect();
            view.getDrawingRect(rect);
            hISPj7KHQ7.setBounds(rect);
            hISPj7KHQ7.OooO00o(view, (FrameLayout) null);
        }
    }

    public final void DxDJysLV5r() {
        C5588OooO00o oooO00o;
        C5588OooO00o oooO00o2;
        if (this.badgeDrawable == null) {
            return;
        }
        if (this.customView != null) {
            eyd3OXAZgV();
        } else if (this.iconView != null && (oooO00o2 = this.tab) != null && oooO00o2.R7N8DF4OVS() != null) {
            View view = this.badgeAnchorView;
            ImageView imageView = this.iconView;
            if (view != imageView) {
                eyd3OXAZgV();
                Wja3o2vx62(this.iconView);
                return;
            }
            BsUTWEAMAI(imageView);
        } else if (this.textView == null || (oooO00o = this.tab) == null || oooO00o.SJowARcXwM() != 1) {
            eyd3OXAZgV();
        } else {
            View view2 = this.badgeAnchorView;
            TextView textView2 = this.textView;
            if (view2 != textView2) {
                eyd3OXAZgV();
                Wja3o2vx62(this.textView);
                return;
            }
            BsUTWEAMAI(textView2);
        }
    }

    public final void OooO00o(TextView textView2, ImageView imageView, boolean z) {
        C5588OooO00o oooO00o = this.tab;
        CharSequence charSequence = null;
        Drawable mutate = (oooO00o == null || oooO00o.R7N8DF4OVS() == null) ? null : this.tab.R7N8DF4OVS().mutate();
        TabLayout tabLayout = this.o0000OO0;
        if (mutate != null) {
            mutate.setTintList(tabLayout.o0000o0);
            PorterDuff.Mode mode = tabLayout.o0000o;
            if (mode != null) {
                mutate.setTintMode(mode);
            }
        }
        C5588OooO00o oooO00o2 = this.tab;
        CharSequence OyIbF7L6XB = oooO00o2 != null ? oooO00o2.OyIbF7L6XB() : null;
        if (imageView != null) {
            if (mutate != null) {
                imageView.setImageDrawable(mutate);
                imageView.setVisibility(0);
                setVisibility(0);
            } else {
                imageView.setVisibility(8);
                imageView.setImageDrawable((Drawable) null);
            }
        }
        boolean z2 = true;
        boolean z3 = !TextUtils.isEmpty(OyIbF7L6XB);
        if (textView2 != null) {
            if (!z3 || this.tab.labelVisibilityMode != 1) {
                z2 = false;
            }
            textView2.setText(z3 ? OyIbF7L6XB : null);
            textView2.setVisibility(z2 ? 0 : 8);
            if (z3) {
                setVisibility(0);
            }
        } else {
            z2 = false;
        }
        if (z && imageView != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
            int OooO0oo = (!z2 || imageView.getVisibility() != 0) ? 0 : (int) C8252OooO0OO.OooO0oo(8, getContext());
            if (tabLayout.o000O0o) {
                if (OooO0oo != marginLayoutParams.getMarginEnd()) {
                    marginLayoutParams.setMarginEnd(OooO0oo);
                    marginLayoutParams.bottomMargin = 0;
                    imageView.setLayoutParams(marginLayoutParams);
                    imageView.requestLayout();
                }
            } else if (OooO0oo != marginLayoutParams.bottomMargin) {
                marginLayoutParams.bottomMargin = OooO0oo;
                marginLayoutParams.setMarginEnd(0);
                imageView.setLayoutParams(marginLayoutParams);
                imageView.requestLayout();
            }
        }
        C5588OooO00o oooO00o3 = this.tab;
        if (oooO00o3 != null) {
            charSequence = oooO00o3.contentDesc;
        }
        if (!z3) {
            OyIbF7L6XB = charSequence;
        }
        o0000O.HISPj7KHQ7(this, OyIbF7L6XB);
    }

    public final void OyIbF7L6XB() {
        ViewParent parent;
        C5588OooO00o oooO00o = this.tab;
        View BsUTWEAMAI = oooO00o != null ? oooO00o.BsUTWEAMAI() : null;
        if (BsUTWEAMAI != null) {
            ViewParent parent2 = BsUTWEAMAI.getParent();
            if (parent2 != this) {
                if (parent2 != null) {
                    ((ViewGroup) parent2).removeView(BsUTWEAMAI);
                }
                View view = this.customView;
                if (!(view == null || (parent = view.getParent()) == null)) {
                    ((ViewGroup) parent).removeView(this.customView);
                }
                addView(BsUTWEAMAI);
            }
            this.customView = BsUTWEAMAI;
            TextView textView2 = this.textView;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
            ImageView imageView = this.iconView;
            if (imageView != null) {
                imageView.setVisibility(8);
                this.iconView.setImageDrawable((Drawable) null);
            }
            TextView textView3 = (TextView) BsUTWEAMAI.findViewById(16908308);
            this.customTextView = textView3;
            if (textView3 != null) {
                this.defaultMaxLines = textView3.getMaxLines();
            }
            this.customIconView = (ImageView) BsUTWEAMAI.findViewById(16908294);
        } else {
            View view2 = this.customView;
            if (view2 != null) {
                removeView(view2);
                this.customView = null;
            }
            this.customTextView = null;
            this.customIconView = null;
        }
        if (this.customView == null) {
            if (this.iconView == null) {
                ImageView imageView2 = (ImageView) LayoutInflater.from(getContext()).inflate(R.layout.design_layout_tab_icon, this, false);
                this.iconView = imageView2;
                addView(imageView2, 0);
            }
            if (this.textView == null) {
                TextView textView4 = (TextView) LayoutInflater.from(getContext()).inflate(R.layout.design_layout_tab_text, this, false);
                this.textView = textView4;
                addView(textView4);
                this.defaultMaxLines = this.textView.getMaxLines();
            }
            TextView textView5 = this.textView;
            TabLayout tabLayout = this.o0000OO0;
            textView5.setTextAppearance(tabLayout.defaultTabTextAppearance);
            if (!isSelected() || tabLayout.selectedTabTextAppearance == -1) {
                this.textView.setTextAppearance(tabLayout.tabTextAppearance);
            } else {
                this.textView.setTextAppearance(tabLayout.selectedTabTextAppearance);
            }
            ColorStateList colorStateList = tabLayout.o0000OoO;
            if (colorStateList != null) {
                this.textView.setTextColor(colorStateList);
            }
            OooO00o(this.textView, this.iconView, true);
            DxDJysLV5r();
            ImageView imageView3 = this.iconView;
            if (imageView3 != null) {
                imageView3.addOnLayoutChangeListener(new C5590OooO0OO(this, imageView3));
            }
            TextView textView6 = this.textView;
            if (textView6 != null) {
                textView6.addOnLayoutChangeListener(new C5590OooO0OO(this, textView6));
            }
        } else {
            TextView textView7 = this.customTextView;
            if (!(textView7 == null && this.customIconView == null)) {
                OooO00o(textView7, this.customIconView, false);
            }
        }
        if (oooO00o != null && !TextUtils.isEmpty(oooO00o.contentDesc)) {
            setContentDescription(oooO00o.contentDesc);
        }
    }

    public final void R7N8DF4OVS() {
        OyIbF7L6XB();
        C5588OooO00o oooO00o = this.tab;
        setSelected(oooO00o != null && oooO00o.OooO00o());
    }

    public final void SJowARcXwM() {
        setOrientation(this.o0000OO0.o000O0o ^ true ? 1 : 0);
        TextView textView2 = this.customTextView;
        if (textView2 == null && this.customIconView == null) {
            OooO00o(this.textView, this.iconView, true);
        } else {
            OooO00o(textView2, this.customIconView, false);
        }
    }

    public final void Wja3o2vx62(View view) {
        if (this.badgeDrawable != null && view != null) {
            setClipChildren(false);
            setClipToPadding(false);
            ViewGroup viewGroup = (ViewGroup) getParent();
            if (viewGroup != null) {
                viewGroup.setClipChildren(false);
                viewGroup.setClipToPadding(false);
            }
            C5012HISPj7KHQ7 hISPj7KHQ7 = this.badgeDrawable;
            Rect rect = new Rect();
            view.getDrawingRect(rect);
            hISPj7KHQ7.setBounds(rect);
            hISPj7KHQ7.OooO00o(view, (FrameLayout) null);
            if (hISPj7KHQ7.BsUTWEAMAI() != null) {
                hISPj7KHQ7.BsUTWEAMAI().setForeground(hISPj7KHQ7);
            } else {
                view.getOverlay().add(hISPj7KHQ7);
            }
            this.badgeAnchorView = view;
        }
    }

    /* JADX WARNING: type inference failed for: r4v0, types: [android.graphics.drawable.RippleDrawable] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void cWbN6pumKk(android.content.Context r7) {
        /*
            r6 = this;
            com.google.android.material.tabs.TabLayout r0 = r6.o0000OO0
            int r1 = r0.o0000oOo
            r2 = 0
            if (r1 == 0) goto L_0x001f
            android.graphics.drawable.Drawable r7 = oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.OooOoo0(r7, r1)
            r6.baseBackgroundDrawable = r7
            if (r7 == 0) goto L_0x0021
            boolean r7 = r7.isStateful()
            if (r7 == 0) goto L_0x0021
            android.graphics.drawable.Drawable r7 = r6.baseBackgroundDrawable
            int[] r1 = r6.getDrawableState()
            r7.setState(r1)
            goto L_0x0021
        L_0x001f:
            r6.baseBackgroundDrawable = r2
        L_0x0021:
            android.graphics.drawable.GradientDrawable r7 = new android.graphics.drawable.GradientDrawable
            r7.<init>()
            r1 = 0
            r7.setColor(r1)
            android.content.res.ColorStateList r1 = r0.o0000o0O
            if (r1 == 0) goto L_0x0052
            android.graphics.drawable.GradientDrawable r1 = new android.graphics.drawable.GradientDrawable
            r1.<init>()
            r3 = 925353388(0x3727c5ac, float:1.0E-5)
            r1.setCornerRadius(r3)
            r3 = -1
            r1.setColor(r3)
            android.content.res.ColorStateList r3 = r0.o0000o0O
            android.content.res.ColorStateList r3 = oOOO0O0O.o0OoOoo0.C5141eyd3OXAZgV.HISPj7KHQ7(r3)
            android.graphics.drawable.RippleDrawable r4 = new android.graphics.drawable.RippleDrawable
            boolean r5 = r0.o000O00
            if (r5 == 0) goto L_0x004a
            r7 = r2
        L_0x004a:
            if (r5 == 0) goto L_0x004d
            goto L_0x004e
        L_0x004d:
            r2 = r1
        L_0x004e:
            r4.<init>(r3, r7, r2)
            r7 = r4
        L_0x0052:
            int r1 = oOOO0O0O.o000Oooo.C1550OoooOo0.HISPj7KHQ7
            r6.setBackground(r7)
            r0.invalidate()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0oOO0Oo.C5591OooO0Oo.cWbN6pumKk(android.content.Context):void");
    }

    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.baseBackgroundDrawable;
        if ((drawable == null || !drawable.isStateful()) ? false : this.baseBackgroundDrawable.setState(drawableState)) {
            invalidate();
            this.o0000OO0.invalidate();
        }
    }

    public final void eyd3OXAZgV() {
        if (this.badgeDrawable != null) {
            setClipChildren(true);
            setClipToPadding(true);
            ViewGroup viewGroup = (ViewGroup) getParent();
            if (viewGroup != null) {
                viewGroup.setClipChildren(true);
                viewGroup.setClipToPadding(true);
            }
            View view = this.badgeAnchorView;
            if (view != null) {
                C5012HISPj7KHQ7 hISPj7KHQ7 = this.badgeDrawable;
                if (hISPj7KHQ7 != null) {
                    if (hISPj7KHQ7.BsUTWEAMAI() != null) {
                        hISPj7KHQ7.BsUTWEAMAI().setForeground((Drawable) null);
                    } else {
                        view.getOverlay().remove(hISPj7KHQ7);
                    }
                }
                this.badgeAnchorView = null;
            }
        }
    }

    public int getContentHeight() {
        View[] viewArr = {this.textView, this.iconView, this.customView};
        int i = 0;
        int i2 = 0;
        boolean z = false;
        for (int i3 = 0; i3 < 3; i3++) {
            View view = viewArr[i3];
            if (view != null && view.getVisibility() == 0) {
                i2 = z ? Math.min(i2, view.getTop()) : view.getTop();
                i = z ? Math.max(i, view.getBottom()) : view.getBottom();
                z = true;
            }
        }
        return i - i2;
    }

    public int getContentWidth() {
        View[] viewArr = {this.textView, this.iconView, this.customView};
        int i = 0;
        int i2 = 0;
        boolean z = false;
        for (int i3 = 0; i3 < 3; i3++) {
            View view = viewArr[i3];
            if (view != null && view.getVisibility() == 0) {
                i2 = z ? Math.min(i2, view.getLeft()) : view.getLeft();
                i = z ? Math.max(i, view.getRight()) : view.getRight();
                z = true;
            }
        }
        return i - i2;
    }

    @Nullable
    public C5588OooO00o getTab() {
        return this.tab;
    }

    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        R7N8DF4OVS r7n8df4ovs = new R7N8DF4OVS(accessibilityNodeInfo);
        C5012HISPj7KHQ7 hISPj7KHQ7 = this.badgeDrawable;
        if (hISPj7KHQ7 != null && hISPj7KHQ7.isVisible()) {
            r7n8df4ovs.OooOooo(this.badgeDrawable.DxDJysLV5r());
        }
        r7n8df4ovs.OooOooO(C9206OooO00o.HISPj7KHQ7(0, 1, this.tab.cWbN6pumKk(), 1, false, isSelected()));
        if (isSelected()) {
            r7n8df4ovs.OooOoo0(false);
            r7n8df4ovs.OooOo0(BsUTWEAMAI.BsUTWEAMAI);
        }
        r7n8df4ovs.OoooOoO(getResources().getString(R.string.item_view_role_description));
    }

    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        TabLayout tabLayout = this.o0000OO0;
        int tabMaxWidth = tabLayout.getTabMaxWidth();
        if (tabMaxWidth > 0 && (mode == 0 || size > tabMaxWidth)) {
            i = View.MeasureSpec.makeMeasureSpec(tabLayout.o0000oo0, Integer.MIN_VALUE);
        }
        super.onMeasure(i, i2);
        if (this.textView != null) {
            float f = tabLayout.o0000oO0;
            int i3 = this.defaultMaxLines;
            ImageView imageView = this.iconView;
            if (imageView == null || imageView.getVisibility() != 0) {
                TextView textView2 = this.textView;
                if (textView2 != null && textView2.getLineCount() > 1) {
                    f = tabLayout.o0000oOO;
                }
            } else {
                i3 = 1;
            }
            float textSize = this.textView.getTextSize();
            int lineCount = this.textView.getLineCount();
            int maxLines = this.textView.getMaxLines();
            int i4 = (f > textSize ? 1 : (f == textSize ? 0 : -1));
            if (i4 != 0 || (maxLines >= 0 && i3 != maxLines)) {
                if (tabLayout.o000OoO == 1 && i4 > 0 && lineCount == 1) {
                    Layout layout = this.textView.getLayout();
                    if (layout != null) {
                        if ((f / layout.getPaint().getTextSize()) * layout.getLineWidth(0) > ((float) ((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()))) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                this.textView.setTextSize(0, f);
                this.textView.setMaxLines(i3);
                super.onMeasure(i, i2);
            }
        }
    }

    public final boolean performClick() {
        boolean performClick = super.performClick();
        if (this.tab == null) {
            return performClick;
        }
        if (!performClick) {
            playSoundEffect(0);
        }
        C5588OooO00o oooO00o = this.tab;
        TabLayout tabLayout = oooO00o.HISPj7KHQ7;
        if (tabLayout != null) {
            tabLayout.OooOO0(oooO00o, true);
            return true;
        }
        throw new IllegalArgumentException("Tab not attached to a TabLayout");
    }

    public void setSelected(boolean z) {
        isSelected();
        super.setSelected(z);
        TextView textView2 = this.textView;
        if (textView2 != null) {
            textView2.setSelected(z);
        }
        ImageView imageView = this.iconView;
        if (imageView != null) {
            imageView.setSelected(z);
        }
        View view = this.customView;
        if (view != null) {
            view.setSelected(z);
        }
    }

    public void setTab(@Nullable C5588OooO00o oooO00o) {
        if (oooO00o != this.tab) {
            this.tab = oooO00o;
            R7N8DF4OVS();
        }
    }
}
