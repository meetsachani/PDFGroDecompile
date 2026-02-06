package com.applovin.impl;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class k3 {
    private final List a = Collections.synchronizedList(new ArrayList());

    public interface a {
        void a(q2 q2Var);
    }

    public void a(a aVar) {
        this.a.add(aVar);
    }

    public void b(a aVar) {
        this.a.remove(aVar);
    }

    public void a(q2 q2Var) {
        Iterator it2 = new ArrayList(this.a).iterator();
        while (it2.hasNext()) {
            ((a) it2.next()).a(q2Var);
        }
    }
}
