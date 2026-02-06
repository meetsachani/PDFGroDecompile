package com.applovin.impl;

import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.StringUtils;
import com.ironsource.cs;
import com.itextpdf.text.pdf.PdfBoolean;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C3038OoooO;

public class m6 implements SharedPreferences.OnSharedPreferenceChangeListener {
    private final k a;

    /* renamed from: b  reason: collision with root package name */
    private final SharedPreferences f3366b;
    private Integer c = a(n4.s.a());
    private Integer d = a(n4.t.a());
    private Integer e = h();
    private String f;
    private String g;
    private String h;
    private String i;
    private String j;

    public m6(k kVar) {
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(k.o());
        this.f3366b = defaultSharedPreferences;
        this.a = kVar;
        defaultSharedPreferences.registerOnSharedPreferenceChangeListener(this);
        this.f = (String) o4.a(n4.v, (Object) null, defaultSharedPreferences, false);
        this.g = (String) o4.a(n4.w, (Object) null, defaultSharedPreferences, false);
        this.h = (String) o4.a(n4.x, (Object) null, defaultSharedPreferences, false);
        this.i = (String) o4.a(n4.z, (Object) null, defaultSharedPreferences, false);
        this.j = (String) o4.a(n4.B, (Object) null, defaultSharedPreferences, false);
        b(this.g);
    }

    private Integer h() {
        String a2 = n4.u.a();
        if (this.f3366b.contains(a2)) {
            Integer num = (Integer) o4.a(a2, (Object) null, Integer.class, this.f3366b, false);
            if (num == null) {
                Long l = (Long) o4.a(a2, (Object) null, Long.class, this.f3366b, false);
                if (l == null) {
                    Boolean bool = (Boolean) o4.a(a2, (Object) null, Boolean.class, this.f3366b, false);
                    if (bool != null) {
                        return Integer.valueOf(bool.booleanValue() ? 1 : 0);
                    }
                    String str = (String) o4.a(a2, (Object) null, String.class, this.f3366b, false);
                    if (str != null) {
                        if ("1".equals(str) || "true".equals(str)) {
                            return 1;
                        }
                        if ("0".equals(str) || PdfBoolean.FALSE.equals(str)) {
                            return 0;
                        }
                        this.a.O();
                        if (o.a()) {
                            this.a.O().b("TcfManager", C2371HISPj7KHQ7.OooO00o("String value (", str, ") for ", a2, " is invalid - setting GDPR Applies to null"));
                        }
                        return null;
                    }
                } else if (l.longValue() == 1 || l.longValue() == 0) {
                    return Integer.valueOf(l.intValue());
                } else {
                    this.a.O();
                    if (o.a()) {
                        o O = this.a.O();
                        O.b("TcfManager", "Long value (" + l + ") for " + a2 + " is invalid - setting GDPR Applies to null");
                    }
                    return null;
                }
            } else if (num.intValue() == 1 || num.intValue() == 0) {
                return num;
            } else {
                this.a.O();
                if (o.a()) {
                    o O2 = this.a.O();
                    O2.b("TcfManager", "Integer value (" + num + ") for " + a2 + " is invalid - setting GDPR Applies to null");
                }
                return null;
            }
        }
        return null;
    }

    public Boolean a(int i2) {
        return p6.a(i2, this.g);
    }

    public boolean b() {
        return p6.a(this.g);
    }

    public String c() {
        return this.g;
    }

    public String d() {
        return k6.a(this.c);
    }

    public Integer e() {
        return this.c;
    }

    public Integer f() {
        return this.d;
    }

    public Integer g() {
        return this.e;
    }

    public String i() {
        return a("CMP Name", d()) + a("CMP SDK ID", this.c) + a("CMP SDK Version", this.d) + a(n4.u.a(), this.e) + a(n4.v.a(), this.f) + a(n4.w.a(), this.g);
    }

    public String j() {
        return this.f;
    }

    public String k() {
        return this.h;
    }

    public void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        if (str == null) {
            this.a.O();
            if (o.a()) {
                this.a.O().a("TcfManager", "SharedPreferences are cleared - setting all stored TC data to null");
            }
            a();
        } else if (str.equals(n4.s.a())) {
            this.c = a(str);
            this.a.O();
            if (o.a()) {
                o O = this.a.O();
                StringBuilder OooOOO0 = C2371HISPj7KHQ7.OooOOO0("SharedPreferences entry updated - key: ", str, ", value: ");
                OooOOO0.append(this.c);
                O.a("TcfManager", OooOOO0.toString());
            }
            this.a.R0();
        } else if (str.equals(n4.t.a())) {
            this.d = a(str);
            this.a.O();
            if (o.a()) {
                o O2 = this.a.O();
                StringBuilder OooOOO02 = C2371HISPj7KHQ7.OooOOO0("SharedPreferences entry updated - key: ", str, ", value: ");
                OooOOO02.append(this.d);
                O2.a("TcfManager", OooOOO02.toString());
            }
        } else if (str.equals(n4.u.a())) {
            this.e = h();
            this.a.O();
            if (o.a()) {
                o O3 = this.a.O();
                StringBuilder OooOOO03 = C2371HISPj7KHQ7.OooOOO0("SharedPreferences entry updated - key: ", str, ", value: ");
                OooOOO03.append(this.e);
                O3.a("TcfManager", OooOOO03.toString());
            }
        } else {
            Class<String> cls = String.class;
            if (str.equals(n4.v.a())) {
                this.f = (String) o4.a(str, (Object) null, (Class) cls, sharedPreferences);
                this.a.O();
                if (o.a()) {
                    o O4 = this.a.O();
                    StringBuilder OooOOO04 = C2371HISPj7KHQ7.OooOOO0("SharedPreferences entry updated - key: ", str, ", value: ");
                    OooOOO04.append(this.f);
                    O4.a("TcfManager", OooOOO04.toString());
                }
                this.a.R0();
            } else if (str.equals(n4.w.a())) {
                this.g = (String) o4.a(str, (Object) null, (Class) cls, sharedPreferences);
                this.a.O();
                if (o.a()) {
                    o O5 = this.a.O();
                    StringBuilder OooOOO05 = C2371HISPj7KHQ7.OooOOO0("SharedPreferences entry updated - key: ", str, ", value: ");
                    OooOOO05.append(this.g);
                    O5.a("TcfManager", OooOOO05.toString());
                }
                b(this.g);
            } else if (str.equals(n4.x.a())) {
                this.h = (String) o4.a(str, (Object) null, (Class) cls, sharedPreferences);
                this.a.O();
                if (o.a()) {
                    o O6 = this.a.O();
                    StringBuilder OooOOO06 = C2371HISPj7KHQ7.OooOOO0("SharedPreferences entry updated - key: ", str, ", value: ");
                    OooOOO06.append(this.h);
                    O6.a("TcfManager", OooOOO06.toString());
                }
            } else if (str.equals(n4.y.a())) {
                String str2 = (String) o4.a(str, (Object) null, (Class) cls, sharedPreferences);
                this.a.O();
                if (o.a()) {
                    this.a.O().a("TcfManager", OooOOO0.OooO0O0("SharedPreferences entry updated - key: ", str, ", value: ", str2));
                }
            } else if (str.equals(n4.z.a())) {
                this.i = (String) o4.a(str, (Object) null, (Class) cls, sharedPreferences);
                this.a.O();
                if (o.a()) {
                    o O7 = this.a.O();
                    StringBuilder OooOOO07 = C2371HISPj7KHQ7.OooOOO0("SharedPreferences entry updated - key: ", str, ", value: ");
                    OooOOO07.append(this.i);
                    O7.a("TcfManager", OooOOO07.toString());
                }
            } else if (str.equals(n4.A.a())) {
                String str3 = (String) o4.a(str, (Object) null, (Class) cls, sharedPreferences);
                this.a.O();
                if (o.a()) {
                    this.a.O().a("TcfManager", OooOOO0.OooO0O0("SharedPreferences entry updated - key: ", str, ", value: ", str3));
                }
            } else if (str.equals(n4.B.a())) {
                this.j = (String) o4.a(str, (Object) null, (Class) cls, sharedPreferences);
                this.a.O();
                if (o.a()) {
                    o O8 = this.a.O();
                    StringBuilder OooOOO08 = C2371HISPj7KHQ7.OooOOO0("SharedPreferences entry updated - key: ", str, ", value: ");
                    OooOOO08.append(this.j);
                    O8.a("TcfManager", OooOOO08.toString());
                }
            } else if (str.contains("IABTCF_PublisherRestrictions")) {
                String str4 = (String) o4.a(str, (Object) null, (Class) cls, sharedPreferences);
                this.a.O();
                if (o.a()) {
                    this.a.O().a("TcfManager", OooOOO0.OooO0O0("SharedPreferences entry updated - key: ", str, ", value: ", str4));
                }
            }
        }
    }

    private Integer a(String str) {
        if (this.f3366b.contains(str)) {
            Integer num = (Integer) o4.a(str, (Object) null, Integer.class, this.f3366b, false);
            if (num != null) {
                return num;
            }
            Long l = (Long) o4.a(str, (Object) null, Long.class, this.f3366b, false);
            if (l != null && l.longValue() >= -2147483648L && l.longValue() <= 2147483647L) {
                return Integer.valueOf(l.intValue());
            }
            String str2 = (String) o4.a(str, (Object) null, String.class, this.f3366b, false);
            if (str2 != null) {
                if (StringUtils.isNumeric(str2)) {
                    return Integer.valueOf(Integer.parseInt(str2));
                }
                this.a.O();
                if (o.a()) {
                    this.a.O().b("TcfManager", C2371HISPj7KHQ7.OooO00o("String value (", str2, ") for ", str, " is not numeric - storing value as null"));
                }
            }
        }
        return null;
    }

    public Boolean b(int i2) {
        String str = this.i;
        if (str == null) {
            return null;
        }
        return Boolean.valueOf(p6.a(str, i2 - 1));
    }

    public Boolean c(int i2) {
        String str = this.j;
        if (str == null) {
            return null;
        }
        return Boolean.valueOf(p6.a(str, i2 - 1));
    }

    public Boolean d(int i2) {
        String str = this.h;
        if (str == null) {
            return null;
        }
        return Boolean.valueOf(p6.a(str, i2 - 1));
    }

    private void b(String str) {
        this.a.O();
        if (o.a()) {
            C3038OoooO.OooOOO0("Attempting to update consent from Additional Consent string: ", str, this.a.O(), "TcfManager");
        }
        Boolean a2 = p6.a((int) cs.c.e, str);
        if (a2 != null) {
            if (a2.booleanValue()) {
                this.a.O();
                if (o.a()) {
                    this.a.O().a("TcfManager", "Found AppLovin ID in the list of consented ATP IDs - setting user consent to true");
                }
                l0.b(true, k.o());
            } else {
                this.a.O();
                if (o.a()) {
                    this.a.O().a("TcfManager", "Could not find AppLovin ID in the list of consented ATP IDs - setting user consent to false");
                }
                l0.b(false, k.o());
            }
            this.a.R0();
            return;
        }
        this.a.O();
        if (o.a()) {
            this.a.O().a("TcfManager", "AC string is not valid or AppLovin was not listed on the CMP flow - no consent update");
        }
    }

    private void a() {
        this.c = null;
        this.e = null;
        this.f = null;
        this.g = null;
        this.h = null;
    }

    private String a(String str, Object obj) {
        StringBuilder OooOOO0 = C2371HISPj7KHQ7.OooOOO0("\n", str, " - ");
        OooOOO0.append(obj != null ? obj.toString() : "No value set");
        return OooOOO0.toString();
    }
}
