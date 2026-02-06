package com.applovin.impl;

import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinAdLoadListener;
import org.json.JSONObject;

public abstract class v5 extends w4 {
    private final AppLovinAdLoadListener g;
    private final a h;

    public static final class a extends f7 {
        public a(JSONObject jSONObject, JSONObject jSONObject2, k kVar) {
            super(jSONObject, jSONObject2, kVar);
        }

        public void a(c8 c8Var) {
            if (c8Var != null) {
                this.f3309b.add(c8Var);
                return;
            }
            throw new IllegalArgumentException("No aggregated vast response specified");
        }
    }

    public static final class b extends v5 {
        private final String i;

        public b(String str, f7 f7Var, AppLovinAdLoadListener appLovinAdLoadListener, k kVar) {
            super(f7Var, appLovinAdLoadListener, kVar);
            this.i = str;
        }

        public void run() {
            c8 b2 = b(this.i);
            if (b2 != null) {
                a(b2);
                return;
            }
            if (o.a()) {
                o oVar = this.c;
                String str = this.f3570b;
                oVar.b(str, "Unable to process XML: " + this.i);
            }
            c(this.i);
            a(g7.XML_PARSING);
        }
    }

    public static final class c extends v5 {
        private final JSONObject i;

        public c(f7 f7Var, AppLovinAdLoadListener appLovinAdLoadListener, k kVar) {
            super(f7Var, appLovinAdLoadListener, kVar);
            this.i = f7Var.b();
        }

        public void run() {
            if (o.a()) {
                this.c.a(this.f3570b, "Processing SDK JSON response...");
            }
            String string = JsonUtils.getString(this.i, "xml", (String) null);
            if (!StringUtils.isValidString(string)) {
                if (o.a()) {
                    this.c.b(this.f3570b, "No VAST response received.");
                }
                a(g7.NO_WRAPPER_RESPONSE);
            } else if (string.length() < ((Integer) this.a.a(l4.q4)).intValue()) {
                c8 b2 = b(string);
                if (b2 != null) {
                    a(b2);
                    return;
                }
                if (o.a()) {
                    this.c.b(this.f3570b, "Unable to process XML: ".concat(string));
                }
                c(string);
                a(g7.XML_PARSING);
            } else {
                if (o.a()) {
                    this.c.b(this.f3570b, "VAST response is over max length");
                }
                a(g7.XML_PARSING);
            }
        }
    }

    public static final class d extends v5 {
        private final c8 i;

        public d(c8 c8Var, f7 f7Var, AppLovinAdLoadListener appLovinAdLoadListener, k kVar) {
            super(f7Var, appLovinAdLoadListener, kVar);
            if (c8Var == null) {
                throw new IllegalArgumentException("No response specified.");
            } else if (f7Var == null) {
                throw new IllegalArgumentException("No context specified.");
            } else if (appLovinAdLoadListener != null) {
                this.i = c8Var;
            } else {
                throw new IllegalArgumentException("No callback specified.");
            }
        }

        public void run() {
            if (o.a()) {
                this.c.a(this.f3570b, "Processing VAST Wrapper response...");
            }
            a(this.i);
        }
    }

    public v5(f7 f7Var, AppLovinAdLoadListener appLovinAdLoadListener, k kVar) {
        super("TaskProcessVastResponse", kVar);
        if (f7Var != null) {
            this.g = appLovinAdLoadListener;
            this.h = (a) f7Var;
            return;
        }
        throw new IllegalArgumentException("No context specified.");
    }

    public static v5 a(JSONObject jSONObject, JSONObject jSONObject2, AppLovinAdLoadListener appLovinAdLoadListener, k kVar) {
        return new c(new a(jSONObject, jSONObject2, kVar), appLovinAdLoadListener, kVar);
    }

    public c8 b(String str) {
        try {
            return d8.a(str, this.a);
        } catch (Throwable th) {
            if (o.a()) {
                this.c.a(this.f3570b, "Failed to process VAST response", th);
            }
            a(g7.XML_PARSING);
            this.a.E().a(this.f3570b, th);
            return null;
        }
    }

    public void c(String str) {
        if (str != null) {
            for (String str2 : StringUtils.getRegexMatches(StringUtils.match(str, (String) this.a.a(l4.J4)), 1)) {
                c8 b2 = b("<VAST>" + str2 + "</VAST>");
                if (b2 != null) {
                    this.h.a(b2);
                }
            }
        }
    }

    public static v5 a(String str, JSONObject jSONObject, JSONObject jSONObject2, AppLovinAdLoadListener appLovinAdLoadListener, k kVar) {
        return new b(str, new a(jSONObject, jSONObject2, kVar), appLovinAdLoadListener, kVar);
    }

    public static v5 a(c8 c8Var, f7 f7Var, AppLovinAdLoadListener appLovinAdLoadListener, k kVar) {
        return new d(c8Var, f7Var, appLovinAdLoadListener, kVar);
    }

    public void a(c8 c8Var) {
        int d2 = this.h.d();
        if (o.a()) {
            o oVar = this.c;
            String str = this.f3570b;
            oVar.a(str, "Finished parsing XML at depth " + d2);
        }
        this.h.a(c8Var);
        if (n7.b(c8Var)) {
            int intValue = ((Integer) this.a.a(l4.r4)).intValue();
            if (d2 < intValue) {
                if (o.a()) {
                    this.c.a(this.f3570b, "VAST response is wrapper. Resolving...");
                }
                this.a.q0().a((w4) new d6(this.h, this.g, this.a));
                return;
            }
            if (o.a()) {
                o oVar2 = this.c;
                String str2 = this.f3570b;
                oVar2.b(str2, "Reached beyond max wrapper depth of " + intValue);
            }
            a(g7.WRAPPER_LIMIT_REACHED);
        } else if (n7.a(c8Var)) {
            if (o.a()) {
                this.c.a(this.f3570b, "VAST response is inline. Rendering ad...");
            }
            this.a.q0().a((w4) new y5(this.h, this.g, this.a));
        } else {
            if (o.a()) {
                this.c.b(this.f3570b, "VAST response is an error");
            }
            a(g7.NO_WRAPPER_RESPONSE);
        }
    }

    public void a(g7 g7Var) {
        if (o.a()) {
            o oVar = this.c;
            String str = this.f3570b;
            oVar.b(str, "Failed to process VAST response due to VAST error code " + g7Var);
        }
        n7.a((f7) this.h, this.g, g7Var, -6, this.a);
    }
}
