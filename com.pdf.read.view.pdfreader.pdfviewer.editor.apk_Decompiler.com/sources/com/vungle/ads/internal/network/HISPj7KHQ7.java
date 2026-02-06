package com.vungle.ads.internal.network;

import com.ironsource.dc;
import com.ironsource.ne;
import com.mbridge.msdk.foundation.download.Command;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import oOOO0O0O.oO00oO0.C7478Ooooo00;
import oOOO0O0O.oO00oO0.o000000;
import oOOO0O0O.oO0OoooO.C8038HISPj7KHQ7;
import oOOO0O0O.oO0OoooO.C8042OooO0Oo;
import oOOO0O0O.oO0OoooO.C8052OooOo0O;
import oOOO0O0O.oO0OoooO.C8053OooOo0o;
import oOOO0O0O.oO0OoooO.OooOo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8256OooO0oO;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;
import oOOO0O0O.oO0ooO0.C8626OooO0Oo;
import oOOO0O0O.oO0ooO0.C8639Wja3o2vx62;
import oOOO0O0O.oOo00ooO.C9915Wja3o2vx62;
import okhttp3.Call;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class HISPj7KHQ7 implements VungleApi {
    @NotNull
    public static final C8052OooOo0O Companion = new C8052OooOo0O((C8263OyIbF7L6XB) null);
    @NotNull
    private static final String VUNGLE_VERSION = "7.1.0";
    @NotNull
    private static final C8639Wja3o2vx62 json = C8626OooO0Oo.HISPj7KHQ7(VungleApiImpl$Companion$json$1.INSTANCE);
    @NotNull
    private final C9915Wja3o2vx62 emptyResponseConverter = new C9915Wja3o2vx62();
    @NotNull
    private final Call.Factory okHttpClient;

    public HISPj7KHQ7(@NotNull Call.Factory factory) {
        C8255OooO0o0.OooOOO0(factory, "okHttpClient");
        this.okHttpClient = factory;
    }

    private final Request.Builder defaultBuilder(String str, String str2, String str3, Map<String, String> map) {
        Request.Builder addHeader = new Request.Builder().url(str2).addHeader(Command.HTTP_HEADER_USER_AGENT, str).addHeader("Vungle-Version", VUNGLE_VERSION).addHeader(dc.K, dc.L);
        if (map != null) {
            addHeader.headers(Headers.Companion.of(map));
        }
        if (str3 != null) {
            addHeader.addHeader("X-Vungle-Placement-Ref-Id", str3);
        }
        OooOo oooOo = OooOo.INSTANCE;
        String appVersion = oooOo.getAppVersion();
        if (appVersion != null) {
            addHeader.addHeader("X-VUNGLE-APP-VERSION", appVersion);
        }
        String appId = oooOo.getAppId();
        if (appId != null) {
            addHeader.addHeader("X-Vungle-App-Id", appId);
        }
        return addHeader;
    }

    public static /* synthetic */ Request.Builder defaultBuilder$default(HISPj7KHQ7 hISPj7KHQ7, String str, String str2, String str3, Map map, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = null;
        }
        if ((i & 8) != 0) {
            map = null;
        }
        return hISPj7KHQ7.defaultBuilder(str, str2, str3, map);
    }

    private final Request.Builder defaultProtoBufBuilder(String str, HttpUrl httpUrl) {
        Request.Builder addHeader = new Request.Builder().url(httpUrl).addHeader(Command.HTTP_HEADER_USER_AGENT, str).addHeader("Vungle-Version", VUNGLE_VERSION).addHeader(dc.K, "application/x-protobuf");
        OooOo oooOo = OooOo.INSTANCE;
        String appId = oooOo.getAppId();
        if (appId != null) {
            addHeader.addHeader("X-Vungle-App-Id", appId);
        }
        String appVersion = oooOo.getAppVersion();
        if (appVersion != null) {
            addHeader.addHeader("X-VUNGLE-APP-VERSION", appVersion);
        }
        return addHeader;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x002a, code lost:
        r12 = r12.getPlacements();
     */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public oOOO0O0O.oO0OoooO.C8038HISPj7KHQ7 ads(@org.jetbrains.annotations.NotNull java.lang.String r10, @org.jetbrains.annotations.NotNull java.lang.String r11, @org.jetbrains.annotations.NotNull oOOO0O0O.oO00oO0.C7478Ooooo00 r12) {
        /*
            r9 = this;
            java.lang.String r0 = "ua"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r10, r0)
            java.lang.String r0 = "path"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r11, r0)
            java.lang.String r0 = "body"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r12, r0)
            r0 = 0
            oOOO0O0O.oO0ooO0.Wja3o2vx62 r1 = json     // Catch:{ Exception -> 0x0069 }
            oOOO0O0O.oO0ooO0o.eyd3OXAZgV r2 = r1.DxDJysLV5r()     // Catch:{ Exception -> 0x0069 }
            java.lang.Class<oOOO0O0O.oO00oO0.Ooooo00> r3 = oOOO0O0O.oO00oO0.C7478Ooooo00.class
            oOOO0O0O.oO0oOO0O.OooOOO r3 = oOOO0O0O.oO0oOO0O.C8256OooO0oO.OooO0Oo(r3)     // Catch:{ Exception -> 0x0069 }
            kotlinx.serialization.KSerializer r2 = oOOO0O0O.oO0oOoO0.C8368OooOo0o.OoooOoo(r2, r3)     // Catch:{ Exception -> 0x0069 }
            java.lang.String r1 = r1.Wja3o2vx62(r2, r12)     // Catch:{ Exception -> 0x0069 }
            oOOO0O0O.oO00oO0.OoooOOo r12 = r12.getRequest()     // Catch:{ Exception -> 0x0069 }
            if (r12 == 0) goto L_0x0038
            java.util.List r12 = r12.getPlacements()     // Catch:{ Exception -> 0x0069 }
            if (r12 == 0) goto L_0x0038
            java.lang.Object r12 = oOOO0O0O.oO0oO0.OooOO0.o0000(r12)     // Catch:{ Exception -> 0x0069 }
            java.lang.String r12 = (java.lang.String) r12     // Catch:{ Exception -> 0x0069 }
            r5 = r12
            goto L_0x0039
        L_0x0038:
            r5 = r0
        L_0x0039:
            r8 = 0
            r6 = 0
            r7 = 8
            r2 = r9
            r3 = r10
            r4 = r11
            okhttp3.Request$Builder r10 = defaultBuilder$default(r2, r3, r4, r5, r6, r7, r8)     // Catch:{ Exception -> 0x0069 }
            okhttp3.RequestBody$Companion r11 = okhttp3.RequestBody.Companion     // Catch:{ Exception -> 0x0069 }
            okhttp3.RequestBody r11 = r11.create((java.lang.String) r1, (okhttp3.MediaType) r0)     // Catch:{ Exception -> 0x0069 }
            okhttp3.Request$Builder r10 = r10.post(r11)     // Catch:{ Exception -> 0x0069 }
            okhttp3.Request r10 = r10.build()     // Catch:{ Exception -> 0x0069 }
            oOOO0O0O.oO0OoooO.OooO0Oo r11 = new oOOO0O0O.oO0OoooO.OooO0Oo     // Catch:{ Exception -> 0x0069 }
            okhttp3.Call$Factory r12 = r9.okHttpClient     // Catch:{ Exception -> 0x0069 }
            okhttp3.Call r10 = r12.newCall(r10)     // Catch:{ Exception -> 0x0069 }
            com.vungle.ads.internal.network.converters.HISPj7KHQ7 r12 = new com.vungle.ads.internal.network.converters.HISPj7KHQ7     // Catch:{ Exception -> 0x0069 }
            java.lang.Class<oOOO0O0O.oO00oO0.OooOo0> r1 = oOOO0O0O.oO00oO0.C7449OooOo0.class
            oOOO0O0O.oO0oOO0O.OooOOO r1 = oOOO0O0O.oO0oOO0O.C8256OooO0oO.OooO0Oo(r1)     // Catch:{ Exception -> 0x0069 }
            r12.<init>(r1)     // Catch:{ Exception -> 0x0069 }
            r11.<init>(r10, r12)     // Catch:{ Exception -> 0x0069 }
            r0 = r11
        L_0x0069:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vungle.ads.internal.network.HISPj7KHQ7.ads(java.lang.String, java.lang.String, oOOO0O0O.oO00oO0.Ooooo00):oOOO0O0O.oO0OoooO.HISPj7KHQ7");
    }

    @Nullable
    public C8038HISPj7KHQ7 config(@NotNull String str, @NotNull String str2, @NotNull C7478Ooooo00 ooooo00) {
        C8255OooO0o0.OooOOO0(str, ne.c0);
        C8255OooO0o0.OooOOO0(str2, "path");
        C8255OooO0o0.OooOOO0(ooooo00, "body");
        try {
            C8639Wja3o2vx62 wja3o2vx62 = json;
            return new C8042OooO0Oo(this.okHttpClient.newCall(defaultBuilder$default(this, str, str2, (String) null, (Map) null, 12, (Object) null).post(RequestBody.Companion.create(wja3o2vx62.Wja3o2vx62(C8368OooOo0o.OoooOoo(wja3o2vx62.DxDJysLV5r(), C8256OooO0oO.OooO0Oo(C7478Ooooo00.class)), ooooo00), (MediaType) null)).build()), new com.vungle.ads.internal.network.converters.HISPj7KHQ7(C8256OooO0oO.OooO0Oo(o000000.class)));
        } catch (Exception unused) {
            return null;
        }
    }

    @NotNull
    public final Call.Factory getOkHttpClient$vungle_ads_release() {
        return this.okHttpClient;
    }

    @NotNull
    public C8038HISPj7KHQ7 pingTPAT(@NotNull String str, @NotNull String str2, @NotNull HttpMethod httpMethod, @Nullable Map<String, String> map, @Nullable RequestBody requestBody) {
        Request request;
        C8255OooO0o0.OooOOO0(str, ne.c0);
        C8255OooO0o0.OooOOO0(str2, "url");
        C8255OooO0o0.OooOOO0(httpMethod, "requestType");
        Request.Builder defaultBuilder$default = defaultBuilder$default(this, str, str2, (String) null, map, 4, (Object) null);
        int i = C8053OooOo0o.$EnumSwitchMapping$0[httpMethod.ordinal()];
        if (i == 1) {
            request = defaultBuilder$default.get().build();
        } else if (i == 2) {
            if (requestBody == null) {
                requestBody = RequestBody.Companion.create$default(RequestBody.Companion, new byte[0], (MediaType) null, 0, 0, 6, (Object) null);
            }
            request = defaultBuilder$default.post(requestBody).build();
        } else {
            throw new NoWhenBranchMatchedException();
        }
        return new C8042OooO0Oo(this.okHttpClient.newCall(request), this.emptyResponseConverter);
    }

    @Nullable
    public C8038HISPj7KHQ7 ri(@NotNull String str, @NotNull String str2, @NotNull C7478Ooooo00 ooooo00) {
        C8255OooO0o0.OooOOO0(str, ne.c0);
        C8255OooO0o0.OooOOO0(str2, "path");
        C8255OooO0o0.OooOOO0(ooooo00, "body");
        try {
            C8639Wja3o2vx62 wja3o2vx62 = json;
            return new C8042OooO0Oo(this.okHttpClient.newCall(defaultBuilder$default(this, str, str2, (String) null, (Map) null, 12, (Object) null).post(RequestBody.Companion.create(wja3o2vx62.Wja3o2vx62(C8368OooOo0o.OoooOoo(wja3o2vx62.DxDJysLV5r(), C8256OooO0oO.OooO0Oo(C7478Ooooo00.class)), ooooo00), (MediaType) null)).build()), this.emptyResponseConverter);
        } catch (Exception unused) {
            return null;
        }
    }

    @NotNull
    public C8038HISPj7KHQ7 sendAdMarkup(@NotNull String str, @NotNull RequestBody requestBody) {
        C8255OooO0o0.OooOOO0(str, "path");
        C8255OooO0o0.OooOOO0(requestBody, "requestBody");
        return new C8042OooO0Oo(this.okHttpClient.newCall(defaultBuilder$default(this, "debug", HttpUrl.Companion.get(str).newBuilder().build().toString(), (String) null, (Map) null, 12, (Object) null).post(requestBody).build()), this.emptyResponseConverter);
    }

    @NotNull
    public C8038HISPj7KHQ7 sendErrors(@NotNull String str, @NotNull String str2, @NotNull RequestBody requestBody) {
        C8255OooO0o0.OooOOO0(str, ne.c0);
        C8255OooO0o0.OooOOO0(str2, "path");
        C8255OooO0o0.OooOOO0(requestBody, "requestBody");
        return new C8042OooO0Oo(this.okHttpClient.newCall(defaultProtoBufBuilder(str, HttpUrl.Companion.get(str2).newBuilder().build()).post(requestBody).build()), this.emptyResponseConverter);
    }

    @NotNull
    public C8038HISPj7KHQ7 sendMetrics(@NotNull String str, @NotNull String str2, @NotNull RequestBody requestBody) {
        C8255OooO0o0.OooOOO0(str, ne.c0);
        C8255OooO0o0.OooOOO0(str2, "path");
        C8255OooO0o0.OooOOO0(requestBody, "requestBody");
        return new C8042OooO0Oo(this.okHttpClient.newCall(defaultProtoBufBuilder(str, HttpUrl.Companion.get(str2).newBuilder().build()).post(requestBody).build()), this.emptyResponseConverter);
    }
}
