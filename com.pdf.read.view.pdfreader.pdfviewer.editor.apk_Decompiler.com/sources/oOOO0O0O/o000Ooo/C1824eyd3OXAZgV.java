package oOOO0O0O.o000ooo;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.OooOO0O;
import androidx.fragment.app.strictmode.FragmentReuseViolation;
import androidx.fragment.app.strictmode.FragmentStrictMode$Flag;
import androidx.fragment.app.strictmode.Violation;
import com.facebook.HISPj7KHQ7;
import java.util.Set;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o000ooo.eyd3OXAZgV  reason: case insensitive filesystem */
public abstract class C1824eyd3OXAZgV {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static final String TAG = "FragmentStrictMode";
    private static C1823Wja3o2vx62 defaultPolicy = C1823Wja3o2vx62.HISPj7KHQ7;

    public static boolean BsUTWEAMAI(C1823Wja3o2vx62 wja3o2vx62, Class cls, Class cls2) {
        Set set = (Set) wja3o2vx62.Wja3o2vx62().get(cls.getName());
        if (set == null) {
            return true;
        }
        if (C8255OooO0o0.OooO0o(cls2.getSuperclass(), Violation.class) || !OooOO0.o00000(set, cls2.getSuperclass())) {
            return !set.contains(cls2);
        }
        return false;
    }

    public static final void DxDJysLV5r(Fragment fragment, String str) {
        C8255OooO0o0.OooOOO0(fragment, "fragment");
        C8255OooO0o0.OooOOO0(str, "previousFragmentId");
        FragmentReuseViolation fragmentReuseViolation = new FragmentReuseViolation(fragment, str);
        eyd3OXAZgV(fragmentReuseViolation);
        C1823Wja3o2vx62 HISPj7KHQ72 = HISPj7KHQ7(fragment);
        if (HISPj7KHQ72.HISPj7KHQ7().contains(FragmentStrictMode$Flag.DETECT_FRAGMENT_REUSE) && BsUTWEAMAI(HISPj7KHQ72, fragment.getClass(), FragmentReuseViolation.class)) {
            Wja3o2vx62(HISPj7KHQ72, fragmentReuseViolation);
        }
    }

    public static C1823Wja3o2vx62 HISPj7KHQ7(Fragment fragment) {
        while (fragment != null) {
            if (fragment.isAdded()) {
                OooOO0O parentFragmentManager = fragment.getParentFragmentManager();
                C8255OooO0o0.OooOO0o(parentFragmentManager, "declaringFragment.parentFragmentManager");
                if (parentFragmentManager.OoooO0O() != null) {
                    C1823Wja3o2vx62 OoooO0O = parentFragmentManager.OoooO0O();
                    C8255OooO0o0.OooOO0(OoooO0O);
                    return OoooO0O;
                }
            }
            fragment = fragment.getParentFragment();
        }
        return defaultPolicy;
    }

    public static void Wja3o2vx62(C1823Wja3o2vx62 wja3o2vx62, Violation violation) {
        Fragment fragment = violation.getFragment();
        String name = fragment.getClass().getName();
        if (wja3o2vx62.HISPj7KHQ7().contains(FragmentStrictMode$Flag.PENALTY_LOG)) {
            Log.d(TAG, "Policy violation in ".concat(name), violation);
        }
        if (wja3o2vx62.HISPj7KHQ7().contains(FragmentStrictMode$Flag.PENALTY_DEATH)) {
            HISPj7KHQ7 hISPj7KHQ7 = new HISPj7KHQ7(15, name, violation);
            if (fragment.isAdded()) {
                Handler R7N8DF4OVS = fragment.getParentFragmentManager().Oooo0oO().R7N8DF4OVS();
                C8255OooO0o0.OooOO0o(R7N8DF4OVS, "fragment.parentFragmentManager.host.handler");
                if (!C8255OooO0o0.OooO0o(R7N8DF4OVS.getLooper(), Looper.myLooper())) {
                    R7N8DF4OVS.post(hISPj7KHQ7);
                } else {
                    hISPj7KHQ7.run();
                    throw null;
                }
            } else {
                hISPj7KHQ7.run();
                throw null;
            }
        }
    }

    public static void eyd3OXAZgV(Violation violation) {
        if (OooOO0O.OoooOo0(3)) {
            Log.d("FragmentManager", "StrictMode violation in ".concat(violation.getFragment().getClass().getName()), violation);
        }
    }
}
