package com.moloco.sdk.acm.http;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0O0O.C7702OooO0oo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class a$a extends Lambda implements Function1<C7702OooO0oo, Unit> {
    public final /* synthetic */ String a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f4152b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;
    public final /* synthetic */ String f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public a$a(String str, String str2, String str3, String str4, String str5, String str6) {
        super(1);
        this.a = str;
        this.f4152b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
    }

    public final void a(@NotNull C7702OooO0oo oooO0oo) {
        C8255OooO0o0.OooOOO0(oooO0oo, "$this$null");
        StringBuilder sb = new StringBuilder();
        String str = this.a;
        String str2 = this.f4152b;
        String str3 = this.c;
        if (str != null) {
            sb.append("AppBundle/" + str + ';');
        }
        if (str2 != null) {
            sb.append("AppVersion/" + str2 + ';');
        }
        if (str3 != null) {
            sb.append("AppKey/" + str3 + ';');
        }
        String sb2 = sb.toString();
        StringBuilder OooO0oO = OooOOO0.OooO0oO(sb2, "StringBuilder().apply {\n…\") }\n        }.toString()");
        String str4 = this.d;
        String str5 = this.e;
        if (str4 != null) {
            OooO0oO.append("SdkVersion/" + str4 + ';');
        }
        if (str5 != null) {
            OooO0oO.append("Mediator/" + str5 + ';');
        }
        String sb3 = OooO0oO.toString();
        C8255OooO0o0.OooOO0o(sb3, "StringBuilder().apply {\n…\") }\n        }.toString()");
        StringBuilder sb4 = new StringBuilder("OS/Android;");
        String str6 = this.f;
        if (str6 != null) {
            sb4.append("osv/" + str6 + ';');
        }
        String sb5 = sb4.toString();
        C8255OooO0o0.OooOO0o(sb5, "StringBuilder().apply {\n…\") }\n        }.toString()");
        oooO0oo.DxDJysLV5r("X-Moloco-App-Info", sb2);
        oooO0oo.DxDJysLV5r("X-Moloco-Device-Info", sb5);
        oooO0oo.DxDJysLV5r("X-Moloco-SDK-Info", sb3);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((C7702OooO0oo) obj);
        return Unit.INSTANCE;
    }
}
