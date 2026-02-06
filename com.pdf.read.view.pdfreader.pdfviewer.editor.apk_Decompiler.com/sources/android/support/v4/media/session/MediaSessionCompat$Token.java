package android.support.v4.media.session;

import android.os.Parcel;
import android.os.Parcelable;
import oOOO0O0O.OooO00o.HISPj7KHQ7;
import oOOO0O0O.OooO00o.Wja3o2vx62;
import oOOO0O0O.o00o000O.C2694eyd3OXAZgV;

public final class MediaSessionCompat$Token implements Parcelable {
    public static final Parcelable.Creator<MediaSessionCompat$Token> CREATOR = new Wja3o2vx62(1);
    private HISPj7KHQ7 mExtraBinder;
    private final Object mInner;
    private final Object mLock = new Object();
    private C2694eyd3OXAZgV mSession2Token;

    public MediaSessionCompat$Token(Parcelable parcelable) {
        this.mInner = parcelable;
        this.mSession2Token = null;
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
        MediaSessionCompat$Token mediaSessionCompat$Token = (MediaSessionCompat$Token) obj;
        Object obj2 = this.mInner;
        if (obj2 == null) {
            return mediaSessionCompat$Token.mInner == null;
        }
        Object obj3 = mediaSessionCompat$Token.mInner;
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
