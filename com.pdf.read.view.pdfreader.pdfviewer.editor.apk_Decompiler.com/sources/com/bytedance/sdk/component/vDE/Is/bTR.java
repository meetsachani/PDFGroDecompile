package com.bytedance.sdk.component.vDE.Is;

import com.bytedance.sdk.component.vDE.Is.vDE.VH;
import com.facebook.gamingservices.internal.TournamentShareDialogURIBuilder;
import com.inmobi.commons.core.configs.AdConfig;
import com.ironsource.dc;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00oO0o.C3038OoooO;
import okhttp3.HttpUrl;
import org.slf4j.Marker;

public final class bTR {
    private static final char[] EM = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    private final List<String> Da;
    final int Eq;
    final String Is;
    private final String VH;
    private final List<String> bTR;
    private final String eV;
    private final String nO;
    private final String rJU;
    final String vDE;

    public static final class Is {
        String Da;
        String EM;
        String Eq = "";
        String Is;
        List<String> bTR;
        int eV = -1;
        final List<String> rJU;
        String vDE = "";

        /* renamed from: com.bytedance.sdk.component.vDE.Is.bTR$Is$Is  reason: collision with other inner class name */
        public enum C0062Is {
            SUCCESS,
            MISSING_SCHEME,
            UNSUPPORTED_SCHEME,
            INVALID_PORT,
            INVALID_HOST
        }

        public Is() {
            ArrayList arrayList = new ArrayList();
            this.rJU = arrayList;
            arrayList.add("");
        }

        private boolean eV(String str) {
            return str.equals(".") || str.equalsIgnoreCase("%2e");
        }

        private boolean rJU(String str) {
            return str.equals("..") || str.equalsIgnoreCase("%2e.") || str.equalsIgnoreCase(".%2e") || str.equalsIgnoreCase("%2e%2e");
        }

        public Is EM(String str) {
            this.bTR = str != null ? bTR.vDE(bTR.Is(str, HttpUrl.QUERY_ENCODE_SET, true, false, true, true)) : null;
            return this;
        }

        public Is Eq(String str) {
            if (str != null) {
                return Is(str, true);
            }
            throw new NullPointerException("encodedPathSegments == null");
        }

        public Is Is(String str) {
            if (str != null) {
                if (str.equalsIgnoreCase("http")) {
                    this.Is = "http";
                } else if (str.equalsIgnoreCase(TournamentShareDialogURIBuilder.scheme)) {
                    this.Is = TournamentShareDialogURIBuilder.scheme;
                } else {
                    throw new IllegalArgumentException("unexpected scheme: ".concat(str));
                }
                return this;
            }
            throw new NullPointerException("scheme == null");
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(this.Is);
            sb.append("://");
            if (!this.vDE.isEmpty() || !this.Eq.isEmpty()) {
                sb.append(this.vDE);
                if (!this.Eq.isEmpty()) {
                    sb.append(':');
                    sb.append(this.Eq);
                }
                sb.append('@');
            }
            if (this.EM.indexOf(58) != -1) {
                sb.append('[');
                sb.append(this.EM);
                sb.append(']');
            } else {
                sb.append(this.EM);
            }
            int Is2 = Is();
            if (Is2 != bTR.Is(this.Is)) {
                sb.append(':');
                sb.append(Is2);
            }
            bTR.Is(sb, this.rJU);
            if (this.bTR != null) {
                sb.append('?');
                bTR.vDE(sb, this.bTR);
            }
            if (this.Da != null) {
                sb.append('#');
                sb.append(this.Da);
            }
            return sb.toString();
        }

        public Is vDE(String str) {
            if (str != null) {
                String eV2 = eV(str, 0, str.length());
                if (eV2 != null) {
                    this.EM = eV2;
                    return this;
                }
                throw new IllegalArgumentException("unexpected host: ".concat(str));
            }
            throw new NullPointerException("host == null");
        }

        private static String eV(String str, int i, int i2) {
            return VH.Is(bTR.Is(str, i, i2, false));
        }

        private static int EM(String str, int i, int i2) {
            while (i < i2) {
                char charAt = str.charAt(i);
                if (charAt == ':') {
                    return i;
                }
                if (charAt == '[') {
                    do {
                        i++;
                        if (i >= i2) {
                            break;
                        }
                    } while (str.charAt(i) == ']');
                }
                i++;
            }
            return i2;
        }

        private void Eq() {
            List<String> list = this.rJU;
            if (!list.remove(list.size() - 1).isEmpty() || this.rJU.isEmpty()) {
                this.rJU.add("");
                return;
            }
            List<String> list2 = this.rJU;
            list2.set(list2.size() - 1, "");
        }

        private static int rJU(String str, int i, int i2) {
            try {
                int parseInt = Integer.parseInt(bTR.Is(str, i, i2, "", false, false, false, true, (Charset) null));
                if (parseInt <= 0 || parseInt > 65535) {
                    return -1;
                }
                return parseInt;
            } catch (NumberFormatException unused) {
            }
        }

        public bTR vDE() {
            if (this.Is == null) {
                throw new IllegalStateException("scheme == null");
            } else if (this.EM != null) {
                return new bTR(this);
            } else {
                throw new IllegalStateException("host == null");
            }
        }

        private static int Eq(String str, int i, int i2) {
            int i3 = 0;
            while (i < i2) {
                char charAt = str.charAt(i);
                if (charAt != '\\' && charAt != '/') {
                    break;
                }
                i3++;
                i++;
            }
            return i3;
        }

        public int Is() {
            int i = this.eV;
            return i != -1 ? i : bTR.Is(this.Is);
        }

        private Is Is(String str, boolean z) {
            int i = 0;
            do {
                int Is2 = VH.Is(str, i, str.length(), "/\\");
                Is(str, i, Is2, Is2 < str.length(), z);
                i = Is2 + 1;
            } while (i <= str.length());
            return this;
        }

        private static int vDE(String str, int i, int i2) {
            if (i2 - i < 2) {
                return -1;
            }
            char charAt = str.charAt(i);
            if ((charAt >= 'a' && charAt <= 'z') || (charAt >= 'A' && charAt <= 'Z')) {
                while (true) {
                    i++;
                    if (i >= i2) {
                        break;
                    }
                    char charAt2 = str.charAt(i);
                    if ((charAt2 < 'a' || charAt2 > 'z') && ((charAt2 < 'A' || charAt2 > 'Z') && !((charAt2 >= '0' && charAt2 <= '9') || charAt2 == '+' || charAt2 == '-' || charAt2 == '.'))) {
                        if (charAt2 == ':') {
                            return i;
                        }
                    }
                }
            }
            return -1;
        }

        public Is Is(String str, String str2) {
            if (str != null) {
                if (this.bTR == null) {
                    this.bTR = new ArrayList();
                }
                this.bTR.add(bTR.Is(str, HttpUrl.QUERY_COMPONENT_REENCODE_SET, true, false, true, true));
                this.bTR.add(str2 != null ? bTR.Is(str2, HttpUrl.QUERY_COMPONENT_REENCODE_SET, true, false, true, true) : null);
                return this;
            }
            throw new NullPointerException("encodedName == null");
        }

        public C0062Is Is(bTR btr, String str) {
            int Is2;
            int i;
            bTR btr2 = btr;
            String str2 = str;
            int Is3 = VH.Is(str2, 0, str.length());
            int vDE2 = VH.vDE(str2, Is3, str.length());
            if (vDE(str2, Is3, vDE2) != -1) {
                if (str.regionMatches(true, Is3, "https:", 0, 6)) {
                    this.Is = TournamentShareDialogURIBuilder.scheme;
                    Is3 += 6;
                } else if (!str.regionMatches(true, Is3, "http:", 0, 5)) {
                    return C0062Is.UNSUPPORTED_SCHEME;
                } else {
                    this.Is = "http";
                    Is3 += 5;
                }
            } else if (btr2 == null) {
                return C0062Is.MISSING_SCHEME;
            } else {
                this.Is = btr2.Is;
            }
            int Eq2 = Eq(str2, Is3, vDE2);
            char c = '?';
            char c2 = '#';
            if (Eq2 >= 2 || btr2 == null || !btr2.Is.equals(this.Is)) {
                boolean z = false;
                boolean z2 = false;
                int i2 = Is3 + Eq2;
                while (true) {
                    Is2 = VH.Is(str2, i2, vDE2, "@/\\?#");
                    char charAt = Is2 != vDE2 ? str2.charAt(Is2) : 65535;
                    if (charAt == 65535 || charAt == c2 || charAt == '/' || charAt == '\\' || charAt == c) {
                        int i3 = Is2;
                        int EM2 = EM(str2, i2, i3);
                        int i4 = EM2 + 1;
                    } else if (charAt == '@') {
                        if (!z) {
                            int Is4 = VH.Is(str2, i2, Is2, ':');
                            int i5 = Is4;
                            String str3 = "%40";
                            i = Is2;
                            String Is5 = bTR.Is(str, i2, Is4, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, (Charset) null);
                            if (z2) {
                                Is5 = C0810OooO0o.OooOO0O(new StringBuilder(), this.vDE, str3, Is5);
                            }
                            this.vDE = Is5;
                            if (i5 != i) {
                                this.Eq = bTR.Is(str, i5 + 1, i, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, (Charset) null);
                                z = true;
                            }
                            z2 = true;
                        } else {
                            i = Is2;
                            this.Eq += "%40" + bTR.Is(str, i2, i, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, (Charset) null);
                        }
                        i2 = i + 1;
                        c = '?';
                        c2 = '#';
                    }
                }
                int i32 = Is2;
                int EM22 = EM(str2, i2, i32);
                int i42 = EM22 + 1;
                if (i42 < i32) {
                    this.EM = eV(str2, i2, EM22);
                    int rJU2 = rJU(str2, i42, i32);
                    this.eV = rJU2;
                    if (rJU2 == -1) {
                        return C0062Is.INVALID_PORT;
                    }
                } else {
                    this.EM = eV(str2, i2, EM22);
                    this.eV = bTR.Is(this.Is);
                }
                if (this.EM == null) {
                    return C0062Is.INVALID_HOST;
                }
                Is3 = i32;
            } else {
                this.vDE = btr.vDE();
                this.Eq = btr.Eq();
                this.EM = btr2.vDE;
                this.eV = btr2.Eq;
                this.rJU.clear();
                this.rJU.addAll(btr.EM());
                if (Is3 == vDE2 || str2.charAt(Is3) == '#') {
                    EM(btr.eV());
                }
            }
            int Is6 = VH.Is(str2, Is3, vDE2, "?#");
            Is(str2, Is3, Is6);
            if (Is6 < vDE2 && str2.charAt(Is6) == '?') {
                int Is7 = VH.Is(str2, Is6, vDE2, '#');
                this.bTR = bTR.vDE(bTR.Is(str, Is6 + 1, Is7, HttpUrl.QUERY_ENCODE_SET, true, false, true, true, (Charset) null));
                Is6 = Is7;
            }
            if (Is6 < vDE2 && str2.charAt(Is6) == '#') {
                this.Da = bTR.Is(str, 1 + Is6, vDE2, "", true, false, false, false, (Charset) null);
            }
            return C0062Is.SUCCESS;
        }

        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:47)
            	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:81)
            */
        /* JADX WARNING: Removed duplicated region for block: B:11:0x002e  */
        /* JADX WARNING: Removed duplicated region for block: B:19:0x0044 A[SYNTHETIC] */
        private void Is(java.lang.String r11, int r12, int r13) {
            /*
                r10 = this;
                if (r12 != r13) goto L_0x0003
                return
            L_0x0003:
                char r0 = r11.charAt(r12)
                r1 = 47
                java.lang.String r2 = ""
                r3 = 1
                if (r0 == r1) goto L_0x001f
                r1 = 92
                if (r0 != r1) goto L_0x0013
                goto L_0x001f
            L_0x0013:
                java.util.List<java.lang.String> r0 = r10.rJU
                int r1 = r0.size()
                int r1 = r1 - r3
                r0.set(r1, r2)
            L_0x001d:
                r6 = r12
                goto L_0x002c
            L_0x001f:
                java.util.List<java.lang.String> r0 = r10.rJU
                r0.clear()
                java.util.List<java.lang.String> r0 = r10.rJU
                r0.add(r2)
            L_0x0029:
                int r12 = r12 + 1
                goto L_0x001d
            L_0x002c:
                if (r6 >= r13) goto L_0x0044
                java.lang.String r12 = "/\\"
                int r12 = com.bytedance.sdk.component.vDE.Is.vDE.VH.Is((java.lang.String) r11, (int) r6, (int) r13, (java.lang.String) r12)
                if (r12 >= r13) goto L_0x0038
                r0 = r3
                goto L_0x0039
            L_0x0038:
                r0 = 0
            L_0x0039:
                r9 = 1
                r4 = r10
                r5 = r11
                r7 = r12
                r8 = r0
                r4.Is(r5, r6, r7, r8, r9)
                if (r0 == 0) goto L_0x001d
                goto L_0x0029
            L_0x0044:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.vDE.Is.bTR.Is.Is(java.lang.String, int, int):void");
        }

        private void Is(String str, int i, int i2, boolean z, boolean z2) {
            String Is2 = bTR.Is(str, i, i2, HttpUrl.PATH_SEGMENT_ENCODE_SET, z2, false, false, true, (Charset) null);
            if (!eV(Is2)) {
                if (rJU(Is2)) {
                    Eq();
                    return;
                }
                if (((String) C3038OoooO.OooO00o(1, this.rJU)).isEmpty()) {
                    List<String> list = this.rJU;
                    list.set(list.size() - 1, Is2);
                } else {
                    this.rJU.add(Is2);
                }
                if (z) {
                    this.rJU.add("");
                }
            }
        }
    }

    public bTR(Is is) {
        this.Is = is.Is;
        this.eV = Is(is.vDE, false);
        this.rJU = Is(is.Eq, false);
        this.vDE = is.EM;
        this.Eq = is.Is();
        this.bTR = Is(is.rJU, false);
        List<String> list = is.bTR;
        String str = null;
        this.Da = list != null ? Is(list, true) : null;
        String str2 = is.Da;
        this.VH = str2 != null ? Is(str2, false) : str;
        this.nO = is.toString();
    }

    public List<String> EM() {
        int indexOf = this.nO.indexOf(47, this.Is.length() + 3);
        String str = this.nO;
        int Is2 = VH.Is(str, indexOf, str.length(), "?#");
        ArrayList arrayList = new ArrayList();
        while (indexOf < Is2) {
            int i = indexOf + 1;
            int Is3 = VH.Is(this.nO, i, Is2, '/');
            arrayList.add(this.nO.substring(i, Is3));
            indexOf = Is3;
        }
        return arrayList;
    }

    public String Eq() {
        if (this.rJU.isEmpty()) {
            return "";
        }
        int indexOf = this.nO.indexOf(64);
        return this.nO.substring(this.nO.indexOf(58, this.Is.length() + 3) + 1, indexOf);
    }

    public URL Is() {
        try {
            return new URL(this.nO);
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }
    }

    public String eV() {
        if (this.Da == null) {
            return null;
        }
        int indexOf = this.nO.indexOf(63) + 1;
        String str = this.nO;
        return this.nO.substring(indexOf, VH.Is(str, indexOf, str.length(), '#'));
    }

    public boolean equals(Object obj) {
        return (obj instanceof bTR) && ((bTR) obj).nO.equals(this.nO);
    }

    public int hashCode() {
        return this.nO.hashCode();
    }

    public String toString() {
        return this.nO;
    }

    public String vDE() {
        if (this.eV.isEmpty()) {
            return "";
        }
        int length = this.Is.length() + 3;
        String str = this.nO;
        return this.nO.substring(length, VH.Is(str, length, str.length(), ":@"));
    }

    public static int Is(String str) {
        if (str.equals("http")) {
            return 80;
        }
        return str.equals(TournamentShareDialogURIBuilder.scheme) ? 443 : -1;
    }

    public static bTR Eq(String str) {
        Is is = new Is();
        if (is.Is((bTR) null, str) == Is.C0062Is.SUCCESS) {
            return is.vDE();
        }
        return null;
    }

    public static void Is(StringBuilder sb, List<String> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            sb.append('/');
            sb.append(list.get(i));
        }
    }

    public static void vDE(StringBuilder sb, List<String> list) {
        int size = list.size();
        for (int i = 0; i < size; i += 2) {
            String str = list.get(i);
            String str2 = list.get(i + 1);
            if (i > 0) {
                sb.append('&');
            }
            sb.append(str);
            if (str2 != null) {
                sb.append(dc.T);
                sb.append(str2);
            }
        }
    }

    public static String Is(String str, boolean z) {
        return Is(str, 0, str.length(), z);
    }

    private List<String> Is(List<String> list, boolean z) {
        int size = list.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            String str = list.get(i);
            arrayList.add(str != null ? Is(str, z) : null);
        }
        return Collections.unmodifiableList(arrayList);
    }

    public static List<String> vDE(String str) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i <= str.length()) {
            int indexOf = str.indexOf(38, i);
            if (indexOf == -1) {
                indexOf = str.length();
            }
            int indexOf2 = str.indexOf(61, i);
            if (indexOf2 == -1 || indexOf2 > indexOf) {
                arrayList.add(str.substring(i, indexOf));
                arrayList.add((Object) null);
            } else {
                arrayList.add(str.substring(i, indexOf2));
                arrayList.add(str.substring(indexOf2 + 1, indexOf));
            }
            i = indexOf + 1;
        }
        return arrayList;
    }

    public static String Is(String str, int i, int i2, boolean z) {
        for (int i3 = i; i3 < i2; i3++) {
            char charAt = str.charAt(i3);
            if (charAt == '%' || (charAt == '+' && z)) {
                com.bytedance.sdk.component.vDE.Is.vDE.Is is = new com.bytedance.sdk.component.vDE.Is.vDE.Is();
                is.Is(str, i, i3);
                Is(is, str, i3, i2, z);
                return is.Eq();
            }
        }
        return str.substring(i, i2);
    }

    public static void Is(com.bytedance.sdk.component.vDE.Is.vDE.Is is, String str, int i, int i2, boolean z) {
        int i3;
        while (i < i2) {
            int codePointAt = str.codePointAt(i);
            if (codePointAt == 37 && (i3 = i + 2) < i2) {
                int Is2 = VH.Is(str.charAt(i + 1));
                int Is3 = VH.Is(str.charAt(i3));
                if (!(Is2 == -1 || Is3 == -1)) {
                    is.vDE((Is2 << 4) + Is3);
                    i = i3;
                    i += Character.charCount(codePointAt);
                }
            } else if (codePointAt == 43 && z) {
                is.vDE(32);
                i += Character.charCount(codePointAt);
            }
            is.Is(codePointAt);
            i += Character.charCount(codePointAt);
        }
    }

    public static boolean Is(String str, int i, int i2) {
        int i3 = i + 2;
        if (i3 >= i2 || str.charAt(i) != '%' || VH.Is(str.charAt(i + 1)) == -1 || VH.Is(str.charAt(i3)) == -1) {
            return false;
        }
        return true;
    }

    public static String Is(String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset) {
        String str3 = str;
        int i3 = i2;
        int i4 = i;
        while (i4 < i3) {
            int codePointAt = str.codePointAt(i4);
            if (codePointAt < 32 || codePointAt == 127 || (codePointAt >= 128 && z4)) {
                String str4 = str2;
            } else {
                String str5 = str2;
                if (str2.indexOf(codePointAt) == -1 && ((codePointAt != 37 || (z && (!z2 || Is(str, i4, i2)))) && (codePointAt != 43 || !z3))) {
                    i4 += Character.charCount(codePointAt);
                }
            }
            com.bytedance.sdk.component.vDE.Is.vDE.Is is = new com.bytedance.sdk.component.vDE.Is.vDE.Is();
            int i5 = i;
            is.Is(str, i, i4);
            Is(is, str, i4, i2, str2, z, z2, z3, z4, charset);
            return is.Eq();
        }
        int i6 = i;
        return str.substring(i, i2);
    }

    public static void Is(com.bytedance.sdk.component.vDE.Is.vDE.Is is, String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset) {
        com.bytedance.sdk.component.vDE.Is.vDE.Is is2 = null;
        while (i < i2) {
            int codePointAt = str.codePointAt(i);
            if (!z || !(codePointAt == 9 || codePointAt == 10 || codePointAt == 12 || codePointAt == 13)) {
                if (codePointAt == 43 && z3) {
                    is.Is(z ? Marker.ANY_NON_NULL_MARKER : "%2B");
                } else if (codePointAt < 32 || codePointAt == 127 || ((codePointAt >= 128 && z4) || str2.indexOf(codePointAt) != -1 || (codePointAt == 37 && (!z || (z2 && !Is(str, i, i2)))))) {
                    if (is2 == null) {
                        is2 = new com.bytedance.sdk.component.vDE.Is.vDE.Is();
                    }
                    if (charset == null || charset.equals(VH.Is)) {
                        is2.Is(codePointAt);
                    } else {
                        is2.Is(str, i, Character.charCount(codePointAt) + i, charset);
                    }
                    while (!is2.Is()) {
                        byte vDE2 = is2.vDE();
                        byte b2 = vDE2 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                        is.vDE(37);
                        char[] cArr = EM;
                        is.vDE((int) cArr[(b2 >> 4) & 15]);
                        is.vDE((int) cArr[vDE2 & 15]);
                    }
                } else {
                    is.Is(codePointAt);
                }
            }
            i += Character.charCount(codePointAt);
        }
    }

    public static String Is(String str, String str2, boolean z, boolean z2, boolean z3, boolean z4) {
        return Is(str, 0, str.length(), str2, z, z2, z3, z4, (Charset) null);
    }
}
