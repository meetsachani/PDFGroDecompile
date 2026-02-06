package android.support.v4.media.session;

import android.media.session.PlaybackState;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import oOOO0O0O.OooO00o.Wja3o2vx62;
import oOOO0O0O.OooO00o.eyd3OXAZgV;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public final class PlaybackStateCompat implements Parcelable {
    public static final Parcelable.Creator<PlaybackStateCompat> CREATOR = new Wja3o2vx62(3);
    private static final int KEYCODE_MEDIA_PAUSE = 127;
    private static final int KEYCODE_MEDIA_PLAY = 126;
    private PlaybackState mStateFwk;
    public final long o0000OO;
    public final int o0000OO0;
    public final long o0000OOO;
    public final float o0000OOo;
    public final int o0000Oo;
    public final long o0000Oo0;
    public final CharSequence o0000OoO;
    public final Bundle o0000o;
    public final long o0000o0;
    public final ArrayList o0000o0O;
    public final long o0000o0o;

    public static final class CustomAction implements Parcelable {
        public static final Parcelable.Creator<CustomAction> CREATOR = new Object();
        private final String mAction;
        private PlaybackState.CustomAction mCustomActionFwk;
        private final Bundle mExtras;
        private final int mIcon;
        private final CharSequence mName;

        public CustomAction(Parcel parcel) {
            this.mAction = parcel.readString();
            this.mName = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.mIcon = parcel.readInt();
            this.mExtras = parcel.readBundle(eyd3OXAZgV.class.getClassLoader());
        }

        public final int describeContents() {
            return 0;
        }

        public final String toString() {
            return "Action:mName='" + this.mName + ", mIcon=" + this.mIcon + ", mExtras=" + this.mExtras;
        }

        public final void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.mAction);
            TextUtils.writeToParcel(this.mName, parcel, i);
            parcel.writeInt(this.mIcon);
            parcel.writeBundle(this.mExtras);
        }
    }

    public PlaybackStateCompat(Parcel parcel) {
        this.o0000OO0 = parcel.readInt();
        this.o0000OO = parcel.readLong();
        this.o0000OOo = parcel.readFloat();
        this.o0000o0 = parcel.readLong();
        this.o0000OOO = parcel.readLong();
        this.o0000Oo0 = parcel.readLong();
        this.o0000OoO = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.o0000o0O = parcel.createTypedArrayList(CustomAction.CREATOR);
        this.o0000o0o = parcel.readLong();
        this.o0000o = parcel.readBundle(eyd3OXAZgV.class.getClassLoader());
        this.o0000Oo = parcel.readInt();
    }

    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlaybackState {state=");
        sb.append(this.o0000OO0);
        sb.append(", position=");
        sb.append(this.o0000OO);
        sb.append(", buffered position=");
        sb.append(this.o0000OOO);
        sb.append(", speed=");
        sb.append(this.o0000OOo);
        sb.append(", updated=");
        sb.append(this.o0000o0);
        sb.append(", actions=");
        sb.append(this.o0000Oo0);
        sb.append(", error code=");
        sb.append(this.o0000Oo);
        sb.append(", error message=");
        sb.append(this.o0000OoO);
        sb.append(", custom actions=");
        sb.append(this.o0000o0O);
        sb.append(", active item id=");
        return C2371HISPj7KHQ7.OooO0o(sb, this.o0000o0o, "}");
    }

    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.o0000OO0);
        parcel.writeLong(this.o0000OO);
        parcel.writeFloat(this.o0000OOo);
        parcel.writeLong(this.o0000o0);
        parcel.writeLong(this.o0000OOO);
        parcel.writeLong(this.o0000Oo0);
        TextUtils.writeToParcel(this.o0000OoO, parcel, i);
        parcel.writeTypedList(this.o0000o0O);
        parcel.writeLong(this.o0000o0o);
        parcel.writeBundle(this.o0000o);
        parcel.writeInt(this.o0000Oo);
    }
}
