package oOOO0O0O.o0OOOoO0;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.Pattern;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o0OOOo.C4049eyd3OXAZgV;
import oOOO0O0O.o0OOOoOo.C4097OooO0oo;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;

/* renamed from: oOOO0O0O.o0OOOoO0.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C4091HISPj7KHQ7 implements C4097OooO0oo {
    private static final String DEFAULT_API_KEY;
    private static final String EXTRAS_DELIMITER = "\\";
    private static final String EXTRAS_VERSION_MARKER = "1$";
    public static final String HISPj7KHQ7;
    private static final Set<C4049eyd3OXAZgV> SUPPORTED_ENCODINGS = Collections.unmodifiableSet(new HashSet(Arrays.asList(new C4049eyd3OXAZgV[]{new C4049eyd3OXAZgV("proto"), new C4049eyd3OXAZgV("json")})));
    public static final C4091HISPj7KHQ7 Wja3o2vx62;
    public static final C4091HISPj7KHQ7 eyd3OXAZgV;
    @Nullable
    private final String apiKey;
    @NonNull
    private final String endPoint;

    static {
        String OooOoOO = C9591OooOO0o.OooOoOO("hts/frbslgiggolai.o/0clgbthfra=snpoo", "tp:/ieaeogn.ogepscmvc/o/ac?omtjo_rt3");
        HISPj7KHQ7 = OooOoOO;
        String OooOoOO2 = C9591OooOO0o.OooOoOO("hts/frbslgigp.ogepscmv/ieo/eaybtho", "tp:/ieaeogn-agolai.o/1frlglgc/aclg");
        String OooOoOO3 = C9591OooOO0o.OooOoOO("AzSCki82AwsLzKd5O8zo", "IayckHiZRO1EFl1aGoK");
        DEFAULT_API_KEY = OooOoOO3;
        Wja3o2vx62 = new C4091HISPj7KHQ7(OooOoOO, (String) null);
        eyd3OXAZgV = new C4091HISPj7KHQ7(OooOoOO2, OooOoOO3);
    }

    public C4091HISPj7KHQ7(String str, String str2) {
        this.endPoint = str;
        this.apiKey = str2;
    }

    public static C4091HISPj7KHQ7 HISPj7KHQ7(byte[] bArr) {
        String str = new String(bArr, Charset.forName(C.UTF8_NAME));
        if (str.startsWith(EXTRAS_VERSION_MARKER)) {
            String[] split = str.substring(2).split(Pattern.quote(EXTRAS_DELIMITER), 2);
            if (split.length == 2) {
                String str2 = split[0];
                if (!str2.isEmpty()) {
                    String str3 = split[1];
                    if (str3.isEmpty()) {
                        str3 = null;
                    }
                    return new C4091HISPj7KHQ7(str2, str3);
                }
                throw new IllegalArgumentException("Missing endpoint in CCTDestination extras");
            }
            throw new IllegalArgumentException("Extra is not a valid encoded LegacyFlgDestination");
        }
        throw new IllegalArgumentException("Version marker missing from extras");
    }

    public final Set BsUTWEAMAI() {
        return SUPPORTED_ENCODINGS;
    }

    public final byte[] DxDJysLV5r() {
        String str = this.apiKey;
        if (str == null && this.endPoint == null) {
            return null;
        }
        String str2 = this.endPoint;
        if (str == null) {
            str = "";
        }
        return OooOOO0.OooO0O0(EXTRAS_VERSION_MARKER, str2, EXTRAS_DELIMITER, str).getBytes(Charset.forName(C.UTF8_NAME));
    }

    public final String Wja3o2vx62() {
        return this.apiKey;
    }

    public final String eyd3OXAZgV() {
        return this.endPoint;
    }
}
