package com.inmobi.media;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.PowerManager;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.commons.core.configs.Config;
import com.inmobi.commons.core.configs.RootConfig;
import com.mbridge.msdk.foundation.entity.b;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URLEncoder;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import kotlin.Unit;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import org.json.JSONObject;

/* renamed from: com.inmobi.media.p9  reason: case insensitive filesystem */
public final class C5964p9 implements J2 {
    public static boolean a = ((AdConfig) V4.a(b.JSON_KEY_ADS, "null cannot be cast to non-null type com.inmobi.commons.core.configs.AdConfig", (J2) null)).getSkipNetworkValidationFeatureEnabled();

    static {
        LinkedHashMap linkedHashMap = K2.a;
        RootConfig rootConfig = (RootConfig) V4.a("root", "null cannot be cast to non-null type com.inmobi.commons.core.configs.RootConfig", (J2) null);
    }

    public final void a(Config config) {
        C8255OooO0o0.OooOOO0(config, "config");
        if (config instanceof AdConfig) {
            a = ((AdConfig) config).getSkipNetworkValidationFeatureEnabled();
        }
    }

    public static C5764c4 a(ConnectivityManager connectivityManager, boolean z) {
        Network activeNetwork = connectivityManager.getActiveNetwork();
        if (activeNetwork == null) {
            return C5764c4.p;
        }
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
        if (networkCapabilities == null) {
            return C5764c4.p;
        }
        networkCapabilities.toString();
        if (!networkCapabilities.hasCapability(12)) {
            return C5764c4.p;
        }
        if ((a && !z) || networkCapabilities.hasCapability(16)) {
            return null;
        }
        AdConfig.CustomNetworkValidation customNetworkValidation = C5913m3.a;
        if (!(customNetworkValidation != null ? customNetworkValidation.getEnabled() : false)) {
            return C5764c4.p;
        }
        C5913m3.a(activeNetwork);
        if (C5913m3.c) {
            return null;
        }
        return C5764c4.t;
    }

    public static C5764c4 a(boolean z) {
        C5764c4 c4Var;
        Context d = Kb.d();
        if (d == null) {
            return C5764c4.n;
        }
        try {
            Object systemService = d.getSystemService("connectivity");
            C8255OooO0o0.OooOO0O(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            c4Var = a((ConnectivityManager) systemService, z);
        } catch (Exception unused) {
            c4Var = C5764c4.r;
        }
        if (c4Var != null) {
            return c4Var;
        }
        Context d2 = Kb.d();
        boolean z2 = false;
        if (d2 != null) {
            try {
                Object systemService2 = d2.getSystemService("power");
                PowerManager powerManager = systemService2 instanceof PowerManager ? (PowerManager) systemService2 : null;
                if (powerManager != null) {
                    z2 = powerManager.isDeviceIdleMode();
                }
            } catch (Exception unused2) {
            }
        }
        if (z2) {
            return C5764c4.o;
        }
        return null;
    }

    public static String a(String str, Map map) {
        String str2;
        String str3;
        C8255OooO0o0.OooOOO0(str, "delimiter");
        StringBuilder sb = new StringBuilder();
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                String str4 = (String) entry.getKey();
                String str5 = (String) entry.getValue();
                if (sb.length() > 0) {
                    sb.append(str);
                }
                Locale locale = Locale.US;
                try {
                    str2 = URLEncoder.encode(str4, C.UTF8_NAME);
                    C8255OooO0o0.OooOO0o(str2, "encode(...)");
                } catch (UnsupportedEncodingException unused) {
                    str2 = "";
                }
                try {
                    str3 = URLEncoder.encode(str5, C.UTF8_NAME);
                    C8255OooO0o0.OooOO0o(str3, "encode(...)");
                } catch (UnsupportedEncodingException unused2) {
                    str3 = "";
                }
                sb.append(String.format(locale, "%s=%s", Arrays.copyOf(new Object[]{str2, str3}, 2)));
            }
        }
        String sb2 = sb.toString();
        C8255OooO0o0.OooOO0o(sb2, "toString(...)");
        return sb2;
    }

    public static void a(HashMap hashMap) {
        if (hashMap != null) {
            HashMap hashMap2 = new HashMap();
            for (Map.Entry entry : hashMap.entrySet()) {
                if (entry.getValue() != null) {
                    String str = (String) entry.getValue();
                    int length = str.length() - 1;
                    int i = 0;
                    boolean z = false;
                    while (i <= length) {
                        boolean z2 = C8255OooO0o0.OooOOo(str.charAt(!z ? i : length), 32) <= 0;
                        if (!z) {
                            if (!z2) {
                                z = true;
                            } else {
                                i++;
                            }
                        } else if (!z2) {
                            break;
                        } else {
                            length--;
                        }
                    }
                    if (str.subSequence(i, length + 1).toString().length() > 0 && entry.getKey() != null) {
                        String str2 = (String) entry.getKey();
                        int length2 = str2.length() - 1;
                        int i2 = 0;
                        boolean z3 = false;
                        while (i2 <= length2) {
                            boolean z4 = C8255OooO0o0.OooOOo(str2.charAt(!z3 ? i2 : length2), 32) <= 0;
                            if (!z3) {
                                if (!z4) {
                                    z3 = true;
                                } else {
                                    i2++;
                                }
                            } else if (!z4) {
                                break;
                            } else {
                                length2--;
                            }
                        }
                        if (str2.subSequence(i2, length2 + 1).toString().length() > 0) {
                            String str3 = (String) entry.getKey();
                            int length3 = str3.length() - 1;
                            int i3 = 0;
                            boolean z5 = false;
                            while (i3 <= length3) {
                                boolean z6 = C8255OooO0o0.OooOOo(str3.charAt(!z5 ? i3 : length3), 32) <= 0;
                                if (!z5) {
                                    if (!z6) {
                                        z5 = true;
                                    } else {
                                        i3++;
                                    }
                                } else if (!z6) {
                                    break;
                                } else {
                                    length3--;
                                }
                            }
                            String a2 = C5857i7.a(length3, 1, str3, i3);
                            String str4 = (String) entry.getValue();
                            int length4 = str4.length() - 1;
                            int i4 = 0;
                            boolean z7 = false;
                            while (i4 <= length4) {
                                boolean z8 = C8255OooO0o0.OooOOo(str4.charAt(!z7 ? i4 : length4), 32) <= 0;
                                if (!z7) {
                                    if (!z8) {
                                        z7 = true;
                                    } else {
                                        i4++;
                                    }
                                } else if (!z8) {
                                    break;
                                } else {
                                    length4--;
                                }
                            }
                            hashMap2.put(a2, C5857i7.a(length4, 1, str4, i4));
                        }
                    }
                }
            }
            hashMap.clear();
            hashMap.putAll(hashMap2);
        }
    }

    public static HashMap a(JSONObject jSONObject) {
        HashMap hashMap = new HashMap();
        if (jSONObject != null) {
            try {
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    C8255OooO0o0.OooOO0(next);
                    String string = jSONObject.getString(next);
                    C8255OooO0o0.OooOO0o(string, "getString(...)");
                    hashMap.put(next, string);
                }
            } catch (Exception unused) {
            }
        }
        return hashMap;
    }

    public static String a(String str, HashMap hashMap) {
        C8255OooO0o0.OooOOO0(str, "url");
        if (hashMap != null && !hashMap.isEmpty()) {
            for (Map.Entry entry : hashMap.entrySet()) {
                str = C8337OooOOo0.o00oO0o(str, (String) entry.getKey(), (String) entry.getValue(), false);
            }
        }
        return str;
    }

    public static byte[] a(byte[] bArr) {
        GZIPInputStream gZIPInputStream;
        C8255OooO0o0.OooOOO0(bArr, "compressedData");
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        GZIPInputStream gZIPInputStream2 = null;
        try {
            gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
            try {
                bArr = a((InputStream) gZIPInputStream);
            } catch (IOException e) {
                GZIPInputStream gZIPInputStream3 = gZIPInputStream;
                e = e;
                gZIPInputStream2 = gZIPInputStream3;
                try {
                    I6.a((byte) 2, "p9", "Failed to decompress response", e);
                    gZIPInputStream = gZIPInputStream2;
                    a((Closeable) byteArrayInputStream);
                    a((Closeable) gZIPInputStream);
                    return bArr;
                } catch (Throwable th) {
                    th = th;
                    a((Closeable) byteArrayInputStream);
                    a((Closeable) gZIPInputStream2);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                gZIPInputStream2 = gZIPInputStream;
                a((Closeable) byteArrayInputStream);
                a((Closeable) gZIPInputStream2);
                throw th;
            }
        } catch (IOException e2) {
            e = e2;
            I6.a((byte) 2, "p9", "Failed to decompress response", e);
            gZIPInputStream = gZIPInputStream2;
            a((Closeable) byteArrayInputStream);
            a((Closeable) gZIPInputStream);
            return bArr;
        }
        a((Closeable) byteArrayInputStream);
        a((Closeable) gZIPInputStream);
        return bArr;
    }

    public static byte[] a(InputStream inputStream) {
        C8255OooO0o0.OooOOO0(inputStream, "input");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[4096];
        while (true) {
            try {
                int read = inputStream.read(bArr);
                Unit unit = Unit.INSTANCE;
                if (-1 != read) {
                    byteArrayOutputStream.write(bArr, 0, read);
                } else {
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    C8255OooO0o0.OooOO0(byteArray);
                    a((Closeable) byteArrayOutputStream);
                    return byteArray;
                }
            } catch (Throwable th) {
                a((Closeable) byteArrayOutputStream);
                throw th;
            }
        }
    }

    public static void a(HttpURLConnection httpURLConnection) {
        InputStream inputStream;
        InputStream inputStream2 = null;
        if (httpURLConnection != null) {
            try {
                inputStream = httpURLConnection.getInputStream();
            } catch (Error | Exception unused) {
                return;
            }
        } else {
            inputStream = null;
        }
        a((Closeable) inputStream);
        if (httpURLConnection != null) {
            inputStream2 = httpURLConnection.getErrorStream();
        }
        a((Closeable) inputStream2);
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
    }

    public static final void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException | Error | Exception unused) {
            }
        }
    }
}
