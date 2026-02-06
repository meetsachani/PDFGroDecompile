package com.inmobi.media;

import com.ironsource.d9;
import com.ironsource.dc;
import com.ironsource.ko;
import com.mbridge.msdk.foundation.download.Command;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import oOOO0O0O.oO0oOo00.OooOO0;
import org.json.JSONObject;

/* renamed from: com.inmobi.media.l9  reason: case insensitive filesystem */
public class C5904l9 {
    public final String a;

    /* renamed from: b  reason: collision with root package name */
    public final String f4527b;
    public final Kc c;
    public boolean d;
    public final C5810f5 e;
    public final String f;
    public final boolean g;
    public final String h;
    public final HashMap i;
    public final HashMap j;
    public final HashMap k;
    public JSONObject l;
    public String m;
    public C5919m9 n;
    public boolean o;
    public int p;
    public int q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public C5906lb w;
    public boolean x;

    public C5904l9(String str, String str2, Kc kc, boolean z, C5810f5 f5Var, String str3, boolean z2) {
        C8255OooO0o0.OooOOO0(str, "requestType");
        C8255OooO0o0.OooOOO0(str3, "requestContentType");
        this.a = str;
        this.f4527b = str2;
        this.c = kc;
        this.d = z;
        this.e = f5Var;
        this.f = str3;
        this.g = z2;
        this.h = "l9";
        this.i = new HashMap();
        this.m = Kb.b();
        this.p = 60000;
        this.q = 60000;
        this.r = true;
        this.t = true;
        this.u = true;
        this.v = true;
        this.x = true;
        if (ko.a.equals(str)) {
            this.j = new HashMap();
        } else if (ko.f4878b.equals(str)) {
            this.k = new HashMap();
            this.l = new JSONObject();
        }
    }

    public final void a(Function1 function1) {
        C8255OooO0o0.OooOOO0(function1, "onResponse");
        C5810f5 f5Var = this.e;
        if (f5Var != null) {
            String str = this.h;
            StringBuilder a2 = C5871j6.a(str, "TAG", "executeAsync: ");
            a2.append(this.f4527b);
            ((C5825g5) f5Var).a(str, a2.toString());
        }
        e();
        if (!this.d) {
            C5810f5 f5Var2 = this.e;
            if (f5Var2 != null) {
                String str2 = this.h;
                C8255OooO0o0.OooOO0o(str2, "TAG");
                ((C5825g5) f5Var2).c(str2, "Dropping REQUEST FOR GDPR");
            }
            C5919m9 m9Var = new C5919m9();
            m9Var.c = new C5859i9(C5764c4.j, "Network Request dropped as current request is not GDPR compliant.");
            function1.invoke(m9Var);
            return;
        }
        C5921mb a3 = a();
        a3.l = new C5889k9(this, function1);
        C5951ob.a.add(a3);
        C5951ob.a(a3, 0);
    }

    public final C5919m9 b() {
        C5981qb a2;
        C5859i9 i9Var;
        C5810f5 f5Var = this.e;
        if (f5Var != null) {
            String str = this.h;
            StringBuilder a3 = C5871j6.a(str, "TAG", "Executing network request to URL: ");
            a3.append(this.f4527b);
            ((C5825g5) f5Var).c(str, a3.toString());
        }
        e();
        if (!this.d) {
            C5810f5 f5Var2 = this.e;
            if (f5Var2 != null) {
                String str2 = this.h;
                C8255OooO0o0.OooOO0o(str2, "TAG");
                ((C5825g5) f5Var2).c(str2, "Dropping REQUEST FOR GDPR");
            }
            C5919m9 m9Var = new C5919m9();
            m9Var.c = new C5859i9(C5764c4.j, "Network Request dropped as current request is not GDPR compliant.");
            return m9Var;
        }
        C5859i9 i9Var2 = null;
        if (this.n != null) {
            C5810f5 f5Var3 = this.e;
            if (f5Var3 != null) {
                String str3 = this.h;
                StringBuilder a4 = C5871j6.a(str3, "TAG", "response has been failed before execute - ");
                C5919m9 m9Var2 = this.n;
                if (m9Var2 != null) {
                    i9Var2 = m9Var2.c;
                }
                a4.append(i9Var2);
                ((C5825g5) f5Var3).c(str3, a4.toString());
            }
            C5919m9 m9Var3 = this.n;
            C8255OooO0o0.OooOO0(m9Var3);
            return m9Var3;
        }
        C5921mb a5 = a();
        C5810f5 f5Var4 = this.e;
        if (f5Var4 != null) {
            String str4 = this.h;
            StringBuilder a6 = C5871j6.a(str4, "TAG", "Making network request to: ");
            a6.append(a5.a);
            ((C5825g5) f5Var4).c(str4, a6.toString());
        }
        C8255OooO0o0.OooOOO0(a5, "request");
        do {
            a2 = C5844h9.a(a5, (Function2) null);
            i9Var = a2.a;
        } while ((i9Var != null ? i9Var.a : null) == C5764c4.m);
        C5919m9 m9Var4 = new C5919m9();
        byte[] bArr = a2.c;
        if (bArr != null) {
            if (bArr.length == 0) {
                m9Var4.f4534b = new byte[0];
            } else {
                byte[] bArr2 = new byte[bArr.length];
                m9Var4.f4534b = bArr2;
                System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            }
        }
        m9Var4.e = a2.f4559b;
        m9Var4.d = a2.e;
        m9Var4.c = a2.a;
        return m9Var4;
    }

    public final String c() {
        String str = this.f;
        if (C8255OooO0o0.OooO0o(str, dc.L)) {
            return String.valueOf(this.l);
        }
        if (!C8255OooO0o0.OooO0o(str, "application/x-www-form-urlencoded")) {
            return "";
        }
        boolean z = C5964p9.a;
        C5964p9.a(this.k);
        return C5964p9.a(d9.i.c, (Map) this.k);
    }

    public final String d() {
        String str = this.f4527b;
        HashMap hashMap = this.j;
        if (hashMap != null) {
            C5964p9.a(hashMap);
            String a2 = C5964p9.a(d9.i.c, (Map) this.j);
            C5810f5 f5Var = this.e;
            if (f5Var != null) {
                String str2 = this.h;
                ((C5825g5) f5Var).c(str2, C5886k6.a(str2, "TAG", "Get params: ", a2));
            }
            int length = a2.length() - 1;
            int i2 = 0;
            boolean z = false;
            while (i2 <= length) {
                boolean z2 = C8255OooO0o0.OooOOo(a2.charAt(!z ? i2 : length), 32) <= 0;
                if (!z) {
                    if (!z2) {
                        z = true;
                    } else {
                        i2++;
                    }
                } else if (!z2) {
                    break;
                } else {
                    length--;
                }
            }
            if (a2.subSequence(i2, length + 1).toString().length() > 0) {
                if (str != null && !OooOO0.o0Oo0oo(str, "?", false)) {
                    str = str.concat("?");
                }
                if (str != null && !C8337OooOOo0.o00O0O(str, d9.i.c, false) && !C8337OooOOo0.o00O0O(str, "?", false)) {
                    str = str.concat(d9.i.c);
                }
                str = C2371HISPj7KHQ7.OyIbF7L6XB(str, a2);
            }
        }
        C8255OooO0o0.OooOO0(str);
        return str;
    }

    public final void e() {
        f();
        this.i.put(Command.HTTP_HEADER_USER_AGENT, Kb.k());
        if (ko.f4878b.equals(this.a)) {
            this.i.put(dc.K, this.f);
            if (this.g) {
                this.i.put("Content-Encoding", "gzip");
            } else {
                this.i.put("Content-Length", String.valueOf(c().length()));
            }
        }
    }

    public void f() {
        HashMap hashMap;
        JSONObject c2;
        HashMap hashMap2;
        C6015t4 t4Var = C6015t4.a;
        t4Var.j();
        this.d = t4Var.a(this.d);
        if (ko.a.equals(this.a)) {
            HashMap hashMap3 = this.j;
            if (this.t) {
                if (hashMap3 != null) {
                    hashMap3.putAll(C5761c1.e);
                }
                if (hashMap3 != null) {
                    hashMap3.putAll(E3.a.a(this.o));
                }
                if (hashMap3 != null) {
                    hashMap3.putAll(G4.a());
                }
            }
            HashMap hashMap4 = this.j;
            if (this.u) {
                a(hashMap4);
            }
        } else if (ko.f4878b.equals(this.a)) {
            HashMap hashMap5 = this.k;
            if (this.t) {
                if (hashMap5 != null) {
                    hashMap5.putAll(C5761c1.e);
                }
                if (hashMap5 != null) {
                    hashMap5.putAll(E3.a.a(this.o));
                }
                if (hashMap5 != null) {
                    hashMap5.putAll(G4.a());
                }
            }
            HashMap hashMap6 = this.k;
            if (this.u) {
                a(hashMap6);
            }
        }
        if (this.v && (c2 = C6015t4.c()) != null) {
            if (ko.a.equals(this.a)) {
                HashMap hashMap7 = this.j;
                if (hashMap7 != null) {
                    String jSONObject = c2.toString();
                    C8255OooO0o0.OooOO0o(jSONObject, "toString(...)");
                    String str = (String) hashMap7.put("consentObject", jSONObject);
                }
            } else if (ko.f4878b.equals(this.a) && (hashMap2 = this.k) != null) {
                String jSONObject2 = c2.toString();
                C8255OooO0o0.OooOO0o(jSONObject2, "toString(...)");
                String str2 = (String) hashMap2.put("consentObject", jSONObject2);
            }
        }
        if (!this.x) {
            return;
        }
        if (ko.a.equals(this.a)) {
            HashMap hashMap8 = this.j;
            if (hashMap8 != null) {
                String str3 = (String) hashMap8.put("u-appsecure", String.valueOf(C5761c1.f));
            }
        } else if (ko.f4878b.equals(this.a) && (hashMap = this.k) != null) {
            String str4 = (String) hashMap.put("u-appsecure", String.valueOf(C5761c1.f));
        }
    }

    public final C5921mb a() {
        C5876jb jbVar;
        String str = this.a;
        C8255OooO0o0.OooOOO0(str, "type");
        if (str.equals(ko.a)) {
            jbVar = C5876jb.GET;
        } else if (str.equals(ko.f4878b)) {
            jbVar = C5876jb.POST;
        } else {
            jbVar = C5876jb.GET;
        }
        String str2 = this.f4527b;
        C8255OooO0o0.OooOO0(str2);
        C8255OooO0o0.OooOOO0(jbVar, "method");
        C5861ib ibVar = new C5861ib(str2, jbVar);
        boolean z = C5964p9.a;
        C5964p9.a(this.i);
        HashMap hashMap = this.i;
        C8255OooO0o0.OooOOO0(hashMap, "header");
        ibVar.c = hashMap;
        ibVar.h = Integer.valueOf(this.p);
        ibVar.i = Integer.valueOf(this.q);
        ibVar.f = Boolean.valueOf(this.r);
        ibVar.j = Boolean.valueOf(this.s);
        C5906lb lbVar = this.w;
        if (lbVar != null) {
            ibVar.g = lbVar;
        }
        int ordinal = jbVar.ordinal();
        if (ordinal == 0) {
            HashMap hashMap2 = this.j;
            if (hashMap2 != null) {
                C5810f5 f5Var = this.e;
                if (f5Var != null) {
                    String str3 = this.h;
                    C8255OooO0o0.OooOO0o(str3, "TAG");
                    ((C5825g5) f5Var).c(str3, "getParams " + hashMap2);
                }
                ibVar.d = hashMap2;
            }
        } else if (ordinal == 1) {
            String c2 = c();
            C5810f5 f5Var2 = this.e;
            if (f5Var2 != null) {
                String str4 = this.h;
                ((C5825g5) f5Var2).c(str4, C5886k6.a(str4, "TAG", "httpPostBody ", c2));
            }
            C8255OooO0o0.OooOOO0(c2, "postBody");
            ibVar.e = c2;
        }
        return new C5921mb(ibVar);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5904l9(String str, String str2, Kc kc, boolean z, C5810f5 f5Var, String str3, int i2) {
        this(str, str2, kc, (i2 & 8) != 0 ? false : z, f5Var, (i2 & 32) != 0 ? "application/x-www-form-urlencoded" : str3, false);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public C5904l9(String str, C5810f5 f5Var) {
        this(ko.a, str, (Kc) null, false, f5Var, "application/x-www-form-urlencoded", 64);
        C8255OooO0o0.OooOOO0(str, "url");
        this.v = false;
    }

    public final void a(HashMap hashMap) {
        T0 b2;
        String a2;
        Kc kc = this.c;
        if (kc != null && hashMap != null) {
            HashMap hashMap2 = new HashMap();
            HashMap hashMap3 = new HashMap();
            try {
                if (!(!kc.a.a() || (b2 = Jc.a.b()) == null || (a2 = b2.a()) == null)) {
                    hashMap3.put("GPID", a2);
                }
            } catch (Exception unused) {
            }
            String jSONObject = new JSONObject(hashMap3).toString();
            C8255OooO0o0.OooOO0o(jSONObject, "toString(...)");
            hashMap2.put("u-id-map", jSONObject);
            hashMap.putAll(hashMap2);
        }
    }
}
