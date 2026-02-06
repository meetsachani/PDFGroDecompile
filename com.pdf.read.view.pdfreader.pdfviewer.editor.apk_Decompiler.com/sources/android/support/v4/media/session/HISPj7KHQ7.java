package android.support.v4.media.session;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;

public final class HISPj7KHQ7 implements Parcelable.Creator {
    /* JADX WARNING: type inference failed for: r0v0, types: [android.support.v4.media.session.MediaSessionCompat$ResultReceiverWrapper, java.lang.Object] */
    public final Object createFromParcel(Parcel parcel) {
        ? obj = new Object();
        obj.o0000OO0 = (ResultReceiver) ResultReceiver.CREATOR.createFromParcel(parcel);
        return obj;
    }

    public final Object[] newArray(int i) {
        return new MediaSessionCompat$ResultReceiverWrapper[i];
    }
}
