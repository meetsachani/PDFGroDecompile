package com.inmobi.media;

import android.os.Message;
import com.inmobi.commons.core.configs.AdConfig;
import com.ironsource.qt;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.m1  reason: case insensitive filesystem */
public final class C5911m1 implements C5896l1 {
    public final /* synthetic */ C5926n1 a;

    public C5911m1(C5926n1 n1Var) {
        this.a = n1Var;
    }

    public final void a(C5919m9 m9Var, String str, C5864j jVar) {
        C5864j jVar2 = jVar;
        C8255OooO0o0.OooOOO0(m9Var, qt.n);
        C8255OooO0o0.OooOOO0(str, "locationOnDisk");
        C8255OooO0o0.OooOOO0(jVar2, "asset");
        C5984r1 r1Var = (C5984r1) this.a.a.get();
        AdConfig.AssetCacheConfig assetCacheConfig = r1Var != null ? C5984r1.c : null;
        if (assetCacheConfig != null) {
            C5984r1 r1Var2 = C5984r1.a;
            C5849i a2 = new C5849i().a(jVar2.f4515b, str, m9Var, assetCacheConfig.getMaxRetries(), assetCacheConfig.getTimeToLive());
            int i = a2.a;
            String str2 = a2.c;
            if (str2 == null) {
                str2 = "";
            }
            String str3 = a2.d;
            int i2 = a2.f4509b;
            long j = a2.e;
            long j2 = a2.f;
            long j3 = a2.g;
            long j4 = a2.h;
            C5864j jVar3 = r4;
            C5864j jVar4 = new C5864j(i, str2, str3, i2, j, j2, j3, j4);
            Db.a().a(jVar3);
            jVar3.j = jVar2.j;
            jVar3.k = jVar2.k;
            r1Var.a(jVar3, (byte) -1);
            C5926n1 n1Var = this.a;
            n1Var.getClass();
            try {
                n1Var.sendEmptyMessage(3);
            } catch (Exception unused) {
                C5984r1 r1Var3 = C5984r1.a;
            }
        } else {
            C5984r1 r1Var4 = C5984r1.a;
        }
    }

    public final void a(C5864j jVar) {
        C8255OooO0o0.OooOOO0(jVar, "asset");
        C5984r1 r1Var = (C5984r1) this.a.a.get();
        if (r1Var != null) {
            C5984r1 r1Var2 = C5984r1.a;
            C5984r1.k.remove(jVar.f4515b);
            int i = jVar.d;
            if (i > 0) {
                jVar.d = i - 1;
                jVar.e = System.currentTimeMillis();
                Db.a().a(jVar);
                this.a.a();
                return;
            }
            r1Var.a(jVar, jVar.l);
            C5926n1 n1Var = this.a;
            n1Var.getClass();
            try {
                Message obtain = Message.obtain();
                obtain.what = 4;
                obtain.obj = jVar;
                n1Var.sendMessage(obtain);
            } catch (Exception unused) {
                C5984r1 r1Var3 = C5984r1.a;
            }
        } else {
            C5984r1 r1Var4 = C5984r1.a;
        }
    }
}
