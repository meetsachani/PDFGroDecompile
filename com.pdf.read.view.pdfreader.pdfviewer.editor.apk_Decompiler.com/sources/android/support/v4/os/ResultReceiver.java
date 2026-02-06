package android.support.v4.os;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import oOOO0O0O.OooO00o.Wja3o2vx62;
import oOOO0O0O.OooO0O0.eyd3OXAZgV;

public class ResultReceiver implements Parcelable {
    public static final Parcelable.Creator<ResultReceiver> CREATOR = new Wja3o2vx62(4);
    public oOOO0O0O.OooO0O0.Wja3o2vx62 o0000OO0;

    public void HISPj7KHQ7(int i, Bundle bundle) {
    }

    public final int describeContents() {
        return 0;
    }

    public final void writeToParcel(Parcel parcel, int i) {
        synchronized (this) {
            try {
                if (this.o0000OO0 == null) {
                    this.o0000OO0 = new eyd3OXAZgV(this);
                }
                parcel.writeStrongBinder(this.o0000OO0.asBinder());
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
