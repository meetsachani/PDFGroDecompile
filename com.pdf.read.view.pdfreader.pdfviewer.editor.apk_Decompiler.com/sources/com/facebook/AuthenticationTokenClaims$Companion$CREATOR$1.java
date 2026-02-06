package com.facebook;

import android.os.Parcel;
import android.os.Parcelable;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class AuthenticationTokenClaims$Companion$CREATOR$1 implements Parcelable.Creator<AuthenticationTokenClaims> {
    @NotNull
    public AuthenticationTokenClaims createFromParcel(@NotNull Parcel parcel) {
        C8255OooO0o0.OooOOO0(parcel, "source");
        return new AuthenticationTokenClaims(parcel);
    }

    @NotNull
    public AuthenticationTokenClaims[] newArray(int i) {
        return new AuthenticationTokenClaims[i];
    }
}
