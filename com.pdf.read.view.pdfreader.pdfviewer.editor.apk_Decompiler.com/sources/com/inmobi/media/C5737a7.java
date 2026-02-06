package com.inmobi.media;

import android.content.Context;
import java.io.UnsupportedEncodingException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import oOOO0O0O.o0oo0OOO.C6573cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.eyd3OXAZgV;

/* renamed from: com.inmobi.media.a7  reason: case insensitive filesystem */
public final class C5737a7 {
    public final String a;

    /* renamed from: b  reason: collision with root package name */
    public final int f4457b;
    public final int c;
    public final long d;
    public final C5810f5 e;
    public final String f = "a7";
    public C5904l9 g;

    public C5737a7(String str, int i, int i2, long j, C5810f5 f5Var) {
        this.a = str;
        this.f4457b = i;
        this.c = i2;
        this.d = j;
        this.e = f5Var;
    }

    public final void a() {
        String str = this.a;
        if (str == null) {
            C5810f5 f5Var = this.e;
            if (f5Var != null) {
                String str2 = this.f;
                C8255OooO0o0.OooOO0o(str2, "TAG");
                ((C5825g5) f5Var).b(str2, "MRAID Js Url provided is invalid.");
                return;
            }
            return;
        }
        C5904l9 l9Var = new C5904l9(str, this.e);
        l9Var.t = false;
        l9Var.u = false;
        l9Var.x = false;
        this.g = l9Var;
        ((ScheduledThreadPoolExecutor) C5914m4.f4532b.getValue()).submit(new C6573cWbN6pumKk(this, 5));
    }

    public static final void a(C5737a7 a7Var) {
        byte[] bArr;
        C8255OooO0o0.OooOOO0(a7Var, "this$0");
        C5904l9 l9Var = a7Var.g;
        Context d2 = Kb.d();
        if (d2 != null) {
            if ((System.currentTimeMillis() / ((long) 1000)) - new U9(d2, "mraid_js_store").b() > a7Var.d && l9Var != null) {
                int i = 0;
                while (i <= a7Var.f4457b) {
                    C5810f5 f5Var = a7Var.e;
                    if (f5Var != null) {
                        String str = a7Var.f;
                        C8255OooO0o0.OooOO0o(str, "TAG");
                        ((C5825g5) f5Var).a(str, "Attempting to get MRAID Js.");
                    }
                    C5919m9 b2 = l9Var.b();
                    Context d3 = Kb.d();
                    if (b2.b()) {
                        C5810f5 f5Var2 = a7Var.e;
                        if (f5Var2 != null) {
                            String str2 = a7Var.f;
                            C8255OooO0o0.OooOO0o(str2, "TAG");
                            ((C5825g5) f5Var2).b(str2, "Getting MRAID Js from server failed.");
                        }
                        i++;
                        if (i <= a7Var.f4457b) {
                            try {
                                Thread.sleep((long) (a7Var.c * 1000));
                            } catch (InterruptedException e2) {
                                C5810f5 f5Var3 = a7Var.e;
                                if (f5Var3 != null) {
                                    String str3 = a7Var.f;
                                    C8255OooO0o0.OooOO0o(str3, "TAG");
                                    ((C5825g5) f5Var3).a(str3, "MRAID Js client interrupted while sleeping.", e2);
                                }
                            }
                        } else {
                            return;
                        }
                    } else if (d3 != null) {
                        U9 u9 = new U9(d3, "mraid_js_store");
                        Map map = b2.e;
                        String str4 = null;
                        List list = map != null ? (List) map.get("Content-Encoding") : null;
                        if (C8255OooO0o0.OooO0o(list != null ? (String) list.get(0) : null, "gzip")) {
                            C5810f5 f5Var4 = a7Var.e;
                            if (f5Var4 != null) {
                                String str5 = a7Var.f;
                                C8255OooO0o0.OooOO0o(str5, "TAG");
                                ((C5825g5) f5Var4).a(str5, "Response is GZIP-compressed, uncompressing it");
                            }
                            boolean z = C5964p9.a;
                            byte[] bArr2 = b2.f4534b;
                            if (bArr2 == null || bArr2.length == 0) {
                                bArr = new byte[0];
                            } else {
                                bArr = new byte[bArr2.length];
                                C8255OooO0o0.OooOO0(bArr2);
                                System.arraycopy(bArr2, 0, bArr, 0, bArr2.length);
                            }
                            byte[] a2 = C5964p9.a(bArr);
                            if (a2 != null) {
                                try {
                                    String str6 = new String(a2, eyd3OXAZgV.HISPj7KHQ7);
                                    C5810f5 f5Var5 = a7Var.e;
                                    if (f5Var5 != null) {
                                        String str7 = a7Var.f;
                                        C8255OooO0o0.OooOO0o(str7, "TAG");
                                        ((C5825g5) f5Var5).a(str7, "Getting MRAID Js from server succeeded.");
                                    }
                                    str4 = str6;
                                } catch (UnsupportedEncodingException e3) {
                                    C5810f5 f5Var6 = a7Var.e;
                                    if (f5Var6 != null) {
                                        String str8 = a7Var.f;
                                        StringBuilder a3 = C5871j6.a(str8, "TAG", "Failed to get MRAID JS \n");
                                        a3.append(e3.getMessage());
                                        ((C5825g5) f5Var6).b(str8, a3.toString());
                                    }
                                }
                            }
                        } else {
                            C5810f5 f5Var7 = a7Var.e;
                            if (f5Var7 != null) {
                                String str9 = a7Var.f;
                                C8255OooO0o0.OooOO0o(str9, "TAG");
                                ((C5825g5) f5Var7).a(str9, "Getting MRAID Js from server succeeded.");
                            }
                            str4 = b2.a();
                        }
                        if (str4 != null) {
                            u9.b("mraid_js_string", str4);
                            return;
                        }
                        return;
                    }
                }
            }
        }
    }
}
