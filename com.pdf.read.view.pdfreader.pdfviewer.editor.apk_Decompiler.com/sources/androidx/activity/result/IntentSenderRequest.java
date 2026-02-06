package androidx.activity.result;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;
import oOOO0O0O.OooO00o.Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class IntentSenderRequest implements Parcelable {
    public static final Parcelable.Creator<IntentSenderRequest> CREATOR = new Wja3o2vx62(17);
    private final Intent fillInIntent;
    private final int flagsMask;
    private final int flagsValues;
    private final IntentSender intentSender;

    public IntentSenderRequest(IntentSender intentSender2, Intent intent, int i, int i2) {
        C8255OooO0o0.OooOOO0(intentSender2, "intentSender");
        this.intentSender = intentSender2;
        this.fillInIntent = intent;
        this.flagsMask = i;
        this.flagsValues = i2;
    }

    public final int BsUTWEAMAI() {
        return this.flagsValues;
    }

    public final Intent HISPj7KHQ7() {
        return this.fillInIntent;
    }

    public final IntentSender R7N8DF4OVS() {
        return this.intentSender;
    }

    public final int describeContents() {
        return 0;
    }

    public final int eyd3OXAZgV() {
        return this.flagsMask;
    }

    public final void writeToParcel(Parcel parcel, int i) {
        C8255OooO0o0.OooOOO0(parcel, "dest");
        parcel.writeParcelable(this.intentSender, i);
        parcel.writeParcelable(this.fillInIntent, i);
        parcel.writeInt(this.flagsMask);
        parcel.writeInt(this.flagsValues);
    }
}
