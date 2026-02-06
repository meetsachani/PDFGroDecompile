package com.mbridge.msdk.foundation.same.report;

import android.os.Parcel;
import android.os.Parcelable;

public class BatchReportMessage implements Parcelable {
    public static final Parcelable.Creator<BatchReportMessage> CREATOR = new a();
    private String a;

    /* renamed from: b  reason: collision with root package name */
    private long f5591b;
    private String c;

    public class a implements Parcelable.Creator<BatchReportMessage> {
        /* renamed from: a */
        public BatchReportMessage createFromParcel(Parcel parcel) {
            return new BatchReportMessage(parcel);
        }

        /* renamed from: a */
        public BatchReportMessage[] newArray(int i) {
            return new BatchReportMessage[i];
        }
    }

    public BatchReportMessage(String str, String str2, long j) {
        this.c = str;
        this.a = str2;
        this.f5591b = j;
    }

    public int describeContents() {
        return 0;
    }

    public String getReportMessage() {
        return this.a;
    }

    public long getTimestamp() {
        return this.f5591b;
    }

    public String getUuid() {
        return this.c;
    }

    public void setReportMessage(String str) {
        this.a = str;
    }

    public void setTimestamp(long j) {
        this.f5591b = j;
    }

    public void setUuid(String str) {
        this.c = str;
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.c);
        parcel.writeString(this.a);
        parcel.writeLong(this.f5591b);
    }

    public BatchReportMessage(Parcel parcel) {
        this.c = parcel.readString();
        this.a = parcel.readString();
        this.f5591b = parcel.readLong();
    }
}
