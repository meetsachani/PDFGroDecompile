package oOOO0O0O.o00o0Oo;

import android.text.TextUtils;
import androidx.work.ExistingWorkPolicy;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import oOOO0O0O.o00o0Oo0.C2830OooO0oo;
import oOOO0O0O.o00o0Oo0.C2834OooOOO;
import oOOO0O0O.o00o0Oo0.C2838OooOOo;
import oOOO0O0O.o00o0oOO.C2915BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

/* renamed from: oOOO0O0O.o00o0Oo.OooO0oO  reason: case insensitive filesystem */
public final class C2810OooO0oO extends C8253OooO0Oo {
    private static final String TAG = C2830OooO0oo.OyIbF7L6XB("WorkContinuationImpl");
    private final List<String> mAllIds;
    private boolean mEnqueued;
    private final ExistingWorkPolicy mExistingWorkPolicy;
    private final List<String> mIds;
    private final String mName;
    private C2834OooOOO mOperation;
    private final List<C2810OooO0oO> mParents = null;
    private final List<? extends C2838OooOOo> mWork;
    private final OooOOO0 mWorkManagerImpl;

    public C2810OooO0oO(OooOOO0 oooOOO0, String str, ExistingWorkPolicy existingWorkPolicy, List list) {
        this.mWorkManagerImpl = oooOOO0;
        this.mName = str;
        this.mExistingWorkPolicy = existingWorkPolicy;
        this.mWork = list;
        this.mIds = new ArrayList(list.size());
        this.mAllIds = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            String HISPj7KHQ7 = ((C2838OooOOo) list.get(i)).HISPj7KHQ7();
            this.mIds.add(HISPj7KHQ7);
            this.mAllIds.add(HISPj7KHQ7);
        }
    }

    public static boolean OoooOOO(C2810OooO0oO oooO0oO, HashSet hashSet) {
        hashSet.addAll(oooO0oO.mIds);
        HashSet OoooOoO = OoooOoO(oooO0oO);
        Iterator it2 = hashSet.iterator();
        while (it2.hasNext()) {
            if (OoooOoO.contains((String) it2.next())) {
                return true;
            }
        }
        List<C2810OooO0oO> list = oooO0oO.mParents;
        if (list != null && !list.isEmpty()) {
            for (C2810OooO0oO OoooOOO : list) {
                if (OoooOOO(OoooOOO, hashSet)) {
                    return true;
                }
            }
        }
        hashSet.removeAll(oooO0oO.mIds);
        return false;
    }

    public static HashSet OoooOoO(C2810OooO0oO oooO0oO) {
        HashSet hashSet = new HashSet();
        List<C2810OooO0oO> list = oooO0oO.mParents;
        if (list != null && !list.isEmpty()) {
            for (C2810OooO0oO oooO0oO2 : list) {
                hashSet.addAll(oooO0oO2.mIds);
            }
        }
        return hashSet;
    }

    public final C2834OooOOO Oooo() {
        if (!this.mEnqueued) {
            C2915BsUTWEAMAI bsUTWEAMAI = new C2915BsUTWEAMAI(this, new C2814R7N8DF4OVS());
            this.mWorkManagerImpl.o00o0O().HISPj7KHQ7(bsUTWEAMAI);
            this.mOperation = bsUTWEAMAI.HISPj7KHQ7();
        } else {
            C2830OooO0oo BsUTWEAMAI = C2830OooO0oo.BsUTWEAMAI();
            String str = TAG;
            BsUTWEAMAI.OooO0O0(str, "Already enqueued work ids (" + TextUtils.join(", ", this.mIds) + ")");
        }
        return this.mOperation;
    }

    public final List OoooO() {
        return this.mParents;
    }

    public final List OoooO0() {
        return this.mIds;
    }

    public final ExistingWorkPolicy OoooO00() {
        return this.mExistingWorkPolicy;
    }

    public final String OoooO0O() {
        return this.mName;
    }

    public final List OoooOO0() {
        return this.mWork;
    }

    public final boolean OoooOOo() {
        return this.mEnqueued;
    }

    public final void OoooOo0() {
        this.mEnqueued = true;
    }

    public final OooOOO0 o000oOoO() {
        return this.mWorkManagerImpl;
    }
}
