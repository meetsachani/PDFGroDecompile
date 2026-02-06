package com.facebook.internal.security;

import android.util.Base64;
import com.facebook.FacebookSdk;
import com.facebook.gamingservices.internal.TournamentShareDialogURIBuilder;
import java.net.URL;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.Signature;
import java.security.spec.X509EncodedKeySpec;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.Ref$ObjectRef;
import oOOO0O0O.o00O00oO.OooOo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import oOOO0O0O.oO0oOo00.eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class OidcSecurityUtil {
    @NotNull
    public static final OidcSecurityUtil INSTANCE = new Object();
    @NotNull
    private static final String OPENID_KEYS_PATH = "/.well-known/oauth/openid/keys/";
    @NotNull
    public static final String SIGNATURE_ALGORITHM_SHA256 = "SHA256withRSA";
    public static final long TIMEOUT_IN_MILLISECONDS = 5000;

    @NotNull
    public static final PublicKey getPublicKeyFromString(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "key");
        byte[] decode = Base64.decode(C8337OooOOo0.o00oO0o(C8337OooOOo0.o00oO0o(C8337OooOOo0.o00oO0o(str, "\n", "", false), "-----BEGIN PUBLIC KEY-----", "", false), "-----END PUBLIC KEY-----", "", false), 0);
        C8255OooO0o0.OooOO0o(decode, "decode(pubKeyString, Base64.DEFAULT)");
        PublicKey generatePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(decode));
        C8255OooO0o0.OooOO0o(generatePublic, "kf.generatePublic(x509publicKey)");
        return generatePublic;
    }

    /* JADX INFO: finally extract failed */
    @Nullable
    public static final String getRawKeyFromEndPoint(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "kid");
        URL url = new URL(TournamentShareDialogURIBuilder.scheme, "www." + FacebookSdk.getFacebookDomain(), OPENID_KEYS_PATH);
        ReentrantLock reentrantLock = new ReentrantLock();
        Condition newCondition = reentrantLock.newCondition();
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        FacebookSdk.getExecutor().execute(new OooOo(url, ref$ObjectRef, str, reentrantLock, newCondition, 4));
        reentrantLock.lock();
        try {
            newCondition.await(5000, TimeUnit.MILLISECONDS);
            reentrantLock.unlock();
            return (String) ref$ObjectRef.element;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public static final boolean verify(@NotNull PublicKey publicKey, @NotNull String str, @NotNull String str2) {
        C8255OooO0o0.OooOOO0(publicKey, "publicKey");
        C8255OooO0o0.OooOOO0(str, "data");
        C8255OooO0o0.OooOOO0(str2, "signature");
        try {
            Signature instance = Signature.getInstance(SIGNATURE_ALGORITHM_SHA256);
            instance.initVerify(publicKey);
            byte[] bytes = str.getBytes(eyd3OXAZgV.HISPj7KHQ7);
            C8255OooO0o0.OooOO0o(bytes, "this as java.lang.String).getBytes(charset)");
            instance.update(bytes);
            byte[] decode = Base64.decode(str2, 8);
            C8255OooO0o0.OooOO0o(decode, "decode(signature, Base64.URL_SAFE)");
            return instance.verify(decode);
        } catch (Exception unused) {
            return false;
        }
    }

    @NotNull
    public final String getOPENID_KEYS_PATH() {
        return OPENID_KEYS_PATH;
    }
}
