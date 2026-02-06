package com.inmobi.media;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.k  reason: case insensitive filesystem */
public final class C5879k {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public int f4521b;
    public String c;
    public final WeakReference d;
    public final HashSet e;
    public final String f;
    public final ArrayList g;
    public final Set h;

    public C5879k(String str, Set set, C5998s1 s1Var, String str2, int i) {
        str2 = (i & 16) != 0 ? null : str2;
        C8255OooO0o0.OooOOO0(str, "batchId");
        C8255OooO0o0.OooOOO0(set, "rawAssets");
        C8255OooO0o0.OooOOO0(s1Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.d = new WeakReference(s1Var);
        this.g = new ArrayList();
        this.e = new HashSet();
        this.h = set;
        this.f = str2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AdAssetBatch{rawAssets=");
        sb.append(this.h);
        sb.append(", batchDownloadSuccessCount=");
        sb.append(this.a);
        sb.append(", batchDownloadFailureCount=");
        return C2371HISPj7KHQ7.OooO0Oo(sb, this.f4521b, '}');
    }
}
