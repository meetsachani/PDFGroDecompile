package oOOO0O0O.OooOooO;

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
import oOOO0O0O.OooOo0O.C0458eyd3OXAZgV;

/* renamed from: oOOO0O0O.OooOooO.OooO0Oo  reason: case insensitive filesystem */
public abstract class C0492OooO0Oo extends C0499Wja3o2vx62 implements MenuItem {
    private Method mSetExclusiveCheckableMethod;

    public final void OooOo() {
        try {
            Method method = this.mSetExclusiveCheckableMethod;
            Object obj = this.o0000OO;
            if (method == null) {
                this.mSetExclusiveCheckableMethod = ((C0496OyIbF7L6XB) obj).getClass().getDeclaredMethod("setExclusiveCheckable", new Class[]{Boolean.TYPE});
            }
            this.mSetExclusiveCheckableMethod.invoke(obj, new Object[]{Boolean.TRUE});
        } catch (Exception e) {
            Log.w("MenuItemWrapper", "Error while calling setExclusiveCheckable", e);
        }
    }

    public abstract C0493OooO0o0 OooOo0o(ActionProvider actionProvider);

    public final boolean collapseActionView() {
        return ((C0496OyIbF7L6XB) this.o0000OO).collapseActionView();
    }

    public final boolean expandActionView() {
        return ((C0496OyIbF7L6XB) this.o0000OO).expandActionView();
    }

    public final ActionProvider getActionProvider() {
        C0458eyd3OXAZgV BsUTWEAMAI = ((C0496OyIbF7L6XB) this.o0000OO).BsUTWEAMAI();
        if (BsUTWEAMAI instanceof C0493OooO0o0) {
            return ((C0493OooO0o0) BsUTWEAMAI).HISPj7KHQ7;
        }
        return null;
    }

    public final View getActionView() {
        View actionView = ((C0496OyIbF7L6XB) this.o0000OO).getActionView();
        return actionView instanceof C0489OooO00o ? (View) ((C0489OooO00o) actionView).o0000OO0 : actionView;
    }

    public final int getAlphabeticModifiers() {
        return ((C0496OyIbF7L6XB) this.o0000OO).getAlphabeticModifiers();
    }

    public final char getAlphabeticShortcut() {
        return ((C0496OyIbF7L6XB) this.o0000OO).getAlphabeticShortcut();
    }

    public final CharSequence getContentDescription() {
        return ((C0496OyIbF7L6XB) this.o0000OO).getContentDescription();
    }

    public final int getGroupId() {
        return ((C0496OyIbF7L6XB) this.o0000OO).getGroupId();
    }

    public final Drawable getIcon() {
        return ((C0496OyIbF7L6XB) this.o0000OO).getIcon();
    }

    public final ColorStateList getIconTintList() {
        return ((C0496OyIbF7L6XB) this.o0000OO).getIconTintList();
    }

    public final PorterDuff.Mode getIconTintMode() {
        return ((C0496OyIbF7L6XB) this.o0000OO).getIconTintMode();
    }

    public final Intent getIntent() {
        return ((C0496OyIbF7L6XB) this.o0000OO).getIntent();
    }

    public final int getItemId() {
        return ((C0496OyIbF7L6XB) this.o0000OO).getItemId();
    }

    public final ContextMenu.ContextMenuInfo getMenuInfo() {
        return ((C0496OyIbF7L6XB) this.o0000OO).getMenuInfo();
    }

    public final int getNumericModifiers() {
        return ((C0496OyIbF7L6XB) this.o0000OO).getNumericModifiers();
    }

    public final char getNumericShortcut() {
        return ((C0496OyIbF7L6XB) this.o0000OO).getNumericShortcut();
    }

    public final int getOrder() {
        return ((C0496OyIbF7L6XB) this.o0000OO).getOrder();
    }

    public final SubMenu getSubMenu() {
        return ((C0496OyIbF7L6XB) this.o0000OO).getSubMenu();
    }

    public final CharSequence getTitle() {
        return ((C0496OyIbF7L6XB) this.o0000OO).getTitle();
    }

    public final CharSequence getTitleCondensed() {
        return ((C0496OyIbF7L6XB) this.o0000OO).getTitleCondensed();
    }

    public final CharSequence getTooltipText() {
        return ((C0496OyIbF7L6XB) this.o0000OO).getTooltipText();
    }

    public final boolean hasSubMenu() {
        return ((C0496OyIbF7L6XB) this.o0000OO).hasSubMenu();
    }

    public final boolean isActionViewExpanded() {
        return ((C0496OyIbF7L6XB) this.o0000OO).isActionViewExpanded();
    }

    public final boolean isCheckable() {
        return ((C0496OyIbF7L6XB) this.o0000OO).isCheckable();
    }

    public final boolean isChecked() {
        return ((C0496OyIbF7L6XB) this.o0000OO).isChecked();
    }

    public final boolean isEnabled() {
        return ((C0496OyIbF7L6XB) this.o0000OO).isEnabled();
    }

    public final boolean isVisible() {
        return ((C0496OyIbF7L6XB) this.o0000OO).isVisible();
    }

    public final MenuItem setActionProvider(ActionProvider actionProvider) {
        ((C0496OyIbF7L6XB) this.o0000OO).OooO(actionProvider != null ? OooOo0o(actionProvider) : null);
        return this;
    }

    public final MenuItem setActionView(int i) {
        Object obj = this.o0000OO;
        ((C0496OyIbF7L6XB) obj).setActionView(i);
        View actionView = ((C0496OyIbF7L6XB) obj).getActionView();
        if (actionView instanceof CollapsibleActionView) {
            ((C0496OyIbF7L6XB) obj).setActionView(new C0489OooO00o(actionView));
        }
        return this;
    }

    public final MenuItem setAlphabeticShortcut(char c) {
        ((C0496OyIbF7L6XB) this.o0000OO).setAlphabeticShortcut(c);
        return this;
    }

    public final MenuItem setCheckable(boolean z) {
        ((C0496OyIbF7L6XB) this.o0000OO).setCheckable(z);
        return this;
    }

    public final MenuItem setChecked(boolean z) {
        ((C0496OyIbF7L6XB) this.o0000OO).setChecked(z);
        return this;
    }

    public final MenuItem setContentDescription(CharSequence charSequence) {
        ((C0496OyIbF7L6XB) this.o0000OO).OooO0Oo(charSequence);
        return this;
    }

    public final MenuItem setEnabled(boolean z) {
        ((C0496OyIbF7L6XB) this.o0000OO).setEnabled(z);
        return this;
    }

    public final MenuItem setIcon(int i) {
        ((C0496OyIbF7L6XB) this.o0000OO).setIcon(i);
        return this;
    }

    public final MenuItem setIconTintList(ColorStateList colorStateList) {
        ((C0496OyIbF7L6XB) this.o0000OO).setIconTintList(colorStateList);
        return this;
    }

    public final MenuItem setIconTintMode(PorterDuff.Mode mode) {
        ((C0496OyIbF7L6XB) this.o0000OO).setIconTintMode(mode);
        return this;
    }

    public final MenuItem setIntent(Intent intent) {
        ((C0496OyIbF7L6XB) this.o0000OO).setIntent(intent);
        return this;
    }

    public final MenuItem setNumericShortcut(char c) {
        ((C0496OyIbF7L6XB) this.o0000OO).setNumericShortcut(c);
        return this;
    }

    public final MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        ((C0496OyIbF7L6XB) this.o0000OO).setOnActionExpandListener(onActionExpandListener != null ? new C0490OooO0O0(this, onActionExpandListener) : null);
        return this;
    }

    public final MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        ((C0496OyIbF7L6XB) this.o0000OO).setOnMenuItemClickListener(onMenuItemClickListener != null ? new C0491OooO0OO(this, onMenuItemClickListener) : null);
        return this;
    }

    public final MenuItem setShortcut(char c, char c2) {
        ((C0496OyIbF7L6XB) this.o0000OO).setShortcut(c, c2);
        return this;
    }

    public final void setShowAsAction(int i) {
        ((C0496OyIbF7L6XB) this.o0000OO).setShowAsAction(i);
    }

    public final MenuItem setShowAsActionFlags(int i) {
        ((C0496OyIbF7L6XB) this.o0000OO).setShowAsActionFlags(i);
        return this;
    }

    public final MenuItem setTitle(int i) {
        ((C0496OyIbF7L6XB) this.o0000OO).setTitle(i);
        return this;
    }

    public final MenuItem setTitleCondensed(CharSequence charSequence) {
        ((C0496OyIbF7L6XB) this.o0000OO).setTitleCondensed(charSequence);
        return this;
    }

    public final MenuItem setTooltipText(CharSequence charSequence) {
        ((C0496OyIbF7L6XB) this.o0000OO).OooOO0(charSequence);
        return this;
    }

    public final MenuItem setVisible(boolean z) {
        C0496OyIbF7L6XB oyIbF7L6XB = (C0496OyIbF7L6XB) this.o0000OO;
        oyIbF7L6XB.setVisible(z);
        return oyIbF7L6XB;
    }

    public final MenuItem setActionView(View view) {
        if (view instanceof CollapsibleActionView) {
            view = new C0489OooO00o(view);
        }
        ((C0496OyIbF7L6XB) this.o0000OO).setActionView(view);
        return this;
    }

    public final MenuItem setAlphabeticShortcut(char c, int i) {
        ((C0496OyIbF7L6XB) this.o0000OO).setAlphabeticShortcut(c, i);
        return this;
    }

    public final MenuItem setIcon(Drawable drawable) {
        ((C0496OyIbF7L6XB) this.o0000OO).setIcon(drawable);
        return this;
    }

    public final MenuItem setNumericShortcut(char c, int i) {
        ((C0496OyIbF7L6XB) this.o0000OO).setNumericShortcut(c, i);
        return this;
    }

    public final MenuItem setShortcut(char c, char c2, int i, int i2) {
        ((C0496OyIbF7L6XB) this.o0000OO).setShortcut(c, c2, i, i2);
        return this;
    }

    public final MenuItem setTitle(CharSequence charSequence) {
        ((C0496OyIbF7L6XB) this.o0000OO).setTitle(charSequence);
        return this;
    }
}
