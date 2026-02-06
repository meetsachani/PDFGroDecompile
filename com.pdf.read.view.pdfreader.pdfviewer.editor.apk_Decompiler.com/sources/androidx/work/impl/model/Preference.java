package androidx.work.impl.model;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class Preference {
    private final String key;
    private final Long value;

    public Preference(String str, Long l) {
        this.key = str;
        this.value = l;
    }

    public final String HISPj7KHQ7() {
        return this.key;
    }

    public final Long Wja3o2vx62() {
        return this.value;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Preference)) {
            return false;
        }
        Preference preference = (Preference) obj;
        return C8255OooO0o0.OooO0o(this.key, preference.key) && C8255OooO0o0.OooO0o(this.value, preference.value);
    }

    public final int hashCode() {
        int hashCode = this.key.hashCode() * 31;
        Long l = this.value;
        return hashCode + (l == null ? 0 : l.hashCode());
    }

    public final String toString() {
        return "Preference(key=" + this.key + ", value=" + this.value + ')';
    }
}
