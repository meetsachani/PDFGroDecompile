package com.applovin.impl.sdk.network;

import com.applovin.impl.i4;
import com.applovin.impl.l4;
import com.applovin.impl.sdk.k;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import org.json.JSONObject;

public class a {
    private String a;

    /* renamed from: b  reason: collision with root package name */
    private String f3519b;
    private Map c;
    private Map d;
    private final JSONObject e;
    private String f;
    private final Object g;
    private final int h;
    private int i;
    private final int j;
    private final int k;
    private final boolean l;
    private final boolean m;
    private final boolean n;
    private final boolean o;
    private final i4.a p;
    private final boolean q;
    private final boolean r;

    /* renamed from: com.applovin.impl.sdk.network.a$a  reason: collision with other inner class name */
    public static class C0020a {
        String a;

        /* renamed from: b  reason: collision with root package name */
        String f3520b;
        String c;
        Map d;
        Map e;
        JSONObject f;
        Object g;
        int h = 1;
        int i;
        int j;
        boolean k;
        boolean l;
        boolean m;
        boolean n;
        boolean o;
        boolean p;
        i4.a q;

        public C0020a(k kVar) {
            this.i = ((Integer) kVar.a(l4.L2)).intValue();
            this.j = ((Integer) kVar.a(l4.K2)).intValue();
            this.l = true;
            this.m = ((Boolean) kVar.a(l4.h3)).booleanValue();
            this.n = ((Boolean) kVar.a(l4.L4)).booleanValue();
            this.q = i4.a.a(((Integer) kVar.a(l4.M4)).intValue());
            this.p = ((Boolean) kVar.a(l4.k5)).booleanValue();
            this.d = new HashMap();
        }

        public C0020a a(Map map) {
            this.e = map;
            return this;
        }

        public C0020a b(String str) {
            this.f3520b = str;
            return this;
        }

        public C0020a c(String str) {
            this.a = str;
            return this;
        }

        public C0020a d(boolean z) {
            this.l = z;
            return this;
        }

        public C0020a e(boolean z) {
            this.m = z;
            return this;
        }

        public C0020a f(boolean z) {
            this.o = z;
            return this;
        }

        public C0020a a(JSONObject jSONObject) {
            this.f = jSONObject;
            return this;
        }

        public C0020a b(Map map) {
            this.d = map;
            return this;
        }

        public C0020a c(int i2) {
            this.i = i2;
            return this;
        }

        public C0020a a(String str) {
            this.c = str;
            return this;
        }

        public C0020a b(int i2) {
            this.j = i2;
            return this;
        }

        public C0020a c(boolean z) {
            this.k = z;
            return this;
        }

        public C0020a a(Object obj) {
            this.g = obj;
            return this;
        }

        public C0020a b(boolean z) {
            this.p = z;
            return this;
        }

        public C0020a a(int i2) {
            this.h = i2;
            return this;
        }

        public C0020a a(boolean z) {
            this.n = z;
            return this;
        }

        public C0020a a(i4.a aVar) {
            this.q = aVar;
            return this;
        }

        public a a() {
            return new a(this);
        }
    }

    public a(C0020a aVar) {
        this.a = aVar.f3520b;
        this.f3519b = aVar.a;
        this.c = aVar.d;
        this.d = aVar.e;
        this.e = aVar.f;
        this.f = aVar.c;
        this.g = aVar.g;
        int i2 = aVar.h;
        this.h = i2;
        this.i = i2;
        this.j = aVar.i;
        this.k = aVar.j;
        this.l = aVar.k;
        this.m = aVar.l;
        this.n = aVar.m;
        this.o = aVar.n;
        this.p = aVar.q;
        this.q = aVar.o;
        this.r = aVar.p;
    }

    public void a(String str) {
        this.a = str;
    }

    public void b(String str) {
        this.f3519b = str;
    }

    public int c() {
        return this.h - this.i;
    }

    public Object d() {
        return this.g;
    }

    public i4.a e() {
        return this.p;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        String str = this.a;
        if (str == null ? aVar.a != null : !str.equals(aVar.a)) {
            return false;
        }
        Map map = this.c;
        if (map == null ? aVar.c != null : !map.equals(aVar.c)) {
            return false;
        }
        Map map2 = this.d;
        if (map2 == null ? aVar.d != null : !map2.equals(aVar.d)) {
            return false;
        }
        String str2 = this.f;
        if (str2 == null ? aVar.f != null : !str2.equals(aVar.f)) {
            return false;
        }
        String str3 = this.f3519b;
        if (str3 == null ? aVar.f3519b != null : !str3.equals(aVar.f3519b)) {
            return false;
        }
        JSONObject jSONObject = this.e;
        if (jSONObject == null ? aVar.e != null : !jSONObject.equals(aVar.e)) {
            return false;
        }
        Object obj2 = this.g;
        if (obj2 == null ? aVar.g == null : obj2.equals(aVar.g)) {
            return this.h == aVar.h && this.i == aVar.i && this.j == aVar.j && this.k == aVar.k && this.l == aVar.l && this.m == aVar.m && this.n == aVar.n && this.o == aVar.o && this.p == aVar.p && this.q == aVar.q && this.r == aVar.r;
        }
        return false;
    }

    public String f() {
        return this.a;
    }

    public Map g() {
        return this.d;
    }

    public String h() {
        return this.f3519b;
    }

    public int hashCode() {
        int hashCode = super.hashCode() * 31;
        String str = this.a;
        int i2 = 0;
        int hashCode2 = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f;
        int hashCode3 = (hashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f3519b;
        int hashCode4 = (hashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        Object obj = this.g;
        if (obj != null) {
            i2 = obj.hashCode();
        }
        int b2 = ((((this.p.b() + ((((((((((((((((((hashCode4 + i2) * 31) + this.h) * 31) + this.i) * 31) + this.j) * 31) + this.k) * 31) + (this.l ? 1 : 0)) * 31) + (this.m ? 1 : 0)) * 31) + (this.n ? 1 : 0)) * 31) + (this.o ? 1 : 0)) * 31)) * 31) + (this.q ? 1 : 0)) * 31) + (this.r ? 1 : 0);
        Map map = this.c;
        if (map != null) {
            b2 = (b2 * 31) + map.hashCode();
        }
        Map map2 = this.d;
        if (map2 != null) {
            b2 = (b2 * 31) + map2.hashCode();
        }
        JSONObject jSONObject = this.e;
        if (jSONObject == null) {
            return b2;
        }
        char[] charArray = jSONObject.toString().toCharArray();
        Arrays.sort(charArray);
        return (b2 * 31) + new String(charArray).hashCode();
    }

    public Map i() {
        return this.c;
    }

    public int j() {
        return this.i;
    }

    public int k() {
        return this.k;
    }

    public int l() {
        return this.j;
    }

    public boolean m() {
        return this.o;
    }

    public boolean n() {
        return this.l;
    }

    public boolean o() {
        return this.r;
    }

    public boolean p() {
        return this.m;
    }

    public boolean q() {
        return this.n;
    }

    public boolean r() {
        return this.q;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("HttpRequest {endpoint=");
        sb.append(this.a);
        sb.append(", backupEndpoint=");
        sb.append(this.f);
        sb.append(", httpMethod=");
        sb.append(this.f3519b);
        sb.append(", httpHeaders=");
        sb.append(this.d);
        sb.append(", body=");
        sb.append(this.e);
        sb.append(", emptyResponse=");
        sb.append(this.g);
        sb.append(", initialRetryAttempts=");
        sb.append(this.h);
        sb.append(", retryAttemptsLeft=");
        sb.append(this.i);
        sb.append(", timeoutMillis=");
        sb.append(this.j);
        sb.append(", retryDelayMillis=");
        sb.append(this.k);
        sb.append(", exponentialRetries=");
        sb.append(this.l);
        sb.append(", retryOnAllErrors=");
        sb.append(this.m);
        sb.append(", retryOnNoConnection=");
        sb.append(this.n);
        sb.append(", encodingEnabled=");
        sb.append(this.o);
        sb.append(", encodingType=");
        sb.append(this.p);
        sb.append(", trackConnectionSpeed=");
        sb.append(this.q);
        sb.append(", gzipBodyEncoding=");
        return C2371HISPj7KHQ7.OooO0oo(sb, this.r, '}');
    }

    public String a() {
        return this.f;
    }

    public JSONObject b() {
        return this.e;
    }

    public void a(int i2) {
        this.i = i2;
    }

    public static C0020a a(k kVar) {
        return new C0020a(kVar);
    }
}
