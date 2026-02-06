package oOOO0O0O.OoooO00;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.LinearLayout;
import com.moloco.sdk.acm.eventprocessing.eyd3OXAZgV;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.HISPj7KHQ7.Wja3o2vx62;
import oOOO0O0O.o000Oo0o.C1454Wja3o2vx62;
import oOOO0O0O.o000Oooo.C1507BsUTWEAMAI;

public final class OooO0o implements C1454Wja3o2vx62 {
    private static final int CHECKABLE = 1;
    private static final int CHECKED = 2;
    private static final int ENABLED = 16;
    private static final int EXCLUSIVE = 4;
    private static final int HIDDEN = 8;
    private static final int IS_ACTION = 32;
    private static final int SHOW_AS_ACTION_MASK = 3;
    private static final String TAG = "MenuItemImpl";
    private C1507BsUTWEAMAI mActionProvider;
    private View mActionView;
    private final int mCategoryOrder;
    private MenuItem.OnMenuItemClickListener mClickListener;
    private CharSequence mContentDescription;
    private int mFlags = 16;
    private final int mGroup;
    private boolean mHasIconTint = false;
    private boolean mHasIconTintMode = false;
    private Drawable mIconDrawable;
    private int mIconResId = 0;
    private ColorStateList mIconTintList = null;
    private PorterDuff.Mode mIconTintMode = null;
    private final int mId;
    private Intent mIntent;
    private boolean mIsActionViewExpanded = false;
    private Runnable mItemCallback;
    private ContextMenu.ContextMenuInfo mMenuInfo;
    private boolean mNeedToApplyIconTint = false;
    private MenuItem.OnActionExpandListener mOnActionExpandListener;
    private final int mOrdering;
    private char mShortcutAlphabeticChar;
    private int mShortcutAlphabeticModifiers = 4096;
    private char mShortcutNumericChar;
    private int mShortcutNumericModifiers = 4096;
    private int mShowAsAction;
    private C0754OooOo0O mSubMenu;
    private CharSequence mTitle;
    private CharSequence mTitleCondensed;
    private CharSequence mTooltipText;
    public final C0744OooO0Oo o0000OO0;

    public OooO0o(C0744OooO0Oo oooO0Oo, int i, int i2, int i3, int i4, CharSequence charSequence, int i5) {
        this.o0000OO0 = oooO0Oo;
        this.mId = i2;
        this.mGroup = i;
        this.mCategoryOrder = i3;
        this.mOrdering = i4;
        this.mTitle = charSequence;
        this.mShowAsAction = i5;
    }

    public static void eyd3OXAZgV(int i, int i2, String str, StringBuilder sb) {
        if ((i & i2) == i2) {
            sb.append(str);
        }
    }

    public final int BsUTWEAMAI() {
        return this.mOrdering;
    }

    public final Drawable DxDJysLV5r(Drawable drawable) {
        if (drawable != null && this.mNeedToApplyIconTint && (this.mHasIconTint || this.mHasIconTintMode)) {
            drawable = drawable.mutate();
            if (this.mHasIconTint) {
                drawable.setTintList(this.mIconTintList);
            }
            if (this.mHasIconTintMode) {
                drawable.setTintMode(this.mIconTintMode);
            }
            this.mNeedToApplyIconTint = false;
        }
        return drawable;
    }

    public final C1507BsUTWEAMAI HISPj7KHQ7() {
        return this.mActionProvider;
    }

    public final void OooO(boolean z) {
        if (z) {
            this.mFlags |= 32;
        } else {
            this.mFlags &= -33;
        }
    }

    public final boolean OooO00o() {
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = this.mClickListener;
        if (onMenuItemClickListener != null && onMenuItemClickListener.onMenuItemClick(this)) {
            return true;
        }
        C0744OooO0Oo oooO0Oo = this.o0000OO0;
        if (oooO0Oo.cWbN6pumKk(oooO0Oo, this)) {
            return true;
        }
        Runnable runnable = this.mItemCallback;
        if (runnable != null) {
            runnable.run();
            return true;
        }
        if (this.mIntent != null) {
            try {
                oooO0Oo.OooO0o0().startActivity(this.mIntent);
                return true;
            } catch (ActivityNotFoundException e) {
                Log.e(TAG, "Can't find activity to handle intent; ignoring", e);
            }
        }
        C1507BsUTWEAMAI bsUTWEAMAI = this.mActionProvider;
        return bsUTWEAMAI != null && bsUTWEAMAI.DxDJysLV5r();
    }

    public final boolean OooO0O0() {
        return (this.mFlags & 32) == 32;
    }

    public final boolean OooO0OO() {
        return (this.mFlags & 4) != 0;
    }

    public final boolean OooO0Oo() {
        return (this.mShowAsAction & 1) == 1;
    }

    public final void OooO0o(boolean z) {
        this.mIsActionViewExpanded = z;
        this.o0000OO0.OooOOo0(false);
    }

    public final boolean OooO0o0() {
        return (this.mShowAsAction & 2) == 2;
    }

    public final void OooO0oO(boolean z) {
        int i = this.mFlags;
        int i2 = (z ? 2 : 0) | (i & -3);
        this.mFlags = i2;
        if (i != i2) {
            this.o0000OO0.OooOOo0(false);
        }
    }

    public final void OooO0oo(boolean z) {
        this.mFlags = (z ? 4 : 0) | (this.mFlags & -5);
    }

    public final void OooOO0(ContextMenu.ContextMenuInfo contextMenuInfo) {
        this.mMenuInfo = contextMenuInfo;
    }

    public final void OooOO0O(C0754OooOo0O oooOo0O) {
        this.mSubMenu = oooOo0O;
        oooOo0O.setHeaderTitle(this.mTitle);
    }

    public final boolean OooOO0o(boolean z) {
        int i = this.mFlags;
        int i2 = (z ? 0 : 8) | (i & -9);
        this.mFlags = i2;
        return i != i2;
    }

    public final boolean OooOOO0() {
        return (this.mShowAsAction & 4) == 4;
    }

    public final boolean OyIbF7L6XB() {
        C1507BsUTWEAMAI bsUTWEAMAI;
        if ((this.mShowAsAction & 8) == 0) {
            return false;
        }
        if (this.mActionView == null && (bsUTWEAMAI = this.mActionProvider) != null) {
            this.mActionView = bsUTWEAMAI.eyd3OXAZgV(this);
        }
        return this.mActionView != null;
    }

    public final char R7N8DF4OVS() {
        return this.o0000OO0.OooOOO0() ? this.mShortcutAlphabeticChar : this.mShortcutNumericChar;
    }

    public final CharSequence SJowARcXwM(C0751OooOOo0 oooOOo0) {
        return (oooOOo0 == null || !oooOOo0.DxDJysLV5r()) ? this.mTitle : getTitleCondensed();
    }

    public final C1454Wja3o2vx62 Wja3o2vx62(C1507BsUTWEAMAI bsUTWEAMAI) {
        C1507BsUTWEAMAI bsUTWEAMAI2 = this.mActionProvider;
        if (bsUTWEAMAI2 != null) {
            bsUTWEAMAI2.cWbN6pumKk();
        }
        this.mActionView = null;
        this.mActionProvider = bsUTWEAMAI;
        this.o0000OO0.OooOOo0(true);
        C1507BsUTWEAMAI bsUTWEAMAI3 = this.mActionProvider;
        if (bsUTWEAMAI3 != null) {
            bsUTWEAMAI3.OyIbF7L6XB(new eyd3OXAZgV(this, 9));
        }
        return this;
    }

    public final String cWbN6pumKk() {
        char R7N8DF4OVS = R7N8DF4OVS();
        if (R7N8DF4OVS == 0) {
            return "";
        }
        C0744OooO0Oo oooO0Oo = this.o0000OO0;
        Resources resources = oooO0Oo.OooO0o0().getResources();
        StringBuilder sb = new StringBuilder();
        if (ViewConfiguration.get(oooO0Oo.OooO0o0()).hasPermanentMenuKey()) {
            sb.append(resources.getString(R.string.abc_prepend_shortcut_label));
        }
        int i = oooO0Oo.OooOOO0() ? this.mShortcutAlphabeticModifiers : this.mShortcutNumericModifiers;
        eyd3OXAZgV(i, 65536, resources.getString(R.string.abc_menu_meta_shortcut_label), sb);
        eyd3OXAZgV(i, 4096, resources.getString(R.string.abc_menu_ctrl_shortcut_label), sb);
        eyd3OXAZgV(i, 2, resources.getString(R.string.abc_menu_alt_shortcut_label), sb);
        eyd3OXAZgV(i, 1, resources.getString(R.string.abc_menu_shift_shortcut_label), sb);
        eyd3OXAZgV(i, 4, resources.getString(R.string.abc_menu_sym_shortcut_label), sb);
        eyd3OXAZgV(i, 8, resources.getString(R.string.abc_menu_function_shortcut_label), sb);
        if (R7N8DF4OVS == 8) {
            sb.append(resources.getString(R.string.abc_menu_delete_shortcut_label));
        } else if (R7N8DF4OVS == 10) {
            sb.append(resources.getString(R.string.abc_menu_enter_shortcut_label));
        } else if (R7N8DF4OVS != ' ') {
            sb.append(R7N8DF4OVS);
        } else {
            sb.append(resources.getString(R.string.abc_menu_space_shortcut_label));
        }
        return sb.toString();
    }

    public final boolean collapseActionView() {
        if ((this.mShowAsAction & 8) == 0) {
            return false;
        }
        if (this.mActionView == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.mOnActionExpandListener;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionCollapse(this)) {
            return this.o0000OO0.R7N8DF4OVS(this);
        }
        return false;
    }

    public final boolean expandActionView() {
        if (!OyIbF7L6XB()) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.mOnActionExpandListener;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionExpand(this)) {
            return this.o0000OO0.SJowARcXwM(this);
        }
        return false;
    }

    public final ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    public final View getActionView() {
        View view = this.mActionView;
        if (view != null) {
            return view;
        }
        C1507BsUTWEAMAI bsUTWEAMAI = this.mActionProvider;
        if (bsUTWEAMAI == null) {
            return null;
        }
        View eyd3OXAZgV = bsUTWEAMAI.eyd3OXAZgV(this);
        this.mActionView = eyd3OXAZgV;
        return eyd3OXAZgV;
    }

    public final int getAlphabeticModifiers() {
        return this.mShortcutAlphabeticModifiers;
    }

    public final char getAlphabeticShortcut() {
        return this.mShortcutAlphabeticChar;
    }

    public final CharSequence getContentDescription() {
        return this.mContentDescription;
    }

    public final int getGroupId() {
        return this.mGroup;
    }

    public final Drawable getIcon() {
        Drawable drawable = this.mIconDrawable;
        if (drawable != null) {
            return DxDJysLV5r(drawable);
        }
        if (this.mIconResId == 0) {
            return null;
        }
        Drawable OooOoo0 = Wja3o2vx62.OooOoo0(this.o0000OO0.OooO0o0(), this.mIconResId);
        this.mIconResId = 0;
        this.mIconDrawable = OooOoo0;
        return DxDJysLV5r(OooOoo0);
    }

    public final ColorStateList getIconTintList() {
        return this.mIconTintList;
    }

    public final PorterDuff.Mode getIconTintMode() {
        return this.mIconTintMode;
    }

    public final Intent getIntent() {
        return this.mIntent;
    }

    public final int getItemId() {
        return this.mId;
    }

    public final ContextMenu.ContextMenuInfo getMenuInfo() {
        return this.mMenuInfo;
    }

    public final int getNumericModifiers() {
        return this.mShortcutNumericModifiers;
    }

    public final char getNumericShortcut() {
        return this.mShortcutNumericChar;
    }

    public final int getOrder() {
        return this.mCategoryOrder;
    }

    public final SubMenu getSubMenu() {
        return this.mSubMenu;
    }

    public final CharSequence getTitle() {
        return this.mTitle;
    }

    public final CharSequence getTitleCondensed() {
        CharSequence charSequence = this.mTitleCondensed;
        return charSequence != null ? charSequence : this.mTitle;
    }

    public final CharSequence getTooltipText() {
        return this.mTooltipText;
    }

    public final boolean hasSubMenu() {
        return this.mSubMenu != null;
    }

    public final boolean isActionViewExpanded() {
        return this.mIsActionViewExpanded;
    }

    public final boolean isCheckable() {
        return (this.mFlags & 1) == 1;
    }

    public final boolean isChecked() {
        return (this.mFlags & 2) == 2;
    }

    public final boolean isEnabled() {
        return (this.mFlags & 16) != 0;
    }

    public final boolean isVisible() {
        C1507BsUTWEAMAI bsUTWEAMAI = this.mActionProvider;
        return (bsUTWEAMAI == null || !bsUTWEAMAI.R7N8DF4OVS()) ? (this.mFlags & 8) == 0 : (this.mFlags & 8) == 0 && this.mActionProvider.Wja3o2vx62();
    }

    public final MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    public final MenuItem setActionView(View view) {
        int i;
        this.mActionView = view;
        this.mActionProvider = null;
        if (view != null && view.getId() == -1 && (i = this.mId) > 0) {
            view.setId(i);
        }
        this.o0000OO0.OooOOOO();
        return this;
    }

    public final MenuItem setAlphabeticShortcut(char c) {
        if (this.mShortcutAlphabeticChar == c) {
            return this;
        }
        this.mShortcutAlphabeticChar = Character.toLowerCase(c);
        this.o0000OO0.OooOOo0(false);
        return this;
    }

    public final MenuItem setCheckable(boolean z) {
        int i = this.mFlags;
        boolean z2 = z | (i & true);
        this.mFlags = z2 ? 1 : 0;
        if (i != z2) {
            this.o0000OO0.OooOOo0(false);
        }
        return this;
    }

    public final MenuItem setChecked(boolean z) {
        if ((this.mFlags & 4) != 0) {
            this.o0000OO0.OooOoO(this);
        } else {
            OooO0oO(z);
        }
        return this;
    }

    public final MenuItem setEnabled(boolean z) {
        if (z) {
            this.mFlags |= 16;
        } else {
            this.mFlags &= -17;
        }
        this.o0000OO0.OooOOo0(false);
        return this;
    }

    public final MenuItem setIcon(Drawable drawable) {
        this.mIconResId = 0;
        this.mIconDrawable = drawable;
        this.mNeedToApplyIconTint = true;
        this.o0000OO0.OooOOo0(false);
        return this;
    }

    public final MenuItem setIconTintList(ColorStateList colorStateList) {
        this.mIconTintList = colorStateList;
        this.mHasIconTint = true;
        this.mNeedToApplyIconTint = true;
        this.o0000OO0.OooOOo0(false);
        return this;
    }

    public final MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.mIconTintMode = mode;
        this.mHasIconTintMode = true;
        this.mNeedToApplyIconTint = true;
        this.o0000OO0.OooOOo0(false);
        return this;
    }

    public final MenuItem setIntent(Intent intent) {
        this.mIntent = intent;
        return this;
    }

    public final MenuItem setNumericShortcut(char c) {
        if (this.mShortcutNumericChar == c) {
            return this;
        }
        this.mShortcutNumericChar = c;
        this.o0000OO0.OooOOo0(false);
        return this;
    }

    public final MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.mOnActionExpandListener = onActionExpandListener;
        return this;
    }

    public final MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.mClickListener = onMenuItemClickListener;
        return this;
    }

    public final MenuItem setShortcut(char c, char c2) {
        this.mShortcutNumericChar = c;
        this.mShortcutAlphabeticChar = Character.toLowerCase(c2);
        this.o0000OO0.OooOOo0(false);
        return this;
    }

    public final void setShowAsAction(int i) {
        int i2 = i & 3;
        if (i2 == 0 || i2 == 1 || i2 == 2) {
            this.mShowAsAction = i;
            this.o0000OO0.OooOOOO();
            return;
        }
        throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
    }

    public final MenuItem setShowAsActionFlags(int i) {
        setShowAsAction(i);
        return this;
    }

    public final MenuItem setTitle(CharSequence charSequence) {
        this.mTitle = charSequence;
        this.o0000OO0.OooOOo0(false);
        C0754OooOo0O oooOo0O = this.mSubMenu;
        if (oooOo0O != null) {
            oooOo0O.setHeaderTitle(charSequence);
        }
        return this;
    }

    public final MenuItem setTitleCondensed(CharSequence charSequence) {
        this.mTitleCondensed = charSequence;
        this.o0000OO0.OooOOo0(false);
        return this;
    }

    public final MenuItem setVisible(boolean z) {
        if (OooOO0o(z)) {
            this.o0000OO0.OooOOOo();
        }
        return this;
    }

    public final String toString() {
        CharSequence charSequence = this.mTitle;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    public final C1454Wja3o2vx62 setContentDescription(CharSequence charSequence) {
        this.mContentDescription = charSequence;
        this.o0000OO0.OooOOo0(false);
        return this;
    }

    public final C1454Wja3o2vx62 setTooltipText(CharSequence charSequence) {
        this.mTooltipText = charSequence;
        this.o0000OO0.OooOOo0(false);
        return this;
    }

    public final MenuItem setAlphabeticShortcut(char c, int i) {
        if (this.mShortcutAlphabeticChar == c && this.mShortcutAlphabeticModifiers == i) {
            return this;
        }
        this.mShortcutAlphabeticChar = Character.toLowerCase(c);
        this.mShortcutAlphabeticModifiers = KeyEvent.normalizeMetaState(i);
        this.o0000OO0.OooOOo0(false);
        return this;
    }

    public final MenuItem setNumericShortcut(char c, int i) {
        if (this.mShortcutNumericChar == c && this.mShortcutNumericModifiers == i) {
            return this;
        }
        this.mShortcutNumericChar = c;
        this.mShortcutNumericModifiers = KeyEvent.normalizeMetaState(i);
        this.o0000OO0.OooOOo0(false);
        return this;
    }

    public final MenuItem setShortcut(char c, char c2, int i, int i2) {
        this.mShortcutNumericChar = c;
        this.mShortcutNumericModifiers = KeyEvent.normalizeMetaState(i);
        this.mShortcutAlphabeticChar = Character.toLowerCase(c2);
        this.mShortcutAlphabeticModifiers = KeyEvent.normalizeMetaState(i2);
        this.o0000OO0.OooOOo0(false);
        return this;
    }

    public final MenuItem setIcon(int i) {
        this.mIconDrawable = null;
        this.mIconResId = i;
        this.mNeedToApplyIconTint = true;
        this.o0000OO0.OooOOo0(false);
        return this;
    }

    public final MenuItem setTitle(int i) {
        setTitle((CharSequence) this.o0000OO0.OooO0o0().getString(i));
        return this;
    }

    public final MenuItem setActionView(int i) {
        int i2;
        Context OooO0o0 = this.o0000OO0.OooO0o0();
        View inflate = LayoutInflater.from(OooO0o0).inflate(i, new LinearLayout(OooO0o0), false);
        this.mActionView = inflate;
        this.mActionProvider = null;
        if (inflate != null && inflate.getId() == -1 && (i2 = this.mId) > 0) {
            inflate.setId(i2);
        }
        this.o0000OO0.OooOOOO();
        return this;
    }
}
