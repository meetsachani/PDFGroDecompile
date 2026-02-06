package androidx.fragment.app;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public final class OooOOOO {
    private static final String TAG = "FragmentManager";
    private final HashMap<String, OooOOO> mActive = new HashMap<>();
    private final ArrayList<Fragment> mAdded = new ArrayList<>();
    private FragmentManagerViewModel mNonConfig;
    private final HashMap<String, Bundle> mSavedState = new HashMap<>();

    public final void BsUTWEAMAI(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        String OyIbF7L6XB = C2371HISPj7KHQ7.OyIbF7L6XB(str, "    ");
        if (!this.mActive.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (OooOOO next : this.mActive.values()) {
                printWriter.print(str);
                if (next != null) {
                    Fragment OooO0O0 = next.OooO0O0();
                    printWriter.println(OooO0O0);
                    OooO0O0.dump(OyIbF7L6XB, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        int size = this.mAdded.size();
        if (size > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i = 0; i < size; i++) {
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.println(this.mAdded.get(i).toString());
            }
        }
    }

    public final void DxDJysLV5r(int i) {
        for (OooOOO next : this.mActive.values()) {
            if (next != null) {
                next.OooO(i);
            }
        }
    }

    public final void HISPj7KHQ7(Fragment fragment) {
        if (!this.mAdded.contains(fragment)) {
            synchronized (this.mAdded) {
                this.mAdded.add(fragment);
            }
            fragment.mAdded = true;
            return;
        }
        throw new IllegalStateException("Fragment already added: " + fragment);
    }

    public final void OooO(OooOOO oooOOO) {
        Fragment OooO0O0 = oooOOO.OooO0O0();
        if (!eyd3OXAZgV(OooO0O0.mWho)) {
            this.mActive.put(OooO0O0.mWho, oooOOO);
            if (OooO0O0.mRetainInstanceChangedWhileDetached) {
                if (OooO0O0.mRetainInstance) {
                    this.mNonConfig.Wja3o2vx62(OooO0O0);
                } else {
                    this.mNonConfig.OooO0o0(OooO0O0);
                }
                OooO0O0.mRetainInstanceChangedWhileDetached = false;
            }
            if (OooOO0O.OoooOo0(2)) {
                Log.v(TAG, "Added fragment to active set " + OooO0O0);
            }
        }
    }

    public final int OooO00o(Fragment fragment) {
        View view;
        View view2;
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup == null) {
            return -1;
        }
        int indexOf = this.mAdded.indexOf(fragment);
        for (int i = indexOf - 1; i >= 0; i--) {
            Fragment fragment2 = this.mAdded.get(i);
            if (fragment2.mContainer == viewGroup && (view2 = fragment2.mView) != null) {
                return viewGroup.indexOfChild(view2) + 1;
            }
        }
        while (true) {
            indexOf++;
            if (indexOf >= this.mAdded.size()) {
                return -1;
            }
            Fragment fragment3 = this.mAdded.get(indexOf);
            if (fragment3.mContainer == viewGroup && (view = fragment3.mView) != null) {
                return viewGroup.indexOfChild(view);
            }
        }
    }

    public final ArrayList OooO0O0() {
        ArrayList arrayList = new ArrayList();
        for (OooOOO next : this.mActive.values()) {
            if (next != null) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    public final ArrayList OooO0OO() {
        ArrayList arrayList = new ArrayList();
        for (OooOOO next : this.mActive.values()) {
            if (next != null) {
                arrayList.add(next.OooO0O0());
            } else {
                arrayList.add((Object) null);
            }
        }
        return arrayList;
    }

    public final HashMap OooO0Oo() {
        return this.mSavedState;
    }

    public final List OooO0o() {
        ArrayList arrayList;
        if (this.mAdded.isEmpty()) {
            return Collections.emptyList();
        }
        synchronized (this.mAdded) {
            arrayList = new ArrayList(this.mAdded);
        }
        return arrayList;
    }

    public final OooOOO OooO0o0(String str) {
        return this.mActive.get(str);
    }

    public final FragmentManagerViewModel OooO0oO() {
        return this.mNonConfig;
    }

    public final Bundle OooO0oo(String str) {
        return this.mSavedState.get(str);
    }

    public final void OooOO0(OooOOO oooOOO) {
        Fragment OooO0O0 = oooOOO.OooO0O0();
        if (OooO0O0.mRetainInstance) {
            this.mNonConfig.OooO0o0(OooO0O0);
        }
        if (this.mActive.get(OooO0O0.mWho) == oooOOO && this.mActive.put(OooO0O0.mWho, (Object) null) != null && OooOO0O.OoooOo0(2)) {
            Log.v(TAG, "Removed fragment from active set " + OooO0O0);
        }
    }

    public final void OooOO0O() {
        Iterator<Fragment> it2 = this.mAdded.iterator();
        while (it2.hasNext()) {
            OooOOO oooOOO = this.mActive.get(it2.next().mWho);
            if (oooOOO != null) {
                oooOOO.OooO0OO();
            }
        }
        for (OooOOO next : this.mActive.values()) {
            if (next != null) {
                next.OooO0OO();
                Fragment OooO0O0 = next.OooO0O0();
                if (OooO0O0.mRemoving && !OooO0O0.isInBackStack()) {
                    if (OooO0O0.mBeingSaved && !this.mSavedState.containsKey(OooO0O0.mWho)) {
                        OooOOoo(next.OooO0oO(), OooO0O0.mWho);
                    }
                    OooOO0(next);
                }
            }
        }
    }

    public final void OooOO0o(Fragment fragment) {
        synchronized (this.mAdded) {
            this.mAdded.remove(fragment);
        }
        fragment.mAdded = false;
    }

    public final void OooOOO(List list) {
        this.mAdded.clear();
        if (list != null) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                String str = (String) it2.next();
                Fragment R7N8DF4OVS = R7N8DF4OVS(str);
                if (R7N8DF4OVS != null) {
                    if (OooOO0O.OoooOo0(2)) {
                        Log.v(TAG, "restoreSaveState: added (" + str + "): " + R7N8DF4OVS);
                    }
                    HISPj7KHQ7(R7N8DF4OVS);
                } else {
                    throw new IllegalStateException(OooOOO0.OooO00o("No instantiated fragment for (", str, ")"));
                }
            }
        }
    }

    public final void OooOOO0() {
        this.mActive.clear();
    }

    public final void OooOOOO(HashMap hashMap) {
        this.mSavedState.clear();
        this.mSavedState.putAll(hashMap);
    }

    public final ArrayList OooOOOo() {
        ArrayList arrayList = new ArrayList(this.mActive.size());
        for (OooOOO next : this.mActive.values()) {
            if (next != null) {
                Fragment OooO0O0 = next.OooO0O0();
                OooOOoo(next.OooO0oO(), OooO0O0.mWho);
                arrayList.add(OooO0O0.mWho);
                if (OooOO0O.OoooOo0(2)) {
                    Log.v(TAG, "Saved state of " + OooO0O0 + ": " + OooO0O0.mSavedFragmentState);
                }
            }
        }
        return arrayList;
    }

    public final void OooOOo(FragmentManagerViewModel fragmentManagerViewModel) {
        this.mNonConfig = fragmentManagerViewModel;
    }

    public final ArrayList OooOOo0() {
        synchronized (this.mAdded) {
            try {
                if (this.mAdded.isEmpty()) {
                    return null;
                }
                ArrayList arrayList = new ArrayList(this.mAdded.size());
                Iterator<Fragment> it2 = this.mAdded.iterator();
                while (it2.hasNext()) {
                    Fragment next = it2.next();
                    arrayList.add(next.mWho);
                    if (OooOO0O.OoooOo0(2)) {
                        Log.v(TAG, "saveAllState: adding fragment (" + next.mWho + "): " + next);
                    }
                }
                return arrayList;
            } finally {
            }
        }
    }

    public final Bundle OooOOoo(Bundle bundle, String str) {
        return bundle != null ? this.mSavedState.put(str, bundle) : this.mSavedState.remove(str);
    }

    public final Fragment OyIbF7L6XB(String str) {
        Fragment findFragmentByWho;
        for (OooOOO next : this.mActive.values()) {
            if (next != null && (findFragmentByWho = next.OooO0O0().findFragmentByWho(str)) != null) {
                return findFragmentByWho;
            }
        }
        return null;
    }

    public final Fragment R7N8DF4OVS(String str) {
        OooOOO oooOOO = this.mActive.get(str);
        if (oooOOO != null) {
            return oooOOO.OooO0O0();
        }
        return null;
    }

    public final Fragment SJowARcXwM(String str) {
        if (str != null) {
            for (int size = this.mAdded.size() - 1; size >= 0; size--) {
                Fragment fragment = this.mAdded.get(size);
                if (fragment != null && str.equals(fragment.mTag)) {
                    return fragment;
                }
            }
        }
        if (str == null) {
            return null;
        }
        for (OooOOO next : this.mActive.values()) {
            if (next != null) {
                Fragment OooO0O0 = next.OooO0O0();
                if (str.equals(OooO0O0.mTag)) {
                    return OooO0O0;
                }
            }
        }
        return null;
    }

    public final void Wja3o2vx62() {
        this.mActive.values().removeAll(Collections.singleton((Object) null));
    }

    public final Fragment cWbN6pumKk(int i) {
        for (int size = this.mAdded.size() - 1; size >= 0; size--) {
            Fragment fragment = this.mAdded.get(size);
            if (fragment != null && fragment.mFragmentId == i) {
                return fragment;
            }
        }
        for (OooOOO next : this.mActive.values()) {
            if (next != null) {
                Fragment OooO0O0 = next.OooO0O0();
                if (OooO0O0.mFragmentId == i) {
                    return OooO0O0;
                }
            }
        }
        return null;
    }

    public final boolean eyd3OXAZgV(String str) {
        return this.mActive.get(str) != null;
    }
}
