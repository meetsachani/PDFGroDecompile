package com.inmobi.media;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.e4  reason: case insensitive filesystem */
public abstract class C5794e4 extends R1 {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C5794e4(String str, String str2) {
        super(str, str2);
        C8255OooO0o0.OooOOO0(str, "tableName");
        C8255OooO0o0.OooOOO0(str2, "tableSchema");
    }

    public final void a(ArrayList arrayList) {
        C8255OooO0o0.OooOOO0(arrayList, "eventIdList");
        if (!arrayList.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            int size = arrayList.size() - 1;
            for (int i = 0; i < size; i++) {
                sb.append(arrayList.get(i));
                sb.append(",");
            }
            sb.append(arrayList.get(arrayList.size() - 1));
            a("id IN (" + sb + ')', (String[]) null);
        }
    }

    public final ArrayList b(int i) {
        ArrayList<S1> a = R1.a(this, (String) null, (String[]) null, (String) null, (String) null, "ts ASC", Integer.valueOf(i), 15);
        ArrayList arrayList = new ArrayList();
        for (S1 s1 : a) {
            if (s1 != null) {
                arrayList.add(s1);
            }
        }
        return arrayList;
    }

    public final void a(long j) {
        Context d = Kb.d();
        if (d != null) {
            ConcurrentHashMap concurrentHashMap = C5796e6.f4488b;
            C5796e6.a(C5781d6.a(d, "batch_processing_info"), this.a.concat("_last_batch_process"), j, false, 4, (Object) null);
        }
    }

    public final void a(int i) {
        ArrayList<S1> a = R1.a(this, (String) null, (String[]) null, (String) null, (String) null, "ts ASC", Integer.valueOf(i), 15);
        ArrayList arrayList = new ArrayList();
        for (S1 s1 : a) {
            arrayList.add(s1 != null ? Integer.valueOf(s1.c) : null);
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Integer num = (Integer) it2.next();
            if (num != null) {
                arrayList2.add(num);
            }
        }
        a(arrayList2);
    }
}
