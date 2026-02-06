package oOOO0O0O.o0Oo0Oo0;

import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public final class OooOo00 {
    private final Map<String, String> requestProperties = new HashMap();
    @Nullable
    private Map<String, String> requestPropertiesSnapshot;

    public final synchronized Map HISPj7KHQ7() {
        try {
            if (this.requestPropertiesSnapshot == null) {
                this.requestPropertiesSnapshot = Collections.unmodifiableMap(new HashMap(this.requestProperties));
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.requestPropertiesSnapshot;
    }
}
