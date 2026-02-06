package com.ironsource;

import com.ironsource.hg;
import com.ironsource.s;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.EventKeys;
import com.unity3d.mediation.LevelPlay;
import java.util.Map;
import kotlin.Result;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;

public final class pq {
    @NotNull
    private final xm a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Map<LevelPlay.AdFormat, s> f5067b;

    public pq(@NotNull xm xmVar, @NotNull Map<LevelPlay.AdFormat, s> map) {
        C8255OooO0o0.OooOOO0(xmVar, EventKeys.tools);
        C8255OooO0o0.OooOOO0(map, "adFormatsConfigurations");
        this.a = xmVar;
        this.f5067b = map;
    }

    private final void b(hg.a aVar, String str, LevelPlay.AdFormat adFormat, s.d dVar) {
        p8 p8Var = p8.Delivery;
        qa c = dVar.c();
        a(aVar.a(str, adFormat, p8Var, new g8(c != null ? Boolean.valueOf(c.a()) : null, (Integer) null, (o8) null, 6, (C8263OyIbF7L6XB) null)), str, adFormat, p8Var);
    }

    private final void c(hg.a aVar, String str, LevelPlay.AdFormat adFormat, s.d dVar) {
        eq e = dVar.e();
        if (e != null) {
            p8 p8Var = p8.Pacing;
            a(aVar.a(str, adFormat, p8Var, new g8(e.a(), e.b(), o8.Second)), str, adFormat, p8Var);
        }
    }

    public final void a(@NotNull hg.a aVar) {
        C8255OooO0o0.OooOOO0(aVar, "cappingService");
        for (Map.Entry next : this.f5067b.entrySet()) {
            LevelPlay.AdFormat adFormat = (LevelPlay.AdFormat) next.getKey();
            for (Map.Entry next2 : ((s) next.getValue()).c().entrySet()) {
                String str = (String) next2.getKey();
                s.d dVar = (s.d) next2.getValue();
                b(aVar, str, adFormat, dVar);
                a(aVar, str, adFormat, dVar);
                c(aVar, str, adFormat, dVar);
            }
        }
    }

    private final void a(hg.a aVar, String str, LevelPlay.AdFormat adFormat, s.d dVar) {
        j8 b2 = dVar.b();
        if (b2 != null) {
            p8 p8Var = p8.ShowCount;
            a(aVar.a(str, adFormat, p8Var, new g8(b2.a(), b2.b(), b2.c())), str, adFormat, p8Var);
        }
    }

    private final void a(Object obj, String str, LevelPlay.AdFormat adFormat, p8 p8Var) {
        Throwable r2 = Result.m4394exceptionOrNullimpl(obj);
        if (r2 != null) {
            this.a.a(str, adFormat, new k8().a(p8Var), r2.getMessage());
        }
    }
}
