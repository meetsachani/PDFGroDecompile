package com.google.android.exoplayer2.metadata.mp4;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.metadata.Metadata;
import com.ironsource.mediationsdk.logger.IronSourceError;
import oOOO0O0O.o0OOoo0o.C4487HISPj7KHQ7;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;

public final class MotionPhotoMetadata implements Metadata.Entry {
    public static final Parcelable.Creator<MotionPhotoMetadata> CREATOR = new C4487HISPj7KHQ7(7);
    public final long o0000OO;
    public final long o0000OO0;
    public final long o0000OOO;
    public final long o0000OOo;
    public final long o0000Oo0;

    public MotionPhotoMetadata(long j, long j2, long j3, long j4, long j5) {
        this.o0000OO0 = j;
        this.o0000OO = j2;
        this.o0000OOO = j3;
        this.o0000OOo = j4;
        this.o0000Oo0 = j5;
    }

    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || MotionPhotoMetadata.class != obj.getClass()) {
            return false;
        }
        MotionPhotoMetadata motionPhotoMetadata = (MotionPhotoMetadata) obj;
        return this.o0000OO0 == motionPhotoMetadata.o0000OO0 && this.o0000OO == motionPhotoMetadata.o0000OO && this.o0000OOO == motionPhotoMetadata.o0000OOO && this.o0000OOo == motionPhotoMetadata.o0000OOo && this.o0000Oo0 == motionPhotoMetadata.o0000Oo0;
    }

    public final int hashCode() {
        int Oooo0 = C8275HISPj7KHQ7.Oooo0(this.o0000OO);
        int Oooo02 = C8275HISPj7KHQ7.Oooo0(this.o0000OOO);
        int Oooo03 = C8275HISPj7KHQ7.Oooo0(this.o0000OOo);
        return C8275HISPj7KHQ7.Oooo0(this.o0000Oo0) + ((Oooo03 + ((Oooo02 + ((Oooo0 + ((C8275HISPj7KHQ7.Oooo0(this.o0000OO0) + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Motion photo metadata: photoStartPosition=" + this.o0000OO0 + ", photoSize=" + this.o0000OO + ", photoPresentationTimestampUs=" + this.o0000OOO + ", videoStartPosition=" + this.o0000OOo + ", videoSize=" + this.o0000Oo0;
    }

    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.o0000OO0);
        parcel.writeLong(this.o0000OO);
        parcel.writeLong(this.o0000OOO);
        parcel.writeLong(this.o0000OOo);
        parcel.writeLong(this.o0000Oo0);
    }

    public MotionPhotoMetadata(Parcel parcel) {
        this.o0000OO0 = parcel.readLong();
        this.o0000OO = parcel.readLong();
        this.o0000OOO = parcel.readLong();
        this.o0000OOo = parcel.readLong();
        this.o0000Oo0 = parcel.readLong();
    }
}
