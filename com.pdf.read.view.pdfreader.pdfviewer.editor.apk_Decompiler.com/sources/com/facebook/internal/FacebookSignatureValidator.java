package com.facebook.internal;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Build;
import java.util.HashSet;
import oOOO0O0O.oO0oO0.C8194OooOooO;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import org.jetbrains.annotations.NotNull;

public final class FacebookSignatureValidator {
    @NotNull
    private static final String FBF_HASH = "2438bce1ddb7bd026d5ff89f598b3b5e5bb824b3";
    @NotNull
    private static final String FBI_HASH = "a4b7452e2ed8f5f191058ca7bbfd26b0d3214bfc";
    @NotNull
    private static final String FBL_HASH = "df6b721c8b4d3b6eb44c861d4415007e5a35fc95";
    @NotNull
    private static final String FBR2_HASH = "cc2751449a350f668590264ed76692694a80308a";
    @NotNull
    private static final String FBR_HASH = "8a3c4b262d721acd49a4bf97d5213199c86fa2b9";
    @NotNull
    private static final String IGR_HASH = "c56fb7d591ba6704df047fd98f535372fea00211";
    @NotNull
    public static final FacebookSignatureValidator INSTANCE = new Object();
    @NotNull
    private static final String MSR_HASH = "9b8f518b086098de3d77736f9458a3d2f6f95a37";
    @NotNull
    private static final HashSet<String> validAppSignatureHashes = C8194OooOooO.OooooO0(FBR_HASH, FBR2_HASH, FBI_HASH, FBL_HASH, MSR_HASH, FBF_HASH, IGR_HASH);

    public static final boolean validateSignature(@NotNull Context context, @NotNull String str) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(str, "packageName");
        String str2 = Build.BRAND;
        int i = context.getApplicationInfo().flags;
        C8255OooO0o0.OooOO0o(str2, "brand");
        if (C8337OooOOo0.o0ooOOo(str2, "generic", false) && (i & 2) != 0) {
            return true;
        }
        try {
            Signature[] signatureArr = context.getPackageManager().getPackageInfo(str, 64).signatures;
            if (signatureArr == null) {
                return false;
            }
            if (signatureArr.length == 0) {
                return false;
            }
            C8255OooO0o0.OooOO0o(signatureArr, "packageInfo.signatures");
            for (Signature byteArray : signatureArr) {
                HashSet<String> hashSet = validAppSignatureHashes;
                byte[] byteArray2 = byteArray.toByteArray();
                C8255OooO0o0.OooOO0o(byteArray2, "it.toByteArray()");
                if (!OooOO0.o00000(hashSet, Utility.sha1hash(byteArray2))) {
                    return false;
                }
            }
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }
}
