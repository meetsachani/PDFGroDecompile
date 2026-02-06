package com.inmobi.media;

import androidx.core.app.NotificationCompat;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class R7 extends Lambda implements Function0 {
    public final /* synthetic */ String a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ S7 f4416b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public R7(S7 s7, String str) {
        super(0);
        this.a = str;
        this.f4416b = s7;
    }

    public final Object invoke() {
        C5864j b2 = Db.a().b(this.a);
        if (b2 == null) {
            return null;
        }
        S7 s7 = this.f4416b;
        try {
            String str = b2.c;
            if (str == null) {
                return null;
            }
            C6043v4 a2 = S7.a(s7, str);
            Unit unit = Unit.INSTANCE;
            return a2;
        } catch (Exception e) {
            C8255OooO0o0.OooOO0o(s7.x, "access$getTAG$p(...)");
            C6058w5 w5Var = C6058w5.a;
            C6058w5.d.a(C5765c5.a(e, NotificationCompat.CATEGORY_EVENT));
            Unit unit2 = Unit.INSTANCE;
            return null;
        }
    }
}
