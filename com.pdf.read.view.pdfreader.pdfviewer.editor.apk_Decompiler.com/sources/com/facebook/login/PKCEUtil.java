package com.facebook.login;

import android.os.Bundle;
import android.util.Base64;
import com.facebook.AccessToken;
import com.facebook.FacebookException;
import com.facebook.FacebookSdk;
import com.facebook.GraphRequest;
import com.facebook.HttpMethod;
import com.facebook.internal.ServerProtocol;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function1;
import kotlin.random.HISPj7KHQ7;
import kotlin.random.Random$Default;
import kotlin.text.Regex;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOoO.C8297HISPj7KHQ7;
import oOOO0O0O.oO0oOOoO.C8301R7N8DF4OVS;
import oOOO0O0O.oO0oOo00.eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class PKCEUtil {
    @NotNull
    public static final PKCEUtil INSTANCE = new Object();

    @NotNull
    public static final GraphRequest createCodeExchangeRequest(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        C8255OooO0o0.OooOOO0(str, "authorizationCode");
        C8255OooO0o0.OooOOO0(str2, "redirectUri");
        C8255OooO0o0.OooOOO0(str3, "codeVerifier");
        Bundle bundle = new Bundle();
        bundle.putString("code", str);
        bundle.putString("client_id", FacebookSdk.getApplicationId());
        bundle.putString(ServerProtocol.DIALOG_PARAM_REDIRECT_URI, str2);
        bundle.putString("code_verifier", str3);
        GraphRequest newGraphPathRequest = GraphRequest.Companion.newGraphPathRequest((AccessToken) null, "oauth/access_token", (GraphRequest.Callback) null);
        newGraphPathRequest.setHttpMethod(HttpMethod.GET);
        newGraphPathRequest.setParameters(bundle);
        return newGraphPathRequest;
    }

    @NotNull
    public static final String generateCodeChallenge(@NotNull String str, @NotNull CodeChallengeMethod codeChallengeMethod) throws FacebookException {
        C8255OooO0o0.OooOOO0(str, "codeVerifier");
        C8255OooO0o0.OooOOO0(codeChallengeMethod, "codeChallengeMethod");
        if (!isValidCodeVerifier(str)) {
            throw new FacebookException("Invalid Code Verifier.");
        } else if (codeChallengeMethod == CodeChallengeMethod.PLAIN) {
            return str;
        } else {
            try {
                byte[] bytes = str.getBytes(eyd3OXAZgV.Wja3o2vx62);
                C8255OooO0o0.OooOO0o(bytes, "this as java.lang.String).getBytes(charset)");
                MessageDigest instance = MessageDigest.getInstance("SHA-256");
                instance.update(bytes, 0, bytes.length);
                String encodeToString = Base64.encodeToString(instance.digest(), 11);
                C8255OooO0o0.OooOO0o(encodeToString, "{\n      // try to genera… or Base64.NO_WRAP)\n    }");
                return encodeToString;
            } catch (Exception e) {
                throw new FacebookException((Throwable) e);
            }
        }
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.oO0oOOoO.SJowARcXwM, oOOO0O0O.oO0oOOoO.R7N8DF4OVS] */
    /* JADX WARNING: type inference failed for: r1v3, types: [oOOO0O0O.oO0oOOoO.HISPj7KHQ7, oOOO0O0O.oO0oOOoO.eyd3OXAZgV] */
    /* JADX WARNING: type inference failed for: r3v2, types: [oOOO0O0O.oO0oOOoO.HISPj7KHQ7, oOOO0O0O.oO0oOOoO.eyd3OXAZgV] */
    @NotNull
    public static final String generateCodeVerifier() {
        ? r7n8df4ovs = new C8301R7N8DF4OVS(43, 128, 1);
        Random$Default random$Default = HISPj7KHQ7.Default;
        C8255OooO0o0.OooOOO0(random$Default, "random");
        try {
            int oo0o0Oo = C5505OooOOO0.oo0o0Oo(random$Default, r7n8df4ovs);
            ArrayList o0000Oo0 = OooOO0.o0000Oo0('~', OooOO0.o0000Oo0('_', OooOO0.o0000Oo0('.', OooOO0.o0000Oo0('-', OooOO0.o0000OOo(new C8297HISPj7KHQ7('0', '9'), OooOO0.o0000Oo(new C8297HISPj7KHQ7('a', 'z'), new C8297HISPj7KHQ7('A', 'Z')))))));
            ArrayList arrayList = new ArrayList(oo0o0Oo);
            int i = 0;
            while (i < oo0o0Oo) {
                Random$Default random$Default2 = HISPj7KHQ7.Default;
                C8255OooO0o0.OooOOO0(random$Default2, "random");
                if (!o0000Oo0.isEmpty()) {
                    Character ch = (Character) o0000Oo0.get(random$Default2.nextInt(o0000Oo0.size()));
                    ch.getClass();
                    arrayList.add(ch);
                    i++;
                } else {
                    throw new NoSuchElementException("Collection is empty.");
                }
            }
            return OooOO0.o0000O0O(arrayList, "", (String) null, (String) null, (Function1) null, 62);
        } catch (IllegalArgumentException e) {
            throw new NoSuchElementException(e.getMessage());
        }
    }

    public static final boolean isValidCodeVerifier(@Nullable String str) {
        if (str == null || str.length() == 0 || str.length() < 43 || str.length() > 128) {
            return false;
        }
        return new Regex("^[-._~A-Za-z0-9]+$").matches(str);
    }
}
