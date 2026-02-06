package io.ktor.util;

import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.HISPj7KHQ7;
import kotlinx.coroutines.channels.BufferOverflow;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oO0.OooOO0O;
import oOOO0O0O.oO0oOoO0.C8366OooOo00;
import oOOO0O0O.oO0oOoO0.C8374OooOooO;
import oOOO0O0O.oO0oOoO0.C8390OoooO0O;
import oOOO0O0O.oO0oOoO0.C8395OoooOoO;
import oOOO0O0O.oO0oOoO0.o00Ooo;
import oOOO0O0O.oO0oOooo.C8515BsUTWEAMAI;
import oOOO0O0O.oOOOOo00.Wja3o2vx62;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;

public abstract class R7N8DF4OVS {
    private static final int INSECURE_NONCE_COUNT_FACTOR = 4;
    @NotNull
    private static final C8366OooOo00 NonceGeneratorCoroutineName;
    private static final int SECURE_NONCE_COUNT = 8;
    @NotNull
    private static final List<String> SECURE_RANDOM_PROVIDERS = OooOO0O.o00Ooo("NativePRNGNonBlocking", "WINDOWS-PRNG", "DRBG");
    private static final int SECURE_RESEED_PERIOD = 30000;
    @NotNull
    private static final String SHA1PRNG = "SHA1PRNG";
    @NotNull
    private static final C8395OoooOoO nonceGeneratorJob;
    @NotNull
    private static final C8515BsUTWEAMAI seedChannel = C4651Wja3o2vx62.HISPj7KHQ7(1024, 6, (BufferOverflow) null);

    static {
        C8366OooOo00 oooOo00 = new C8366OooOo00("nonce-generator");
        NonceGeneratorCoroutineName = oooOo00;
        nonceGeneratorJob = HISPj7KHQ7.cWbN6pumKk(C8390OoooO0O.o0000OO0, C8374OooOooO.Wja3o2vx62().plus(o00Ooo.o0000OO0).plus(oooOo00), CoroutineStart.LAZY, new NonceKt$nonceGeneratorJob$1((C9872eyd3OXAZgV<? super NonceKt$nonceGeneratorJob$1>) null));
    }

    public static final C8515BsUTWEAMAI DxDJysLV5r() {
        return seedChannel;
    }

    public static final SecureRandom HISPj7KHQ7() {
        SecureRandom eyd3OXAZgV;
        String property = System.getProperty("io.ktor.random.secure.random.provider");
        if (property != null && (eyd3OXAZgV = eyd3OXAZgV(property)) != null) {
            return eyd3OXAZgV;
        }
        for (String eyd3OXAZgV2 : SECURE_RANDOM_PROVIDERS) {
            SecureRandom eyd3OXAZgV3 = eyd3OXAZgV(eyd3OXAZgV2);
            if (eyd3OXAZgV3 != null) {
                return eyd3OXAZgV3;
            }
        }
        oOOO0O0O.oOOOOo00.HISPj7KHQ7 DxDJysLV5r = Wja3o2vx62.DxDJysLV5r("io.ktor.util.random");
        DxDJysLV5r.warn("None of the " + OooOO0.o0000O0O(SECURE_RANDOM_PROVIDERS, ", ", (String) null, (String) null, (Function1) null, 62) + " found, fallback to default");
        SecureRandom eyd3OXAZgV4 = eyd3OXAZgV((String) null);
        if (eyd3OXAZgV4 != null) {
            return eyd3OXAZgV4;
        }
        throw new IllegalStateException("No SecureRandom implementation found".toString());
    }

    public static final void Wja3o2vx62() {
        nonceGeneratorJob.start();
    }

    public static final SecureRandom eyd3OXAZgV(String str) {
        if (str == null) {
            return new SecureRandom();
        }
        try {
            return SecureRandom.getInstance(str);
        } catch (NoSuchAlgorithmException unused) {
            return null;
        }
    }
}
