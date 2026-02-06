package com.ironsource.sdk.controller;

import com.ironsource.mh;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface m {

    public static final class a implements m {
        @NotNull
        private final String a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        private final String f5163b;
        @Nullable
        private final String c;
        @Nullable
        private final String d;

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public a(@NotNull String str) {
            this(str, (String) null, (String) null, (String) null, 14, (C8263OyIbF7L6XB) null);
            C8255OooO0o0.OooOOO0(str, "funToCall");
        }

        @NotNull
        public String a() {
            StringBuilder sb = new StringBuilder();
            sb.append("SSA_CORE.SDKController.runFunction('" + this.a);
            String str = this.f5163b;
            if (!(str == null || str.length() == 0)) {
                sb.append("?parameters=" + this.f5163b);
            }
            String str2 = this.c;
            if (!(str2 == null || str2.length() == 0)) {
                sb.append("','" + this.c);
            }
            String str3 = this.d;
            if (!(str3 == null || str3.length() == 0)) {
                sb.append("','" + this.d);
            }
            sb.append("');");
            String sb2 = sb.toString();
            C8255OooO0o0.OooOO0o(sb2, "StringBuilder().apply(builderAction).toString()");
            return sb2;
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public a(@NotNull String str, @Nullable String str2) {
            this(str, str2, (String) null, (String) null, 12, (C8263OyIbF7L6XB) null);
            C8255OooO0o0.OooOOO0(str, "funToCall");
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public a(@NotNull String str, @Nullable String str2, @Nullable String str3) {
            this(str, str2, str3, (String) null, 8, (C8263OyIbF7L6XB) null);
            C8255OooO0o0.OooOOO0(str, "funToCall");
        }

        public a(@NotNull String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
            C8255OooO0o0.OooOOO0(str, "funToCall");
            this.a = str;
            this.f5163b = str2;
            this.c = str3;
            this.d = str4;
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ a(String str, String str2, String str3, String str4, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
            this(str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4);
        }
    }

    public static final class b implements m {
        private int a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private String f5164b;

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public b(@NotNull m mVar, int i) {
            this(mVar.a(), i);
            C8255OooO0o0.OooOOO0(mVar, "jsMethod");
        }

        @NotNull
        public String a() {
            String OooO0Oo = OooOOO0.OooO0Oo(new StringBuilder("try{"), this.f5164b, "}catch(e){", (this.a != mh.d.MODE_0.a() && (this.a < mh.d.MODE_1.a() || this.a > mh.d.MODE_3.a())) ? "empty" : "console.log(\"JS exception: \" + JSON.stringify(e));", "}");
            C8255OooO0o0.OooOO0o(OooO0Oo, "StringBuilder()\n        …}\")\n          .toString()");
            return OooO0Oo;
        }

        public b(@NotNull String str, int i) {
            C8255OooO0o0.OooOOO0(str, "script");
            this.f5164b = str;
            this.a = i;
        }
    }

    @NotNull
    String a();
}
