package io.ktor.client.engine.android;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import io.ktor.client.network.sockets.HISPj7KHQ7;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0O0O.OooOOO;
import oOOO0O0O.oO0O0O.OooOOOO;
import oOOO0O0O.oO0O0O0.BsUTWEAMAI;
import oOOO0O0O.oO0O0O0.eyd3OXAZgV;
import oOOO0O0O.oO0O0o0O.C7723OooO0o0;
import oOOO0O0O.oO0O0oO0.C7727HISPj7KHQ7;
import oOOO0O0O.oO0O0oo0.C7736Wja3o2vx62;
import oOOO0O0O.oO0O0oo0.R7N8DF4OVS;
import oOOO0O0O.oO0oO0.C8190OooOoO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.OooOO0;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo0o0oO.C9927Wja3o2vx62;
import org.jetbrains.annotations.NotNull;

final class AndroidClientEngine$execute$2 extends Lambda implements Function1<HttpURLConnection, BsUTWEAMAI> {
    final /* synthetic */ C9869SJowARcXwM $callContext;
    final /* synthetic */ eyd3OXAZgV $data;
    final /* synthetic */ C9927Wja3o2vx62 $requestTime;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AndroidClientEngine$execute$2(C9869SJowARcXwM sJowARcXwM, eyd3OXAZgV eyd3oxazgv, C9927Wja3o2vx62 wja3o2vx62) {
        super(1);
        this.$callContext = sJowARcXwM;
        this.$data = eyd3oxazgv;
        this.$requestTime = wja3o2vx62;
    }

    /* JADX WARNING: type inference failed for: r6v0, types: [oOOO0O0O.oO0O0O.OooO0oO, oOOO0O0O.oO0O0o0O.OooO0o0] */
    @NotNull
    public final BsUTWEAMAI invoke(@NotNull HttpURLConnection httpURLConnection) {
        OooOOOO oooOOOO;
        R7N8DF4OVS HISPj7KHQ7;
        String str;
        C7736Wja3o2vx62 Wja3o2vx62;
        BufferedInputStream bufferedInputStream;
        C8255OooO0o0.OooOOO0(httpURLConnection, "current");
        int responseCode = httpURLConnection.getResponseCode();
        String responseMessage = httpURLConnection.getResponseMessage();
        if (responseMessage != null) {
            oooOOOO = new OooOOOO(responseCode, responseMessage);
        } else {
            OooOOOO oooOOOO2 = (OooOOOO) OooOOOO.statusCodesMap.get(Integer.valueOf(responseCode));
            if (oooOOOO2 == null) {
                oooOOOO2 = new OooOOOO(responseCode, "Unknown Status Code");
            }
            oooOOOO = oooOOOO2;
        }
        OooOOOO oooOOOO3 = oooOOOO;
        C9869SJowARcXwM sJowARcXwM = this.$callContext;
        eyd3OXAZgV eyd3oxazgv = this.$data;
        C8255OooO0o0.OooOOO0(sJowARcXwM, "callContext");
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "request");
        BufferedInputStream bufferedInputStream2 = null;
        try {
            InputStream inputStream = httpURLConnection.getInputStream();
            if (inputStream != null) {
                if (inputStream instanceof BufferedInputStream) {
                    bufferedInputStream = (BufferedInputStream) inputStream;
                    bufferedInputStream2 = bufferedInputStream;
                } else {
                    bufferedInputStream2 = new BufferedInputStream(inputStream, 8192);
                }
            }
        } catch (IOException unused) {
            InputStream errorStream = httpURLConnection.getErrorStream();
            if (errorStream != null) {
                if (errorStream instanceof BufferedInputStream) {
                    bufferedInputStream = (BufferedInputStream) errorStream;
                } else {
                    bufferedInputStream2 = new BufferedInputStream(errorStream, 8192);
                }
            }
        }
        if (bufferedInputStream2 == null || (Wja3o2vx62 = io.ktor.utils.io.jvm.javaio.R7N8DF4OVS.Wja3o2vx62(bufferedInputStream2, sJowARcXwM, C7727HISPj7KHQ7.HISPj7KHQ7())) == null) {
            R7N8DF4OVS.HISPj7KHQ7.getClass();
            HISPj7KHQ7 = io.ktor.utils.io.eyd3OXAZgV.HISPj7KHQ7();
        } else {
            HISPj7KHQ7 = HISPj7KHQ7.HISPj7KHQ7(C6887OooO0oo.HISPj7KHQ7(sJowARcXwM), Wja3o2vx62, eyd3oxazgv);
        }
        R7N8DF4OVS r7n8df4ovs = HISPj7KHQ7;
        Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
        C8255OooO0o0.OooOO0o(headerFields, "current.headerFields");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C8190OooOoO0.Wja3o2vx62(headerFields.size()));
        for (Map.Entry entry : headerFields.entrySet()) {
            String str2 = (String) entry.getKey();
            if (str2 != null) {
                Locale locale = Locale.getDefault();
                C8255OooO0o0.OooOO0o(locale, "getDefault()");
                str = str2.toLowerCase(locale);
                C8255OooO0o0.OooOO0o(str, "this as java.lang.String).toLowerCase(locale)");
            } else {
                str = "";
            }
            linkedHashMap.put(str, entry.getValue());
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            if (!OooOO0.o0000Ooo((CharSequence) entry2.getKey())) {
                linkedHashMap2.put(entry2.getKey(), entry2.getValue());
            }
        }
        OooOOO HISPj7KHQ72 = OooOOO.HTTP_1_1;
        return new BsUTWEAMAI(oooOOOO3, this.$requestTime, new C7723OooO0o0(linkedHashMap2), HISPj7KHQ72, r7n8df4ovs, this.$callContext);
    }
}
