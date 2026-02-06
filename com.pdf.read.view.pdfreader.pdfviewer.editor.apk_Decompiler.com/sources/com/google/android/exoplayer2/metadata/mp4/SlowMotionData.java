package com.google.android.exoplayer2.metadata.mp4;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.metadata.Metadata;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

public final class SlowMotionData implements Metadata.Entry {
    public static final Parcelable.Creator<SlowMotionData> CREATOR = new Object();
    public final List o0000OO0;

    public static final class Segment implements Parcelable {
        public static final Parcelable.Creator<Segment> CREATOR = new Object();
        public final long o0000OO;
        public final long o0000OO0;
        public final int o0000OOO;

        public Segment(long j, long j2, int i) {
            C3607eyd3OXAZgV.OooO00o(j < j2);
            this.o0000OO0 = j;
            this.o0000OO = j2;
            this.o0000OOO = i;
        }

        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || Segment.class != obj.getClass()) {
                return false;
            }
            Segment segment = (Segment) obj;
            return this.o0000OO0 == segment.o0000OO0 && this.o0000OO == segment.o0000OO && this.o0000OOO == segment.o0000OOO;
        }

        public final int hashCode() {
            return Arrays.hashCode(new Object[]{Long.valueOf(this.o0000OO0), Long.valueOf(this.o0000OO), Integer.valueOf(this.o0000OOO)});
        }

        public final String toString() {
            int i = C4650Oooo0o0.HISPj7KHQ7;
            Locale locale = Locale.US;
            return "Segment: startTimeMs=" + this.o0000OO0 + ", endTimeMs=" + this.o0000OO + ", speedDivisor=" + this.o0000OOO;
        }

        public final void writeToParcel(Parcel parcel, int i) {
            parcel.writeLong(this.o0000OO0);
            parcel.writeLong(this.o0000OO);
            parcel.writeInt(this.o0000OOO);
        }
    }

    public SlowMotionData(ArrayList arrayList) {
        this.o0000OO0 = arrayList;
        boolean z = false;
        if (!arrayList.isEmpty()) {
            long j = ((Segment) arrayList.get(0)).o0000OO;
            int i = 1;
            while (true) {
                if (i >= arrayList.size()) {
                    break;
                } else if (((Segment) arrayList.get(i)).o0000OO0 < j) {
                    z = true;
                    break;
                } else {
                    j = ((Segment) arrayList.get(i)).o0000OO;
                    i++;
                }
            }
        }
        C3607eyd3OXAZgV.OooO00o(!z);
    }

    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || SlowMotionData.class != obj.getClass()) {
            return false;
        }
        return this.o0000OO0.equals(((SlowMotionData) obj).o0000OO0);
    }

    public final int hashCode() {
        return this.o0000OO0.hashCode();
    }

    public final String toString() {
        return "SlowMotion: segments=" + this.o0000OO0;
    }

    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeList(this.o0000OO0);
    }
}
