package oOOO0O0O.OooOooO;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: oOOO0O0O.OooOooO.cWbN6pumKk  reason: case insensitive filesystem */
public class C0500cWbN6pumKk implements Menu {
    private static final String ACTION_VIEW_STATES_KEY = "android:menu:actionviewstates";
    private static final String EXPANDED_ACTION_VIEW_ID = "android:menu:expandedactionview";
    private static final String PRESENTER_KEY = "android:menu:presenters";
    private static final String TAG = "MenuBuilder";
    private static final int[] sCategoryToOrder = {1, 4, 5, 3, 2, 0};
    private ArrayList<C0496OyIbF7L6XB> mActionItems;
    private C0497R7N8DF4OVS mCallback;
    private final Context mContext;
    private ContextMenu.ContextMenuInfo mCurrentMenuInfo;
    private int mDefaultShowAsAction = 0;
    private C0496OyIbF7L6XB mExpandedItem;
    private SparseArray<Parcelable> mFrozenViewStates;
    private boolean mGroupDividerEnabled = false;
    private boolean mIsActionItemsStale;
    private boolean mIsClosing = false;
    private boolean mIsVisibleItemsStale;
    private ArrayList<C0496OyIbF7L6XB> mItems;
    private boolean mItemsChangedWhileDispatchPrevented = false;
    private ArrayList<C0496OyIbF7L6XB> mNonActionItems;
    private boolean mOptionalIconsVisible = false;
    private boolean mOverrideVisibleItems;
    private CopyOnWriteArrayList<WeakReference<C0495OooO0oo>> mPresenters = new CopyOnWriteArrayList<>();
    private boolean mPreventDispatchingItemsChanged = false;
    private boolean mQwertyMode;
    private final Resources mResources;
    private boolean mShortcutsVisible;
    private boolean mStructureChangedWhileDispatchPrevented = false;
    private ArrayList<C0496OyIbF7L6XB> mTempShortcutItemList = new ArrayList<>();
    private ArrayList<C0496OyIbF7L6XB> mVisibleItems;
    public CharSequence o0000OO;
    public Drawable o0000OO0;
    public View o0000OOO;

    public C0500cWbN6pumKk(Context context) {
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

    public boolean BsUTWEAMAI(C0496OyIbF7L6XB oyIbF7L6XB) {
        if (this.mPresenters.isEmpty() || this.mExpandedItem != oyIbF7L6XB) {
            return false;
        }
        OooOoO0();
        Iterator<WeakReference<C0495OooO0oo>> it2 = this.mPresenters.iterator();
        while (it2.hasNext()) {
            WeakReference next = it2.next();
            if (((C0495OooO0oo) next.get()) == null) {
                this.mPresenters.remove(next);
            }
        }
        OooOo();
        return false;
    }

    public final void DxDJysLV5r(boolean z) {
        if (!this.mIsClosing) {
            this.mIsClosing = true;
            Iterator<WeakReference<C0495OooO0oo>> it2 = this.mPresenters.iterator();
            while (it2.hasNext()) {
                WeakReference next = it2.next();
                C0495OooO0oo oooO0oo = (C0495OooO0oo) next.get();
                if (oooO0oo == null) {
                    this.mPresenters.remove(next);
                } else {
                    oooO0oo.HISPj7KHQ7(this, z);
                }
            }
            this.mIsClosing = false;
        }
    }

    public final C0496OyIbF7L6XB HISPj7KHQ7(int i, int i2, int i3, CharSequence charSequence) {
        int i4;
        int i5 = (-65536 & i3) >> 16;
        if (i5 >= 0) {
            int[] iArr = sCategoryToOrder;
            if (i5 < iArr.length) {
                int i6 = (iArr[i5] << 16) | (65535 & i3);
                C0496OyIbF7L6XB oyIbF7L6XB = new C0496OyIbF7L6XB(this, i, i2, i3, i6, charSequence, this.mDefaultShowAsAction);
                ContextMenu.ContextMenuInfo contextMenuInfo = this.mCurrentMenuInfo;
                if (contextMenuInfo != null) {
                    oyIbF7L6XB.OooO0oO(contextMenuInfo);
                }
                ArrayList<C0496OyIbF7L6XB> arrayList = this.mItems;
                int size = arrayList.size() - 1;
                while (true) {
                    if (size < 0) {
                        i4 = 0;
                        break;
                    } else if (arrayList.get(size).DxDJysLV5r() <= i6) {
                        i4 = size + 1;
                        break;
                    } else {
                        size--;
                    }
                }
                arrayList.add(i4, oyIbF7L6XB);
                OooOOO(true);
                return oyIbF7L6XB;
            }
        }
        throw new IllegalArgumentException("order does not contain a valid category.");
    }

    public C0500cWbN6pumKk OooO() {
        return this;
    }

    public final void OooO00o() {
        ArrayList OooOO0 = OooOO0();
        if (this.mIsActionItemsStale) {
            Iterator<WeakReference<C0495OooO0oo>> it2 = this.mPresenters.iterator();
            boolean z = false;
            while (it2.hasNext()) {
                WeakReference next = it2.next();
                C0495OooO0oo oooO0oo = (C0495OooO0oo) next.get();
                if (oooO0oo == null) {
                    this.mPresenters.remove(next);
                } else {
                    z |= oooO0oo.DxDJysLV5r();
                }
            }
            if (z) {
                this.mActionItems.clear();
                this.mNonActionItems.clear();
                int size = OooOO0.size();
                for (int i = 0; i < size; i++) {
                    C0496OyIbF7L6XB oyIbF7L6XB = (C0496OyIbF7L6XB) OooOO0.get(i);
                    (oyIbF7L6XB.SJowARcXwM() ? this.mActionItems : this.mNonActionItems).add(oyIbF7L6XB);
                }
            } else {
                this.mActionItems.clear();
                this.mNonActionItems.clear();
                this.mNonActionItems.addAll(OooOO0());
            }
            this.mIsActionItemsStale = false;
        }
    }

    public String OooO0O0() {
        return ACTION_VIEW_STATES_KEY;
    }

    public final Context OooO0OO() {
        return this.mContext;
    }

    public final C0496OyIbF7L6XB OooO0Oo() {
        return this.mExpandedItem;
    }

    public final CharSequence OooO0o() {
        return this.o0000OO;
    }

    public final Drawable OooO0o0() {
        return this.o0000OO0;
    }

    public final View OooO0oO() {
        return this.o0000OOO;
    }

    public final ArrayList OooO0oo() {
        OooO00o();
        return this.mNonActionItems;
    }

    public final ArrayList OooOO0() {
        if (!this.mIsVisibleItemsStale) {
            return this.mVisibleItems;
        }
        this.mVisibleItems.clear();
        int size = this.mItems.size();
        for (int i = 0; i < size; i++) {
            C0496OyIbF7L6XB oyIbF7L6XB = this.mItems.get(i);
            if (oyIbF7L6XB.isVisible()) {
                this.mVisibleItems.add(oyIbF7L6XB);
            }
        }
        this.mIsVisibleItemsStale = false;
        this.mIsActionItemsStale = true;
        return this.mVisibleItems;
    }

    public boolean OooOO0O() {
        return this.mQwertyMode;
    }

    public final void OooOO0o() {
        this.mIsActionItemsStale = true;
        OooOOO(true);
    }

    public final void OooOOO(boolean z) {
        if (!this.mPreventDispatchingItemsChanged) {
            if (z) {
                this.mIsVisibleItemsStale = true;
                this.mIsActionItemsStale = true;
            }
            if (!this.mPresenters.isEmpty()) {
                OooOoO0();
                Iterator<WeakReference<C0495OooO0oo>> it2 = this.mPresenters.iterator();
                while (it2.hasNext()) {
                    WeakReference next = it2.next();
                    C0495OooO0oo oooO0oo = (C0495OooO0oo) next.get();
                    if (oooO0oo == null) {
                        this.mPresenters.remove(next);
                    } else {
                        oooO0oo.Wja3o2vx62();
                    }
                }
                OooOo();
                return;
            }
            return;
        }
        this.mItemsChangedWhileDispatchPrevented = true;
        if (z) {
            this.mStructureChangedWhileDispatchPrevented = true;
        }
    }

    public final void OooOOO0() {
        this.mIsVisibleItemsStale = true;
        OooOOO(true);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0031, code lost:
        if (r1 != false) goto L_0x00a7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0040, code lost:
        if ((r9 & 1) == 0) goto L_0x00a7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x00a5, code lost:
        if (r1 == false) goto L_0x00a7;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean OooOOOO(android.view.MenuItem r7, oOOO0O0O.OooOooO.C0495OooO0oo r8, int r9) {
        /*
            r6 = this;
            oOOO0O0O.OooOooO.OyIbF7L6XB r7 = (oOOO0O0O.OooOooO.C0496OyIbF7L6XB) r7
            r0 = 0
            if (r7 == 0) goto L_0x00ab
            boolean r1 = r7.isEnabled()
            if (r1 != 0) goto L_0x000d
            goto L_0x00ab
        L_0x000d:
            boolean r1 = r7.cWbN6pumKk()
            oOOO0O0O.OooOo0O.eyd3OXAZgV r2 = r7.BsUTWEAMAI()
            r3 = 1
            if (r2 == 0) goto L_0x0025
            r4 = r2
            oOOO0O0O.OooOooO.OooO0o0 r4 = (oOOO0O0O.OooOooO.C0493OooO0o0) r4
            android.view.ActionProvider r4 = r4.HISPj7KHQ7
            boolean r4 = r4.hasSubMenu()
            if (r4 == 0) goto L_0x0025
            r4 = r3
            goto L_0x0026
        L_0x0025:
            r4 = r0
        L_0x0026:
            boolean r5 = r7.R7N8DF4OVS()
            if (r5 == 0) goto L_0x0035
            boolean r7 = r7.expandActionView()
            r1 = r1 | r7
            if (r1 == 0) goto L_0x00aa
            goto L_0x00a7
        L_0x0035:
            boolean r5 = r7.hasSubMenu()
            if (r5 != 0) goto L_0x0043
            if (r4 == 0) goto L_0x003e
            goto L_0x0043
        L_0x003e:
            r7 = r9 & 1
            if (r7 != 0) goto L_0x00aa
            goto L_0x00a7
        L_0x0043:
            r9 = r9 & 4
            if (r9 != 0) goto L_0x004a
            r6.DxDJysLV5r(r0)
        L_0x004a:
            boolean r9 = r7.hasSubMenu()
            if (r9 != 0) goto L_0x005a
            oOOO0O0O.OooOooO.OooOO0O r9 = new oOOO0O0O.OooOooO.OooOO0O
            android.content.Context r5 = r6.mContext
            r9.<init>(r5, r6, r7)
            r7.OooO0oo(r9)
        L_0x005a:
            android.view.SubMenu r7 = r7.getSubMenu()
            oOOO0O0O.OooOooO.OooOO0O r7 = (oOOO0O0O.OooOooO.OooOO0O) r7
            if (r4 == 0) goto L_0x006e
            oOOO0O0O.OooOooO.OooO0o0 r2 = (oOOO0O0O.OooOooO.C0493OooO0o0) r2
            oOOO0O0O.OooOooO.OooO0Oo r9 = r2.Wja3o2vx62
            r9.getClass()
            android.view.ActionProvider r9 = r2.HISPj7KHQ7
            r9.onPrepareSubMenu(r7)
        L_0x006e:
            java.util.concurrent.CopyOnWriteArrayList<java.lang.ref.WeakReference<oOOO0O0O.OooOooO.OooO0oo>> r9 = r6.mPresenters
            boolean r9 = r9.isEmpty()
            if (r9 == 0) goto L_0x0077
            goto L_0x00a4
        L_0x0077:
            if (r8 == 0) goto L_0x007d
            boolean r0 = r8.R7N8DF4OVS(r7)
        L_0x007d:
            java.util.concurrent.CopyOnWriteArrayList<java.lang.ref.WeakReference<oOOO0O0O.OooOooO.OooO0oo>> r8 = r6.mPresenters
            java.util.Iterator r8 = r8.iterator()
        L_0x0083:
            boolean r9 = r8.hasNext()
            if (r9 == 0) goto L_0x00a4
            java.lang.Object r9 = r8.next()
            java.lang.ref.WeakReference r9 = (java.lang.ref.WeakReference) r9
            java.lang.Object r2 = r9.get()
            oOOO0O0O.OooOooO.OooO0oo r2 = (oOOO0O0O.OooOooO.C0495OooO0oo) r2
            if (r2 != 0) goto L_0x009d
            java.util.concurrent.CopyOnWriteArrayList<java.lang.ref.WeakReference<oOOO0O0O.OooOooO.OooO0oo>> r2 = r6.mPresenters
            r2.remove(r9)
            goto L_0x0083
        L_0x009d:
            if (r0 != 0) goto L_0x0083
            boolean r0 = r2.R7N8DF4OVS(r7)
            goto L_0x0083
        L_0x00a4:
            r1 = r1 | r0
            if (r1 != 0) goto L_0x00aa
        L_0x00a7:
            r6.DxDJysLV5r(r3)
        L_0x00aa:
            return r1
        L_0x00ab:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.OooOooO.C0500cWbN6pumKk.OooOOOO(android.view.MenuItem, oOOO0O0O.OooOooO.OooO0oo, int):boolean");
    }

    public final void OooOOOo(C0495OooO0oo oooO0oo) {
        Iterator<WeakReference<C0495OooO0oo>> it2 = this.mPresenters.iterator();
        while (it2.hasNext()) {
            WeakReference next = it2.next();
            C0495OooO0oo oooO0oo2 = (C0495OooO0oo) next.get();
            if (oooO0oo2 == null || oooO0oo2 == oooO0oo) {
                this.mPresenters.remove(next);
            }
        }
    }

    public final void OooOOo(Bundle bundle) {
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
                ((OooOO0O) item.getSubMenu()).OooOOo(bundle);
            }
        }
        if (sparseArray != null) {
            bundle.putSparseParcelableArray(OooO0O0(), sparseArray);
        }
    }

    public final void OooOOo0(Bundle bundle) {
        MenuItem findItem;
        if (bundle != null) {
            SparseArray sparseParcelableArray = bundle.getSparseParcelableArray(OooO0O0());
            int size = this.mItems.size();
            for (int i = 0; i < size; i++) {
                MenuItem item = getItem(i);
                View actionView = item.getActionView();
                if (!(actionView == null || actionView.getId() == -1)) {
                    actionView.restoreHierarchyState(sparseParcelableArray);
                }
                if (item.hasSubMenu()) {
                    ((OooOO0O) item.getSubMenu()).OooOOo0(bundle);
                }
            }
            int i2 = bundle.getInt(EXPANDED_ACTION_VIEW_ID);
            if (i2 > 0 && (findItem = findItem(i2)) != null) {
                findItem.expandActionView();
            }
        }
    }

    public void OooOOoo(C0497R7N8DF4OVS r7n8df4ovs) {
        this.mCallback = r7n8df4ovs;
    }

    public final void OooOo() {
        this.mPreventDispatchingItemsChanged = false;
        if (this.mItemsChangedWhileDispatchPrevented) {
            this.mItemsChangedWhileDispatchPrevented = false;
            OooOOO(this.mStructureChangedWhileDispatchPrevented);
        }
    }

    public final void OooOo0(MenuItem menuItem) {
        int groupId = menuItem.getGroupId();
        int size = this.mItems.size();
        OooOoO0();
        for (int i = 0; i < size; i++) {
            C0496OyIbF7L6XB oyIbF7L6XB = this.mItems.get(i);
            if (oyIbF7L6XB.getGroupId() == groupId && oyIbF7L6XB.OyIbF7L6XB() && oyIbF7L6XB.isCheckable()) {
                oyIbF7L6XB.OooO0OO(oyIbF7L6XB == menuItem);
            }
        }
        OooOo();
    }

    public final void OooOo00() {
        this.mDefaultShowAsAction = 1;
    }

    public final void OooOo0O(int i, CharSequence charSequence, int i2, Drawable drawable, View view) {
        Resources resources = this.mResources;
        if (view != null) {
            this.o0000OOO = view;
            this.o0000OO = null;
            this.o0000OO0 = null;
        } else {
            if (i > 0) {
                this.o0000OO = resources.getText(i);
            } else if (charSequence != null) {
                this.o0000OO = charSequence;
            }
            if (i2 > 0) {
                this.o0000OO0 = this.mContext.getDrawable(i2);
            } else if (drawable != null) {
                this.o0000OO0 = drawable;
            }
            this.o0000OOO = null;
        }
        OooOOO(false);
    }

    public final void OooOo0o(boolean z) {
        this.mOverrideVisibleItems = z;
    }

    public final void OooOoO0() {
        if (!this.mPreventDispatchingItemsChanged) {
            this.mPreventDispatchingItemsChanged = true;
            this.mItemsChangedWhileDispatchPrevented = false;
            this.mStructureChangedWhileDispatchPrevented = false;
        }
    }

    public final void OyIbF7L6XB(List list, int i, KeyEvent keyEvent) {
        boolean OooOO0O = OooOO0O();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (keyEvent.getKeyData(keyData) || i == 67) {
            int size = this.mItems.size();
            for (int i2 = 0; i2 < size; i2++) {
                C0496OyIbF7L6XB oyIbF7L6XB = this.mItems.get(i2);
                if (oyIbF7L6XB.hasSubMenu()) {
                    ((C0500cWbN6pumKk) oyIbF7L6XB.getSubMenu()).OyIbF7L6XB(list, i, keyEvent);
                }
                char alphabeticShortcut = OooOO0O ? oyIbF7L6XB.getAlphabeticShortcut() : oyIbF7L6XB.getNumericShortcut();
                if ((modifiers & 69647) == ((OooOO0O ? oyIbF7L6XB.getAlphabeticModifiers() : oyIbF7L6XB.getNumericModifiers()) & 69647) && alphabeticShortcut != 0) {
                    char[] cArr = keyData.meta;
                    if ((alphabeticShortcut == cArr[0] || alphabeticShortcut == cArr[2] || (OooOO0O && alphabeticShortcut == 8 && i == 67)) && oyIbF7L6XB.isEnabled()) {
                        list.add(oyIbF7L6XB);
                    }
                }
            }
        }
    }

    public boolean R7N8DF4OVS(C0500cWbN6pumKk cwbn6pumkk, MenuItem menuItem) {
        C0497R7N8DF4OVS r7n8df4ovs = this.mCallback;
        return r7n8df4ovs != null && r7n8df4ovs.HISPj7KHQ7(cwbn6pumkk, menuItem);
    }

    public final C0496OyIbF7L6XB SJowARcXwM(int i, KeyEvent keyEvent) {
        ArrayList<C0496OyIbF7L6XB> arrayList = this.mTempShortcutItemList;
        arrayList.clear();
        OyIbF7L6XB(arrayList, i, keyEvent);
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
        boolean OooOO0O = OooOO0O();
        for (int i2 = 0; i2 < size; i2++) {
            C0496OyIbF7L6XB oyIbF7L6XB = arrayList.get(i2);
            char alphabeticShortcut = OooOO0O ? oyIbF7L6XB.getAlphabeticShortcut() : oyIbF7L6XB.getNumericShortcut();
            char[] cArr = keyData.meta;
            if ((alphabeticShortcut == cArr[0] && (metaState & 2) == 0) || ((alphabeticShortcut == cArr[2] && (metaState & 2) != 0) || (OooOO0O && alphabeticShortcut == 8 && i == 67))) {
                return oyIbF7L6XB;
            }
        }
        return null;
    }

    public final void Wja3o2vx62(C0495OooO0oo oooO0oo) {
        eyd3OXAZgV(oooO0oo, this.mContext);
    }

    public final MenuItem add(int i) {
        return HISPj7KHQ7(0, 0, 0, this.mResources.getString(i));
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
            int r3 = r14.specificIndex
            if (r3 >= 0) goto L_0x0028
            r3 = r13
            goto L_0x002a
        L_0x0028:
            r3 = r12[r3]
        L_0x002a:
            android.content.Intent r4 = new android.content.Intent
            r4.<init>(r3)
            android.content.ComponentName r3 = new android.content.ComponentName
            android.content.pm.ActivityInfo r5 = r14.activityInfo
            android.content.pm.ApplicationInfo r6 = r5.applicationInfo
            java.lang.String r6 = r6.packageName
            java.lang.String r5 = r5.name
            r3.<init>(r6, r5)
            r4.setComponent(r3)
            java.lang.CharSequence r3 = r14.loadLabel(r0)
            oOOO0O0O.OooOooO.OyIbF7L6XB r3 = r7.HISPj7KHQ7(r8, r9, r10, r3)
            android.graphics.drawable.Drawable r5 = r14.loadIcon(r0)
            r3.setIcon((android.graphics.drawable.Drawable) r5)
            r3.setIntent(r4)
            if (r15 == 0) goto L_0x0059
            int r14 = r14.specificIndex
            if (r14 < 0) goto L_0x0059
            r15[r14] = r3
        L_0x0059:
            int r1 = r1 + 1
            goto L_0x001a
        L_0x005c:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.OooOooO.C0500cWbN6pumKk.addIntentOptions(int, int, int, android.content.ComponentName, android.content.Intent[], android.content.Intent, int, android.view.MenuItem[]):int");
    }

    public final SubMenu addSubMenu(int i) {
        return addSubMenu(0, 0, 0, (CharSequence) this.mResources.getString(i));
    }

    public boolean cWbN6pumKk(C0496OyIbF7L6XB oyIbF7L6XB) {
        if (this.mPresenters.isEmpty()) {
            return false;
        }
        OooOoO0();
        Iterator<WeakReference<C0495OooO0oo>> it2 = this.mPresenters.iterator();
        while (it2.hasNext()) {
            WeakReference next = it2.next();
            if (((C0495OooO0oo) next.get()) == null) {
                this.mPresenters.remove(next);
            }
        }
        OooOo();
        return false;
    }

    public final void clear() {
        C0496OyIbF7L6XB oyIbF7L6XB = this.mExpandedItem;
        if (oyIbF7L6XB != null) {
            BsUTWEAMAI(oyIbF7L6XB);
        }
        this.mItems.clear();
        OooOOO(true);
    }

    public final void clearHeader() {
        this.o0000OO0 = null;
        this.o0000OO = null;
        this.o0000OOO = null;
        OooOOO(false);
    }

    public final void close() {
        DxDJysLV5r(true);
    }

    public final void eyd3OXAZgV(C0495OooO0oo oooO0oo, Context context) {
        this.mPresenters.add(new WeakReference(oooO0oo));
        oooO0oo.BsUTWEAMAI(context, this);
        this.mIsActionItemsStale = true;
    }

    public final MenuItem findItem(int i) {
        MenuItem findItem;
        int size = this.mItems.size();
        for (int i2 = 0; i2 < size; i2++) {
            C0496OyIbF7L6XB oyIbF7L6XB = this.mItems.get(i2);
            if (oyIbF7L6XB.getItemId() == i) {
                return oyIbF7L6XB;
            }
            if (oyIbF7L6XB.hasSubMenu() && (findItem = ((C0500cWbN6pumKk) oyIbF7L6XB.getSubMenu()).findItem(i)) != null) {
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
        return SJowARcXwM(i, keyEvent) != null;
    }

    public final boolean performIdentifierAction(int i, int i2) {
        return OooOOOO(findItem(i), (C0495OooO0oo) null, i2);
    }

    public final boolean performShortcut(int i, KeyEvent keyEvent, int i2) {
        C0496OyIbF7L6XB SJowARcXwM = SJowARcXwM(i, keyEvent);
        boolean OooOOOO = SJowARcXwM != null ? OooOOOO(SJowARcXwM, (C0495OooO0oo) null, i2) : false;
        if ((i2 & 2) != 0) {
            DxDJysLV5r(true);
        }
        return OooOOOO;
    }

    public final void removeGroup(int i) {
        int size = this.mItems.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                i2 = -1;
                break;
            } else if (this.mItems.get(i2).getGroupId() == i) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 >= 0) {
            int size2 = this.mItems.size();
            for (int i3 = 0; i3 < size2 - i2 && this.mItems.get(i2).getGroupId() == i; i3++) {
                if (i2 >= 0 && i2 < this.mItems.size()) {
                    this.mItems.remove(i2);
                }
            }
            OooOOO(true);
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
            OooOOO(true);
        }
    }

    public final void setGroupCheckable(int i, boolean z, boolean z2) {
        int size = this.mItems.size();
        for (int i2 = 0; i2 < size; i2++) {
            C0496OyIbF7L6XB oyIbF7L6XB = this.mItems.get(i2);
            if (oyIbF7L6XB.getGroupId() == i) {
                oyIbF7L6XB.OooO0o0(z2);
                oyIbF7L6XB.setCheckable(z);
            }
        }
    }

    public void setGroupDividerEnabled(boolean z) {
        this.mGroupDividerEnabled = z;
    }

    public final void setGroupEnabled(int i, boolean z) {
        int size = this.mItems.size();
        for (int i2 = 0; i2 < size; i2++) {
            C0496OyIbF7L6XB oyIbF7L6XB = this.mItems.get(i2);
            if (oyIbF7L6XB.getGroupId() == i) {
                oyIbF7L6XB.setEnabled(z);
            }
        }
    }

    public final void setGroupVisible(int i, boolean z) {
        int size = this.mItems.size();
        boolean z2 = false;
        for (int i2 = 0; i2 < size; i2++) {
            C0496OyIbF7L6XB oyIbF7L6XB = this.mItems.get(i2);
            if (oyIbF7L6XB.getGroupId() == i && oyIbF7L6XB.OooOO0O(z)) {
                z2 = true;
            }
        }
        if (z2) {
            OooOOO(true);
        }
    }

    public void setQwertyMode(boolean z) {
        this.mQwertyMode = z;
        OooOOO(false);
    }

    public final int size() {
        return this.mItems.size();
    }

    public final MenuItem add(int i, int i2, int i3, int i4) {
        return HISPj7KHQ7(i, i2, i3, this.mResources.getString(i4));
    }

    public final SubMenu addSubMenu(int i, int i2, int i3, int i4) {
        return addSubMenu(i, i2, i3, (CharSequence) this.mResources.getString(i4));
    }

    public final MenuItem add(int i, int i2, int i3, CharSequence charSequence) {
        return HISPj7KHQ7(i, i2, i3, charSequence);
    }

    public final SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        C0496OyIbF7L6XB HISPj7KHQ7 = HISPj7KHQ7(i, i2, i3, charSequence);
        OooOO0O oooOO0O = new OooOO0O(this.mContext, this, HISPj7KHQ7);
        HISPj7KHQ7.OooO0oo(oooOO0O);
        return oooOO0O;
    }

    public final MenuItem add(CharSequence charSequence) {
        return HISPj7KHQ7(0, 0, 0, charSequence);
    }

    public final SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }
}
