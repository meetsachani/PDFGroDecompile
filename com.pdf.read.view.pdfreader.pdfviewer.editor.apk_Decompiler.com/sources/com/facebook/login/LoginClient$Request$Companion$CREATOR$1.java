package com.facebook.login;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.login.LoginClient;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;

public final class LoginClient$Request$Companion$CREATOR$1 implements Parcelable.Creator<LoginClient.Request> {
    @NotNull
    public LoginClient.Request createFromParcel(@NotNull Parcel parcel) {
        C8255OooO0o0.OooOOO0(parcel, "source");
        return new LoginClient.Request(parcel, (C8263OyIbF7L6XB) null);
    }

    @NotNull
    public LoginClient.Request[] newArray(int i) {
        return new LoginClient.Request[i];
    }
}
