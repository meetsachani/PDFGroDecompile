package oOOO0O0O.OoooO00;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.ActionProvider;
import android.view.CollapsibleActionView;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import java.lang.reflect.Method;
import oOOO0O0O.o000Oo0o.C1454Wja3o2vx62;
import oOOO0O0O.o000Oooo.C1507BsUTWEAMAI;

public final class OooOO0O extends eyd3OXAZgV implements MenuItem {
    private Method mSetExclusiveCheckableMethod;
    private final C1454Wja3o2vx62 mWrappedObject;

    public OooOO0O(Context context, C1454Wja3o2vx62 wja3o2vx62) {
        super(context);
        if (wja3o2vx62 != null) {
            this.mWrappedObject = wja3o2vx62;
            return;
        }
        throw new IllegalArgumentException("Wrapped Object can not be null.");
    }

    public final void cWbN6pumKk() {
        try {
            if (this.mSetExclusiveCheckableMethod == null) {
                this.mSetExclusiveCheckableMethod = this.mWrappedObject.getClass().getDeclaredMethod("setExclusiveCheckable", new Class[]{Boolean.TYPE});
            }
            this.mSetExclusiveCheckableMethod.invoke(this.mWrappedObject, new Object[]{Boolean.TRUE});
        } catch (Exception e) {
            Log.w("MenuItemWrapper", "Error while calling setExclusiveCheckable", e);
        }
    }

    public final boolean collapseActionView() {
        return this.mWrappedObject.collapseActionView();
    }

    public final boolean expandActionView() {
        return this.mWrappedObject.expandActionView();
    }

    public final ActionProvider getActionProvider() {
        C1507BsUTWEAMAI HISPj7KHQ7 = this.mWrappedObject.HISPj7KHQ7();
        if (HISPj7KHQ7 instanceof C0746OooO0oO) {
            return ((C0746OooO0oO) HISPj7KHQ7).mInner;
        }
        return null;
    }

    public final View getActionView() {
        View actionView = this.mWrappedObject.getActionView();
        return actionView instanceof C0747OooO0oo ? (View) ((C0747OooO0oo) actionView).o0000OO0 : actionView;
    }

    public final int getAlphabeticModifiers() {
        return this.mWrappedObject.getAlphabeticModifiers();
    }

    public final char getAlphabeticShortcut() {
        return this.mWrappedObject.getAlphabeticShortcut();
    }

    public final CharSequence getContentDescription() {
        return this.mWrappedObject.getContentDescription();
    }

    public final int getGroupId() {
        return this.mWrappedObject.getGroupId();
    }

    public final Drawable getIcon() {
        return this.mWrappedObject.getIcon();
    }

    public final ColorStateList getIconTintList() {
        return this.mWrappedObject.getIconTintList();
    }

    public final PorterDuff.Mode getIconTintMode() {
        return this.mWrappedObject.getIconTintMode();
    }

    public final Intent getIntent() {
        return this.mWrappedObject.getIntent();
    }

    public final int getItemId() {
        return this.mWrappedObject.getItemId();
    }

    public final ContextMenu.ContextMenuInfo getMenuInfo() {
        return this.mWrappedObject.getMenuInfo();
    }

    public final int getNumericModifiers() {
        return this.mWrappedObject.getNumericModifiers();
    }

    public final char getNumericShortcut() {
        return this.mWrappedObject.getNumericShortcut();
    }

    public final int getOrder() {
        return this.mWrappedObject.getOrder();
    }

    public final SubMenu getSubMenu() {
        return this.mWrappedObject.getSubMenu();
    }

    public final CharSequence getTitle() {
        return this.mWrappedObject.getTitle();
    }

    public final CharSequence getTitleCondensed() {
        return this.mWrappedObject.getTitleCondensed();
    }

    public final CharSequence getTooltipText() {
        return this.mWrappedObject.getTooltipText();
    }

    public final boolean hasSubMenu() {
        return this.mWrappedObject.hasSubMenu();
    }

    public final boolean isActionViewExpanded() {
        return this.mWrappedObject.isActionViewExpanded();
    }

    public final boolean isCheckable() {
        return this.mWrappedObject.isCheckable();
    }

    public final boolean isChecked() {
        return this.mWrappedObject.isChecked();
    }

    public final boolean isEnabled() {
        return this.mWrappedObject.isEnabled();
    }

    public final boolean isVisible() {
        return this.mWrappedObject.isVisible();
    }

    public final MenuItem setActionProvider(ActionProvider actionProvider) {
        C0746OooO0oO oooO0oO = new C0746OooO0oO(this, this.o0000OO0, actionProvider);
        C1454Wja3o2vx62 wja3o2vx62 = this.mWrappedObject;
        if (actionProvider == null) {
            oooO0oO = null;
        }
        wja3o2vx62.Wja3o2vx62(oooO0oO);
        return this;
    }

    public final MenuItem setActionView(View view) {
        if (view instanceof CollapsibleActionView) {
            view = new C0747OooO0oo(view);
        }
        this.mWrappedObject.setActionView(view);
        return this;
    }

    public final MenuItem setAlphabeticShortcut(char c) {
        this.mWrappedObject.setAlphabeticShortcut(c);
        return this;
    }

    public final MenuItem setCheckable(boolean z) {
        this.mWrappedObject.setCheckable(z);
        return this;
    }

    public final MenuItem setChecked(boolean z) {
        this.mWrappedObject.setChecked(z);
        return this;
    }

    public final MenuItem setContentDescription(CharSequence charSequence) {
        this.mWrappedObject.setContentDescription(charSequence);
        return this;
    }

    public final MenuItem setEnabled(boolean z) {
        this.mWrappedObject.setEnabled(z);
        return this;
    }

    public final MenuItem setIcon(Drawable drawable) {
        this.mWrappedObject.setIcon(drawable);
        return this;
    }

    public final MenuItem setIconTintList(ColorStateList colorStateList) {
        this.mWrappedObject.setIconTintList(colorStateList);
        return this;
    }

    public final MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.mWrappedObject.setIconTintMode(mode);
        return this;
    }

    public final MenuItem setIntent(Intent intent) {
        this.mWrappedObject.setIntent(intent);
        return this;
    }

    public final MenuItem setNumericShortcut(char c) {
        this.mWrappedObject.setNumericShortcut(c);
        return this;
    }

    public final MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.mWrappedObject.setOnActionExpandListener(onActionExpandListener != null ? new OooO(this, onActionExpandListener) : null);
        return this;
    }

    public final MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.mWrappedObject.setOnMenuItemClickListener(onMenuItemClickListener != null ? new OooOO0(this, onMenuItemClickListener) : null);
        return this;
    }

    public final MenuItem setShortcut(char c, char c2) {
        this.mWrappedObject.setShortcut(c, c2);
        return this;
    }

    public final void setShowAsAction(int i) {
        this.mWrappedObject.setShowAsAction(i);
    }

    public final MenuItem setShowAsActionFlags(int i) {
        this.mWrappedObject.setShowAsActionFlags(i);
        return this;
    }

    public final MenuItem setTitle(CharSequence charSequence) {
        this.mWrappedObject.setTitle(charSequence);
        return this;
    }

    public final MenuItem setTitleCondensed(CharSequence charSequence) {
        this.mWrappedObject.setTitleCondensed(charSequence);
        return this;
    }

    public final MenuItem setTooltipText(CharSequence charSequence) {
        this.mWrappedObject.setTooltipText(charSequence);
        return this;
    }

    public final MenuItem setVisible(boolean z) {
        return this.mWrappedObject.setVisible(z);
    }

    public final MenuItem setAlphabeticShortcut(char c, int i) {
        this.mWrappedObject.setAlphabeticShortcut(c, i);
        return this;
    }

    public final MenuItem setIcon(int i) {
        this.mWrappedObject.setIcon(i);
        return this;
    }

    public final MenuItem setNumericShortcut(char c, int i) {
        this.mWrappedObject.setNumericShortcut(c, i);
        return this;
    }

    public final MenuItem setShortcut(char c, char c2, int i, int i2) {
        this.mWrappedObject.setShortcut(c, c2, i, i2);
        return this;
    }

    public final MenuItem setTitle(int i) {
        this.mWrappedObject.setTitle(i);
        return this;
    }

    public final MenuItem setActionView(int i) {
        this.mWrappedObject.setActionView(i);
        View actionView = this.mWrappedObject.getActionView();
        if (actionView instanceof CollapsibleActionView) {
            this.mWrappedObject.setActionView(new C0747OooO0oo(actionView));
        }
        return this;
    }
}
