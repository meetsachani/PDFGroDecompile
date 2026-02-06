package oOOO0O0O.OooOooO;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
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
import android.widget.LinearLayout;
import com.moloco.sdk.acm.eventprocessing.eyd3OXAZgV;
import oOOO0O0O.OooOo0O.C0458eyd3OXAZgV;
import oOOO0O0O.OooOoO.C0460HISPj7KHQ7;

/* renamed from: oOOO0O0O.OooOooO.OyIbF7L6XB  reason: case insensitive filesystem */
public final class C0496OyIbF7L6XB implements MenuItem {
    private static final int CHECKABLE = 1;
    private static final int CHECKED = 2;
    private static final int ENABLED = 16;
    private static final int EXCLUSIVE = 4;
    private static final int HIDDEN = 8;
    private static final int IS_ACTION = 32;
    private static final int SHOW_AS_ACTION_MASK = 3;
    private static final String TAG = "MenuItemImpl";
    private C0458eyd3OXAZgV mActionProvider;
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
    private OooOO0O mSubMenu;
    private CharSequence mTitle;
    private CharSequence mTitleCondensed;
    private CharSequence mTooltipText;
    public final C0500cWbN6pumKk o0000OO0;

    public C0496OyIbF7L6XB(C0500cWbN6pumKk cwbn6pumkk, int i, int i2, int i3, int i4, CharSequence charSequence, int i5) {
        this.o0000OO0 = cwbn6pumkk;
        this.mId = i2;
        this.mGroup = i;
        this.mCategoryOrder = i3;
        this.mOrdering = i4;
        this.mTitle = charSequence;
        this.mShowAsAction = i5;
    }

    public final C0458eyd3OXAZgV BsUTWEAMAI() {
        return this.mActionProvider;
    }

    public final int DxDJysLV5r() {
        return this.mOrdering;
    }

    public final C0496OyIbF7L6XB OooO(C0458eyd3OXAZgV eyd3oxazgv) {
        C0458eyd3OXAZgV eyd3oxazgv2 = this.mActionProvider;
        if (eyd3oxazgv2 != null) {
            eyd3oxazgv2.DxDJysLV5r();
        }
        this.mActionView = null;
        this.mActionProvider = eyd3oxazgv;
        this.o0000OO0.OooOOO(true);
        C0458eyd3OXAZgV eyd3oxazgv3 = this.mActionProvider;
        if (eyd3oxazgv3 != null) {
            eyd3oxazgv3.BsUTWEAMAI(new eyd3OXAZgV(this, 4));
        }
        return this;
    }

    public final boolean OooO00o() {
        return (this.mShowAsAction & 1) == 1;
    }

    public final boolean OooO0O0() {
        return (this.mShowAsAction & 2) == 2;
    }

    public final void OooO0OO(boolean z) {
        int i = this.mFlags;
        int i2 = (z ? 2 : 0) | (i & -3);
        this.mFlags = i2;
        if (i != i2) {
            this.o0000OO0.OooOOO(false);
        }
    }

    public final C0496OyIbF7L6XB OooO0Oo(CharSequence charSequence) {
        this.mContentDescription = charSequence;
        this.o0000OO0.OooOOO(false);
        return this;
    }

    public final void OooO0o(boolean z) {
        this.mFlags = z ? this.mFlags | 32 : this.mFlags & -33;
    }

    public final void OooO0o0(boolean z) {
        this.mFlags = (z ? 4 : 0) | (this.mFlags & -5);
    }

    public final void OooO0oO(ContextMenu.ContextMenuInfo contextMenuInfo) {
        this.mMenuInfo = contextMenuInfo;
    }

    public final void OooO0oo(OooOO0O oooOO0O) {
        this.mSubMenu = oooOO0O;
        oooOO0O.setHeaderTitle(this.mTitle);
    }

    public final C0496OyIbF7L6XB OooOO0(CharSequence charSequence) {
        this.mTooltipText = charSequence;
        this.o0000OO0.OooOOO(false);
        return this;
    }

    public final boolean OooOO0O(boolean z) {
        int i = this.mFlags;
        int i2 = (z ? 0 : 8) | (i & -9);
        this.mFlags = i2;
        return i != i2;
    }

    public final boolean OyIbF7L6XB() {
        return (this.mFlags & 4) != 0;
    }

    public final boolean R7N8DF4OVS() {
        C0458eyd3OXAZgV eyd3oxazgv;
        if ((this.mShowAsAction & 8) != 0) {
            if (this.mActionView == null && (eyd3oxazgv = this.mActionProvider) != null) {
                this.mActionView = eyd3oxazgv.Wja3o2vx62(this);
            }
            if (this.mActionView != null) {
                return true;
            }
        }
        return false;
    }

    public final boolean SJowARcXwM() {
        return (this.mFlags & 32) == 32;
    }

    public final boolean cWbN6pumKk() {
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = this.mClickListener;
        if (onMenuItemClickListener != null && onMenuItemClickListener.onMenuItemClick(this)) {
            return true;
        }
        C0500cWbN6pumKk cwbn6pumkk = this.o0000OO0;
        if (cwbn6pumkk.R7N8DF4OVS(cwbn6pumkk, this)) {
            return true;
        }
        Runnable runnable = this.mItemCallback;
        if (runnable != null) {
            runnable.run();
            return true;
        }
        if (this.mIntent != null) {
            try {
                cwbn6pumkk.OooO0OO().startActivity(this.mIntent);
                return true;
            } catch (ActivityNotFoundException e) {
                Log.e(TAG, "Can't find activity to handle intent; ignoring", e);
            }
        }
        C0458eyd3OXAZgV eyd3oxazgv = this.mActionProvider;
        return eyd3oxazgv != null && ((C0493OooO0o0) eyd3oxazgv).HISPj7KHQ7.onPerformDefaultAction();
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
            return this.o0000OO0.BsUTWEAMAI(this);
        }
        return false;
    }

    public final boolean expandActionView() {
        if (!R7N8DF4OVS()) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.mOnActionExpandListener;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionExpand(this)) {
            return this.o0000OO0.cWbN6pumKk(this);
        }
        return false;
    }

    public final Drawable eyd3OXAZgV(Drawable drawable) {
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

    public final ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    public final View getActionView() {
        View view = this.mActionView;
        if (view != null) {
            return view;
        }
        C0458eyd3OXAZgV eyd3oxazgv = this.mActionProvider;
        if (eyd3oxazgv == null) {
            return null;
        }
        View Wja3o2vx62 = eyd3oxazgv.Wja3o2vx62(this);
        this.mActionView = Wja3o2vx62;
        return Wja3o2vx62;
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
            return eyd3OXAZgV(drawable);
        }
        if (this.mIconResId == 0) {
            return null;
        }
        Drawable Wja3o2vx62 = C0460HISPj7KHQ7.Wja3o2vx62(this.o0000OO0.OooO0OO(), this.mIconResId);
        this.mIconResId = 0;
        this.mIconDrawable = Wja3o2vx62;
        return eyd3OXAZgV(Wja3o2vx62);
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
        C0458eyd3OXAZgV eyd3oxazgv = this.mActionProvider;
        return (eyd3oxazgv == null || !eyd3oxazgv.eyd3OXAZgV()) ? (this.mFlags & 8) == 0 : (this.mFlags & 8) == 0 && this.mActionProvider.HISPj7KHQ7();
    }

    public final MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    public final MenuItem setActionView(int i) {
        int i2;
        Context OooO0OO = this.o0000OO0.OooO0OO();
        View inflate = LayoutInflater.from(OooO0OO).inflate(i, new LinearLayout(OooO0OO), false);
        this.mActionView = inflate;
        this.mActionProvider = null;
        if (inflate != null && inflate.getId() == -1 && (i2 = this.mId) > 0) {
            inflate.setId(i2);
        }
        this.o0000OO0.OooOO0o();
        return this;
    }

    public final MenuItem setAlphabeticShortcut(char c) {
        if (this.mShortcutAlphabeticChar == c) {
            return this;
        }
        this.mShortcutAlphabeticChar = Character.toLowerCase(c);
        this.o0000OO0.OooOOO(false);
        return this;
    }

    public final MenuItem setCheckable(boolean z) {
        int i = this.mFlags;
        boolean z2 = z | (i & true);
        this.mFlags = z2 ? 1 : 0;
        if (i != z2) {
            this.o0000OO0.OooOOO(false);
        }
        return this;
    }

    public final MenuItem setChecked(boolean z) {
        if ((this.mFlags & 4) != 0) {
            this.o0000OO0.OooOo0(this);
        } else {
            OooO0OO(z);
        }
        return this;
    }

    public final /* bridge */ /* synthetic */ MenuItem setContentDescription(CharSequence charSequence) {
        OooO0Oo(charSequence);
        return this;
    }

    public final MenuItem setEnabled(boolean z) {
        this.mFlags = z ? this.mFlags | 16 : this.mFlags & -17;
        this.o0000OO0.OooOOO(false);
        return this;
    }

    public final MenuItem setIcon(int i) {
        this.mIconDrawable = null;
        this.mIconResId = i;
        this.mNeedToApplyIconTint = true;
        this.o0000OO0.OooOOO(false);
        return this;
    }

    public final MenuItem setIconTintList(ColorStateList colorStateList) {
        this.mIconTintList = colorStateList;
        this.mHasIconTint = true;
        this.mNeedToApplyIconTint = true;
        this.o0000OO0.OooOOO(false);
        return this;
    }

    public final MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.mIconTintMode = mode;
        this.mHasIconTintMode = true;
        this.mNeedToApplyIconTint = true;
        this.o0000OO0.OooOOO(false);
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
        this.mShortcutNumericChar = (char) ((char) ((char) ((char) c)));
        this.o0000OO0.OooOOO(false);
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
        this.mShortcutNumericChar = (char) ((char) ((char) ((char) c)));
        this.mShortcutAlphabeticChar = Character.toLowerCase(c2);
        this.o0000OO0.OooOOO(false);
        return this;
    }

    public final void setShowAsAction(int i) {
        int i2 = i & 3;
        if (i2 == 0 || i2 == 1 || i2 == 2) {
            this.mShowAsAction = i;
            this.o0000OO0.OooOO0o();
            return;
        }
        throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
    }

    public final MenuItem setShowAsActionFlags(int i) {
        setShowAsAction(i);
        return this;
    }

    public final MenuItem setTitle(int i) {
        setTitle((CharSequence) this.o0000OO0.OooO0OO().getString(i));
        return this;
    }

    public final MenuItem setTitleCondensed(CharSequence charSequence) {
        this.mTitleCondensed = charSequence;
        this.o0000OO0.OooOOO(false);
        return this;
    }

    public final /* bridge */ /* synthetic */ MenuItem setTooltipText(CharSequence charSequence) {
        OooOO0(charSequence);
        return this;
    }

    public final MenuItem setVisible(boolean z) {
        if (OooOO0O(z)) {
            this.o0000OO0.OooOOO0();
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

    public final MenuItem setAlphabeticShortcut(char c, int i) {
        if (this.mShortcutAlphabeticChar == c && this.mShortcutAlphabeticModifiers == i) {
            return this;
        }
        this.mShortcutAlphabeticChar = Character.toLowerCase(c);
        this.mShortcutAlphabeticModifiers = KeyEvent.normalizeMetaState(i);
        this.o0000OO0.OooOOO(false);
        return this;
    }

    public final MenuItem setIcon(Drawable drawable) {
        this.mIconResId = 0;
        this.mIconDrawable = drawable;
        this.mNeedToApplyIconTint = true;
        this.o0000OO0.OooOOO(false);
        return this;
    }

    public final MenuItem setNumericShortcut(char c, int i) {
        if (this.mShortcutNumericChar == c && this.mShortcutNumericModifiers == i) {
            return this;
        }
        this.mShortcutNumericChar = (char) ((char) ((char) ((char) c)));
        this.mShortcutNumericModifiers = KeyEvent.normalizeMetaState(i);
        this.o0000OO0.OooOOO(false);
        return this;
    }

    public final MenuItem setShortcut(char c, char c2, int i, int i2) {
        this.mShortcutNumericChar = (char) ((char) ((char) ((char) c)));
        this.mShortcutNumericModifiers = KeyEvent.normalizeMetaState(i);
        this.mShortcutAlphabeticChar = Character.toLowerCase(c2);
        this.mShortcutAlphabeticModifiers = KeyEvent.normalizeMetaState(i2);
        this.o0000OO0.OooOOO(false);
        return this;
    }

    public final MenuItem setTitle(CharSequence charSequence) {
        this.mTitle = charSequence;
        this.o0000OO0.OooOOO(false);
        OooOO0O oooOO0O = this.mSubMenu;
        if (oooOO0O != null) {
            oooOO0O.setHeaderTitle(charSequence);
        }
        return this;
    }

    public final MenuItem setActionView(View view) {
        int i;
        this.mActionView = view;
        this.mActionProvider = null;
        if (view != null && view.getId() == -1 && (i = this.mId) > 0) {
            view.setId(i);
        }
        this.o0000OO0.OooOO0o();
        return this;
    }
}
