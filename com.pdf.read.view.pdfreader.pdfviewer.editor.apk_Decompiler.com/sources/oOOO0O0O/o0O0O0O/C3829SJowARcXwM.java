package oOOO0O0O.o0O0o0O;

import java.util.Locale;
import oOOO0O0O.o0O0o0OO.C3834DxDJysLV5r;

/* renamed from: oOOO0O0O.o0O0o0O.SJowARcXwM  reason: case insensitive filesystem */
public final class C3829SJowARcXwM {
    private final String a;

    /* renamed from: b  reason: collision with root package name */
    private final String f4106b;
    private final C3834DxDJysLV5r c;
    private final int d;

    public C3829SJowARcXwM(String str, String str2, C3834DxDJysLV5r dxDJysLV5r, int i) {
        if (str == null) {
            throw new NullPointerException("clientIdentifier");
        } else if (dxDJysLV5r == null) {
            throw new NullPointerException("httpRequestor");
        } else if (i >= 0) {
            this.a = str;
            if (str2 == null) {
                str2 = null;
            } else if (str2.contains("_") && !str2.startsWith("_")) {
                String[] split = str2.split("_", 3);
                Locale locale = new Locale(split[0], split[1], split.length == 3 ? split[2] : "");
                StringBuilder sb = new StringBuilder();
                sb.append(locale.getLanguage().toLowerCase());
                if (!locale.getCountry().isEmpty()) {
                    sb.append("-");
                    sb.append(locale.getCountry().toUpperCase());
                }
                str2 = sb.toString();
            }
            this.f4106b = str2;
            this.c = dxDJysLV5r;
            this.d = i;
        } else {
            throw new IllegalArgumentException("maxRetries");
        }
    }

    public final int DxDJysLV5r() {
        return this.d;
    }

    public final String HISPj7KHQ7() {
        return this.a;
    }

    public final String Wja3o2vx62() {
        return this.f4106b;
    }

    public final C3834DxDJysLV5r eyd3OXAZgV() {
        return this.c;
    }
}
