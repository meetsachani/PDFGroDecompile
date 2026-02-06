package com.facebook.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;

public final class HISPj7KHQ7 implements IInterface {
    private static final int FIRST_TRANSACTION_CODE = 1;
    private static final int SECOND_TRANSACTION_CODE = 2;
    @NotNull
    private final IBinder binder;

    static {
        new AttributionIdentifiers$GoogleAdInfo$Companion((C8263OyIbF7L6XB) null);
    }

    public HISPj7KHQ7(IBinder iBinder) {
        this.binder = iBinder;
    }

    public final boolean OyIbF7L6XB() {
        Parcel obtain = Parcel.obtain();
        C8255OooO0o0.OooOO0o(obtain, "obtain()");
        Parcel obtain2 = Parcel.obtain();
        C8255OooO0o0.OooOO0o(obtain2, "obtain()");
        try {
            obtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
            boolean z = true;
            obtain.writeInt(1);
            this.binder.transact(2, obtain, obtain2, 0);
            obtain2.readException();
            if (obtain2.readInt() == 0) {
                z = false;
            }
            return z;
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    public final String SJowARcXwM() {
        Parcel obtain = Parcel.obtain();
        C8255OooO0o0.OooOO0o(obtain, "obtain()");
        Parcel obtain2 = Parcel.obtain();
        C8255OooO0o0.OooOO0o(obtain2, "obtain()");
        try {
            obtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
            this.binder.transact(1, obtain, obtain2, 0);
            obtain2.readException();
            return obtain2.readString();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    public final IBinder asBinder() {
        return this.binder;
    }
}
