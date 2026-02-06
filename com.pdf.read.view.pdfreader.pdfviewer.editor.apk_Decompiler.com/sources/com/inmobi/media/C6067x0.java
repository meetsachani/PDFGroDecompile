package com.inmobi.media;

import com.inmobi.ads.exceptions.VastException;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.Iterator;
import java.util.LinkedList;
import oOOO0O0O.oO0oO0.C8182OooOOOo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.inmobi.media.x0  reason: case insensitive filesystem */
public final class C6067x0 {
    @NotNull
    public static final String BUYER_PRICE = "buyerPrice";
    @NotNull
    public static final String CTX_HASH_KEY = "ctxHash";
    @NotNull
    public static final C6053w0 Companion = new C6053w0();
    private static final long INVALID_AD_EXPIRY = -1;
    @NotNull
    private static final String KEY_ADS = "ads";
    @NotNull
    private static final String KEY_AD_SET_EXPIRY = "expiry";
    @NotNull
    private static final String KEY_IMPRESSION_ID = "impressionId";
    @NotNull
    private static final String KEY_IM_EXT = "imExts";
    @NotNull
    private static final String KEY_MACROS = "macros";
    @NotNull
    public static final String KEY_REQUEST_ID = "requestId";
    @NotNull
    private static final String KEY_TRACKERS = "trackers";
    @NotNull
    private static final String KEY_TRACKING_INFO = "trackingInfo";
    @NotNull
    private static final String KEY_URL = "url";
    @NotNull
    private static final String MACRO_ADV_PRICE = "${advPrice}";
    @NotNull
    public static final String MACRO_CTX_HASH = "${ctxhash}";
    /* access modifiers changed from: private */
    public static final String TAG = "x0";
    @Nullable
    private final String adSetAuctionMeta;
    @NotNull
    private final String adSetId = "";
    /* access modifiers changed from: private */
    @Nullable
    public String adType;
    @NotNull
    private final LinkedList<C5834h> ads = new LinkedList<>();
    private boolean isAuctionClosed = true;
    private final boolean isPod;
    @Nullable
    private Boolean isRewarded;
    private boolean logEnabled;
    @Nullable
    private JSONObject macros;
    /* access modifiers changed from: private */
    public long placementId;
    /* access modifiers changed from: private */
    @NotNull
    public String requestId = "";
    @NotNull
    private String transactionID = "";

    public static /* synthetic */ void e() {
    }

    @NotNull
    public final String c() {
        return this.adSetId;
    }

    @Nullable
    public final String d() {
        return this.adType;
    }

    @NotNull
    public final LinkedList<C5834h> f() {
        return this.ads;
    }

    public final boolean g() {
        return this.logEnabled;
    }

    @Nullable
    public final JSONObject h() {
        return this.macros;
    }

    @Nullable
    public final C5834h i() {
        try {
            if (!this.ads.isEmpty()) {
                C8182OooOOOo.o0O0O00(this.ads);
            }
        } catch (Exception unused) {
        }
        return p();
    }

    public final long j() {
        return this.placementId;
    }

    @NotNull
    public final String k() {
        return this.requestId;
    }

    @NotNull
    public final String l() {
        return this.transactionID;
    }

    public final boolean m() {
        return this.isAuctionClosed;
    }

    public final boolean n() {
        return this.isPod;
    }

    @Nullable
    public final Boolean o() {
        return this.isRewarded;
    }

    @Nullable
    public final C5834h p() {
        try {
            if (this.ads.isEmpty()) {
                return null;
            }
            return this.ads.getFirst();
        } catch (Exception unused) {
        }
    }

    @Nullable
    public final String b() {
        return this.adSetAuctionMeta;
    }

    public final void a(@Nullable Boolean bool) {
        this.isRewarded = bool;
    }

    public final void a(@NotNull JSONObject jSONObject, @NotNull AdConfig adConfig, @Nullable C5810f5 f5Var) throws JSONException {
        C5834h hVar;
        C8255OooO0o0.OooOOO0(jSONObject, "responseJson");
        C8255OooO0o0.OooOOO0(adConfig, "adConfig");
        if (!this.isAuctionClosed) {
            String string = jSONObject.getString(KEY_REQUEST_ID);
            JSONArray jSONArray = jSONObject.getJSONArray("ads");
            if (C8255OooO0o0.OooO0o(this.requestId, string)) {
                int length = jSONArray.length();
                if (length != 0) {
                    LinkedList linkedList = new LinkedList();
                    for (int i = 0; i < length; i++) {
                        JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                        String string2 = jSONObject2.getString(KEY_IMPRESSION_ID);
                        this.macros = jSONObject2.optJSONObject(KEY_MACROS);
                        C8255OooO0o0.OooOO0(string2);
                        Iterator<T> it2 = this.ads.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                hVar = null;
                                break;
                            }
                            hVar = (C5834h) it2.next();
                            if (string2.equals(hVar.s())) {
                                break;
                            }
                        }
                        if (hVar != null) {
                            hVar.a(this.macros);
                            try {
                                hVar = J.a(hVar, adConfig, f5Var);
                            } catch (VastException unused) {
                            }
                            if (hVar != null) {
                                JSONObject jSONObject3 = this.macros;
                                if (jSONObject3 != null) {
                                    if (jSONObject3.has(MACRO_ADV_PRICE)) {
                                        String string3 = jSONObject3.getString(MACRO_ADV_PRICE);
                                        C8255OooO0o0.OooOO0o(string3, "getString(...)");
                                        hVar.a(string3);
                                    }
                                    if (jSONObject3.has(MACRO_CTX_HASH)) {
                                        hVar.b(jSONObject3.getString(MACRO_CTX_HASH));
                                    }
                                }
                                linkedList.add(hVar);
                            }
                        }
                    }
                    this.ads.clear();
                    this.ads.addAll(linkedList);
                    if (!this.ads.isEmpty()) {
                        this.isAuctionClosed = true;
                        return;
                    }
                    throw new IllegalArgumentException("No matching ads to render");
                }
                throw new IllegalArgumentException("UAS response supplied doesn't have any ads");
            }
            throw new IllegalArgumentException("UAS response supplied was of a different requestId");
        }
        throw new IllegalStateException("Auction was already closed. Can't process UAS response");
    }

    public final void a(@NotNull AdConfig adConfig, @Nullable C5863id idVar, @Nullable C5810f5 f5Var) {
        C8255OooO0o0.OooOOO0(adConfig, "adConfig");
        C5834h p = p();
        if (p != null) {
            C5848hd.a(p, adConfig, idVar, f5Var);
        }
    }

    public final void a(@NotNull C5834h hVar) {
        C8255OooO0o0.OooOOO0(hVar, "ad");
        try {
            if (p() != null) {
                C8182OooOOOo.o0O0O00(this.ads);
            }
        } catch (Exception unused) {
        }
        this.ads.add(0, hVar);
    }
}
