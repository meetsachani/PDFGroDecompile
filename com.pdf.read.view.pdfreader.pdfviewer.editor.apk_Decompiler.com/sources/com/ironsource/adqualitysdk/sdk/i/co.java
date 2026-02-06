package com.ironsource.adqualitysdk.sdk.i;

import java.util.ArrayList;
import java.util.List;

public final class co {
    /* access modifiers changed from: private */

    /* renamed from: ﻐ  reason: contains not printable characters */
    public c f1342;
    /* access modifiers changed from: private */

    /* renamed from: ｋ  reason: contains not printable characters */
    public dt f1343;

    public static class a extends c {
        public a(Class cls) {
            super(cls);
        }

        /* renamed from: ﻐ  reason: contains not printable characters */
        public final boolean m2233(ht htVar) {
            return m2240().isInstance(htVar.m3267());
        }
    }

    public static class b {

        /* renamed from: ﾒ  reason: contains not printable characters */
        private co f1344 = new co();

        /* renamed from: ﻐ  reason: contains not printable characters */
        public final b m2234(Class cls) {
            c unused = this.f1344.f1342 = new a(cls);
            return this;
        }

        /* renamed from: ﻛ  reason: contains not printable characters */
        public final b m2236(dt dtVar) {
            dt unused = this.f1344.f1343 = dtVar;
            return this;
        }

        /* renamed from: ｋ  reason: contains not printable characters */
        public final b m2237(Class cls) {
            c unused = this.f1344.f1342 = new d(cls);
            return this;
        }

        /* renamed from: ﾇ  reason: contains not printable characters */
        public final b m2238(Class cls) {
            c unused = this.f1344.f1342 = new e(cls);
            return this;
        }

        /* renamed from: ﻐ  reason: contains not printable characters */
        public final co m2235() {
            return this.f1344;
        }
    }

    public static abstract class c {

        /* renamed from: ﾒ  reason: contains not printable characters */
        private Class f1345;

        public c(Class cls) {
            this.f1345 = cls;
        }

        /* renamed from: ﻐ  reason: contains not printable characters */
        public abstract boolean m2239(ht htVar);

        /* renamed from: ﾇ  reason: contains not printable characters */
        public final Class m2240() {
            return this.f1345;
        }
    }

    public static class d extends c {
        public d(Class cls) {
            super(cls);
        }

        /* renamed from: ﻐ  reason: contains not printable characters */
        public final boolean m2241(ht htVar) {
            return m2240().equals(htVar.m3268().getType());
        }
    }

    public static class e extends c {
        public e(Class cls) {
            super(cls);
        }

        /* renamed from: ﻐ  reason: contains not printable characters */
        public final boolean m2242(ht htVar) {
            return m2240().isAssignableFrom(htVar.m3268().getType());
        }
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public final boolean m2232(ht htVar, dr drVar, cp cpVar, List<Object> list) {
        c cVar = this.f1342;
        if (cVar != null && !cVar.m2239(htVar)) {
            return false;
        }
        if (this.f1343 == null) {
            return true;
        }
        ArrayList arrayList = new ArrayList(list);
        arrayList.add(0, htVar);
        return this.f1343.m2832(drVar, cpVar, arrayList).m2843();
    }
}
