package com.bytedance.adsdk.ugeno.Da;

import android.os.Parcel;
import android.os.Parcelable;

public abstract class Is implements Parcelable {
    public static final Parcelable.Creator<Is> CREATOR = new Parcelable.ClassLoaderCreator<Is>() {
        /* renamed from: Is */
        public Is createFromParcel(Parcel parcel) {
            return createFromParcel(parcel, (ClassLoader) null);
        }

        /* renamed from: Is */
        public Is createFromParcel(Parcel parcel, ClassLoader classLoader) {
            if (parcel.readParcelable(classLoader) == null) {
                return Is.Is;
            }
            throw new IllegalStateException("superState must be null");
        }

        /* renamed from: Is */
        public Is[] newArray(int i) {
            return new Is[i];
        }
    };
    public static final Is Is = new Is() {
    };
    private final Parcelable vDE;

    public final Parcelable Is() {
        return this.vDE;
    }

    public int describeContents() {
        return 0;
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.vDE, i);
    }

    private Is() {
        this.vDE = null;
    }

    public Is(Parcelable parcelable) {
        if (parcelable != null) {
            this.vDE = parcelable == Is ? null : parcelable;
            return;
        }
        throw new IllegalArgumentException("superState must not be null");
    }

    public Is(Parcel parcel, ClassLoader classLoader) {
        Parcelable readParcelable = parcel.readParcelable(classLoader);
        this.vDE = readParcelable == null ? Is : readParcelable;
    }
}
