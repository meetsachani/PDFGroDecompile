package oOOO0O0O.o00OoO0;

import com.google.android.gms.internal.ads.zzfyq;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import kotlin.collections.EmptyList;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00OoO0.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C2460eyd3OXAZgV {
    private final List<Object> encryptedTopics;
    private final List<C2455DxDJysLV5r> topics;

    public C2460eyd3OXAZgV(zzfyq zzfyq) {
        C8255OooO0o0.OooOOO0(zzfyq, "topics");
        EmptyList emptyList = EmptyList.INSTANCE;
        C8255OooO0o0.OooOOO0(zzfyq, "topics");
        C8255OooO0o0.OooOOO0(emptyList, "encryptedTopics");
        this.topics = zzfyq;
        this.encryptedTopics = emptyList;
    }

    public final List HISPj7KHQ7() {
        return this.topics;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2460eyd3OXAZgV)) {
            return false;
        }
        C2460eyd3OXAZgV eyd3oxazgv = (C2460eyd3OXAZgV) obj;
        if (this.topics.size() == eyd3oxazgv.topics.size() && this.encryptedTopics.size() == eyd3oxazgv.encryptedTopics.size()) {
            return new HashSet(this.topics).equals(new HashSet(eyd3oxazgv.topics)) && new HashSet(this.encryptedTopics).equals(new HashSet(eyd3oxazgv.encryptedTopics));
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{this.topics, this.encryptedTopics});
    }

    public final String toString() {
        return "GetTopicsResponse: Topics=" + this.topics + ", EncryptedTopics=" + this.encryptedTopics;
    }
}
