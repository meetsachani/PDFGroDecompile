package com.google.android.exoplayer2.metadata.mp4;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.metadata.Metadata;
import com.ironsource.mediationsdk.logger.IronSourceError;
import oOOO0O0O.o0OOoo0o.C4487HISPj7KHQ7;

public final class SmtaMetadataEntry implements Metadata.Entry {
    public static final Parcelable.Creator<SmtaMetadataEntry> CREATOR = new C4487HISPj7KHQ7(8);
    public final int o0000OO;
    public final float o0000OO0;

    public SmtaMetadataEntry(float f, int i) {
        this.o0000OO0 = f;
        this.o0000OO = i;
    }

    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || SmtaMetadataEntry.class != obj.getClass()) {
            return false;
        }
        SmtaMetadataEntry smtaMetadataEntry = (SmtaMetadataEntry) obj;
        return this.o0000OO0 == smtaMetadataEntry.o0000OO0 && this.o0000OO == smtaMetadataEntry.o0000OO;
    }

    public final int hashCode() {
        return ((Float.valueOf(this.o0000OO0).hashCode() + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + this.o0000OO;
    }

    public final String toString() {
        return "smta: captureFrameRate=" + this.o0000OO0 + ", svcTemporalLayerCount=" + this.o0000OO;
    }

    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeFloat(this.o0000OO0);
        parcel.writeInt(this.o0000OO);
    }

    public SmtaMetadataEntry(Parcel parcel) {
        this.o0000OO0 = parcel.readFloat();
        this.o0000OO = parcel.readInt();
    }
}
