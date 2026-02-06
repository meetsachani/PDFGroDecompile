package com.ironsource.adqualitysdk.sdk.i;

import java.util.HashMap;

public final class fv extends fq {

    /* renamed from: ﻛ  reason: contains not printable characters */
    private el f2058;

    /* renamed from: ｋ  reason: contains not printable characters */
    private fk f2059;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private fk f2060;

    public fv(fk fkVar, fk fkVar2, el elVar) {
        this.f2059 = fkVar;
        this.f2060 = fkVar2;
        this.f2058 = elVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && fv.class == obj.getClass()) {
            fv fvVar = (fv) obj;
            fk fkVar = this.f2059;
            if (fkVar == null ? fvVar.f2059 != null : !fkVar.equals(fvVar.f2059)) {
                return false;
            }
            fk fkVar2 = this.f2060;
            if (fkVar2 == null ? fvVar.f2060 != null : !fkVar2.equals(fvVar.f2060)) {
                return false;
            }
            el elVar = this.f2058;
            el elVar2 = fvVar.f2058;
            if (elVar != null) {
                return elVar.equals(elVar2);
            }
            if (elVar2 == null) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        fk fkVar = this.f2059;
        int i = 0;
        int hashCode = (fkVar != null ? fkVar.hashCode() : 0) * 31;
        fk fkVar2 = this.f2060;
        int hashCode2 = (hashCode + (fkVar2 != null ? fkVar2.hashCode() : 0)) * 31;
        el elVar = this.f2058;
        if (elVar != null) {
            i = elVar.hashCode();
        }
        return hashCode2 + i;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final du m2993(dr drVar, cp cpVar) {
        try {
            fk fkVar = this.f2059;
            if (fkVar != null) {
                return fkVar.m2970(new dr(drVar), cpVar);
            }
        } catch (Throwable th) {
            if (this.f2060 != null) {
                HashMap hashMap = new HashMap();
                el elVar = this.f2058;
                if (elVar != null) {
                    hashMap.put(dw.m2847(elVar.m2912()), th);
                }
                return this.f2060.m2970(new dr(hashMap, drVar), cpVar);
            }
        }
        return new du((Object) null);
    }
}
