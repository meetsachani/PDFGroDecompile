package oOOO0O0O.OoooO00;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import oOOO0O0O.o000OOo0.Wja3o2vx62;
import oOOO0O0O.o000Oo0o.C1453HISPj7KHQ7;
import oOOO0O0O.o000Oooo.C1507BsUTWEAMAI;

/* renamed from: oOOO0O0O.OoooO00.OooO0Oo  reason: case insensitive filesystem */
public class C0744OooO0Oo implements C1453HISPj7KHQ7 {
    private static final String ACTION_VIEW_STATES_KEY = "android:menu:actionviewstates";
    private static final String EXPANDED_ACTION_VIEW_ID = "android:menu:expandedactionview";
    private static final String PRESENTER_KEY = "android:menu:presenters";
    private static final String TAG = "MenuBuilder";
    private static final int[] sCategoryToOrder = {1, 4, 5, 3, 2, 0};
    private ArrayList<OooO0o> mActionItems;
    private OooO0O0 mCallback;
    private final Context mContext;
    private ContextMenu.ContextMenuInfo mCurrentMenuInfo;
    private int mDefaultShowAsAction = 0;
    private OooO0o mExpandedItem;
    private boolean mGroupDividerEnabled = false;
    private boolean mIsActionItemsStale;
    private boolean mIsClosing = false;
    private boolean mIsVisibleItemsStale;
    private ArrayList<OooO0o> mItems;
    private boolean mItemsChangedWhileDispatchPrevented = false;
    private ArrayList<OooO0o> mNonActionItems;
    private boolean mOptionalIconsVisible = false;
    private boolean mOverrideVisibleItems;
    private CopyOnWriteArrayList<WeakReference<C0749OooOOOo>> mPresenters = new CopyOnWriteArrayList<>();
    private boolean mPreventDispatchingItemsChanged = false;
    private boolean mQwertyMode;
    private final Resources mResources;
    private boolean mShortcutsVisible;
    private boolean mStructureChangedWhileDispatchPrevented = false;
    private ArrayList<OooO0o> mTempShortcutItemList = new ArrayList<>();
    private ArrayList<OooO0o> mVisibleItems;
    public Drawable o0000OO;
    public CharSequence o0000OO0;
    public View o0000OOO;

    public C0744OooO0Oo(Context context) {
        boolean z = false;
        this.mContext = context;
        Resources resources = context.getResources();
        this.mResources = resources;
        this.mItems = new ArrayList<>();
        this.mVisibleItems = new ArrayList<>();
        this.mIsVisibleItemsStale = true;
        this.mActionItems = new ArrayList<>();
        this.mNonActionItems = new ArrayList<>();
        this.mIsActionItemsStale = true;
        if (resources.getConfiguration().keyboard != 1 && ViewConfiguration.get(context).shouldShowMenuShortcutsWhenKeyboardPresent()) {
            z = true;
        }
        this.mShortcutsVisible = z;
    }

    public final void BsUTWEAMAI(boolean z) {
        if (!this.mIsClosing) {
            this.mIsClosing = true;
            Iterator<WeakReference<C0749OooOOOo>> it2 = this.mPresenters.iterator();
            while (it2.hasNext()) {
                WeakReference next = it2.next();
                C0749OooOOOo oooOOOo = (C0749OooOOOo) next.get();
                if (oooOOOo == null) {
                    this.mPresenters.remove(next);
                } else {
                    oooOOOo.eyd3OXAZgV(this, z);
                }
            }
            this.mIsClosing = false;
        }
    }

    public final void DxDJysLV5r() {
        OooO0O0 oooO0O0 = this.mCallback;
        if (oooO0O0 != null) {
            oooO0O0.R7N8DF4OVS(this);
        }
    }

    public final OooO0o HISPj7KHQ7(int i, int i2, int i3, CharSequence charSequence) {
        int i4;
        int i5 = (-65536 & i3) >> 16;
        if (i5 >= 0) {
            int[] iArr = sCategoryToOrder;
            if (i5 < iArr.length) {
                int i6 = (iArr[i5] << 16) | (65535 & i3);
                OooO0o oooO0o = new OooO0o(this, i, i2, i3, i6, charSequence, this.mDefaultShowAsAction);
                ContextMenu.ContextMenuInfo contextMenuInfo = this.mCurrentMenuInfo;
                if (contextMenuInfo != null) {
                    oooO0o.OooOO0(contextMenuInfo);
                }
                ArrayList<OooO0o> arrayList = this.mItems;
                int size = arrayList.size() - 1;
                while (true) {
                    if (size < 0) {
                        i4 = 0;
                        break;
                    } else if (arrayList.get(size).BsUTWEAMAI() <= i6) {
                        i4 = size + 1;
                        break;
                    } else {
                        size--;
                    }
                }
                arrayList.add(i4, oooO0o);
                OooOOo0(true);
                return oooO0o;
            }
        }
        throw new IllegalArgumentException("order does not contain a valid category.");
    }

    public C0744OooO0Oo OooO() {
        return this;
    }

    public final void OooO00o(List list, int i, KeyEvent keyEvent) {
        boolean OooOOO0 = OooOOO0();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (keyEvent.getKeyData(keyData) || i == 67) {
            int size = this.mItems.size();
            for (int i2 = 0; i2 < size; i2++) {
                OooO0o oooO0o = this.mItems.get(i2);
                if (oooO0o.hasSubMenu()) {
                    ((C0744OooO0Oo) oooO0o.getSubMenu()).OooO00o(list, i, keyEvent);
                }
                char alphabeticShortcut = OooOOO0 ? oooO0o.getAlphabeticShortcut() : oooO0o.getNumericShortcut();
                if ((modifiers & 69647) == ((OooOOO0 ? oooO0o.getAlphabeticModifiers() : oooO0o.getNumericModifiers()) & 69647) && alphabeticShortcut != 0) {
                    char[] cArr = keyData.meta;
                    if ((alphabeticShortcut == cArr[0] || alphabeticShortcut == cArr[2] || (OooOOO0 && alphabeticShortcut == 8 && i == 67)) && oooO0o.isEnabled()) {
                        list.add(oooO0o);
                    }
                }
            }
        }
    }

    public final void OooO0O0() {
        ArrayList OooOO0 = OooOO0();
        if (this.mIsActionItemsStale) {
            Iterator<WeakReference<C0749OooOOOo>> it2 = this.mPresenters.iterator();
            boolean z = false;
            while (it2.hasNext()) {
                WeakReference next = it2.next();
                C0749OooOOOo oooOOOo = (C0749OooOOOo) next.get();
                if (oooOOOo == null) {
                    this.mPresenters.remove(next);
                } else {
                    z |= oooOOOo.DxDJysLV5r();
                }
            }
            if (z) {
                this.mActionItems.clear();
                this.mNonActionItems.clear();
                int size = OooOO0.size();
                for (int i = 0; i < size; i++) {
                    OooO0o oooO0o = (OooO0o) OooOO0.get(i);
                    if (oooO0o.OooO0O0()) {
                        this.mActionItems.add(oooO0o);
                    } else {
                        this.mNonActionItems.add(oooO0o);
                    }
                }
            } else {
                this.mActionItems.clear();
                this.mNonActionItems.clear();
                this.mNonActionItems.addAll(OooOO0());
            }
            this.mIsActionItemsStale = false;
        }
    }

    public final ArrayList OooO0OO() {
        OooO0O0();
        return this.mActionItems;
    }

    public String OooO0Oo() {
        return ACTION_VIEW_STATES_KEY;
    }

    public final OooO0o OooO0o() {
        return this.mExpandedItem;
    }

    public final Context OooO0o0() {
        return this.mContext;
    }

    public final ArrayList OooO0oO() {
        OooO0O0();
        return this.mNonActionItems;
    }

    public final boolean OooO0oo() {
        return this.mOptionalIconsVisible;
    }

    public final ArrayList OooOO0() {
        if (!this.mIsVisibleItemsStale) {
            return this.mVisibleItems;
        }
        this.mVisibleItems.clear();
        int size = this.mItems.size();
        for (int i = 0; i < size; i++) {
            OooO0o oooO0o = this.mItems.get(i);
            if (oooO0o.isVisible()) {
                this.mVisibleItems.add(oooO0o);
            }
        }
        this.mIsVisibleItemsStale = false;
        this.mIsActionItemsStale = true;
        return this.mVisibleItems;
    }

    public final boolean OooOO0O() {
        return !this.mPreventDispatchingItemsChanged;
    }

    public boolean OooOO0o() {
        return this.mGroupDividerEnabled;
    }

    public boolean OooOOO() {
        return this.mShortcutsVisible;
    }

    public boolean OooOOO0() {
        return this.mQwertyMode;
    }

    public final void OooOOOO() {
        this.mIsActionItemsStale = true;
        OooOOo0(true);
    }

    public final void OooOOOo() {
        this.mIsVisibleItemsStale = true;
        OooOOo0(true);
    }

    public final boolean OooOOo(MenuItem menuItem, C0749OooOOOo oooOOOo, int i) {
        OooO0o oooO0o = (OooO0o) menuItem;
        boolean z = false;
        if (oooO0o == null || !oooO0o.isEnabled()) {
            return false;
        }
        boolean OooO00o = oooO0o.OooO00o();
        C1507BsUTWEAMAI HISPj7KHQ7 = oooO0o.HISPj7KHQ7();
        boolean z2 = HISPj7KHQ7 != null && HISPj7KHQ7.HISPj7KHQ7();
        if (oooO0o.OyIbF7L6XB()) {
            OooO00o |= oooO0o.expandActionView();
            if (OooO00o) {
                BsUTWEAMAI(true);
            }
        } else if (oooO0o.hasSubMenu() || z2) {
            if ((i & 4) == 0) {
                BsUTWEAMAI(false);
            }
            if (!oooO0o.hasSubMenu()) {
                oooO0o.OooOO0O(new C0754OooOo0O(this.mContext, this, oooO0o));
            }
            C0754OooOo0O oooOo0O = (C0754OooOo0O) oooO0o.getSubMenu();
            if (z2) {
                HISPj7KHQ7.BsUTWEAMAI(oooOo0O);
            }
            if (!this.mPresenters.isEmpty()) {
                if (oooOOOo != null) {
                    z = oooOOOo.OooO0O0(oooOo0O);
                }
                Iterator<WeakReference<C0749OooOOOo>> it2 = this.mPresenters.iterator();
                while (it2.hasNext()) {
                    WeakReference next = it2.next();
                    C0749OooOOOo oooOOOo2 = (C0749OooOOOo) next.get();
                    if (oooOOOo2 == null) {
                        this.mPresenters.remove(next);
                    } else if (!z) {
                        z = oooOOOo2.OooO0O0(oooOo0O);
                    }
                }
            }
            OooO00o |= z;
            if (!OooO00o) {
                BsUTWEAMAI(true);
            }
        } else if ((i & 1) == 0) {
            BsUTWEAMAI(true);
        }
        return OooO00o;
    }

    public void OooOOo0(boolean z) {
        if (!this.mPreventDispatchingItemsChanged) {
            if (z) {
                this.mIsVisibleItemsStale = true;
                this.mIsActionItemsStale = true;
            }
            if (!this.mPresenters.isEmpty()) {
                OooOooO();
                Iterator<WeakReference<C0749OooOOOo>> it2 = this.mPresenters.iterator();
                while (it2.hasNext()) {
                    WeakReference next = it2.next();
                    C0749OooOOOo oooOOOo = (C0749OooOOOo) next.get();
                    if (oooOOOo == null) {
                        this.mPresenters.remove(next);
                    } else {
                        oooOOOo.Wja3o2vx62();
                    }
                }
                OooOoo();
                return;
            }
            return;
        }
        this.mItemsChangedWhileDispatchPrevented = true;
        if (z) {
            this.mStructureChangedWhileDispatchPrevented = true;
        }
    }

    public final void OooOOoo(C0749OooOOOo oooOOOo) {
        Iterator<WeakReference<C0749OooOOOo>> it2 = this.mPresenters.iterator();
        while (it2.hasNext()) {
            WeakReference next = it2.next();
            C0749OooOOOo oooOOOo2 = (C0749OooOOOo) next.get();
            if (oooOOOo2 == null || oooOOOo2 == oooOOOo) {
                this.mPresenters.remove(next);
            }
        }
    }

    public void OooOo(OooO0O0 oooO0O0) {
        this.mCallback = oooO0O0;
    }

    public final void OooOo0(Bundle bundle) {
        Parcelable parcelable;
        SparseArray sparseParcelableArray = bundle.getSparseParcelableArray(PRESENTER_KEY);
        if (sparseParcelableArray != null && !this.mPresenters.isEmpty()) {
            Iterator<WeakReference<C0749OooOOOo>> it2 = this.mPresenters.iterator();
            while (it2.hasNext()) {
                WeakReference next = it2.next();
                C0749OooOOOo oooOOOo = (C0749OooOOOo) next.get();
                if (oooOOOo == null) {
                    this.mPresenters.remove(next);
                } else {
                    int id = oooOOOo.getId();
                    if (id > 0 && (parcelable = (Parcelable) sparseParcelableArray.get(id)) != null) {
                        oooOOOo.SJowARcXwM(parcelable);
                    }
                }
            }
        }
    }

    public final void OooOo00(Bundle bundle) {
        MenuItem findItem;
        if (bundle != null) {
            SparseArray sparseParcelableArray = bundle.getSparseParcelableArray(OooO0Oo());
            int size = this.mItems.size();
            for (int i = 0; i < size; i++) {
                MenuItem item = getItem(i);
                View actionView = item.getActionView();
                if (!(actionView == null || actionView.getId() == -1)) {
                    actionView.restoreHierarchyState(sparseParcelableArray);
                }
                if (item.hasSubMenu()) {
                    ((C0754OooOo0O) item.getSubMenu()).OooOo00(bundle);
                }
            }
            int i2 = bundle.getInt(EXPANDED_ACTION_VIEW_ID);
            if (i2 > 0 && (findItem = findItem(i2)) != null) {
                findItem.expandActionView();
            }
        }
    }

    public final void OooOo0O(Bundle bundle) {
        int size = this.mItems.size();
        SparseArray sparseArray = null;
        for (int i = 0; i < size; i++) {
            MenuItem item = getItem(i);
            View actionView = item.getActionView();
            if (!(actionView == null || actionView.getId() == -1)) {
                if (sparseArray == null) {
                    sparseArray = new SparseArray();
                }
                actionView.saveHierarchyState(sparseArray);
                if (item.isActionViewExpanded()) {
                    bundle.putInt(EXPANDED_ACTION_VIEW_ID, item.getItemId());
                }
            }
            if (item.hasSubMenu()) {
                ((C0754OooOo0O) item.getSubMenu()).OooOo0O(bundle);
            }
        }
        if (sparseArray != null) {
            bundle.putSparseParcelableArray(OooO0Oo(), sparseArray);
        }
    }

    public final void OooOo0o(Bundle bundle) {
        Parcelable OyIbF7L6XB;
        if (!this.mPresenters.isEmpty()) {
            SparseArray sparseArray = new SparseArray();
            Iterator<WeakReference<C0749OooOOOo>> it2 = this.mPresenters.iterator();
            while (it2.hasNext()) {
                WeakReference next = it2.next();
                C0749OooOOOo oooOOOo = (C0749OooOOOo) next.get();
                if (oooOOOo == null) {
                    this.mPresenters.remove(next);
                } else {
                    int id = oooOOOo.getId();
                    if (id > 0 && (OyIbF7L6XB = oooOOOo.OyIbF7L6XB()) != null) {
                        sparseArray.put(id, OyIbF7L6XB);
                    }
                }
            }
            bundle.putSparseParcelableArray(PRESENTER_KEY, sparseArray);
        }
    }

    public final void OooOoO(MenuItem menuItem) {
        int groupId = menuItem.getGroupId();
        int size = this.mItems.size();
        OooOooO();
        for (int i = 0; i < size; i++) {
            OooO0o oooO0o = this.mItems.get(i);
            if (oooO0o.getGroupId() == groupId && oooO0o.OooO0OO() && oooO0o.isCheckable()) {
                oooO0o.OooO0oO(oooO0o == menuItem);
            }
        }
        OooOoo();
    }

    public final void OooOoO0() {
        this.mDefaultShowAsAction = 1;
    }

    public final void OooOoOO(int i, CharSequence charSequence, int i2, Drawable drawable, View view) {
        Resources resources = this.mResources;
        if (view != null) {
            this.o0000OOO = view;
            this.o0000OO0 = null;
            this.o0000OO = null;
        } else {
            if (i > 0) {
                this.o0000OO0 = resources.getText(i);
            } else if (charSequence != null) {
                this.o0000OO0 = charSequence;
            }
            if (i2 > 0) {
                this.o0000OO = Wja3o2vx62.getDrawable(this.mContext, i2);
            } else if (drawable != null) {
                this.o0000OO = drawable;
            }
            this.o0000OOO = null;
        }
        OooOOo0(false);
    }

    public final void OooOoo() {
        this.mPreventDispatchingItemsChanged = false;
        if (this.mItemsChangedWhileDispatchPrevented) {
            this.mItemsChangedWhileDispatchPrevented = false;
            OooOOo0(this.mStructureChangedWhileDispatchPrevented);
        }
    }

    public final void OooOoo0(boolean z) {
        this.mOverrideVisibleItems = z;
    }

    public final void OooOooO() {
        if (!this.mPreventDispatchingItemsChanged) {
            this.mPreventDispatchingItemsChanged = true;
            this.mItemsChangedWhileDispatchPrevented = false;
            this.mStructureChangedWhileDispatchPrevented = false;
        }
    }

    public final OooO0o OyIbF7L6XB(int i, KeyEvent keyEvent) {
        ArrayList<OooO0o> arrayList = this.mTempShortcutItemList;
        arrayList.clear();
        OooO00o(arrayList, i, keyEvent);
        if (arrayList.isEmpty()) {
            return null;
        }
        int metaState = keyEvent.getMetaState();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        keyEvent.getKeyData(keyData);
        int size = arrayList.size();
        if (size == 1) {
            return arrayList.get(0);
        }
        boolean OooOOO0 = OooOOO0();
        for (int i2 = 0; i2 < size; i2++) {
            OooO0o oooO0o = arrayList.get(i2);
            char alphabeticShortcut = OooOOO0 ? oooO0o.getAlphabeticShortcut() : oooO0o.getNumericShortcut();
            char[] cArr = keyData.meta;
            if ((alphabeticShortcut == cArr[0] && (metaState & 2) == 0) || ((alphabeticShortcut == cArr[2] && (metaState & 2) != 0) || (OooOOO0 && alphabeticShortcut == 8 && i == 67))) {
                return oooO0o;
            }
        }
        return null;
    }

    public boolean R7N8DF4OVS(OooO0o oooO0o) {
        boolean z = false;
        if (!this.mPresenters.isEmpty() && this.mExpandedItem == oooO0o) {
            OooOooO();
            Iterator<WeakReference<C0749OooOOOo>> it2 = this.mPresenters.iterator();
            while (it2.hasNext()) {
                WeakReference next = it2.next();
                C0749OooOOOo oooOOOo = (C0749OooOOOo) next.get();
                if (oooOOOo == null) {
                    this.mPresenters.remove(next);
                } else {
                    z = oooOOOo.cWbN6pumKk(oooO0o);
                    if (z) {
                        break;
                    }
                }
            }
            OooOoo();
            if (z) {
                this.mExpandedItem = null;
            }
        }
        return z;
    }

    public boolean SJowARcXwM(OooO0o oooO0o) {
        boolean z = false;
        if (this.mPresenters.isEmpty()) {
            return false;
        }
        OooOooO();
        Iterator<WeakReference<C0749OooOOOo>> it2 = this.mPresenters.iterator();
        while (it2.hasNext()) {
            WeakReference next = it2.next();
            C0749OooOOOo oooOOOo = (C0749OooOOOo) next.get();
            if (oooOOOo == null) {
                this.mPresenters.remove(next);
            } else {
                z = oooOOOo.OooO00o(oooO0o);
                if (z) {
                    break;
                }
            }
        }
        OooOoo();
        if (z) {
            this.mExpandedItem = oooO0o;
        }
        return z;
    }

    public final void Wja3o2vx62(C0749OooOOOo oooOOOo) {
        eyd3OXAZgV(oooOOOo, this.mContext);
    }

    public final MenuItem add(CharSequence charSequence) {
        return HISPj7KHQ7(0, 0, 0, charSequence);
    }

    /* JADX WARNING: type inference failed for: r15v0, types: [android.view.MenuItem[]] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int addIntentOptions(int r8, int r9, int r10, android.content.ComponentName r11, android.content.Intent[] r12, android.content.Intent r13, int r14, android.view.MenuItem[] r15) {
        /*
            r7 = this;
            android.content.Context r0 = r7.mContext
            android.content.pm.PackageManager r0 = r0.getPackageManager()
            r1 = 0
            java.util.List r11 = r0.queryIntentActivityOptions(r11, r12, r13, r1)
            if (r11 == 0) goto L_0x0012
            int r2 = r11.size()
            goto L_0x0013
        L_0x0012:
            r2 = r1
        L_0x0013:
            r14 = r14 & 1
            if (r14 != 0) goto L_0x001a
            r7.removeGroup(r8)
        L_0x001a:
            if (r1 >= r2) goto L_0x005c
            java.lang.Object r14 = r11.get(r1)
            android.content.pm.ResolveInfo r14 = (android.content.pm.ResolveInfo) r14
            android.content.Intent r3 = new android.content.Intent
            int r4 = r14.specificIndex
            if (r4 >= 0) goto L_0x002a
            r4 = r13
            goto L_0x002c
        L_0x002a:
            r4 = r12[r4]
        L_0x002c:
            r3.<init>(r4)
            android.content.ComponentName r4 = new android.content.ComponentName
            android.content.pm.ActivityInfo r5 = r14.activityInfo
            android.content.pm.ApplicationInfo r6 = r5.applicationInfo
            java.lang.String r6 = r6.packageName
            java.lang.String r5 = r5.name
            r4.<init>(r6, r5)
            r3.setComponent(r4)
            java.lang.CharSequence r4 = r14.loadLabel(r0)
            oOOO0O0O.OoooO00.OooO0o r4 = r7.HISPj7KHQ7(r8, r9, r10, r4)
            android.graphics.drawable.Drawable r5 = r14.loadIcon(r0)
            r4.setIcon((android.graphics.drawable.Drawable) r5)
            r4.setIntent(r3)
            if (r15 == 0) goto L_0x0059
            int r14 = r14.specificIndex
            if (r14 < 0) goto L_0x0059
            r15[r14] = r4
        L_0x0059:
            int r1 = r1 + 1
            goto L_0x001a
        L_0x005c:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.OoooO00.C0744OooO0Oo.addIntentOptions(int, int, int, android.content.ComponentName, android.content.Intent[], android.content.Intent, int, android.view.MenuItem[]):int");
    }

    public final SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    public boolean cWbN6pumKk(C0744OooO0Oo oooO0Oo, MenuItem menuItem) {
        OooO0O0 oooO0O0 = this.mCallback;
        return oooO0O0 != null && oooO0O0.OooOO0o(oooO0Oo, menuItem);
    }

    public final void clear() {
        OooO0o oooO0o = this.mExpandedItem;
        if (oooO0o != null) {
            R7N8DF4OVS(oooO0o);
        }
        this.mItems.clear();
        OooOOo0(true);
    }

    public final void clearHeader() {
        this.o0000OO = null;
        this.o0000OO0 = null;
        this.o0000OOO = null;
        OooOOo0(false);
    }

    public final void close() {
        BsUTWEAMAI(true);
    }

    public final void eyd3OXAZgV(C0749OooOOOo oooOOOo, Context context) {
        this.mPresenters.add(new WeakReference(oooOOOo));
        oooOOOo.OooO0OO(context, this);
        this.mIsActionItemsStale = true;
    }

    public final MenuItem findItem(int i) {
        MenuItem findItem;
        int size = this.mItems.size();
        for (int i2 = 0; i2 < size; i2++) {
            OooO0o oooO0o = this.mItems.get(i2);
            if (oooO0o.getItemId() == i) {
                return oooO0o;
            }
            if (oooO0o.hasSubMenu() && (findItem = ((C0744OooO0Oo) oooO0o.getSubMenu()).findItem(i)) != null) {
                return findItem;
            }
        }
        return null;
    }

    public final MenuItem getItem(int i) {
        return this.mItems.get(i);
    }

    public final boolean hasVisibleItems() {
        if (this.mOverrideVisibleItems) {
            return true;
        }
        int size = this.mItems.size();
        for (int i = 0; i < size; i++) {
            if (this.mItems.get(i).isVisible()) {
                return true;
            }
        }
        return false;
    }

    public final boolean isShortcutKey(int i, KeyEvent keyEvent) {
        return OyIbF7L6XB(i, keyEvent) != null;
    }

    public final boolean performIdentifierAction(int i, int i2) {
        return OooOOo(findItem(i), (C0749OooOOOo) null, i2);
    }

    public final boolean performShortcut(int i, KeyEvent keyEvent, int i2) {
        OooO0o OyIbF7L6XB = OyIbF7L6XB(i, keyEvent);
        boolean OooOOo = OyIbF7L6XB != null ? OooOOo(OyIbF7L6XB, (C0749OooOOOo) null, i2) : false;
        if ((i2 & 2) != 0) {
            BsUTWEAMAI(true);
        }
        return OooOOo;
    }

    public final void removeGroup(int i) {
        int size = this.mItems.size();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                i3 = -1;
                break;
            } else if (this.mItems.get(i3).getGroupId() == i) {
                break;
            } else {
                i3++;
            }
        }
        if (i3 >= 0) {
            int size2 = this.mItems.size() - i3;
            while (true) {
                int i4 = i2 + 1;
                if (i2 >= size2 || this.mItems.get(i3).getGroupId() != i) {
                    OooOOo0(true);
                } else {
                    if (i3 >= 0 && i3 < this.mItems.size()) {
                        this.mItems.remove(i3);
                    }
                    i2 = i4;
                }
            }
            OooOOo0(true);
        }
    }

    public final void removeItem(int i) {
        int size = this.mItems.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                i2 = -1;
                break;
            } else if (this.mItems.get(i2).getItemId() == i) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 >= 0 && i2 < this.mItems.size()) {
            this.mItems.remove(i2);
            OooOOo0(true);
        }
    }

    public final void setGroupCheckable(int i, boolean z, boolean z2) {
        int size = this.mItems.size();
        for (int i2 = 0; i2 < size; i2++) {
            OooO0o oooO0o = this.mItems.get(i2);
            if (oooO0o.getGroupId() == i) {
                oooO0o.OooO0oo(z2);
                oooO0o.setCheckable(z);
            }
        }
    }

    public void setGroupDividerEnabled(boolean z) {
        this.mGroupDividerEnabled = z;
    }

    public final void setGroupEnabled(int i, boolean z) {
        int size = this.mItems.size();
        for (int i2 = 0; i2 < size; i2++) {
            OooO0o oooO0o = this.mItems.get(i2);
            if (oooO0o.getGroupId() == i) {
                oooO0o.setEnabled(z);
            }
        }
    }

    public final void setGroupVisible(int i, boolean z) {
        int size = this.mItems.size();
        boolean z2 = false;
        for (int i2 = 0; i2 < size; i2++) {
            OooO0o oooO0o = this.mItems.get(i2);
            if (oooO0o.getGroupId() == i && oooO0o.OooOO0o(z)) {
                z2 = true;
            }
        }
        if (z2) {
            OooOOo0(true);
        }
    }

    public void setQwertyMode(boolean z) {
        this.mQwertyMode = z;
        OooOOo0(false);
    }

    public final int size() {
        return this.mItems.size();
    }

    public final MenuItem add(int i) {
        return HISPj7KHQ7(0, 0, 0, this.mResources.getString(i));
    }

    public final SubMenu addSubMenu(int i) {
        return addSubMenu(0, 0, 0, (CharSequence) this.mResources.getString(i));
    }

    public final MenuItem add(int i, int i2, int i3, CharSequence charSequence) {
        return HISPj7KHQ7(i, i2, i3, charSequence);
    }

    public SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        OooO0o HISPj7KHQ7 = HISPj7KHQ7(i, i2, i3, charSequence);
        C0754OooOo0O oooOo0O = new C0754OooOo0O(this.mContext, this, HISPj7KHQ7);
        HISPj7KHQ7.OooOO0O(oooOo0O);
        return oooOo0O;
    }

    public final MenuItem add(int i, int i2, int i3, int i4) {
        return HISPj7KHQ7(i, i2, i3, this.mResources.getString(i4));
    }

    public final SubMenu addSubMenu(int i, int i2, int i3, int i4) {
        return addSubMenu(i, i2, i3, (CharSequence) this.mResources.getString(i4));
    }
}
