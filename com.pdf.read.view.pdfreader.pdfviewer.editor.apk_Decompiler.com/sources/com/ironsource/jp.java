package com.ironsource;

import android.content.Context;
import android.text.TextUtils;
import com.iab.omid.library.ironsrc.Omid;
import com.iab.omid.library.ironsrc.adsession.AdEvents;
import com.iab.omid.library.ironsrc.adsession.AdSession;
import com.iab.omid.library.ironsrc.adsession.AdSessionConfiguration;
import com.iab.omid.library.ironsrc.adsession.AdSessionContext;
import com.iab.omid.library.ironsrc.adsession.CreativeType;
import com.iab.omid.library.ironsrc.adsession.ImpressionType;
import com.iab.omid.library.ironsrc.adsession.Owner;
import com.iab.omid.library.ironsrc.adsession.Partner;
import com.ironsource.sdk.utils.SDKUtils;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import org.json.JSONObject;

public class jp {
    public static final String d = "Ironsrc";
    public static final String e = "7";
    public static final String f = Omid.getVersion();
    public static final String g = "omidVersion";
    public static final String h = "omidPartnerName";
    public static final String i = "omidPartnerVersion";
    public static final String j = "omidActiveAdSessions";
    private static final String k = "Invalid OMID impressionOwner";
    private static final String l = "Invalid OMID videoEventsOwner";
    private static final String m = "Missing OMID impressionOwner";
    private static final String n = "Missing OMID videoEventsOwner";
    private static final String o = "OMID has not been activated";
    private static final String p = "Missing OMID creativeType";
    private static final String q = "Missing adview id in OMID params";
    private static final String r = "No adview found with the provided adViewId";
    private static final String s = "OMID Session has already started";
    private static final String t = "OMID Session has not started";
    private final Partner a = Partner.createPartner(d, e);

    /* renamed from: b  reason: collision with root package name */
    private final HashMap<String, AdSession> f4862b = new HashMap<>();
    private boolean c = false;

    public static class a {
        private static final String i = "isolateVerificationScripts";
        private static final String j = "impressionOwner";
        private static final String k = "videoEventsOwner";
        private static final String l = "customReferenceData";
        private static final String m = "creativeType";
        private static final String n = "impressionType";
        public static final String o = "adViewId";
        public boolean a;

        /* renamed from: b  reason: collision with root package name */
        public Owner f4863b;
        public Owner c;
        public String d;
        public ImpressionType e;
        public CreativeType f;
        public String g;
        public Owner h;

        public static a a(JSONObject jSONObject) throws IllegalArgumentException {
            a aVar = new a();
            aVar.a = jSONObject.optBoolean(i, false);
            String optString = jSONObject.optString(j, "");
            if (!TextUtils.isEmpty(optString)) {
                try {
                    aVar.f4863b = Owner.valueOf(optString.toUpperCase(Locale.getDefault()));
                    String optString2 = jSONObject.optString(k, "");
                    if (!TextUtils.isEmpty(optString)) {
                        try {
                            aVar.c = Owner.valueOf(optString2.toUpperCase(Locale.getDefault()));
                            aVar.d = jSONObject.optString(l, "");
                            aVar.f = b(jSONObject);
                            aVar.e = c(jSONObject);
                            aVar.g = e(jSONObject);
                            aVar.h = d(jSONObject);
                            return aVar;
                        } catch (IllegalArgumentException e2) {
                            q9.d().a((Throwable) e2);
                            throw new IllegalArgumentException(C0810OooO0o.OooO0o("Invalid OMID videoEventsOwner ", optString2));
                        }
                    } else {
                        throw new IllegalArgumentException(jp.n);
                    }
                } catch (IllegalArgumentException e3) {
                    q9.d().a((Throwable) e3);
                    throw new IllegalArgumentException(C0810OooO0o.OooO0o("Invalid OMID impressionOwner ", optString));
                }
            } else {
                throw new IllegalArgumentException(jp.m);
            }
        }

        private static CreativeType b(JSONObject jSONObject) throws IllegalArgumentException {
            String optString = jSONObject.optString(m, "");
            if (!TextUtils.isEmpty(optString)) {
                for (CreativeType creativeType : CreativeType.values()) {
                    if (optString.equalsIgnoreCase(creativeType.toString())) {
                        return creativeType;
                    }
                }
                throw new IllegalArgumentException(C0810OooO0o.OooO0o(jp.p, optString));
            }
            throw new IllegalArgumentException(C0810OooO0o.OooO0o(jp.p, optString));
        }

        private static ImpressionType c(JSONObject jSONObject) throws IllegalArgumentException {
            String optString = jSONObject.optString(n, "");
            if (!TextUtils.isEmpty(optString)) {
                for (ImpressionType impressionType : ImpressionType.values()) {
                    if (optString.equalsIgnoreCase(impressionType.toString())) {
                        return impressionType;
                    }
                }
                throw new IllegalArgumentException(C0810OooO0o.OooO0o(jp.p, optString));
            }
            throw new IllegalArgumentException(C0810OooO0o.OooO0o(jp.p, optString));
        }

        private static Owner d(JSONObject jSONObject) throws IllegalArgumentException {
            String optString = jSONObject.optString(k, "");
            Owner owner = Owner.NONE;
            try {
                return Owner.valueOf(optString.toUpperCase(Locale.getDefault()));
            } catch (IllegalArgumentException e2) {
                q9.d().a((Throwable) e2);
                return owner;
            }
        }

        private static String e(JSONObject jSONObject) throws IllegalArgumentException {
            String optString = jSONObject.optString("adViewId", "");
            if (!TextUtils.isEmpty(optString)) {
                return optString;
            }
            throw new IllegalArgumentException(C0810OooO0o.OooO0o(jp.q, optString));
        }
    }

    private AdSession a(a aVar, di diVar) throws IllegalArgumentException {
        AdSession createAdSession = AdSession.createAdSession(AdSessionConfiguration.createAdSessionConfiguration(aVar.f, aVar.e, aVar.f4863b, aVar.c, aVar.a), AdSessionContext.createHtmlAdSessionContext(this.a, diVar.getPresentingView(), (String) null, aVar.d));
        createAdSession.registerAdView(diVar.getPresentingView());
        return createAdSession;
    }

    public void b(JSONObject jSONObject) throws IllegalStateException {
        a(jSONObject);
        String optString = jSONObject.optString("adViewId");
        AdSession adSession = this.f4862b.get(optString);
        if (adSession != null) {
            adSession.finish();
            this.f4862b.remove(optString);
            return;
        }
        throw new IllegalStateException(t);
    }

    public void c(JSONObject jSONObject) throws IllegalArgumentException, IllegalStateException {
        a(jSONObject);
        AdSession adSession = this.f4862b.get(jSONObject.optString("adViewId"));
        if (adSession != null) {
            AdEvents createAdEvents = AdEvents.createAdEvents(adSession);
            if (jSONObject.optBoolean("signalLoaded")) {
                createAdEvents.loaded();
            }
            createAdEvents.impressionOccurred();
            return;
        }
        throw new IllegalStateException(t);
    }

    public void d(JSONObject jSONObject) throws IllegalStateException, IllegalArgumentException {
        a(a.a(jSONObject));
    }

    public is a() {
        is isVar = new is();
        isVar.b(g, SDKUtils.encodeString(f));
        isVar.b(h, SDKUtils.encodeString(d));
        isVar.b(i, SDKUtils.encodeString(e));
        isVar.b(j, SDKUtils.encodeString(Arrays.toString(this.f4862b.keySet().toArray())));
        return isVar;
    }

    public void a(Context context) throws IllegalArgumentException {
        if (!this.c) {
            Omid.activate(context);
            this.c = true;
        }
    }

    public void a(a aVar) throws IllegalStateException, IllegalArgumentException {
        if (!this.c) {
            throw new IllegalStateException(o);
        } else if (!TextUtils.isEmpty(aVar.g)) {
            String str = aVar.g;
            if (!this.f4862b.containsKey(str)) {
                di a2 = jh.a().a(str);
                if (a2 != null) {
                    AdSession a3 = a(aVar, a2);
                    a3.start();
                    this.f4862b.put(str, a3);
                    return;
                }
                throw new IllegalStateException(r);
            }
            throw new IllegalStateException(s);
        } else {
            throw new IllegalStateException(q);
        }
    }

    private void a(JSONObject jSONObject) throws IllegalStateException {
        if (!this.c) {
            throw new IllegalStateException(o);
        } else if (jSONObject == null) {
            throw new IllegalStateException(t);
        }
    }
}
