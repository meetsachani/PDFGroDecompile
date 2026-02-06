package com.inmobi.media;

import android.net.Uri;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.y0  reason: case insensitive filesystem */
public final class C6081y0 implements C5998s1 {
    public final /* synthetic */ A0 a;

    public C6081y0(A0 a0) {
        this.a = a0;
    }

    public final void a(C5879k kVar, byte b2) {
        C8255OooO0o0.OooOOO0(kVar, "assetBatch");
        A0 a0 = this.a;
        C5810f5 f5Var = a0.f;
        if (f5Var != null) {
            String str = a0.d;
            C8255OooO0o0.OooOO0o(str, "access$getTAG$p(...)");
            ((C5825g5) f5Var).b(str, "onAssetsFetchFailure of batch " + kVar);
        }
    }

    public final void a(C5879k kVar) {
        String str;
        C8255OooO0o0.OooOOO0(kVar, "assetBatch");
        A0 a0 = this.a;
        C5810f5 f5Var = a0.f;
        if (f5Var != null) {
            String str2 = a0.d;
            C8255OooO0o0.OooOO0o(str2, "access$getTAG$p(...)");
            ((C5825g5) f5Var).a(str2, "onAssetsFetchSuccess of batch " + kVar);
        }
        Set set = kVar.h;
        Iterator it2 = kVar.g.iterator();
        while (it2.hasNext()) {
            C5864j jVar = (C5864j) it2.next();
            if (!jVar.i) {
                this.a.getClass();
                Iterator it3 = set.iterator();
                while (true) {
                    str = "";
                    if (!it3.hasNext()) {
                        break;
                    }
                    C6105za zaVar = (C6105za) it3.next();
                    if (C8255OooO0o0.OooO0o(zaVar.f4600b, jVar.f4515b)) {
                        byte b2 = zaVar.a;
                        if (b2 == 2) {
                            str = "image";
                        } else if (b2 == 1) {
                            str = "gif";
                        } else if (b2 == 0) {
                            str = "video";
                        }
                    }
                }
                Pair pair = new Pair("latency", Long.valueOf(jVar.k));
                long j = 0;
                try {
                    String path = Uri.parse(jVar.c).getPath();
                    if (path != null) {
                        File file = new File(path);
                        if (file.exists()) {
                            j = file.length();
                        }
                    }
                } catch (Exception unused) {
                }
                LinkedHashMap OyIbF7L6XB = HISPj7KHQ7.OyIbF7L6XB(pair, new Pair("size", Float.valueOf((((float) j) * 1.0f) / ((float) 1024))), new Pair("assetType", str), new Pair("networkType", E3.q()));
                String b3 = this.a.c.b();
                if (b3 != null) {
                    OyIbF7L6XB.put("adType", b3);
                }
                this.a.f4328b.b("AssetDownloaded", (Map<String, Object>) OyIbF7L6XB);
            }
        }
        A0 a02 = this.a;
        C5810f5 f5Var2 = a02.f;
        if (f5Var2 != null) {
            String str3 = a02.d;
            StringBuilder a2 = C5871j6.a(str3, "access$getTAG$p(...)", "Notifying ad unit with placement ID (");
            a2.append(this.a.c);
            a2.append(')');
            ((C5825g5) f5Var2).a(str3, a2.toString());
        }
    }
}
