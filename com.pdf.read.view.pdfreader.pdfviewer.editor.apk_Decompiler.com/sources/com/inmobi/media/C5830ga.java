package com.inmobi.media;

import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: com.inmobi.media.ga  reason: case insensitive filesystem */
public final class C5830ga {
    public int a = 0;

    /* renamed from: b  reason: collision with root package name */
    public int f4501b = 0;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5830ga)) {
            return false;
        }
        C5830ga gaVar = (C5830ga) obj;
        return this.a == gaVar.a && this.f4501b == gaVar.f4501b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f4501b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PurchaseData(noOfInAppPurchases=");
        sb.append(this.a);
        sb.append(", noOfSubscriptions=");
        return C2371HISPj7KHQ7.OooO0Oo(sb, this.f4501b, ')');
    }
}
