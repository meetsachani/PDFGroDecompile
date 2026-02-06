package androidx.fragment.app;

import android.util.Log;
import androidx.activity.result.ActivityResult;
import java.util.ArrayList;
import java.util.Map;
import oOOO0O0O.Oooo0.HISPj7KHQ7;
import oOOO0O0O.Oooo0.OooO00o;
import oOOO0O0O.OoooOO0.C0761HISPj7KHQ7;
import oOOO0O0O.o000ooo0.OooO;

public final class OooOO0 implements HISPj7KHQ7, C0761HISPj7KHQ7 {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ OooOO0(Object obj, int i) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
    }

    public void HISPj7KHQ7(Object obj) {
        switch (this.o0000OO0) {
            case 0:
                Map map = (Map) obj;
                String[] strArr = (String[]) map.keySet().toArray(new String[0]);
                ArrayList arrayList = new ArrayList(map.values());
                int[] iArr = new int[arrayList.size()];
                for (int i = 0; i < arrayList.size(); i++) {
                    iArr[i] = ((Boolean) arrayList.get(i)).booleanValue() ? 0 : -1;
                }
                OooOO0O oooOO0O = (OooOO0O) this.o0000OO;
                FragmentManager$LaunchedFragmentInfo fragmentManager$LaunchedFragmentInfo = (FragmentManager$LaunchedFragmentInfo) oooOO0O.DxDJysLV5r.pollFirst();
                if (fragmentManager$LaunchedFragmentInfo == null) {
                    Log.w("FragmentManager", "No permissions were requested for " + this);
                    return;
                }
                OooOOOO HISPj7KHQ7 = oooOO0O.mFragmentStore;
                String str = fragmentManager$LaunchedFragmentInfo.o0000OO0;
                Fragment OyIbF7L6XB = HISPj7KHQ7.OyIbF7L6XB(str);
                if (OyIbF7L6XB == null) {
                    Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
                    return;
                }
                OyIbF7L6XB.onRequestPermissionsResult(fragmentManager$LaunchedFragmentInfo.o0000OO, strArr, iArr);
                return;
            case 1:
                ActivityResult activityResult = (ActivityResult) obj;
                OooOO0O oooOO0O2 = (OooOO0O) this.o0000OO;
                FragmentManager$LaunchedFragmentInfo fragmentManager$LaunchedFragmentInfo2 = (FragmentManager$LaunchedFragmentInfo) oooOO0O2.DxDJysLV5r.pollLast();
                if (fragmentManager$LaunchedFragmentInfo2 == null) {
                    Log.w("FragmentManager", "No Activities were started for result for " + this);
                    return;
                }
                OooOOOO HISPj7KHQ72 = oooOO0O2.mFragmentStore;
                String str2 = fragmentManager$LaunchedFragmentInfo2.o0000OO0;
                Fragment OyIbF7L6XB2 = HISPj7KHQ72.OyIbF7L6XB(str2);
                if (OyIbF7L6XB2 == null) {
                    Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str2);
                    return;
                }
                OyIbF7L6XB2.onActivityResult(fragmentManager$LaunchedFragmentInfo2.o0000OO, activityResult.eyd3OXAZgV(), activityResult.HISPj7KHQ7());
                return;
            default:
                ActivityResult activityResult2 = (ActivityResult) obj;
                OooOO0O oooOO0O3 = (OooOO0O) this.o0000OO;
                FragmentManager$LaunchedFragmentInfo fragmentManager$LaunchedFragmentInfo3 = (FragmentManager$LaunchedFragmentInfo) oooOO0O3.DxDJysLV5r.pollFirst();
                if (fragmentManager$LaunchedFragmentInfo3 == null) {
                    Log.w("FragmentManager", "No IntentSenders were started for " + this);
                    return;
                }
                OooOOOO HISPj7KHQ73 = oooOO0O3.mFragmentStore;
                String str3 = fragmentManager$LaunchedFragmentInfo3.o0000OO0;
                Fragment OyIbF7L6XB3 = HISPj7KHQ73.OyIbF7L6XB(str3);
                if (OyIbF7L6XB3 == null) {
                    Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str3);
                    return;
                }
                OyIbF7L6XB3.onActivityResult(fragmentManager$LaunchedFragmentInfo3.o0000OO, activityResult2.eyd3OXAZgV(), activityResult2.HISPj7KHQ7());
                return;
        }
    }

    public Object apply(Object obj) {
        Void voidR = (Void) obj;
        Fragment fragment = (Fragment) this.o0000OO;
        OooO oooO = fragment.mHost;
        return oooO instanceof OooO00o ? ((OooO00o) oooO).getActivityResultRegistry() : fragment.requireActivity().getActivityResultRegistry();
    }
}
