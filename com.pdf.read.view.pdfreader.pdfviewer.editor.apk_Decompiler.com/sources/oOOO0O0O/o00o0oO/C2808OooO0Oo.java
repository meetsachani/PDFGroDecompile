package oOOO0O0O.o00o0Oo;

import android.content.Context;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemjob.SystemJobService;
import androidx.work.impl.model.WorkSpec;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import oOOO0O0O.o00o0Oo0.C2830OooO0oo;
import oOOO0O0O.o00o0Oo0.C2846Wja3o2vx62;
import oOOO0O0O.o00o0o00.C2879eyd3OXAZgV;
import oOOO0O0O.o00o0oO.C2898OooO0o;
import oOOO0O0O.o00o0oO.C2901OooO0oo;
import oOOO0O0O.o00o0oOO.C2922OooO0Oo;

/* renamed from: oOOO0O0O.o00o0Oo.OooO0Oo  reason: case insensitive filesystem */
public abstract class C2808OooO0Oo {
    private static final String TAG = C2830OooO0oo.OyIbF7L6XB("Schedulers");

    public static C2879eyd3OXAZgV HISPj7KHQ7(Context context, OooOOO0 oooOOO0) {
        C2879eyd3OXAZgV eyd3oxazgv = new C2879eyd3OXAZgV(context, oooOOO0);
        C2922OooO0Oo.HISPj7KHQ7(context, SystemJobService.class, true);
        C2830OooO0oo.BsUTWEAMAI().HISPj7KHQ7(TAG, "Created SystemJobScheduler and enabled SystemJobService");
        return eyd3oxazgv;
    }

    public static void Wja3o2vx62(C2846Wja3o2vx62 wja3o2vx62, WorkDatabase workDatabase, List list) {
        if (list != null && list.size() != 0) {
            C2898OooO0o OooOoo0 = workDatabase.OooOoo0();
            workDatabase.R7N8DF4OVS();
            try {
                C2901OooO0oo oooO0oo = (C2901OooO0oo) OooOoo0;
                ArrayList eyd3OXAZgV = oooO0oo.eyd3OXAZgV(wja3o2vx62.SJowARcXwM);
                ArrayList Wja3o2vx62 = oooO0oo.Wja3o2vx62();
                if (eyd3OXAZgV.size() > 0) {
                    long currentTimeMillis = System.currentTimeMillis();
                    Iterator it2 = eyd3OXAZgV.iterator();
                    while (it2.hasNext()) {
                        oooO0oo.OooO0oo(currentTimeMillis, ((WorkSpec) it2.next()).HISPj7KHQ7);
                    }
                }
                workDatabase.OooOo0();
                workDatabase.OooO00o();
                if (eyd3OXAZgV.size() > 0) {
                    WorkSpec[] workSpecArr = (WorkSpec[]) eyd3OXAZgV.toArray(new WorkSpec[eyd3OXAZgV.size()]);
                    Iterator it3 = list.iterator();
                    while (it3.hasNext()) {
                        OooO0OO oooO0OO = (OooO0OO) it3.next();
                        if (oooO0OO.BsUTWEAMAI()) {
                            oooO0OO.DxDJysLV5r(workSpecArr);
                        }
                    }
                }
                if (Wja3o2vx62.size() > 0) {
                    WorkSpec[] workSpecArr2 = (WorkSpec[]) Wja3o2vx62.toArray(new WorkSpec[Wja3o2vx62.size()]);
                    Iterator it4 = list.iterator();
                    while (it4.hasNext()) {
                        OooO0OO oooO0OO2 = (OooO0OO) it4.next();
                        if (!oooO0OO2.BsUTWEAMAI()) {
                            oooO0OO2.DxDJysLV5r(workSpecArr2);
                        }
                    }
                }
            } catch (Throwable th) {
                workDatabase.OooO00o();
                throw th;
            }
        }
    }
}
