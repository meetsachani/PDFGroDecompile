package com.google.android.material.internal;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.CheckedTextView;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.OoooO0.C0742ooOO;
import oOOO0O0O.OoooO0.o0000O;
import oOOO0O0O.OoooO00.C0751OooOOo0;
import oOOO0O0O.OoooO00.OooO0o;
import oOOO0O0O.o000OOoO.C1447OooO0oO;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o000Oooo.C1565Wja3o2vx62;
import oOOO0O0O.o0OoO0o0.C5016DxDJysLV5r;
import oOOO0O0O.o0OoOo00.C5124Wja3o2vx62;

public class NavigationMenuItemView extends C5124Wja3o2vx62 implements C0751OooOOo0 {
    private static final int[] CHECKED_STATE_SET = {16842912};
    private final C1565Wja3o2vx62 accessibilityDelegate;
    private FrameLayout actionArea;
    private Drawable emptyDrawable;
    private boolean hasIconTintList;
    private int iconSize;
    private ColorStateList iconTintList;
    private OooO0o itemData;
    private boolean needsEmptyIcon;
    public boolean o0000OOO;
    public boolean o0000OOo = true;
    private final CheckedTextView textView;

    public NavigationMenuItemView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        C5016DxDJysLV5r dxDJysLV5r = new C5016DxDJysLV5r(this, 4);
        this.accessibilityDelegate = dxDJysLV5r;
        setOrientation(0);
        LayoutInflater.from(context).inflate(R.layout.design_navigation_menu_item, this, true);
        setIconSize(context.getResources().getDimensionPixelSize(R.dimen.design_navigation_icon_size));
        CheckedTextView checkedTextView = (CheckedTextView) findViewById(R.id.design_menu_item_text);
        this.textView = checkedTextView;
        checkedTextView.setDuplicateParentStateEnabled(true);
        C1550OoooOo0.OooO0o0(checkedTextView, dxDJysLV5r);
    }

    private void setActionView(@Nullable View view) {
        if (view != null) {
            if (this.actionArea == null) {
                this.actionArea = (FrameLayout) ((ViewStub) findViewById(R.id.design_menu_item_action_area_stub)).inflate();
            }
            if (view.getParent() != null) {
                ((ViewGroup) view.getParent()).removeView(view);
            }
            this.actionArea.removeAllViews();
            this.actionArea.addView(view);
        }
    }

    public final boolean DxDJysLV5r() {
        return false;
    }

    public final void OooO0O0() {
        FrameLayout frameLayout = this.actionArea;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
        }
        this.textView.setCompoundDrawables((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
    }

    public final void eyd3OXAZgV(OooO0o oooO0o) {
        StateListDrawable stateListDrawable;
        this.itemData = oooO0o;
        if (oooO0o.getItemId() > 0) {
            setId(oooO0o.getItemId());
        }
        setVisibility(oooO0o.isVisible() ? 0 : 8);
        if (getBackground() == null) {
            TypedValue typedValue = new TypedValue();
            if (getContext().getTheme().resolveAttribute(R.attr.colorControlHighlight, typedValue, true)) {
                stateListDrawable = new StateListDrawable();
                stateListDrawable.addState(CHECKED_STATE_SET, new ColorDrawable(typedValue.data));
                stateListDrawable.addState(ViewGroup.EMPTY_STATE_SET, new ColorDrawable(0));
            } else {
                stateListDrawable = null;
            }
            int i = C1550OoooOo0.HISPj7KHQ7;
            setBackground(stateListDrawable);
        }
        setCheckable(oooO0o.isCheckable());
        setChecked(oooO0o.isChecked());
        setEnabled(oooO0o.isEnabled());
        setTitle(oooO0o.getTitle());
        setIcon(oooO0o.getIcon());
        setActionView(oooO0o.getActionView());
        setContentDescription(oooO0o.getContentDescription());
        o0000O.HISPj7KHQ7(this, oooO0o.getTooltipText());
        if (this.itemData.getTitle() == null && this.itemData.getIcon() == null && this.itemData.getActionView() != null) {
            this.textView.setVisibility(8);
            FrameLayout frameLayout = this.actionArea;
            if (frameLayout != null) {
                C0742ooOO oooo = (C0742ooOO) frameLayout.getLayoutParams();
                oooo.width = -1;
                this.actionArea.setLayoutParams(oooo);
                return;
            }
            return;
        }
        this.textView.setVisibility(0);
        FrameLayout frameLayout2 = this.actionArea;
        if (frameLayout2 != null) {
            C0742ooOO oooo2 = (C0742ooOO) frameLayout2.getLayoutParams();
            oooo2.width = -2;
            this.actionArea.setLayoutParams(oooo2);
        }
    }

    public OooO0o getItemData() {
        return this.itemData;
    }

    public final int[] onCreateDrawableState(int i) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 1);
        OooO0o oooO0o = this.itemData;
        if (oooO0o != null && oooO0o.isCheckable() && this.itemData.isChecked()) {
            View.mergeDrawableStates(onCreateDrawableState, CHECKED_STATE_SET);
        }
        return onCreateDrawableState;
    }

    public void setCheckable(boolean z) {
        refreshDrawableState();
        if (this.o0000OOO != z) {
            this.o0000OOO = z;
            this.accessibilityDelegate.sendAccessibilityEvent(this.textView, 2048);
        }
    }

    public void setChecked(boolean z) {
        refreshDrawableState();
        this.textView.setChecked(z);
        CheckedTextView checkedTextView = this.textView;
        checkedTextView.setTypeface(checkedTextView.getTypeface(), (!z || !this.o0000OOo) ? 0 : 1);
    }

    public void setHorizontalPadding(int i) {
        setPadding(i, getPaddingTop(), i, getPaddingBottom());
    }

    public void setIcon(@Nullable Drawable drawable) {
        if (drawable != null) {
            if (this.hasIconTintList) {
                Drawable.ConstantState constantState = drawable.getConstantState();
                if (constantState != null) {
                    drawable = constantState.newDrawable();
                }
                drawable = drawable.mutate();
                drawable.setTintList(this.iconTintList);
            }
            int i = this.iconSize;
            drawable.setBounds(0, 0, i, i);
        } else if (this.needsEmptyIcon) {
            if (this.emptyDrawable == null) {
                Resources resources = getResources();
                Resources.Theme theme = getContext().getTheme();
                int i2 = C1447OooO0oO.HISPj7KHQ7;
                Drawable drawable2 = resources.getDrawable(2131231988, theme);
                this.emptyDrawable = drawable2;
                if (drawable2 != null) {
                    int i3 = this.iconSize;
                    drawable2.setBounds(0, 0, i3, i3);
                }
            }
            drawable = this.emptyDrawable;
        }
        this.textView.setCompoundDrawablesRelative(drawable, (Drawable) null, (Drawable) null, (Drawable) null);
    }

    public void setIconPadding(int i) {
        this.textView.setCompoundDrawablePadding(i);
    }

    public void setIconSize(int i) {
        this.iconSize = i;
    }

    public void setIconTintList(ColorStateList colorStateList) {
        this.iconTintList = colorStateList;
        this.hasIconTintList = colorStateList != null;
        OooO0o oooO0o = this.itemData;
        if (oooO0o != null) {
            setIcon(oooO0o.getIcon());
        }
    }

    public void setMaxLines(int i) {
        this.textView.setMaxLines(i);
    }

    public void setNeedsEmptyIcon(boolean z) {
        this.needsEmptyIcon = z;
    }

    public void setTextAppearance(int i) {
        this.textView.setTextAppearance(i);
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.textView.setTextColor(colorStateList);
    }

    public void setTitle(CharSequence charSequence) {
        this.textView.setText(charSequence);
    }
}
