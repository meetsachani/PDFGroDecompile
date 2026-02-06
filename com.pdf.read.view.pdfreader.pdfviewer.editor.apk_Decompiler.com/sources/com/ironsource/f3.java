package com.ironsource;

import androidx.core.app.NotificationCompat;
import com.ironsource.d9;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import oOOO0O0O.oO0oO0.C8181OooOO0o;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;

public final class f3 implements ku<JSONArray> {
    @NotNull
    private final List<e3> a = new ArrayList();

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        static {
            /*
                com.ironsource.ju[] r0 = com.ironsource.ju.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.ironsource.ju r1 = com.ironsource.ju.FullHistory     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.ironsource.ju r1 = com.ironsource.ju.CurrentlyLoadedAds     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.f3.a.<clinit>():void");
        }
    }

    private final List<e3> b() {
        List<e3> list = this.a;
        ArrayList arrayList = new ArrayList();
        for (T next : list) {
            if (((e3) next).e() != hu.LoadRequest) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    private final List<e3> a() {
        List<e3> list = this.a;
        ArrayList arrayList = new ArrayList();
        for (T next : list) {
            e3 e3Var = (e3) next;
            if (!(e3Var.e() == hu.LoadSuccess || e3Var.e() == hu.LoadRequest)) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList(C8181OooOO0o.o0ooOO0(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((e3) it2.next()).a());
        }
        Set o000OoO = OooOO0.o000OoO(arrayList2);
        List<e3> list2 = this.a;
        ArrayList arrayList3 = new ArrayList();
        for (T next2 : list2) {
            e3 e3Var2 = (e3) next2;
            if (e3Var2.e() == hu.LoadSuccess && !o000OoO.contains(e3Var2.a())) {
                arrayList3.add(next2);
            }
        }
        return arrayList3;
    }

    @NotNull
    /* renamed from: b */
    public JSONArray a(@NotNull ju juVar) {
        C8255OooO0o0.OooOOO0(juVar, d9.a.t);
        int i = a.a[juVar.ordinal()];
        if (i == 1) {
            List<e3> b2 = b();
            ArrayList arrayList = new ArrayList(C8181OooOO0o.o0ooOO0(b2, 10));
            for (e3 d : b2) {
                arrayList.add(d.d());
            }
            return new JSONArray(arrayList);
        } else if (i == 2) {
            List<e3> a2 = a();
            ArrayList arrayList2 = new ArrayList(C8181OooOO0o.o0ooOO0(a2, 10));
            for (e3 c : a2) {
                arrayList2.add(c.c());
            }
            return new JSONArray(arrayList2);
        } else {
            throw new NoWhenBranchMatchedException();
        }
    }

    public final void a(@NotNull e3 e3Var) {
        C8255OooO0o0.OooOOO0(e3Var, NotificationCompat.CATEGORY_EVENT);
        this.a.add(e3Var);
    }
}
