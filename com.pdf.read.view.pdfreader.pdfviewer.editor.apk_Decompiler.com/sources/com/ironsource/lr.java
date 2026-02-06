package com.ironsource;

import com.ironsource.mg;
import com.ironsource.s;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.EventKeys;
import java.util.Map;
import kotlin.Result;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class lr {
    @NotNull
    private final xm a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final Map<String, s.d> f4902b;
    @Nullable
    private final Map<String, s.d> c;

    public lr(@NotNull xm xmVar, @Nullable Map<String, s.d> map, @Nullable Map<String, s.d> map2) {
        C8255OooO0o0.OooOOO0(xmVar, EventKeys.tools);
        this.a = xmVar;
        this.f4902b = map;
        this.c = map2;
    }

    private final Object a(String str, Integer num) {
        Object HISPj7KHQ7;
        if (str == null || num == null) {
            HISPj7KHQ7 = Wja3o2vx62.HISPj7KHQ7(new Exception("name - " + str + " or amount - " + num + " is not provided or invalid"));
        } else {
            HISPj7KHQ7 = Unit.INSTANCE;
        }
        return Result.m4391constructorimpl(HISPj7KHQ7);
    }

    private final void b(mg.a aVar, String str, String str2, Integer num) {
        Object a2 = a(str2, num);
        if (Result.m4398isSuccessimpl(a2)) {
            Unit unit = (Unit) a2;
            C8255OooO0o0.OooOO0(str2);
            C8255OooO0o0.OooOO0(num);
            aVar.a(str, str2, num.intValue());
        }
        Throwable r3 = Result.m4394exceptionOrNullimpl(a2);
        if (r3 != null) {
            this.a.b(str, 3004, r3.getMessage());
        }
    }

    public final void a(@NotNull mg.a aVar) {
        C8255OooO0o0.OooOOO0(aVar, "rewardService");
        Map<String, s.d> map = this.c;
        if (!(map == null || (r0 = map.entrySet().iterator()) == null)) {
            for (Map.Entry next : map.entrySet()) {
                String str = (String) next.getKey();
                jr f = ((s.d) next.getValue()).f();
                if (f != null) {
                    b(aVar, str, f.b(), f.a());
                }
            }
        }
        Map<String, s.d> map2 = this.f4902b;
        if (map2 != null && (r0 = map2.entrySet().iterator()) != null) {
            for (Map.Entry next2 : map2.entrySet()) {
                String str2 = (String) next2.getKey();
                jr a2 = ((s.d) next2.getValue()).a();
                if (a2 != null) {
                    a(aVar, str2, a2.b(), a2.a());
                }
            }
        }
    }

    private final void a(mg.a aVar, String str, String str2, Integer num) {
        Object a2 = a(str2, num);
        if (Result.m4398isSuccessimpl(a2)) {
            Unit unit = (Unit) a2;
            C8255OooO0o0.OooOO0(str2);
            C8255OooO0o0.OooOO0(num);
            aVar.b(str, str2, num.intValue());
        }
        Throwable r3 = Result.m4394exceptionOrNullimpl(a2);
        if (r3 != null) {
            this.a.b(str, 3004, r3.getMessage());
        }
    }
}
