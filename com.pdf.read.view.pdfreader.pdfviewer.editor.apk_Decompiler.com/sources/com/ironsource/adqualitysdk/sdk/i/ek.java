package com.ironsource.adqualitysdk.sdk.i;

import java.math.BigDecimal;

public abstract class ek extends ef {
    public ek(ee eeVar, ee eeVar2, dm dmVar) {
        super(eeVar, eeVar2, dmVar);
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public abstract boolean m2906(int i);

    /* renamed from: ﻛ  reason: contains not printable characters */
    public abstract boolean m2907(Object obj, Object obj2);

    /* renamed from: ｋ  reason: contains not printable characters */
    public final du m2908(dr drVar, cp cpVar) {
        Object r0 = m2895().m2890(drVar, cpVar).m2839();
        Object r5 = m2894().m2890(drVar, cpVar).m2839();
        try {
            return new du(Boolean.valueOf(m2906(new BigDecimal(r0.toString()).compareTo(new BigDecimal(r5.toString())))));
        } catch (Exception unused) {
            return (!(r0 instanceof String) || !(r5 instanceof String)) ? new du(Boolean.valueOf(m2907(r0, r5))) : new du(Boolean.valueOf(m2909((String) r0, (String) r5)));
        }
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public abstract boolean m2909(String str, String str2);
}
