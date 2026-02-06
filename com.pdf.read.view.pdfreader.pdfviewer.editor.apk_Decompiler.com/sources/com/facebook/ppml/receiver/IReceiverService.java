package com.facebook.ppml.receiver;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

public interface IReceiverService extends IInterface {
    public static final String DESCRIPTOR = "com.facebook.ppml.receiver.IReceiverService";

    public static class Default implements IReceiverService {
        public IBinder asBinder() {
            return null;
        }

        public int sendEvents(Bundle bundle) throws RemoteException {
            return 0;
        }
    }

    public static abstract class Stub extends Binder implements IReceiverService {
        public Stub() {
            attachInterface(this, IReceiverService.DESCRIPTOR);
        }

        public static IReceiverService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(IReceiverService.DESCRIPTOR);
            return (queryLocalInterface == null || !(queryLocalInterface instanceof IReceiverService)) ? new HISPj7KHQ7(iBinder) : (IReceiverService) queryLocalInterface;
        }

        public IBinder asBinder() {
            return this;
        }

        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IReceiverService.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(IReceiverService.DESCRIPTOR);
                return true;
            } else if (i != 1) {
                return super.onTransact(i, parcel, parcel2, i2);
            } else {
                int sendEvents = sendEvents((Bundle) (parcel.readInt() != 0 ? Bundle.CREATOR.createFromParcel(parcel) : null));
                parcel2.writeNoException();
                parcel2.writeInt(sendEvents);
                return true;
            }
        }
    }

    public static class _Parcel {
    }

    int sendEvents(Bundle bundle) throws RemoteException;
}
