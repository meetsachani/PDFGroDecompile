package com.mbridge.msdk.foundation.same.directory;

import java.util.ArrayList;
import java.util.List;

public abstract class b {
    protected a a;

    public b(String str) {
        a aVar = new a();
        aVar.a(str);
        aVar.a(c.AD_ROOT);
        List<a> b2 = b();
        if (b2 != null && b2.size() > 0) {
            aVar.a(b2);
        }
        this.a = aVar;
    }

    public a a(ArrayList<a> arrayList, c cVar, String str) {
        a aVar = new a();
        aVar.a(cVar);
        aVar.a(str);
        arrayList.add(aVar);
        return aVar;
    }

    public abstract List<a> b();

    public a a() {
        return this.a;
    }
}
