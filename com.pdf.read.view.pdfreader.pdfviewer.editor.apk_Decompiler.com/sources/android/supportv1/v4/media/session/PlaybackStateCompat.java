package android.supportv1.v4.media.session;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import oOOO0O0O.OooO00o.Wja3o2vx62;
import oOOO0O0O.OooOOo0.C0429Wja3o2vx62;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public final class PlaybackStateCompat implements Parcelable {
    public static final Parcelable.Creator<PlaybackStateCompat> CREATOR = new Wja3o2vx62(14);
    private static final int KEYCODE_MEDIA_PAUSE = 127;
    private static final int KEYCODE_MEDIA_PLAY = 126;
    private Object mStateObj;
    public final long o0000OO;
    public final long o0000OO0;
    public final long o0000OOO;
    public final ArrayList o0000OOo;
    public final CharSequence o0000Oo;
    public final int o0000Oo0;
    public final Bundle o0000OoO;
    public final long o0000o;
    public final long o0000o0;
    public final float o0000o0O;
    public final int o0000o0o;

    public static final class CustomAction implements Parcelable {
        public static final Parcelable.Creator<CustomAction> CREATOR = new Object();
        private final String mAction;
        private Object mCustomActionObj;
        private final Bundle mExtras;
        private final int mIcon;
        private final CharSequence mName;

        public CustomAction(Parcel parcel) {
            this.mAction = parcel.readString();
            this.mName = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.mIcon = parcel.readInt();
            this.mExtras = parcel.readBundle(C0429Wja3o2vx62.class.getClassLoader());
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
        this.o0000o0o = parcel.readInt();
        this.o0000o0 = parcel.readLong();
        this.o0000o0O = parcel.readFloat();
        this.o0000o = parcel.readLong();
        this.o0000OOO = parcel.readLong();
        this.o0000OO0 = parcel.readLong();
        this.o0000Oo = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.o0000OOo = parcel.createTypedArrayList(CustomAction.CREATOR);
        this.o0000OO = parcel.readLong();
        this.o0000OoO = parcel.readBundle(C0429Wja3o2vx62.class.getClassLoader());
        this.o0000Oo0 = parcel.readInt();
    }

    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlaybackState {state=");
        sb.append(this.o0000o0o);
        sb.append(", position=");
        sb.append(this.o0000o0);
        sb.append(", buffered position=");
        sb.append(this.o0000OOO);
        sb.append(", speed=");
        sb.append(this.o0000o0O);
        sb.append(", updated=");
        sb.append(this.o0000o);
        sb.append(", actions=");
        sb.append(this.o0000OO0);
        sb.append(", error code=");
        sb.append(this.o0000Oo0);
        sb.append(", error message=");
        sb.append(this.o0000Oo);
        sb.append(", custom actions=");
        sb.append(this.o0000OOo);
        sb.append(", active item id=");
        return C2371HISPj7KHQ7.OooO0o(sb, this.o0000OO, "}");
    }

    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.o0000o0o);
        parcel.writeLong(this.o0000o0);
        parcel.writeFloat(this.o0000o0O);
        parcel.writeLong(this.o0000o);
        parcel.writeLong(this.o0000OOO);
        parcel.writeLong(this.o0000OO0);
        TextUtils.writeToParcel(this.o0000Oo, parcel, i);
        parcel.writeTypedList(this.o0000OOo);
        parcel.writeLong(this.o0000OO);
        parcel.writeBundle(this.o0000OoO);
        parcel.writeInt(this.o0000Oo0);
    }
}
