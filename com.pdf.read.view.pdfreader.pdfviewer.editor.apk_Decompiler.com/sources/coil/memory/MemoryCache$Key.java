package coil.memory;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Map;
import oOOO0O0O.o00O.BsUTWEAMAI;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o00oOo00.C3130eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class MemoryCache$Key implements Parcelable {
    @Deprecated
    public static final Parcelable.Creator<MemoryCache$Key> CREATOR = new BsUTWEAMAI(24);
    private static final C3130eyd3OXAZgV Companion = new Object();
    private final Map<String, String> extras;
    private final String key;

    public MemoryCache$Key(String str, Map map) {
        this.key = str;
        this.extras = map;
    }

    public static MemoryCache$Key HISPj7KHQ7(MemoryCache$Key memoryCache$Key, Map map) {
        String str = memoryCache$Key.key;
        memoryCache$Key.getClass();
        return new MemoryCache$Key(str, map);
    }

    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MemoryCache$Key) {
            MemoryCache$Key memoryCache$Key = (MemoryCache$Key) obj;
            return C8255OooO0o0.OooO0o(this.key, memoryCache$Key.key) && C8255OooO0o0.OooO0o(this.extras, memoryCache$Key.extras);
        }
    }

    public final Map eyd3OXAZgV() {
        return this.extras;
    }

    public final int hashCode() {
        return this.extras.hashCode() + (this.key.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Key(key=");
        sb.append(this.key);
        sb.append(", extras=");
        return C3038OoooO.OooO0oO(sb, this.extras, ')');
    }

    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.key);
        parcel.writeInt(this.extras.size());
        for (Map.Entry next : this.extras.entrySet()) {
            parcel.writeString((String) next.getKey());
            parcel.writeString((String) next.getValue());
        }
    }
}
