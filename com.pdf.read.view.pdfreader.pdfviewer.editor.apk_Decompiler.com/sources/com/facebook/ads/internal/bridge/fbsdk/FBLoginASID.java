package com.facebook.ads.internal.bridge.fbsdk;

import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import com.facebook.AccessToken;
import com.facebook.infer.annotation.Nullsafe;

@Nullsafe(Nullsafe.Mode.LOCAL)
@Keep
public class FBLoginASID {
    @Nullable
    public static String getFBLoginASID() {
        Class<AccessToken> cls = AccessToken.class;
        try {
            AccessToken.Companion companion = AccessToken.Companion;
            Object invoke = cls.getDeclaredMethod("getCurrentAccessToken", (Class[]) null).invoke((Object) null, (Object[]) null);
            if (invoke != null) {
                return (String) cls.getDeclaredMethod("getUserId", (Class[]) null).invoke(invoke, (Object[]) null);
            }
        } catch (Throwable unused) {
        }
        return null;
    }
}
