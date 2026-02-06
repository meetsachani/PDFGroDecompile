package com.inmobi.media;

import androidx.core.app.NotificationCompat;
import com.inmobi.commons.core.configs.AdConfig;
import com.ironsource.qt;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.q1  reason: case insensitive filesystem */
public final class C5971q1 implements C5896l1 {
    public final void a(C5919m9 m9Var, String str, C5864j jVar) {
        C5864j jVar2 = jVar;
        C8255OooO0o0.OooOOO0(m9Var, qt.n);
        C8255OooO0o0.OooOOO0(str, "locationOnDisk");
        C8255OooO0o0.OooOOO0(jVar2, "asset");
        AdConfig.AssetCacheConfig assetCacheConfig = C5984r1.c;
        if (assetCacheConfig != null) {
            C5849i a = new C5849i().a(jVar2.f4515b, str, m9Var, assetCacheConfig.getMaxRetries(), assetCacheConfig.getTimeToLive());
            int i = a.a;
            String str2 = a.c;
            if (str2 == null) {
                str2 = "";
            }
            C5864j jVar3 = new C5864j(i, str2, a.d, a.f4509b, a.e, a.f, a.g, a.h);
            Db.a().a(jVar3);
            jVar3.j = jVar2.j;
            jVar3.k = jVar2.k;
            C5984r1.a.a(jVar3, (byte) -1);
        }
        try {
            C5984r1 r1Var = C5984r1.a;
            if (!C5984r1.j.get()) {
                r1Var.c();
            }
        } catch (Exception e) {
            C5984r1 r1Var2 = C5984r1.a;
            C6058w5 w5Var = C6058w5.a;
            C6058w5.d.a(C5765c5.a(e, NotificationCompat.CATEGORY_EVENT));
        }
    }

    public final void a(C5864j jVar) {
        C8255OooO0o0.OooOOO0(jVar, "asset");
        C5984r1 r1Var = C5984r1.a;
        String str = jVar.f4515b;
        C5984r1 r1Var2 = C5984r1.a;
        C5984r1.k.remove(str);
        if (jVar.d <= 0) {
            r1Var2.a(jVar, jVar.l);
            C5881k1 a = Db.a();
            a.getClass();
            a.a("id = ?", new String[]{String.valueOf(jVar.a)});
        } else {
            jVar.e = System.currentTimeMillis();
            Db.a().a(jVar);
            if (C5964p9.a(false) != null) {
                r1Var2.a(jVar, jVar.l);
            }
        }
        try {
            if (!C5984r1.j.get()) {
                r1Var2.c();
            }
        } catch (Exception e) {
            C5984r1 r1Var3 = C5984r1.a;
            C6058w5 w5Var = C6058w5.a;
            C6058w5.d.a(C5765c5.a(e, NotificationCompat.CATEGORY_EVENT));
        }
    }
}
