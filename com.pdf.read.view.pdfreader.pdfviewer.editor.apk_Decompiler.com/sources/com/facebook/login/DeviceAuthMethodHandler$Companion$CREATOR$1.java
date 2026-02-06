package com.facebook.login;

import android.os.Parcel;
import android.os.Parcelable;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class DeviceAuthMethodHandler$Companion$CREATOR$1 implements Parcelable.Creator<DeviceAuthMethodHandler> {
    @NotNull
    public DeviceAuthMethodHandler createFromParcel(@NotNull Parcel parcel) {
        C8255OooO0o0.OooOOO0(parcel, "source");
        return new DeviceAuthMethodHandler(parcel);
    }

    @NotNull
    public DeviceAuthMethodHandler[] newArray(int i) {
        return new DeviceAuthMethodHandler[i];
    }
}
