package com.ironsource.adqualitysdk.sdk.i;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

public final class hu {

    /* renamed from: ﻐ  reason: contains not printable characters */
    private List<List<Field>> f2315;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private int f2316;

    public hu() {
        ArrayList arrayList = new ArrayList();
        this.f2315 = arrayList;
        int i = -1 + 1;
        this.f2316 = i;
        arrayList.add(i, new ArrayList());
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final void m3269() {
        this.f2315.remove(this.f2316);
        this.f2316--;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final List<List<Field>> m3270() {
        return this.f2315;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final void m3272(Field field) {
        this.f2315.get(this.f2316).add(field);
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public final void m3273(Field field) {
        this.f2315.get(this.f2316).remove(field);
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final void m3271() {
        int i = this.f2316 + 1;
        this.f2316 = i;
        this.f2315.add(i, new ArrayList());
    }
}
