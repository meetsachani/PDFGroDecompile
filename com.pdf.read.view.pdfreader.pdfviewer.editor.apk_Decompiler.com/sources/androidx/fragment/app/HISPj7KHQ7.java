package androidx.fragment.app;

import android.util.Log;
import androidx.lifecycle.Lifecycle;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo.C1824eyd3OXAZgV;
import oOOO0O0O.o000ooo0.C1839OooOOo0;
import oOOO0O0O.o000ooo0.C1845OooOoO0;
import oOOO0O0O.o000ooo0.C1849OooOooO;
import oOOO0O0O.o000ooo0.OooOo;

public final class HISPj7KHQ7 extends C1845OooOoO0 implements C1839OooOOo0 {
    private static final String TAG = "FragmentManager";
    public boolean OooO;
    public final OooOO0O OooO0oo;
    public int OooOO0;
    public boolean OooOO0O;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public HISPj7KHQ7(OooOO0O oooOO0O) {
        super(oooOO0O.Oooo0o0(), oooOO0O.Oooo0oO() != null ? oooOO0O.Oooo0oO().BsUTWEAMAI().getClassLoader() : null);
        this.OooOO0 = -1;
        this.OooOO0O = false;
        this.OooO0oo = oooOO0O;
    }

    public final void BsUTWEAMAI(int i) {
        if (this.cWbN6pumKk) {
            if (OooOO0O.OoooOo0(2)) {
                Log.v(TAG, "Bump nesting in " + this + " by " + i);
            }
            ArrayList arrayList = this.HISPj7KHQ7;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                OooOo oooOo = (OooOo) arrayList.get(i2);
                Fragment fragment = oooOo.Wja3o2vx62;
                if (fragment != null) {
                    fragment.mBackStackNesting += i;
                    if (OooOO0O.OoooOo0(2)) {
                        Log.v(TAG, "Bump nesting of " + oooOo.Wja3o2vx62 + " to " + oooOo.Wja3o2vx62.mBackStackNesting);
                    }
                }
            }
        }
    }

    /* JADX WARNING: type inference failed for: r0v5, types: [oOOO0O0O.o000ooo0.OooOo, java.lang.Object] */
    public final HISPj7KHQ7 DxDJysLV5r(Fragment fragment, Lifecycle.State state) {
        OooOO0O oooOO0O = fragment.mFragmentManager;
        OooOO0O oooOO0O2 = this.OooO0oo;
        if (oooOO0O != oooOO0O2) {
            throw new IllegalArgumentException("Cannot setMaxLifecycle for Fragment not attached to FragmentManager " + oooOO0O2);
        } else if (state == Lifecycle.State.INITIALIZED && fragment.mState > -1) {
            throw new IllegalArgumentException("Cannot set maximum Lifecycle to " + state + " after the Fragment has been created");
        } else if (state != Lifecycle.State.DESTROYED) {
            ? obj = new Object();
            obj.HISPj7KHQ7 = 10;
            obj.Wja3o2vx62 = fragment;
            obj.eyd3OXAZgV = false;
            obj.SJowARcXwM = fragment.mMaxState;
            obj.OyIbF7L6XB = state;
            Wja3o2vx62(obj);
            return this;
        } else {
            throw new IllegalArgumentException("Cannot set maximum Lifecycle to " + state + ". Use remove() to remove the fragment from the FragmentManager and trigger its destruction.");
        }
    }

    public final boolean HISPj7KHQ7(ArrayList arrayList, ArrayList arrayList2) {
        if (OooOO0O.OoooOo0(2)) {
            Log.v(TAG, "Run: " + this);
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.cWbN6pumKk) {
            return true;
        }
        OooOO0O oooOO0O = this.OooO0oo;
        if (oooOO0O.HISPj7KHQ7 == null) {
            oooOO0O.HISPj7KHQ7 = new ArrayList();
        }
        oooOO0O.HISPj7KHQ7.add(this);
        return true;
    }

    public final HISPj7KHQ7 OooO00o(Fragment fragment) {
        OooOO0O oooOO0O = fragment.mFragmentManager;
        if (oooOO0O == null || oooOO0O == this.OooO0oo) {
            Wja3o2vx62(new OooOo(fragment, 3));
            return this;
        }
        throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    public final HISPj7KHQ7 OooO0O0(Fragment fragment) {
        OooOO0O oooOO0O;
        if (fragment == null || (oooOO0O = fragment.mFragmentManager) == null || oooOO0O == this.OooO0oo) {
            Wja3o2vx62(new OooOo(fragment, 8));
            return this;
        }
        throw new IllegalStateException("Cannot setPrimaryNavigation for Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    public final HISPj7KHQ7 OooO0OO(Fragment fragment) {
        OooOO0O oooOO0O = fragment.mFragmentManager;
        if (oooOO0O == null || oooOO0O == this.OooO0oo) {
            Wja3o2vx62(new OooOo(fragment, 5));
            return this;
        }
        throw new IllegalStateException("Cannot show Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    public final HISPj7KHQ7 OyIbF7L6XB(Fragment fragment) {
        OooOO0O oooOO0O = fragment.mFragmentManager;
        if (oooOO0O == null || oooOO0O == this.OooO0oo) {
            Wja3o2vx62(new OooOo(fragment, 4));
            return this;
        }
        throw new IllegalStateException("Cannot hide Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    public final int R7N8DF4OVS(boolean z) {
        if (!this.OooO) {
            if (OooOO0O.OoooOo0(2)) {
                Log.v(TAG, "Commit: " + this);
                PrintWriter printWriter = new PrintWriter(new C1849OooOooO());
                SJowARcXwM("  ", printWriter, true);
                printWriter.close();
            }
            this.OooO = true;
            boolean z2 = this.cWbN6pumKk;
            OooOO0O oooOO0O = this.OooO0oo;
            if (z2) {
                this.OooOO0 = oooOO0O.R7N8DF4OVS();
            } else {
                this.OooOO0 = -1;
            }
            oooOO0O.OooOoO0(this, z);
            return this.OooOO0;
        }
        throw new IllegalStateException("commit already called");
    }

    public final void SJowARcXwM(String str, PrintWriter printWriter, boolean z) {
        String str2;
        if (z) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.OyIbF7L6XB);
            printWriter.print(" mIndex=");
            printWriter.print(this.OooOO0);
            printWriter.print(" mCommitted=");
            printWriter.println(this.OooO);
            if (this.R7N8DF4OVS != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.R7N8DF4OVS));
            }
            if (!(this.Wja3o2vx62 == 0 && this.eyd3OXAZgV == 0)) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.Wja3o2vx62));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.eyd3OXAZgV));
            }
            if (!(this.DxDJysLV5r == 0 && this.BsUTWEAMAI == 0)) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.DxDJysLV5r));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.BsUTWEAMAI));
            }
            if (!(this.OooO00o == 0 && this.OooO0O0 == null)) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.OooO00o));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.OooO0O0);
            }
            if (!(this.OooO0OO == 0 && this.OooO0Oo == null)) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.OooO0OO));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.OooO0Oo);
            }
        }
        ArrayList arrayList = this.HISPj7KHQ7;
        if (!arrayList.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Operations:");
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                OooOo oooOo = (OooOo) arrayList.get(i);
                switch (oooOo.HISPj7KHQ7) {
                    case 0:
                        str2 = "NULL";
                        break;
                    case 1:
                        str2 = "ADD";
                        break;
                    case 2:
                        str2 = "REPLACE";
                        break;
                    case 3:
                        str2 = "REMOVE";
                        break;
                    case 4:
                        str2 = "HIDE";
                        break;
                    case 5:
                        str2 = "SHOW";
                        break;
                    case 6:
                        str2 = "DETACH";
                        break;
                    case 7:
                        str2 = "ATTACH";
                        break;
                    case 8:
                        str2 = "SET_PRIMARY_NAV";
                        break;
                    case 9:
                        str2 = "UNSET_PRIMARY_NAV";
                        break;
                    case 10:
                        str2 = "OP_SET_MAX_LIFECYCLE";
                        break;
                    default:
                        str2 = "cmd=" + oooOo.HISPj7KHQ7;
                        break;
                }
                printWriter.print(str);
                printWriter.print("  Op #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.print(str2);
                printWriter.print(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                printWriter.println(oooOo.Wja3o2vx62);
                if (z) {
                    if (!(oooOo.DxDJysLV5r == 0 && oooOo.BsUTWEAMAI == 0)) {
                        printWriter.print(str);
                        printWriter.print("enterAnim=#");
                        printWriter.print(Integer.toHexString(oooOo.DxDJysLV5r));
                        printWriter.print(" exitAnim=#");
                        printWriter.println(Integer.toHexString(oooOo.BsUTWEAMAI));
                    }
                    if (oooOo.R7N8DF4OVS != 0 || oooOo.cWbN6pumKk != 0) {
                        printWriter.print(str);
                        printWriter.print("popEnterAnim=#");
                        printWriter.print(Integer.toHexString(oooOo.R7N8DF4OVS));
                        printWriter.print(" popExitAnim=#");
                        printWriter.println(Integer.toHexString(oooOo.cWbN6pumKk));
                    }
                }
            }
        }
    }

    public final void cWbN6pumKk() {
        if (!this.cWbN6pumKk) {
            this.SJowARcXwM = false;
            this.OooO0oo.OooOoo0(this, false);
            return;
        }
        throw new IllegalStateException("This transaction is already being added to the back stack");
    }

    public final void eyd3OXAZgV(int i, Fragment fragment, String str, int i2) {
        String str2 = fragment.mPreviousWho;
        if (str2 != null) {
            C1824eyd3OXAZgV.DxDJysLV5r(fragment, str2);
        }
        Class<?> cls = fragment.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
        }
        if (str != null) {
            String str3 = fragment.mTag;
            if (str3 == null || str.equals(str3)) {
                fragment.mTag = str;
            } else {
                StringBuilder sb = new StringBuilder("Can't change tag of fragment ");
                sb.append(fragment);
                sb.append(": was ");
                throw new IllegalStateException(C0810OooO0o.OooOO0O(sb, fragment.mTag, " now ", str));
            }
        }
        if (i != 0) {
            if (i != -1) {
                int i3 = fragment.mFragmentId;
                if (i3 == 0 || i3 == i) {
                    fragment.mFragmentId = i;
                    fragment.mContainerId = i;
                } else {
                    throw new IllegalStateException("Can't change container ID of fragment " + fragment + ": was " + fragment.mFragmentId + " now " + i);
                }
            } else {
                throw new IllegalArgumentException("Can't add fragment " + fragment + " with tag " + str + " to container view with no id");
            }
        }
        Wja3o2vx62(new OooOo(fragment, i2));
        fragment.mFragmentManager = this.OooO0oo;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.OooOO0 >= 0) {
            sb.append(" #");
            sb.append(this.OooOO0);
        }
        if (this.OyIbF7L6XB != null) {
            sb.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            sb.append(this.OyIbF7L6XB);
        }
        sb.append("}");
        return sb.toString();
    }

    /* JADX WARNING: type inference failed for: r3v0, types: [oOOO0O0O.o000ooo0.OooOo, java.lang.Object] */
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public HISPj7KHQ7(HISPj7KHQ7 hISPj7KHQ7) {
        super(hISPj7KHQ7.OooO0oo.Oooo0o0(), hISPj7KHQ7.OooO0oo.Oooo0oO() != null ? hISPj7KHQ7.OooO0oo.Oooo0oO().BsUTWEAMAI().getClassLoader() : null);
        Iterator it2 = hISPj7KHQ7.HISPj7KHQ7.iterator();
        while (it2.hasNext()) {
            OooOo oooOo = (OooOo) it2.next();
            ArrayList arrayList = this.HISPj7KHQ7;
            ? obj = new Object();
            obj.HISPj7KHQ7 = oooOo.HISPj7KHQ7;
            obj.Wja3o2vx62 = oooOo.Wja3o2vx62;
            obj.eyd3OXAZgV = oooOo.eyd3OXAZgV;
            obj.DxDJysLV5r = oooOo.DxDJysLV5r;
            obj.BsUTWEAMAI = oooOo.BsUTWEAMAI;
            obj.R7N8DF4OVS = oooOo.R7N8DF4OVS;
            obj.cWbN6pumKk = oooOo.cWbN6pumKk;
            obj.SJowARcXwM = oooOo.SJowARcXwM;
            obj.OyIbF7L6XB = oooOo.OyIbF7L6XB;
            arrayList.add(obj);
        }
        this.Wja3o2vx62 = hISPj7KHQ7.Wja3o2vx62;
        this.eyd3OXAZgV = hISPj7KHQ7.eyd3OXAZgV;
        this.DxDJysLV5r = hISPj7KHQ7.DxDJysLV5r;
        this.BsUTWEAMAI = hISPj7KHQ7.BsUTWEAMAI;
        this.R7N8DF4OVS = hISPj7KHQ7.R7N8DF4OVS;
        this.cWbN6pumKk = hISPj7KHQ7.cWbN6pumKk;
        this.SJowARcXwM = hISPj7KHQ7.SJowARcXwM;
        this.OyIbF7L6XB = hISPj7KHQ7.OyIbF7L6XB;
        this.OooO0OO = hISPj7KHQ7.OooO0OO;
        this.OooO0Oo = hISPj7KHQ7.OooO0Oo;
        this.OooO00o = hISPj7KHQ7.OooO00o;
        this.OooO0O0 = hISPj7KHQ7.OooO0O0;
        if (hISPj7KHQ7.OooO0o0 != null) {
            ArrayList arrayList2 = new ArrayList();
            this.OooO0o0 = arrayList2;
            arrayList2.addAll(hISPj7KHQ7.OooO0o0);
        }
        if (hISPj7KHQ7.OooO0o != null) {
            ArrayList arrayList3 = new ArrayList();
            this.OooO0o = arrayList3;
            arrayList3.addAll(hISPj7KHQ7.OooO0o);
        }
        this.OooO0oO = hISPj7KHQ7.OooO0oO;
        this.OooOO0 = -1;
        this.OooOO0O = false;
        this.OooO0oo = hISPj7KHQ7.OooO0oo;
        this.OooO = hISPj7KHQ7.OooO;
        this.OooOO0 = hISPj7KHQ7.OooOO0;
        this.OooOO0O = hISPj7KHQ7.OooOO0O;
    }
}
