package oOOO0O0O.OooOoo;

import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.supportv1.v7.appcompat.R;
import android.util.AttributeSet;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import java.lang.reflect.Constructor;
import oOOO0O0O.OooOo0O.C0458eyd3OXAZgV;
import oOOO0O0O.OooOooO.C0492OooO0Oo;
import oOOO0O0O.OooOooO.C0496OyIbF7L6XB;
import oOOO0O0O.OooOooo.C0533Oooo00o;
import okhttp3.internal.http2.Settings;

public final class OyIbF7L6XB {
    private static final int defaultGroupId = 0;
    private static final int defaultItemCategory = 0;
    private static final int defaultItemCheckable = 0;
    private static final boolean defaultItemChecked = false;
    private static final boolean defaultItemEnabled = true;
    private static final int defaultItemId = 0;
    private static final int defaultItemOrder = 0;
    private static final boolean defaultItemVisible = true;
    public C0458eyd3OXAZgV HISPj7KHQ7;
    public final /* synthetic */ OooO00o Wja3o2vx62;
    private int groupCategory;
    private int groupCheckable;
    private boolean groupEnabled;
    private int groupId;
    private int groupOrder;
    private boolean groupVisible;
    private String itemActionProviderClassName;
    private String itemActionViewClassName;
    private int itemActionViewLayout;
    private boolean itemAdded;
    private int itemAlphabeticModifiers;
    private char itemAlphabeticShortcut;
    private int itemCategoryOrder;
    private int itemCheckable;
    private boolean itemChecked;
    private CharSequence itemContentDescription;
    private boolean itemEnabled;
    private int itemIconResId;
    private ColorStateList itemIconTintList = null;
    private PorterDuff.Mode itemIconTintMode = null;
    private int itemId;
    private String itemListenerMethodName;
    private int itemNumericModifiers;
    private char itemNumericShortcut;
    private int itemShowAsAction;
    private CharSequence itemTitle;
    private CharSequence itemTitleCondensed;
    private CharSequence itemTooltipText;
    private boolean itemVisible;
    private Menu menu;

    public OyIbF7L6XB(OooO00o oooO00o, Menu menu2) {
        this.Wja3o2vx62 = oooO00o;
        this.menu = menu2;
        cWbN6pumKk();
    }

    public final void BsUTWEAMAI(AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = this.Wja3o2vx62.eyd3OXAZgV.obtainStyledAttributes(attributeSet, R.styleable.MenuGroup);
        this.groupId = obtainStyledAttributes.getResourceId(R.styleable.MenuGroup_android_id, 0);
        this.groupCategory = obtainStyledAttributes.getInt(R.styleable.MenuGroup_android_menuCategory, 0);
        this.groupOrder = obtainStyledAttributes.getInt(R.styleable.MenuGroup_android_orderInCategory, 0);
        this.groupCheckable = obtainStyledAttributes.getInt(R.styleable.MenuGroup_android_checkableBehavior, 0);
        this.groupVisible = obtainStyledAttributes.getBoolean(R.styleable.MenuGroup_android_visible, true);
        this.groupEnabled = obtainStyledAttributes.getBoolean(R.styleable.MenuGroup_android_enabled, true);
        obtainStyledAttributes.recycle();
    }

    public final Object DxDJysLV5r(String str, Class[] clsArr, Object[] objArr) {
        try {
            Constructor<?> constructor = this.Wja3o2vx62.eyd3OXAZgV.getClassLoader().loadClass(str).getConstructor(clsArr);
            constructor.setAccessible(true);
            return constructor.newInstance(objArr);
        } catch (Exception e) {
            Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e);
            return null;
        }
    }

    public final void HISPj7KHQ7() {
        this.itemAdded = true;
        SJowARcXwM(this.menu.add(this.groupId, this.itemId, this.itemCategoryOrder, this.itemTitle));
    }

    public final void R7N8DF4OVS(AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = this.Wja3o2vx62.eyd3OXAZgV.obtainStyledAttributes(attributeSet, R.styleable.MenuItem);
        this.itemId = obtainStyledAttributes.getResourceId(R.styleable.MenuItem_android_id, 0);
        this.itemCategoryOrder = (obtainStyledAttributes.getInt(R.styleable.MenuItem_android_menuCategory, this.groupCategory) & -65536) | (obtainStyledAttributes.getInt(R.styleable.MenuItem_android_orderInCategory, this.groupOrder) & Settings.DEFAULT_INITIAL_WINDOW_SIZE);
        this.itemTitle = obtainStyledAttributes.getText(R.styleable.MenuItem_android_title);
        this.itemTitleCondensed = obtainStyledAttributes.getText(R.styleable.MenuItem_android_titleCondensed);
        this.itemIconResId = obtainStyledAttributes.getResourceId(R.styleable.MenuItem_android_icon, 0);
        String string = obtainStyledAttributes.getString(R.styleable.MenuItem_android_alphabeticShortcut);
        this.itemAlphabeticShortcut = string == null ? 0 : string.charAt(0);
        this.itemAlphabeticModifiers = obtainStyledAttributes.getInt(R.styleable.MenuItem_alphabeticModifiers, 4096);
        String string2 = obtainStyledAttributes.getString(R.styleable.MenuItem_android_numericShortcut);
        this.itemNumericShortcut = string2 == null ? 0 : string2.charAt(0);
        this.itemNumericModifiers = obtainStyledAttributes.getInt(R.styleable.MenuItem_numericModifiers, 4096);
        this.itemCheckable = obtainStyledAttributes.hasValue(R.styleable.MenuItem_android_checkable) ? obtainStyledAttributes.getBoolean(R.styleable.MenuItem_android_checkable, false) : this.groupCheckable;
        this.itemChecked = obtainStyledAttributes.getBoolean(R.styleable.MenuItem_android_checked, false);
        this.itemVisible = obtainStyledAttributes.getBoolean(R.styleable.MenuItem_android_visible, this.groupVisible);
        this.itemEnabled = obtainStyledAttributes.getBoolean(R.styleable.MenuItem_android_enabled, this.groupEnabled);
        this.itemShowAsAction = obtainStyledAttributes.getInt(R.styleable.MenuItem_showAsAction, -1);
        this.itemListenerMethodName = obtainStyledAttributes.getString(R.styleable.MenuItem_android_onClick);
        this.itemActionViewLayout = obtainStyledAttributes.getResourceId(R.styleable.MenuItem_actionLayout, 0);
        this.itemActionViewClassName = obtainStyledAttributes.getString(R.styleable.MenuItem_actionViewClass);
        String string3 = obtainStyledAttributes.getString(R.styleable.MenuItem_actionProviderClass);
        this.itemActionProviderClassName = string3;
        boolean z = string3 != null;
        if (z && this.itemActionViewLayout == 0 && this.itemActionViewClassName == null) {
            this.HISPj7KHQ7 = (C0458eyd3OXAZgV) DxDJysLV5r(string3, OooO00o.DxDJysLV5r, this.Wja3o2vx62.HISPj7KHQ7);
        } else {
            if (z) {
                Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
            }
            this.HISPj7KHQ7 = null;
        }
        this.itemContentDescription = obtainStyledAttributes.getText(R.styleable.MenuItem_contentDescription);
        this.itemTooltipText = obtainStyledAttributes.getText(R.styleable.MenuItem_tooltipText);
        if (obtainStyledAttributes.hasValue(R.styleable.MenuItem_iconTintMode)) {
            this.itemIconTintMode = C0533Oooo00o.Wja3o2vx62(obtainStyledAttributes.getInt(R.styleable.MenuItem_iconTintMode, -1), this.itemIconTintMode);
        } else {
            this.itemIconTintMode = null;
        }
        if (obtainStyledAttributes.hasValue(R.styleable.MenuItem_iconTint)) {
            this.itemIconTintList = obtainStyledAttributes.getColorStateList(R.styleable.MenuItem_iconTint);
        } else {
            this.itemIconTintList = null;
        }
        obtainStyledAttributes.recycle();
        this.itemAdded = false;
    }

    public final void SJowARcXwM(MenuItem menuItem) {
        boolean z = false;
        menuItem.setChecked(this.itemChecked).setVisible(this.itemVisible).setEnabled(this.itemEnabled).setCheckable(this.itemCheckable >= 1).setTitleCondensed(this.itemTitleCondensed).setIcon(this.itemIconResId);
        int i = this.itemShowAsAction;
        if (i >= 0) {
            menuItem.setShowAsAction(i);
        }
        String str = this.itemListenerMethodName;
        OooO00o oooO00o = this.Wja3o2vx62;
        if (str != null) {
            if (!oooO00o.eyd3OXAZgV.isRestricted()) {
                menuItem.setOnMenuItemClickListener(new SJowARcXwM(oooO00o.Wja3o2vx62(), this.itemListenerMethodName));
            } else {
                throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
            }
        }
        boolean z2 = menuItem instanceof C0496OyIbF7L6XB;
        if (z2) {
            C0496OyIbF7L6XB oyIbF7L6XB = (C0496OyIbF7L6XB) menuItem;
        }
        if (this.itemCheckable >= 2) {
            if (z2) {
                ((C0496OyIbF7L6XB) menuItem).OooO0o0(true);
            } else if (menuItem instanceof C0492OooO0Oo) {
                ((C0492OooO0Oo) menuItem).OooOo();
            }
        }
        String str2 = this.itemActionViewClassName;
        if (str2 != null) {
            menuItem.setActionView((View) DxDJysLV5r(str2, OooO00o.BsUTWEAMAI, oooO00o.Wja3o2vx62));
            z = true;
        }
        int i2 = this.itemActionViewLayout;
        if (i2 > 0) {
            if (!z) {
                menuItem.setActionView(i2);
            } else {
                Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
            }
        }
        C0458eyd3OXAZgV eyd3oxazgv = this.HISPj7KHQ7;
        if (eyd3oxazgv != null) {
            if (menuItem instanceof C0496OyIbF7L6XB) {
                ((C0496OyIbF7L6XB) menuItem).OooO(eyd3oxazgv);
            } else {
                Log.w("MenuItemCompat", "setActionProvider: item does not implement SupportMenuItem; ignoring");
            }
        }
        CharSequence charSequence = this.itemContentDescription;
        boolean z3 = menuItem instanceof C0496OyIbF7L6XB;
        if (z3) {
            ((C0496OyIbF7L6XB) menuItem).OooO0Oo(charSequence);
        } else {
            menuItem.setContentDescription(charSequence);
        }
        CharSequence charSequence2 = this.itemTooltipText;
        if (z3) {
            ((C0496OyIbF7L6XB) menuItem).OooOO0(charSequence2);
        } else {
            menuItem.setTooltipText(charSequence2);
        }
        char c = this.itemAlphabeticShortcut;
        int i3 = this.itemAlphabeticModifiers;
        if (z3) {
            ((C0496OyIbF7L6XB) menuItem).setAlphabeticShortcut(c, i3);
        } else {
            menuItem.setAlphabeticShortcut(c, i3);
        }
        char c2 = this.itemNumericShortcut;
        int i4 = this.itemNumericModifiers;
        if (z3) {
            ((C0496OyIbF7L6XB) menuItem).setNumericShortcut(c2, i4);
        } else {
            menuItem.setNumericShortcut(c2, i4);
        }
        PorterDuff.Mode mode = this.itemIconTintMode;
        if (mode != null) {
            if (z3) {
                ((C0496OyIbF7L6XB) menuItem).setIconTintMode(mode);
            } else {
                menuItem.setIconTintMode(mode);
            }
        }
        ColorStateList colorStateList = this.itemIconTintList;
        if (colorStateList == null) {
            return;
        }
        if (z3) {
            ((C0496OyIbF7L6XB) menuItem).setIconTintList(colorStateList);
        } else {
            menuItem.setIconTintList(colorStateList);
        }
    }

    public final SubMenu Wja3o2vx62() {
        this.itemAdded = true;
        SubMenu addSubMenu = this.menu.addSubMenu(this.groupId, this.itemId, this.itemCategoryOrder, this.itemTitle);
        SJowARcXwM(addSubMenu.getItem());
        return addSubMenu;
    }

    public final void cWbN6pumKk() {
        this.groupId = 0;
        this.groupCategory = 0;
        this.groupOrder = 0;
        this.groupCheckable = 0;
        this.groupVisible = true;
        this.groupEnabled = true;
    }

    public final boolean eyd3OXAZgV() {
        return this.itemAdded;
    }
}
