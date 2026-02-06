package com.ironsource;

import com.ironsource.nf;
import com.ironsource.s;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.EventKeys;
import com.unity3d.mediation.LevelPlay;
import java.util.Map;
import kotlin.Result;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class s1 implements m8 {
    @NotNull
    private final xm a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Map<LevelPlay.AdFormat, s> f5108b;

    public s1(@NotNull xm xmVar, @NotNull Map<LevelPlay.AdFormat, s> map) {
        C8255OooO0o0.OooOOO0(xmVar, EventKeys.tools);
        C8255OooO0o0.OooOOO0(map, "adFormatsConfigurations");
        this.a = xmVar;
        this.f5108b = map;
    }

    private final void b(nf.a aVar, String str, s.d dVar) {
        eq e = dVar.e();
        if (e != null) {
            p8 p8Var = p8.Pacing;
            a(aVar.a(str, p8Var, new g8(e.a(), e.b(), e.c())), str, p8Var);
        }
    }

    public void a(@NotNull nf.a aVar) {
        C8255OooO0o0.OooOOO0(aVar, "cappingService");
        for (Map.Entry<LevelPlay.AdFormat, s> value : this.f5108b.entrySet()) {
            for (Map.Entry next : ((s) value.getValue()).a().entrySet()) {
                String str = (String) next.getKey();
                s.d dVar = (s.d) next.getValue();
                a(aVar, str, dVar);
                b(aVar, str, dVar);
            }
        }
    }

    private final void a(nf.a aVar, String str, s.d dVar) {
        j8 b2 = dVar.b();
        if (b2 != null) {
            p8 p8Var = p8.ShowCount;
            a(aVar.a(str, p8Var, new g8(b2.a(), b2.b(), b2.c())), str, p8Var);
        }
    }

    private final void a(Object obj, String str, p8 p8Var) {
        Throwable r2 = Result.m4394exceptionOrNullimpl(obj);
        if (r2 != null) {
            this.a.a(str, new k8().a(p8Var), r2.getMessage());
        }
    }
}
