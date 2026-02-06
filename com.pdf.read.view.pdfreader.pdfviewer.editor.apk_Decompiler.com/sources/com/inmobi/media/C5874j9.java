package com.inmobi.media;

import com.ironsource.d9;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import oOOO0O0O.oO0oOo00.OooOO0;
import oOOO0O0O.oO0oOo00.eyd3OXAZgV;

/* renamed from: com.inmobi.media.j9  reason: case insensitive filesystem */
public abstract class C5874j9 {
    public static final boolean a(C5921mb mbVar) {
        String str;
        C8255OooO0o0.OooOOO0(mbVar, "<this>");
        HashMap hashMap = mbVar.c;
        if (hashMap == null || (str = (String) hashMap.get("Content-Encoding")) == null || !OooOO0.o0Oo0oo(str, "gzip", false)) {
            return false;
        }
        return true;
    }

    public static final String a(String str, HashMap hashMap) {
        C8255OooO0o0.OooOOO0(str, "url");
        if (hashMap == null) {
            return str;
        }
        C5964p9.a(hashMap);
        String a = C5964p9.a(d9.i.c, (Map) hashMap);
        StringBuilder sb = new StringBuilder(str);
        int length = a.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = C8255OooO0o0.OooOOo(a.charAt(!z ? i : length), 32) <= 0;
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
        if (a.subSequence(i, length + 1).toString().length() > 0) {
            if (!OooOO0.o0Oo0oo(str, "?", false)) {
                sb.append("?");
            }
            if (!C8337OooOOo0.o00O0O(str, d9.i.c, false) && !C8337OooOOo0.o00O0O(str, "?", false)) {
                sb.append(d9.i.c);
            }
            sb.append(a);
        }
        String sb2 = sb.toString();
        C8255OooO0o0.OooOO0o(sb2, "toString(...)");
        return sb2;
    }

    public static final String a(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return "";
        }
        try {
            return new String(bArr, eyd3OXAZgV.HISPj7KHQ7);
        } catch (UnsupportedEncodingException | Exception unused) {
            return "";
        }
    }
}
