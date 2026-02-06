package com.inmobi.media;

import androidx.core.app.NotificationCompat;
import com.inmobi.adquality.models.AdQualityControl;
import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.core.Trackers;
import com.inmobi.ads.core.TrackingInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.HISPj7KHQ7;
import kotlin.collections.EmptyList;
import oOOO0O0O.oO0oO0.C8181OooOO0o;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.inmobi.media.h  reason: case insensitive filesystem */
public class C5834h {
    @NotNull
    public static final String CLICK_BEACON = "click";
    @NotNull
    public static final C5804f Companion = new C5804f();
    private static final boolean DEFAULT_ALLOW_AUTO_REDIRECTION = false;
    @NotNull
    public static final String IMPRESSION_BEACON = "impression";
    private static final long INVALID_AD_EXPIRY = -1;
    @NotNull
    public static final String LOAD_AD_TOKEN_URL = "load_ad_token_url";
    @NotNull
    public static final String LOAD_AD_TOKEN_URL_FAILURE = "load_ad_token_url_failure";
    private static final String TAG = "h";
    @NotNull
    public static final String WIN_BEACON = "win_beacon";
    @Nullable
    private final String adAuctionMeta;
    @Nullable
    private JSONObject adContent;
    @NotNull
    private final C8218SJowARcXwM adMetaInfo$delegate;
    @Nullable
    private AdQualityControl adQualityControl;
    @Nullable
    private String adType;
    private final boolean allowAutoRedirection;
    @Nullable
    private JSONArray assetUrls;
    @Nullable
    private final JSONObject contextData;
    @H4
    @Nullable
    private C5970q0 features;
    @NotNull
    private final String impressionId;
    private boolean isPreloadWebView;
    @Nullable
    private JSONArray landingPageParams;
    private long mExpiryDurationInMillis;
    private long mInsertionTimestampInMillis;
    @NotNull
    private String markupType;
    @Nullable
    private final JSONObject metaInfo;
    @NotNull
    private String pubContent;
    @Nullable
    private String sf;
    @Nullable
    private final JSONArray trackers;
    @NotNull
    private final List<TrackingInfo> trackingInfo;
    @NotNull
    private final JSONObject transaction;
    @NotNull
    private String webVast;

    public C5834h() {
        this.webVast = "";
        this.impressionId = "";
        this.trackingInfo = EmptyList.INSTANCE;
        this.transaction = new JSONObject();
        this.pubContent = "";
        this.markupType = "unknown";
        this.adMetaInfo$delegate = HISPj7KHQ7.Wja3o2vx62(new C5819g(this));
        this.mInsertionTimestampInMillis = System.currentTimeMillis();
    }

    public static /* synthetic */ void B() {
    }

    public static /* synthetic */ void g() {
    }

    public static /* synthetic */ void r() {
    }

    public static /* synthetic */ void v() {
    }

    @Nullable
    public final String A() {
        return this.sf;
    }

    @Nullable
    public final Boolean C() {
        JSONObject jSONObject = this.contextData;
        if (jSONObject != null) {
            return Boolean.valueOf(jSONObject.optBoolean("enabled"));
        }
        return null;
    }

    @Nullable
    public final JSONArray D() {
        JSONObject jSONObject = this.adContent;
        if (jSONObject != null) {
            return jSONObject.optJSONArray("trackingEvents");
        }
        return null;
    }

    @NotNull
    public final JSONObject E() {
        return this.transaction;
    }

    @NotNull
    public final String F() {
        return this.webVast;
    }

    public final boolean G() {
        return this.isPreloadWebView;
    }

    public final void a(@Nullable JSONArray jSONArray) {
        this.assetUrls = jSONArray;
    }

    @Nullable
    public final String b() {
        return this.adAuctionMeta;
    }

    @Nullable
    public final JSONObject c() {
        return this.adContent;
    }

    public final void d(@Nullable String str) {
        this.sf = str;
    }

    public final void e(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "<set-?>");
        this.webVast = str;
    }

    @Nullable
    public final String f() {
        return this.adType;
    }

    @Nullable
    public final String h() {
        JSONObject jSONObject = this.contextData;
        if (jSONObject != null) {
            return jSONObject.optString("advertisedContent", (String) null);
        }
        return null;
    }

    public final boolean i() {
        return this.allowAutoRedirection;
    }

    @Nullable
    public final Long j() {
        try {
            JSONObject jSONObject = this.adContent;
            if (jSONObject == null || !jSONObject.has("asPlcId")) {
                return null;
            }
            return Long.valueOf(jSONObject.getLong("asPlcId"));
        } catch (JSONException e) {
            C8255OooO0o0.OooOO0o(TAG, "TAG");
            C6058w5 w5Var = C6058w5.a;
            C6058w5.d.a(new C5777d2(e));
        }
        return null;
    }

    @Nullable
    public final JSONArray k() {
        return this.assetUrls;
    }

    @Nullable
    public final String l() {
        JSONObject jSONObject = this.adContent;
        if (jSONObject != null) {
            return jSONObject.optString("baseEventUrl", (String) null);
        }
        return null;
    }

    @Nullable
    public final Long m() {
        JSONObject jSONObject = this.contextData;
        if (jSONObject != null) {
            return Long.valueOf(jSONObject.optLong("bidderId"));
        }
        return null;
    }

    public final int n() {
        JSONObject jSONObject = this.contextData;
        if (jSONObject != null) {
            return jSONObject.optInt("casAdTypeId", -1);
        }
        return -1;
    }

    @NotNull
    public final String o() {
        JSONObject jSONObject = this.adContent;
        String optString = jSONObject != null ? jSONObject.optString("creativeId") : null;
        return optString == null ? "" : optString;
    }

    @Nullable
    public final String p() {
        JSONObject jSONObject = this.metaInfo;
        if (jSONObject != null) {
            return jSONObject.optString("creativeType", (String) null);
        }
        return null;
    }

    @Nullable
    public final C5970q0 q() {
        return this.features;
    }

    @NotNull
    public final String s() {
        return this.impressionId;
    }

    @NotNull
    public final String t() {
        JSONObject jSONObject = this.metaInfo;
        if (jSONObject == null) {
            return "DEFAULT";
        }
        JSONArray optJSONArray = jSONObject.optJSONArray("landingPageParams");
        this.landingPageParams = optJSONArray;
        if (optJSONArray == null) {
            return "DEFAULT";
        }
        Object opt = optJSONArray.opt(0);
        JSONObject jSONObject2 = opt instanceof JSONObject ? (JSONObject) opt : null;
        if (jSONObject2 == null) {
            return "DEFAULT";
        }
        String optString = jSONObject2.optString("openMode", "DEFAULT");
        C8255OooO0o0.OooOO0o(optString, "optString(...)");
        return optString;
    }

    @NotNull
    public final String u() {
        return this.markupType;
    }

    @NotNull
    public final String w() {
        JSONObject jSONObject = this.adContent;
        String optString = jSONObject != null ? jSONObject.optString("telemetryMetadataBlob") : null;
        return optString == null ? "" : optString;
    }

    @NotNull
    public final String x() {
        return this.pubContent;
    }

    @NotNull
    public final Set<C6105za> y() {
        HashSet hashSet = new HashSet();
        try {
            JSONArray jSONArray = this.assetUrls;
            if (jSONArray != null) {
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObject = new JSONObject(jSONArray.getString(i));
                    byte b2 = (byte) jSONObject.getInt("type");
                    String optString = jSONObject.optString("url");
                    C8255OooO0o0.OooOO0(optString);
                    if (optString.length() > 0) {
                        hashSet.add(new C6105za(b2, optString));
                    }
                }
            }
        } catch (JSONException e) {
            C8255OooO0o0.OooOO0o(TAG, "TAG");
            C6058w5 w5Var = C6058w5.a;
            C6058w5.d.a(new C5777d2(e));
        }
        return hashSet;
    }

    @Nullable
    public final Map<String, String> z() {
        try {
            JSONObject jSONObject = this.adContent;
            JSONObject jSONObject2 = jSONObject != null ? jSONObject.getJSONObject("pubContent") : null;
            if (jSONObject2 != null) {
                Companion.getClass();
                if (!jSONObject2.has("rewards")) {
                    return null;
                }
                HashMap hashMap = new HashMap();
                JSONObject optJSONObject = jSONObject2.optJSONObject("rewards");
                if (optJSONObject != null) {
                    Iterator<String> keys = optJSONObject.keys();
                    while (keys.hasNext()) {
                        String next = keys.next();
                        String string = optJSONObject.getString(next);
                        C8255OooO0o0.OooOO0(next);
                        C8255OooO0o0.OooOO0(string);
                        hashMap.put(next, string);
                    }
                }
                return hashMap;
            }
        } catch (JSONException e) {
            C8255OooO0o0.OooOO0o(TAG, "TAG");
            C6058w5 w5Var = C6058w5.a;
            C6058w5.d.a(new C5777d2(e));
        }
        return null;
    }

    public final void a(boolean z) {
        this.isPreloadWebView = z;
    }

    public final void b(@Nullable String str) {
        try {
            this.transaction.put(C6067x0.CTX_HASH_KEY, str);
            JSONObject jSONObject = this.adContent;
            if (jSONObject != null) {
                jSONObject.put("transaction", this.transaction);
            }
        } catch (JSONException e) {
            C8255OooO0o0.OooOO0o(TAG, "TAG");
            C6058w5 w5Var = C6058w5.a;
            C6058w5.d.a(new C5777d2(e));
        }
    }

    @Nullable
    public final List<String> c(@NotNull String str) {
        JSONArray optJSONArray;
        C8255OooO0o0.OooOOO0(str, "type");
        JSONArray jSONArray = this.trackers;
        if (jSONArray != null && jSONArray.length() != 0) {
            LinkedList linkedList = new LinkedList();
            int length = this.trackers.length();
            int i = 0;
            while (i < length) {
                try {
                    JSONObject jSONObject = this.trackers.getJSONObject(i);
                    if (str.equals(jSONObject.optString("type")) && (optJSONArray = jSONObject.optJSONArray("url")) != null) {
                        int length2 = optJSONArray.length();
                        for (int i2 = 0; i2 < length2; i2++) {
                            linkedList.add(optJSONArray.getString(i2));
                        }
                    }
                    i++;
                } catch (JSONException unused) {
                    return null;
                }
            }
            if (linkedList.isEmpty()) {
                return null;
            }
            return linkedList;
        } else if (this.trackingInfo.isEmpty()) {
            return null;
        } else {
            ArrayList arrayList = new ArrayList();
            for (TrackingInfo next : this.trackingInfo) {
                for (Trackers next2 : next.getTrackers()) {
                    try {
                        if (str.equals(next2.getType())) {
                            arrayList.addAll(next2.getUrl());
                            List<String> imExts = next2.getImExts();
                            ArrayList arrayList2 = new ArrayList(C8181OooOO0o.o0ooOO0(imExts, 10));
                            for (String str2 : imExts) {
                                arrayList2.add(next.getImBaseUrl() + str2);
                            }
                            arrayList.addAll(arrayList2);
                        }
                    } catch (Exception unused2) {
                    }
                }
            }
            if (arrayList.isEmpty()) {
                return null;
            }
            return arrayList;
        }
    }

    @NotNull
    public final AdMetaInfo d() {
        return (AdMetaInfo) this.adMetaInfo$delegate.getValue();
    }

    @Nullable
    public final AdQualityControl e() {
        return this.adQualityControl;
    }

    public final void f(@NotNull String str) throws JSONException {
        C8255OooO0o0.OooOOO0(str, "pubContent");
        if ("inmobiJson".equals(this.markupType)) {
            JSONObject jSONObject = this.adContent;
            if (jSONObject != null) {
                jSONObject.put("pubContent", new JSONObject(str));
            }
        } else {
            JSONObject jSONObject2 = this.adContent;
            if (jSONObject2 != null) {
                jSONObject2.put("pubContent", str);
            }
        }
        this.pubContent = str;
    }

    public final void a(@Nullable C5970q0 q0Var) {
        this.features = q0Var;
    }

    public final void a() throws IllegalStateException {
        if (C8255OooO0o0.OooO0o(this.markupType, "unknown")) {
            String str = TAG;
            C8255OooO0o0.OooOO0o(str, "TAG");
            I6.a((byte) 1, str, "UnKnown MarkUp Type");
            throw new IllegalArgumentException("Invalid Ad");
        } else if (this.impressionId.length() == 0) {
            String str2 = TAG;
            C8255OooO0o0.OooOO0o(str2, "TAG");
            I6.a((byte) 1, str2, "Impression Id is Null");
            throw new IllegalArgumentException("Invalid Ad");
        }
    }

    public final void a(@Nullable JSONObject jSONObject, @Nullable String str, long j) {
        this.adContent = jSONObject;
        this.adType = str;
        this.mInsertionTimestampInMillis = System.currentTimeMillis();
        this.mExpiryDurationInMillis = j;
        String str2 = this.sf;
        if (str2 != null) {
            if (!C6083y2.a(str2)) {
                str2 = null;
            }
            if (str2 != null) {
                this.features = new C5970q0(str2);
            }
        }
    }

    public C5834h(@NotNull C5834h hVar, @Nullable JSONArray jSONArray) {
        C8255OooO0o0.OooOOO0(hVar, "ad");
        this.webVast = "";
        this.impressionId = "";
        this.trackingInfo = EmptyList.INSTANCE;
        this.transaction = new JSONObject();
        this.pubContent = "";
        this.markupType = "unknown";
        this.adMetaInfo$delegate = HISPj7KHQ7.Wja3o2vx62(new C5819g(this));
        T5.b(hVar, this);
        this.assetUrls = jSONArray;
    }

    public final boolean a(long j) {
        long j2;
        long j3;
        long j4 = this.mExpiryDurationInMillis;
        long j5 = -1;
        int i = (j4 > -1 ? 1 : (j4 == -1 ? 0 : -1));
        if (i == 0) {
            j2 = -1;
        } else {
            j2 = this.mInsertionTimestampInMillis + j4;
        }
        if (j2 == -1) {
            j3 = (TimeUnit.SECONDS.toMillis(j) + this.mInsertionTimestampInMillis) - System.currentTimeMillis();
        } else {
            if (i != 0) {
                j5 = this.mInsertionTimestampInMillis + j4;
            }
            j3 = j5 - System.currentTimeMillis();
        }
        return j3 < 0;
    }

    public final void a(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, C6067x0.BUYER_PRICE);
        try {
            this.transaction.put(C6067x0.BUYER_PRICE, Double.parseDouble(str));
            JSONObject jSONObject = this.adContent;
            if (jSONObject != null) {
                jSONObject.put("transaction", this.transaction);
            }
        } catch (Exception e) {
            C6058w5 w5Var = C6058w5.a;
            C6058w5.d.a(C5765c5.a(e, NotificationCompat.CATEGORY_EVENT));
        }
    }

    public final void a(@Nullable JSONObject jSONObject) throws JSONException {
        if (jSONObject != null) {
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                String str = this.pubContent;
                C8255OooO0o0.OooOO0(next);
                String string = jSONObject.getString(next);
                C8255OooO0o0.OooOO0o(string, "getString(...)");
                this.pubContent = C8337OooOOo0.o00oO0o(str, next, string, false);
            }
        }
        f(this.pubContent);
    }
}
