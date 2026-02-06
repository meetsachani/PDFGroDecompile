package oOOO0O0O.o00o000O;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseIntArray;
import oOOO0O0O.OoooOo0.C0787OooOOo;
import oOOO0O0O.OoooOo0.C0798eyd3OXAZgV;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.o00o000O.Wja3o2vx62  reason: case insensitive filesystem */
public final class C2693Wja3o2vx62 extends C2692HISPj7KHQ7 {
    private static final boolean DEBUG = false;
    private static final String TAG = "VersionedParcelParcel";
    private int mCurrentField;
    private final int mEnd;
    private int mFieldId;
    private int mNextRead;
    private final int mOffset;
    private final Parcel mParcel;
    private final SparseIntArray mPositionLookup;
    private final String mPrefix;

    /* JADX WARNING: type inference failed for: r5v0, types: [oOOO0O0O.OoooOo0.OooOOo, oOOO0O0O.OoooOo0.eyd3OXAZgV] */
    /* JADX WARNING: type inference failed for: r6v0, types: [oOOO0O0O.OoooOo0.OooOOo, oOOO0O0O.OoooOo0.eyd3OXAZgV] */
    /* JADX WARNING: type inference failed for: r7v0, types: [oOOO0O0O.OoooOo0.OooOOo, oOOO0O0O.OoooOo0.eyd3OXAZgV] */
    public C2693Wja3o2vx62(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new C0787OooOOo(), new C0787OooOOo(), new C0787OooOOo());
    }

    public final boolean BsUTWEAMAI() {
        return this.mParcel.readInt() != 0;
    }

    public final C2693Wja3o2vx62 HISPj7KHQ7() {
        Parcel parcel = this.mParcel;
        int dataPosition = parcel.dataPosition();
        int i = this.mNextRead;
        if (i == this.mOffset) {
            i = this.mEnd;
        }
        return new C2693Wja3o2vx62(parcel, dataPosition, i, C2371HISPj7KHQ7.OooO0oO(new StringBuilder(), this.mPrefix, "  "), this.HISPj7KHQ7, this.Wja3o2vx62, this.eyd3OXAZgV);
    }

    public final void OooO(int i) {
        this.mParcel.writeInt(i);
    }

    public final Parcelable OooO0O0() {
        return this.mParcel.readParcelable(C2693Wja3o2vx62.class.getClassLoader());
    }

    public final String OooO0OO() {
        return this.mParcel.readString();
    }

    public final void OooO0o(boolean z) {
        this.mParcel.writeInt(z ? 1 : 0);
    }

    public final void OooO0o0(int i) {
        OooOOO();
        this.mCurrentField = i;
        this.mPositionLookup.put(i, this.mParcel.dataPosition());
        OooO(0);
        OooO(i);
    }

    public final void OooO0oO(byte[] bArr) {
        if (bArr != null) {
            this.mParcel.writeInt(bArr.length);
            this.mParcel.writeByteArray(bArr);
            return;
        }
        this.mParcel.writeInt(-1);
    }

    public final void OooO0oo(CharSequence charSequence) {
        TextUtils.writeToParcel(charSequence, this.mParcel, 0);
    }

    public final void OooOO0O(Parcelable parcelable) {
        this.mParcel.writeParcelable(parcelable, 0);
    }

    public final void OooOO0o(String str) {
        this.mParcel.writeString(str);
    }

    public final void OooOOO() {
        int i = this.mCurrentField;
        if (i >= 0) {
            int i2 = this.mPositionLookup.get(i);
            int dataPosition = this.mParcel.dataPosition();
            this.mParcel.setDataPosition(i2);
            this.mParcel.writeInt(dataPosition - i2);
            this.mParcel.setDataPosition(dataPosition);
        }
    }

    public final int OyIbF7L6XB() {
        return this.mParcel.readInt();
    }

    public final byte[] R7N8DF4OVS() {
        int readInt = this.mParcel.readInt();
        if (readInt < 0) {
            return null;
        }
        byte[] bArr = new byte[readInt];
        this.mParcel.readByteArray(bArr);
        return bArr;
    }

    public final boolean SJowARcXwM(int i) {
        while (this.mNextRead < this.mEnd) {
            int i2 = this.mFieldId;
            if (i2 == i) {
                return true;
            }
            if (String.valueOf(i2).compareTo(String.valueOf(i)) > 0) {
                return false;
            }
            this.mParcel.setDataPosition(this.mNextRead);
            int readInt = this.mParcel.readInt();
            this.mFieldId = this.mParcel.readInt();
            this.mNextRead += readInt;
        }
        return this.mFieldId == i;
    }

    public final CharSequence cWbN6pumKk() {
        return (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(this.mParcel);
    }

    public C2693Wja3o2vx62(Parcel parcel, int i, int i2, String str, C0798eyd3OXAZgV eyd3oxazgv, C0798eyd3OXAZgV eyd3oxazgv2, C0798eyd3OXAZgV eyd3oxazgv3) {
        super(eyd3oxazgv, eyd3oxazgv2, eyd3oxazgv3);
        this.mPositionLookup = new SparseIntArray();
        this.mCurrentField = -1;
        this.mFieldId = -1;
        this.mParcel = parcel;
        this.mOffset = i;
        this.mEnd = i2;
        this.mNextRead = i;
        this.mPrefix = str;
    }
}
