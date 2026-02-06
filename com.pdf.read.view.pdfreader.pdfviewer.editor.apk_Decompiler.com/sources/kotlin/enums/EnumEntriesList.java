package kotlin.enums;

import com.google.firebase.remoteconfig.RemoteConfigConstants;
import java.io.Serializable;
import java.lang.Enum;
import oOOO0O0O.oO0oO0.C8179OooO0oO;
import oOOO0O0O.oO0oO0.cWbN6pumKk;
import oOOO0O0O.oO0oO0.eyd3OXAZgV;
import oOOO0O0O.oO0oO0o0.C8242HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

final class EnumEntriesList<T extends Enum<T>> extends cWbN6pumKk implements C8242HISPj7KHQ7, Serializable {
    @NotNull
    private final T[] entries;

    public EnumEntriesList(@NotNull T[] tArr) {
        C8255OooO0o0.OooOOO0(tArr, RemoteConfigConstants.ResponseFieldKey.ENTRIES);
        this.entries = tArr;
    }

    private final Object writeReplace() {
        return new EnumEntriesSerializationProxy(this.entries);
    }

    public final /* bridge */ boolean contains(Object obj) {
        if (!(obj instanceof Enum)) {
            return false;
        }
        return contains((Enum) obj);
    }

    public int getSize() {
        return this.entries.length;
    }

    public final /* bridge */ int indexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        return indexOf((Enum) obj);
    }

    public final /* bridge */ int lastIndexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        return lastIndexOf((Enum) obj);
    }

    public boolean contains(@NotNull T t) {
        C8255OooO0o0.OooOOO0(t, "element");
        return ((Enum) C8179OooO0oO.o00oO0O(t.ordinal(), this.entries)) == t;
    }

    @NotNull
    public T get(int i) {
        eyd3OXAZgV eyd3oxazgv = cWbN6pumKk.Companion;
        int length = this.entries.length;
        eyd3oxazgv.getClass();
        eyd3OXAZgV.HISPj7KHQ7(i, length);
        return this.entries[i];
    }

    public int indexOf(@NotNull T t) {
        C8255OooO0o0.OooOOO0(t, "element");
        int ordinal = t.ordinal();
        if (((Enum) C8179OooO0oO.o00oO0O(ordinal, this.entries)) == t) {
            return ordinal;
        }
        return -1;
    }

    public int lastIndexOf(@NotNull T t) {
        C8255OooO0o0.OooOOO0(t, "element");
        return indexOf((Object) t);
    }
}
