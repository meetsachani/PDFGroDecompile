package androidx.media3.exoplayer.offline;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.StreamKey;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import oOOO0O0O.o00O.BsUTWEAMAI;
import oOOO0O0O.o00O00O.C1919OooOo0o;

public final class DownloadRequest implements Parcelable {
    public static final Parcelable.Creator<DownloadRequest> CREATOR = new BsUTWEAMAI(6);
    public final Uri o0000OO;
    public final String o0000OO0;
    public final String o0000OOO;
    public final List o0000OOo;
    public final String o0000Oo;
    public final byte[] o0000Oo0;
    public final byte[] o0000OoO;

    public static class UnsupportedRequestException extends IOException {
    }

    public DownloadRequest(Parcel parcel) {
        String readString = parcel.readString();
        int i = C1919OooOo0o.HISPj7KHQ7;
        this.o0000OO0 = readString;
        this.o0000OO = Uri.parse(parcel.readString());
        this.o0000OOO = parcel.readString();
        int readInt = parcel.readInt();
        ArrayList arrayList = new ArrayList(readInt);
        for (int i2 = 0; i2 < readInt; i2++) {
            arrayList.add((StreamKey) parcel.readParcelable(StreamKey.class.getClassLoader()));
        }
        this.o0000OOo = Collections.unmodifiableList(arrayList);
        this.o0000Oo0 = parcel.createByteArray();
        this.o0000Oo = parcel.readString();
        this.o0000OoO = parcel.createByteArray();
    }

    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof DownloadRequest)) {
            return false;
        }
        DownloadRequest downloadRequest = (DownloadRequest) obj;
        return this.o0000OO0.equals(downloadRequest.o0000OO0) && this.o0000OO.equals(downloadRequest.o0000OO) && C1919OooOo0o.HISPj7KHQ7(this.o0000OOO, downloadRequest.o0000OOO) && this.o0000OOo.equals(downloadRequest.o0000OOo) && Arrays.equals(this.o0000Oo0, downloadRequest.o0000Oo0) && C1919OooOo0o.HISPj7KHQ7(this.o0000Oo, downloadRequest.o0000Oo) && Arrays.equals(this.o0000OoO, downloadRequest.o0000OoO);
    }

    public final int hashCode() {
        int hashCode = (this.o0000OO.hashCode() + (this.o0000OO0.hashCode() * 961)) * 31;
        int i = 0;
        String str = this.o0000OOO;
        int hashCode2 = str != null ? str.hashCode() : 0;
        int hashCode3 = (Arrays.hashCode(this.o0000Oo0) + ((this.o0000OOo.hashCode() + ((hashCode + hashCode2) * 31)) * 31)) * 31;
        String str2 = this.o0000Oo;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return Arrays.hashCode(this.o0000OoO) + ((hashCode3 + i) * 31);
    }

    public final String toString() {
        return this.o0000OOO + ":" + this.o0000OO0;
    }

    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.o0000OO0);
        parcel.writeString(this.o0000OO.toString());
        parcel.writeString(this.o0000OOO);
        List list = this.o0000OOo;
        parcel.writeInt(list.size());
        for (int i2 = 0; i2 < list.size(); i2++) {
            parcel.writeParcelable((Parcelable) list.get(i2), 0);
        }
        parcel.writeByteArray(this.o0000Oo0);
        parcel.writeString(this.o0000Oo);
        parcel.writeByteArray(this.o0000OoO);
    }
}
