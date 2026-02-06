package com.applovin.impl;

import android.app.Activity;
import android.content.Context;
import com.applovin.impl.sdk.k;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.o00ooOO.C3381OooO0Oo;

public class y0 extends k2 {
    private k e;
    private List f;
    private final AtomicBoolean g = new AtomicBoolean();
    private List h = new ArrayList();

    public enum a {
        RECENT_ADS,
        COUNT
    }

    public y0(Context context) {
        super(context);
    }

    public void a(List list, k kVar) {
        Activity u0;
        this.e = kVar;
        this.f = list;
        if (!(this.a instanceof Activity) && (u0 = kVar.u0()) != null) {
            this.a = u0;
        }
        if (list != null && this.g.compareAndSet(false, true)) {
            this.h = a(this.f);
        }
        AppLovinSdkUtils.runOnUiThread(new C3381OooO0Oo(this, 6));
    }

    public int b() {
        return a.COUNT.ordinal();
    }

    public List c(int i) {
        return this.h;
    }

    public List d() {
        return this.f;
    }

    public k e() {
        return this.e;
    }

    public boolean f() {
        return this.h.size() == 0;
    }

    public void g() {
        this.g.compareAndSet(true, false);
    }

    public String toString() {
        return "CreativeDebuggerListAdapter{isInitialized=" + this.g.get() + "}";
    }

    public int d(int i) {
        return this.h.size();
    }

    public j2 e(int i) {
        return new j4("RECENT ADS");
    }

    private List a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList.add(new k1((l1) it2.next(), this.a));
        }
        return arrayList;
    }
}
