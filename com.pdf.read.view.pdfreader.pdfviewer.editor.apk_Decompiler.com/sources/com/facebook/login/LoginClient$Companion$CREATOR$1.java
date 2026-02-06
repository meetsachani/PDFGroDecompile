package com.facebook.login;

import android.os.Parcel;
import android.os.Parcelable;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class LoginClient$Companion$CREATOR$1 implements Parcelable.Creator<LoginClient> {
    @NotNull
    public LoginClient createFromParcel(@NotNull Parcel parcel) {
        C8255OooO0o0.OooOOO0(parcel, "source");
        return new LoginClient(parcel);
    }

    @NotNull
    public LoginClient[] newArray(int i) {
        return new LoginClient[i];
    }
}
