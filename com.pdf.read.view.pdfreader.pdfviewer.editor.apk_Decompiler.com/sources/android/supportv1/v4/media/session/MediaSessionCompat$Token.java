package android.supportv1.v4.media.session;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import oOOO0O0O.OooO00o.Wja3o2vx62;
import oOOO0O0O.OooOOo0.C0428HISPj7KHQ7;

public final class MediaSessionCompat$Token implements Parcelable {
    public static final Parcelable.Creator<MediaSessionCompat$Token> CREATOR = new Wja3o2vx62(12);
    private C0428HISPj7KHQ7 mExtraBinder;
    private final Object mInner;
    private Bundle mSessionToken2Bundle = null;

    public MediaSessionCompat$Token(Parcelable parcelable) {
        this.mInner = parcelable;
    }

    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaSessionCompat$Token)) {
            return false;
        }
        Object obj2 = this.mInner;
        Object obj3 = ((MediaSessionCompat$Token) obj).mInner;
        if (obj2 == null) {
            return obj3 == null;
        }
        if (obj3 == null) {
            return false;
        }
        return obj2.equals(obj3);
    }

    public final int hashCode() {
        Object obj = this.mInner;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable((Parcelable) this.mInner, i);
    }
}
