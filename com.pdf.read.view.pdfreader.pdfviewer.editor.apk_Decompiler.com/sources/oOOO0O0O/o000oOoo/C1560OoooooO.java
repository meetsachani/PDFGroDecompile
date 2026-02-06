package oOOO0O0O.o000Oooo;

import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsAnimation$Callback;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import oOOO0O0O.Oooo0O0.C0614eyd3OXAZgV;

/* renamed from: oOOO0O0O.o000Oooo.OoooooO  reason: case insensitive filesystem */
public final class C1560OoooooO extends WindowInsetsAnimation$Callback {
    private final HashMap<WindowInsetsAnimation, C1574ooOO> mAnimations = new HashMap<>();
    private final C1556OooooOO mCompat;
    private List<C1574ooOO> mRORunningAnimations;
    private ArrayList<C1574ooOO> mTmpRunningAnimations;

    public C1560OoooooO(C1556OooooOO oooooOO) {
        super(oooooOO.HISPj7KHQ7());
        this.mCompat = oooooOO;
    }

    public final C1574ooOO HISPj7KHQ7(WindowInsetsAnimation windowInsetsAnimation) {
        C1574ooOO oooo = this.mAnimations.get(windowInsetsAnimation);
        if (oooo != null) {
            return oooo;
        }
        C1574ooOO BsUTWEAMAI = C1574ooOO.BsUTWEAMAI(windowInsetsAnimation);
        this.mAnimations.put(windowInsetsAnimation, BsUTWEAMAI);
        return BsUTWEAMAI;
    }

    public final void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
        this.mCompat.Wja3o2vx62(HISPj7KHQ7(windowInsetsAnimation));
        this.mAnimations.remove(windowInsetsAnimation);
    }

    public final void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
        this.mCompat.eyd3OXAZgV(HISPj7KHQ7(windowInsetsAnimation));
    }

    public final WindowInsets onProgress(WindowInsets windowInsets, List list) {
        ArrayList<C1574ooOO> arrayList = this.mTmpRunningAnimations;
        if (arrayList == null) {
            ArrayList<C1574ooOO> arrayList2 = new ArrayList<>(list.size());
            this.mTmpRunningAnimations = arrayList2;
            this.mRORunningAnimations = Collections.unmodifiableList(arrayList2);
        } else {
            arrayList.clear();
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            WindowInsetsAnimation OooO00o = C0614eyd3OXAZgV.OooO00o(list.get(size));
            C1574ooOO HISPj7KHQ7 = HISPj7KHQ7(OooO00o);
            HISPj7KHQ7.DxDJysLV5r(OooO00o.getFraction());
            this.mTmpRunningAnimations.add(HISPj7KHQ7);
        }
        return this.mCompat.DxDJysLV5r(oo0o0Oo.OooOOO((View) null, windowInsets), this.mRORunningAnimations).OooOOO0();
    }

    public final WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
        C1555OooooO0 BsUTWEAMAI = this.mCompat.BsUTWEAMAI(HISPj7KHQ7(windowInsetsAnimation), new C1555OooooO0(bounds));
        BsUTWEAMAI.getClass();
        C0614eyd3OXAZgV.OooO0o0();
        return C0614eyd3OXAZgV.SJowARcXwM(BsUTWEAMAI.HISPj7KHQ7().DxDJysLV5r(), BsUTWEAMAI.Wja3o2vx62().DxDJysLV5r());
    }
}
