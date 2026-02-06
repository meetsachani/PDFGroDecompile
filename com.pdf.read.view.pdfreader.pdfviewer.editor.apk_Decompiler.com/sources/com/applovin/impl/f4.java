package com.applovin.impl;

import android.content.Context;
import android.text.SpannedString;
import com.applovin.impl.j2;
import com.applovin.impl.l0;

public class f4 extends j2 {
    private final l0.a n;
    private final Context o;
    private final boolean p;

    public f4(l0.a aVar, boolean z, Context context) {
        super(j2.c.RIGHT_DETAIL);
        this.n = aVar;
        this.o = context;
        this.c = new SpannedString(aVar.a());
        this.p = z;
    }

    public SpannedString f() {
        return new SpannedString(this.n.a(this.o));
    }

    public boolean o() {
        return false;
    }

    public boolean p() {
        Boolean b2 = this.n.b(this.o);
        if (b2 != null) {
            return b2.equals(Boolean.valueOf(this.p));
        }
        return false;
    }
}
