package oOOO0O0O.OooOO0;

import android.supportv1.v4.app.Wja3o2vx62;
import android.view.animation.DecelerateInterpolator;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import java.util.ArrayList;

public final class eyd3OXAZgV {
    public CharSequence BsUTWEAMAI;
    public int DxDJysLV5r;
    public boolean HISPj7KHQ7;
    public int OooO;
    public final Wja3o2vx62 OooO00o;
    public String OooO0O0;
    public final ArrayList OooO0OO = new ArrayList();
    public int OooO0Oo;
    public boolean OooO0o = false;
    public int OooO0o0;
    public ArrayList OooO0oO;
    public ArrayList OooO0oo;
    public int OooOO0;
    public int OyIbF7L6XB = -1;
    public boolean R7N8DF4OVS;
    public int SJowARcXwM;
    public int Wja3o2vx62;
    public int cWbN6pumKk;
    public CharSequence eyd3OXAZgV;

    public eyd3OXAZgV(Wja3o2vx62 wja3o2vx62) {
        this.OooO00o = wja3o2vx62;
    }

    public final void BsUTWEAMAI(String str, PrintWriter printWriter) {
        String str2;
        printWriter.print(str);
        printWriter.print("mName=");
        printWriter.print(this.OooO0O0);
        printWriter.print(" mIndex=");
        printWriter.print(this.OyIbF7L6XB);
        printWriter.print(" mCommitted=");
        printWriter.println(this.R7N8DF4OVS);
        if (this.OooO != 0) {
            printWriter.print(str);
            printWriter.print("mTransition=#");
            printWriter.print(Integer.toHexString(this.OooO));
            printWriter.print(" mTransitionStyle=#");
            printWriter.println(Integer.toHexString(this.OooOO0));
        }
        if (!(this.cWbN6pumKk == 0 && this.SJowARcXwM == 0)) {
            printWriter.print(str);
            printWriter.print("mEnterAnim=#");
            printWriter.print(Integer.toHexString(this.cWbN6pumKk));
            printWriter.print(" mExitAnim=#");
            printWriter.println(Integer.toHexString(this.SJowARcXwM));
        }
        if (!(this.OooO0Oo == 0 && this.OooO0o0 == 0)) {
            printWriter.print(str);
            printWriter.print("mPopEnterAnim=#");
            printWriter.print(Integer.toHexString(this.OooO0Oo));
            printWriter.print(" mPopExitAnim=#");
            printWriter.println(Integer.toHexString(this.OooO0o0));
        }
        if (!(this.DxDJysLV5r == 0 && this.BsUTWEAMAI == null)) {
            printWriter.print(str);
            printWriter.print("mBreadCrumbTitleRes=#");
            printWriter.print(Integer.toHexString(this.DxDJysLV5r));
            printWriter.print(" mBreadCrumbTitleText=");
            printWriter.println(this.BsUTWEAMAI);
        }
        if (!(this.Wja3o2vx62 == 0 && this.eyd3OXAZgV == null)) {
            printWriter.print(str);
            printWriter.print("mBreadCrumbShortTitleRes=#");
            printWriter.print(Integer.toHexString(this.Wja3o2vx62));
            printWriter.print(" mBreadCrumbShortTitleText=");
            printWriter.println(this.eyd3OXAZgV);
        }
        ArrayList arrayList = this.OooO0OO;
        if (!arrayList.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Operations:");
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                Wja3o2vx62 wja3o2vx62 = (Wja3o2vx62) arrayList.get(i);
                switch (wja3o2vx62.HISPj7KHQ7) {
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
                    default:
                        str2 = "cmd=" + wja3o2vx62.HISPj7KHQ7;
                        break;
                }
                printWriter.print(str);
                printWriter.print("  Op #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.print(str2);
                printWriter.print(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                printWriter.println(wja3o2vx62.DxDJysLV5r);
                if (!(wja3o2vx62.Wja3o2vx62 == 0 && wja3o2vx62.eyd3OXAZgV == 0)) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(wja3o2vx62.Wja3o2vx62));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(wja3o2vx62.eyd3OXAZgV));
                }
                if (wja3o2vx62.BsUTWEAMAI != 0 || wja3o2vx62.R7N8DF4OVS != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(wja3o2vx62.BsUTWEAMAI));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(wja3o2vx62.R7N8DF4OVS));
                }
            }
        }
    }

    public final void DxDJysLV5r(int i, cWbN6pumKk cwbn6pumkk, String str) {
        Class<?> cls = cwbn6pumkk.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
        }
        cwbn6pumkk.o0000oOO = this.OooO00o;
        String str2 = cwbn6pumkk.o000OO00;
        if (str2 == null || str.equals(str2)) {
            cwbn6pumkk.o000OO00 = str;
            if (i != 0) {
                if (i != -1) {
                    int i2 = cwbn6pumkk.o0000oO0;
                    if (i2 == 0 || i2 == i) {
                        cwbn6pumkk.o0000oO0 = i;
                        cwbn6pumkk.o0000o0O = i;
                    } else {
                        throw new IllegalStateException("Can't change container ID of fragment " + cwbn6pumkk + ": was " + cwbn6pumkk.o0000oO0 + " now " + i);
                    }
                } else {
                    throw new IllegalArgumentException("Can't add fragment " + cwbn6pumkk + " with tag " + str + " to container view with no id");
                }
            }
            HISPj7KHQ7(new Wja3o2vx62(1, cwbn6pumkk));
            return;
        }
        throw new IllegalStateException("Can't change tag of fragment " + cwbn6pumkk + ": was " + cwbn6pumkk.o000OO00 + " now " + str);
    }

    public final void HISPj7KHQ7(Wja3o2vx62 wja3o2vx62) {
        this.OooO0OO.add(wja3o2vx62);
        wja3o2vx62.Wja3o2vx62 = this.cWbN6pumKk;
        wja3o2vx62.eyd3OXAZgV = this.SJowARcXwM;
        wja3o2vx62.BsUTWEAMAI = this.OooO0Oo;
        wja3o2vx62.R7N8DF4OVS = this.OooO0o0;
    }

    public final boolean OyIbF7L6XB(ArrayList arrayList, int i, int i2) {
        if (i2 == i) {
            return false;
        }
        ArrayList arrayList2 = this.OooO0OO;
        int size = arrayList2.size();
        int i3 = -1;
        for (int i4 = 0; i4 < size; i4++) {
            cWbN6pumKk cwbn6pumkk = ((Wja3o2vx62) arrayList2.get(i4)).DxDJysLV5r;
            int i5 = cwbn6pumkk != null ? cwbn6pumkk.o0000o0O : 0;
            if (!(i5 == 0 || i5 == i3)) {
                for (int i6 = i; i6 < i2; i6++) {
                    eyd3OXAZgV eyd3oxazgv = (eyd3OXAZgV) arrayList.get(i6);
                    int size2 = eyd3oxazgv.OooO0OO.size();
                    for (int i7 = 0; i7 < size2; i7++) {
                        cWbN6pumKk cwbn6pumkk2 = ((Wja3o2vx62) eyd3oxazgv.OooO0OO.get(i7)).DxDJysLV5r;
                        if ((cwbn6pumkk2 != null ? cwbn6pumkk2.o0000o0O : 0) == i5) {
                            return true;
                        }
                    }
                }
                i3 = i5;
            }
        }
        return false;
    }

    public final void R7N8DF4OVS() {
        ArrayList arrayList = this.OooO0OO;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            Wja3o2vx62 wja3o2vx62 = this.OooO00o;
            if (i < size) {
                Wja3o2vx62 wja3o2vx622 = (Wja3o2vx62) arrayList.get(i);
                cWbN6pumKk cwbn6pumkk = wja3o2vx622.DxDJysLV5r;
                if (cwbn6pumkk != null) {
                    int i2 = this.OooO;
                    int i3 = this.OooOO0;
                    if (!(cwbn6pumkk.o0000OO == null && i2 == 0 && i3 == 0)) {
                        cwbn6pumkk.HISPj7KHQ7();
                        R7N8DF4OVS r7n8df4ovs = cwbn6pumkk.o0000OO;
                        r7n8df4ovs.BsUTWEAMAI = i2;
                        r7n8df4ovs.R7N8DF4OVS = i3;
                    }
                }
                int i4 = wja3o2vx622.HISPj7KHQ7;
                if (i4 != 1) {
                    switch (i4) {
                        case 3:
                            cwbn6pumkk.OooOOoo(wja3o2vx622.eyd3OXAZgV);
                            wja3o2vx62.Oooo0oo(cwbn6pumkk);
                            break;
                        case 4:
                            cwbn6pumkk.OooOOoo(wja3o2vx622.eyd3OXAZgV);
                            wja3o2vx62.getClass();
                            if (!cwbn6pumkk.o0000oo0) {
                                cwbn6pumkk.o0000oo0 = true;
                                cwbn6pumkk.o0000ooO = !cwbn6pumkk.o0000ooO;
                                break;
                            }
                            break;
                        case 5:
                            cwbn6pumkk.OooOOoo(wja3o2vx622.Wja3o2vx62);
                            wja3o2vx62.getClass();
                            if (cwbn6pumkk.o0000oo0) {
                                cwbn6pumkk.o0000oo0 = false;
                                cwbn6pumkk.o0000ooO = !cwbn6pumkk.o0000ooO;
                                break;
                            }
                            break;
                        case 6:
                            cwbn6pumkk.OooOOoo(wja3o2vx622.eyd3OXAZgV);
                            wja3o2vx62.OooO00o(cwbn6pumkk);
                            break;
                        case 7:
                            cwbn6pumkk.OooOOoo(wja3o2vx622.Wja3o2vx62);
                            wja3o2vx62.R7N8DF4OVS(cwbn6pumkk);
                            break;
                        case 8:
                            wja3o2vx62.OoooOOO(cwbn6pumkk);
                            break;
                        case 9:
                            wja3o2vx62.o000O000 = null;
                            break;
                        default:
                            throw new IllegalArgumentException("Unknown cmd: " + wja3o2vx622.HISPj7KHQ7);
                    }
                } else {
                    cwbn6pumkk.OooOOoo(wja3o2vx622.Wja3o2vx62);
                    wja3o2vx62.BsUTWEAMAI(cwbn6pumkk, false);
                }
                if (!(this.OooO0o || wja3o2vx622.HISPj7KHQ7 == 1 || cwbn6pumkk == null)) {
                    wja3o2vx62.Oooo0O0(cwbn6pumkk);
                }
                i++;
            } else if (!this.OooO0o) {
                wja3o2vx62.Oooo0OO(wja3o2vx62.o0000o0O, true);
                return;
            } else {
                return;
            }
        }
    }

    public final boolean SJowARcXwM(int i) {
        ArrayList arrayList = this.OooO0OO;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            cWbN6pumKk cwbn6pumkk = ((Wja3o2vx62) arrayList.get(i2)).DxDJysLV5r;
            int i3 = cwbn6pumkk != null ? cwbn6pumkk.o0000o0O : 0;
            if (i3 != 0 && i3 == i) {
                return true;
            }
        }
        return false;
    }

    public final void Wja3o2vx62(int i) {
        if (this.HISPj7KHQ7) {
            DecelerateInterpolator decelerateInterpolator = Wja3o2vx62.o000O0Oo;
            ArrayList arrayList = this.OooO0OO;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                cWbN6pumKk cwbn6pumkk = ((Wja3o2vx62) arrayList.get(i2)).DxDJysLV5r;
                if (cwbn6pumkk != null) {
                    cwbn6pumkk.o0000OOo += i;
                    DecelerateInterpolator decelerateInterpolator2 = Wja3o2vx62.o000O0Oo;
                }
            }
        }
    }

    public final void cWbN6pumKk(boolean z) {
        ArrayList arrayList = this.OooO0OO;
        int size = arrayList.size() - 1;
        while (true) {
            Wja3o2vx62 wja3o2vx62 = this.OooO00o;
            if (size >= 0) {
                Wja3o2vx62 wja3o2vx622 = (Wja3o2vx62) arrayList.get(size);
                cWbN6pumKk cwbn6pumkk = wja3o2vx622.DxDJysLV5r;
                if (cwbn6pumkk != null) {
                    int i = this.OooO;
                    DecelerateInterpolator decelerateInterpolator = Wja3o2vx62.o000O0Oo;
                    int i2 = 8194;
                    if (i != 4097) {
                        i2 = i != 4099 ? i != 8194 ? 0 : 4097 : 4099;
                    }
                    int i3 = this.OooOO0;
                    if (!(cwbn6pumkk.o0000OO == null && i2 == 0 && i3 == 0)) {
                        cwbn6pumkk.HISPj7KHQ7();
                        R7N8DF4OVS r7n8df4ovs = cwbn6pumkk.o0000OO;
                        r7n8df4ovs.BsUTWEAMAI = i2;
                        r7n8df4ovs.R7N8DF4OVS = i3;
                    }
                }
                int i4 = wja3o2vx622.HISPj7KHQ7;
                if (i4 != 1) {
                    switch (i4) {
                        case 3:
                            cwbn6pumkk.OooOOoo(wja3o2vx622.BsUTWEAMAI);
                            wja3o2vx62.BsUTWEAMAI(cwbn6pumkk, false);
                            break;
                        case 4:
                            cwbn6pumkk.OooOOoo(wja3o2vx622.BsUTWEAMAI);
                            wja3o2vx62.getClass();
                            if (cwbn6pumkk.o0000oo0) {
                                cwbn6pumkk.o0000oo0 = false;
                                cwbn6pumkk.o0000ooO = !cwbn6pumkk.o0000ooO;
                                break;
                            }
                            break;
                        case 5:
                            cwbn6pumkk.OooOOoo(wja3o2vx622.R7N8DF4OVS);
                            wja3o2vx62.getClass();
                            if (!cwbn6pumkk.o0000oo0) {
                                cwbn6pumkk.o0000oo0 = true;
                                cwbn6pumkk.o0000ooO = !cwbn6pumkk.o0000ooO;
                                break;
                            }
                            break;
                        case 6:
                            cwbn6pumkk.OooOOoo(wja3o2vx622.BsUTWEAMAI);
                            wja3o2vx62.R7N8DF4OVS(cwbn6pumkk);
                            break;
                        case 7:
                            cwbn6pumkk.OooOOoo(wja3o2vx622.R7N8DF4OVS);
                            wja3o2vx62.OooO00o(cwbn6pumkk);
                            break;
                        case 8:
                            wja3o2vx62.o000O000 = null;
                            break;
                        case 9:
                            wja3o2vx62.OoooOOO(cwbn6pumkk);
                            break;
                        default:
                            throw new IllegalArgumentException("Unknown cmd: " + wja3o2vx622.HISPj7KHQ7);
                    }
                } else {
                    cwbn6pumkk.OooOOoo(wja3o2vx622.R7N8DF4OVS);
                    wja3o2vx62.Oooo0oo(cwbn6pumkk);
                }
                if (!(this.OooO0o || wja3o2vx622.HISPj7KHQ7 == 3 || cwbn6pumkk == null)) {
                    wja3o2vx62.Oooo0O0(cwbn6pumkk);
                }
                size--;
            } else if (!this.OooO0o && z) {
                wja3o2vx62.Oooo0OO(wja3o2vx62.o0000o0O, true);
                return;
            } else {
                return;
            }
        }
    }

    public final void eyd3OXAZgV() {
        int i;
        if (!this.R7N8DF4OVS) {
            DecelerateInterpolator decelerateInterpolator = Wja3o2vx62.o000O0Oo;
            this.R7N8DF4OVS = true;
            if (this.HISPj7KHQ7) {
                Wja3o2vx62 wja3o2vx62 = this.OooO00o;
                synchronized (wja3o2vx62) {
                    try {
                        ArrayList arrayList = wja3o2vx62.o0000OOo;
                        if (arrayList != null) {
                            if (arrayList.size() > 0) {
                                ArrayList arrayList2 = wja3o2vx62.o0000OOo;
                                i = ((Integer) arrayList2.remove(arrayList2.size() - 1)).intValue();
                                wja3o2vx62.o0000Oo.set(i, this);
                            }
                        }
                        if (wja3o2vx62.o0000Oo == null) {
                            wja3o2vx62.o0000Oo = new ArrayList();
                        }
                        i = wja3o2vx62.o0000Oo.size();
                        wja3o2vx62.o0000Oo.add(this);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } else {
                i = -1;
            }
            this.OyIbF7L6XB = i;
            Wja3o2vx62 wja3o2vx622 = this.OooO00o;
            if (wja3o2vx622.o000O0O || wja3o2vx622.o000Oo0) {
                throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
            }
            synchronized (wja3o2vx622) {
                try {
                    if (wja3o2vx622.o0000o0o || wja3o2vx622.o0000oOo == null) {
                        throw new IllegalStateException("Activity has been destroyed");
                    }
                    if (wja3o2vx622.o000 == null) {
                        wja3o2vx622.o000 = new ArrayList();
                    }
                    wja3o2vx622.o000.add(this);
                    wja3o2vx622.OoooOO0();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return;
        }
        throw new IllegalStateException("commit already called");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.OyIbF7L6XB >= 0) {
            sb.append(" #");
            sb.append(this.OyIbF7L6XB);
        }
        if (this.OooO0O0 != null) {
            sb.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            sb.append(this.OooO0O0);
        }
        sb.append("}");
        return sb.toString();
    }
}
