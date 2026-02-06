package com.ironsource;

import android.util.Pair;
import com.ironsource.ag;
import com.ironsource.mediationsdk.logger.IronLog;
import java.util.ArrayList;

public class kc implements Runnable {
    private static final String e = "Content-Type";
    private static final String f = "application/json";
    private ag a;

    /* renamed from: b  reason: collision with root package name */
    String f4875b;
    String c;
    ArrayList<zb> d;

    public kc(ag agVar, String str, String str2, ArrayList<zb> arrayList) {
        this.a = agVar;
        this.f4875b = str;
        this.c = str2;
        this.d = arrayList;
    }

    public void run() {
        ag.a aVar;
        ag.a aVar2 = new ag.a(this.d);
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new Pair("Content-Type", "application/json"));
            ir b2 = zg.b(this.c, this.f4875b, arrayList);
            aVar = aVar2.a(b2.a()).a(b2.a);
        } catch (Exception e2) {
            q9.d().a((Throwable) e2);
            IronLog ironLog = IronLog.INTERNAL;
            ironLog.error("EventsSender failed to send events - " + e2.getLocalizedMessage());
            aVar = aVar2.a(e2 instanceof ip).a(e2);
        }
        ag agVar = this.a;
        if (agVar != null) {
            agVar.a(aVar);
        }
    }
}
