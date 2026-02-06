package oOOO0O0O.Oooo;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import java.lang.reflect.Constructor;
import oOOO0O0O.Oooo0OO.C0615HISPj7KHQ7;
import oOOO0O0O.OoooO0.C0713Ooooo00;
import oOOO0O0O.OoooO0.C0734o0000Ooo;
import oOOO0O0O.OoooO00.OooO0o;
import oOOO0O0O.OoooO00.OooOO0O;
import oOOO0O0O.o000Oo0o.C1454Wja3o2vx62;
import oOOO0O0O.o000Oooo.C1507BsUTWEAMAI;
import okhttp3.internal.http2.Settings;

/* renamed from: oOOO0O0O.Oooo.OyIbF7L6XB  reason: case insensitive filesystem */
public final class C0580OyIbF7L6XB {
    private static final int defaultGroupId = 0;
    private static final int defaultItemCategory = 0;
    private static final int defaultItemCheckable = 0;
    private static final boolean defaultItemChecked = false;
    private static final boolean defaultItemEnabled = true;
    private static final int defaultItemId = 0;
    private static final int defaultItemOrder = 0;
    private static final boolean defaultItemVisible = true;
    public C1507BsUTWEAMAI HISPj7KHQ7;
    public final /* synthetic */ C0574OooO00o Wja3o2vx62;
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

    public C0580OyIbF7L6XB(C0574OooO00o oooO00o, Menu menu2) {
        this.Wja3o2vx62 = oooO00o;
        this.menu = menu2;
        cWbN6pumKk();
    }

    public final void BsUTWEAMAI(AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = this.Wja3o2vx62.eyd3OXAZgV.obtainStyledAttributes(attributeSet, C0615HISPj7KHQ7.OooO0oO);
        this.groupId = obtainStyledAttributes.getResourceId(1, 0);
        this.groupCategory = obtainStyledAttributes.getInt(3, 0);
        this.groupOrder = obtainStyledAttributes.getInt(4, 0);
        this.groupCheckable = obtainStyledAttributes.getInt(5, 0);
        this.groupVisible = obtainStyledAttributes.getBoolean(2, true);
        this.groupEnabled = obtainStyledAttributes.getBoolean(0, true);
        obtainStyledAttributes.recycle();
    }

    public final Object DxDJysLV5r(String str, Class[] clsArr, Object[] objArr) {
        try {
            Constructor<?> constructor = Class.forName(str, false, this.Wja3o2vx62.eyd3OXAZgV.getClassLoader()).getConstructor(clsArr);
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
        C0574OooO00o oooO00o = this.Wja3o2vx62;
        Context context = oooO00o.eyd3OXAZgV;
        C0734o0000Ooo o0000ooo = new C0734o0000Ooo(context, context.obtainStyledAttributes(attributeSet, C0615HISPj7KHQ7.OooO0oo));
        this.itemId = o0000ooo.OooO0o0(2, 0);
        this.itemCategoryOrder = (o0000ooo.OooO0O0(5, this.groupCategory) & -65536) | (o0000ooo.OooO0O0(6, this.groupOrder) & Settings.DEFAULT_INITIAL_WINDOW_SIZE);
        this.itemTitle = o0000ooo.OooO0oO(7);
        this.itemTitleCondensed = o0000ooo.OooO0oO(8);
        this.itemIconResId = o0000ooo.OooO0o0(0, 0);
        String OooO0o = o0000ooo.OooO0o(9);
        this.itemAlphabeticShortcut = OooO0o == null ? 0 : OooO0o.charAt(0);
        this.itemAlphabeticModifiers = o0000ooo.OooO0O0(16, 4096);
        String OooO0o2 = o0000ooo.OooO0o(10);
        this.itemNumericShortcut = OooO0o2 == null ? 0 : OooO0o2.charAt(0);
        this.itemNumericModifiers = o0000ooo.OooO0O0(20, 4096);
        if (o0000ooo.OooOO0(11)) {
            this.itemCheckable = o0000ooo.HISPj7KHQ7(11, false) ? 1 : 0;
        } else {
            this.itemCheckable = this.groupCheckable;
        }
        this.itemChecked = o0000ooo.HISPj7KHQ7(3, false);
        this.itemVisible = o0000ooo.HISPj7KHQ7(4, this.groupVisible);
        boolean z = true;
        this.itemEnabled = o0000ooo.HISPj7KHQ7(1, this.groupEnabled);
        this.itemShowAsAction = o0000ooo.OooO0O0(21, -1);
        this.itemListenerMethodName = o0000ooo.OooO0o(12);
        this.itemActionViewLayout = o0000ooo.OooO0o0(13, 0);
        this.itemActionViewClassName = o0000ooo.OooO0o(15);
        String OooO0o3 = o0000ooo.OooO0o(14);
        this.itemActionProviderClassName = OooO0o3;
        if (OooO0o3 == null) {
            z = false;
        }
        if (z && this.itemActionViewLayout == 0 && this.itemActionViewClassName == null) {
            this.HISPj7KHQ7 = (C1507BsUTWEAMAI) DxDJysLV5r(OooO0o3, C0574OooO00o.BsUTWEAMAI, oooO00o.Wja3o2vx62);
        } else {
            if (z) {
                Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
            }
            this.HISPj7KHQ7 = null;
        }
        this.itemContentDescription = o0000ooo.OooO0oO(17);
        this.itemTooltipText = o0000ooo.OooO0oO(22);
        if (o0000ooo.OooOO0(19)) {
            this.itemIconTintMode = C0713Ooooo00.eyd3OXAZgV(o0000ooo.OooO0O0(19, -1), this.itemIconTintMode);
        } else {
            this.itemIconTintMode = null;
        }
        if (o0000ooo.OooOO0(18)) {
            this.itemIconTintList = o0000ooo.eyd3OXAZgV(18);
        } else {
            this.itemIconTintList = null;
        }
        o0000ooo.OooOOO0();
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
        C0574OooO00o oooO00o = this.Wja3o2vx62;
        if (str != null) {
            if (!oooO00o.eyd3OXAZgV.isRestricted()) {
                menuItem.setOnMenuItemClickListener(new C0582SJowARcXwM(oooO00o.Wja3o2vx62(), this.itemListenerMethodName));
            } else {
                throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
            }
        }
        if (this.itemCheckable >= 2) {
            if (menuItem instanceof OooO0o) {
                ((OooO0o) menuItem).OooO0oo(true);
            } else if (menuItem instanceof OooOO0O) {
                ((OooOO0O) menuItem).cWbN6pumKk();
            }
        }
        String str2 = this.itemActionViewClassName;
        if (str2 != null) {
            menuItem.setActionView((View) DxDJysLV5r(str2, C0574OooO00o.DxDJysLV5r, oooO00o.HISPj7KHQ7));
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
        C1507BsUTWEAMAI bsUTWEAMAI = this.HISPj7KHQ7;
        if (bsUTWEAMAI != null) {
            if (menuItem instanceof C1454Wja3o2vx62) {
                ((C1454Wja3o2vx62) menuItem).Wja3o2vx62(bsUTWEAMAI);
            } else {
                Log.w("MenuItemCompat", "setActionProvider: item does not implement SupportMenuItem; ignoring");
            }
        }
        CharSequence charSequence = this.itemContentDescription;
        boolean z2 = menuItem instanceof C1454Wja3o2vx62;
        if (z2) {
            ((C1454Wja3o2vx62) menuItem).setContentDescription(charSequence);
        } else {
            menuItem.setContentDescription(charSequence);
        }
        CharSequence charSequence2 = this.itemTooltipText;
        if (z2) {
            ((C1454Wja3o2vx62) menuItem).setTooltipText(charSequence2);
        } else {
            menuItem.setTooltipText(charSequence2);
        }
        char c = this.itemAlphabeticShortcut;
        int i3 = this.itemAlphabeticModifiers;
        if (z2) {
            ((C1454Wja3o2vx62) menuItem).setAlphabeticShortcut(c, i3);
        } else {
            menuItem.setAlphabeticShortcut(c, i3);
        }
        char c2 = this.itemNumericShortcut;
        int i4 = this.itemNumericModifiers;
        if (z2) {
            ((C1454Wja3o2vx62) menuItem).setNumericShortcut(c2, i4);
        } else {
            menuItem.setNumericShortcut(c2, i4);
        }
        PorterDuff.Mode mode = this.itemIconTintMode;
        if (mode != null) {
            if (z2) {
                ((C1454Wja3o2vx62) menuItem).setIconTintMode(mode);
            } else {
                menuItem.setIconTintMode(mode);
            }
        }
        ColorStateList colorStateList = this.itemIconTintList;
        if (colorStateList == null) {
            return;
        }
        if (z2) {
            ((C1454Wja3o2vx62) menuItem).setIconTintList(colorStateList);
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
