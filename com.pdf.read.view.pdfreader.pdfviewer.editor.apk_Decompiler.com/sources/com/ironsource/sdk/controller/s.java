package com.ironsource.sdk.controller;

import com.inmobi.commons.core.configs.AdConfig;
import com.ironsource.ln;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.q9;
import java.security.MessageDigest;
import java.util.UUID;

final class s {

    /* renamed from: b  reason: collision with root package name */
    private static final String f5184b = "MD5";
    private String a;

    public s(String str) {
        this.a = str;
    }

    public static String a() {
        return UUID.randomUUID().toString();
    }

    public String b() {
        return this.a;
    }

    private String a(String str) {
        try {
            return ln.a(str);
        } catch (Exception e) {
            q9.d().a((Throwable) e);
            IronLog.INTERNAL.error(e.toString());
            return b(str);
        }
    }

    private String b(String str) {
        try {
            MessageDigest instance = MessageDigest.getInstance("MD5");
            instance.update(str.getBytes());
            return a(instance.digest());
        } catch (Exception e) {
            q9.d().a((Throwable) e);
            IronLog.INTERNAL.error(e.toString());
            return "";
        }
    }

    private String a(byte[] bArr) throws Exception {
        StringBuilder sb = new StringBuilder();
        for (byte b2 : bArr) {
            String hexString = Integer.toHexString(b2 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
            if (hexString.length() < 2) {
                hexString = "0".concat(hexString);
            }
            sb.append(hexString);
        }
        return sb.toString();
    }

    public boolean a(String str, String str2, String str3) {
        try {
            return str3.equalsIgnoreCase(a(str + str2 + this.a));
        } catch (Exception e) {
            q9.d().a((Throwable) e);
            IronLog.INTERNAL.error(e.toString());
            return false;
        }
    }
}
