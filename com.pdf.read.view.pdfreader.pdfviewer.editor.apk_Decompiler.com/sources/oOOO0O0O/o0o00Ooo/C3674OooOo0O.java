package oOOO0O0O.o0O00Ooo;

import android.text.TextUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import oOOO0O0O.o00oO0o.C3038OoooO;

/* renamed from: oOOO0O0O.o0O00Ooo.OooOo0O  reason: case insensitive filesystem */
public final class C3674OooOo0O implements C3672OooOOoo {
    private volatile Map<String, String> combinedHeaders;
    private final Map<String, List<C3673OooOo0>> headers;

    public C3674OooOo0O(Map map) {
        this.headers = Collections.unmodifiableMap(map);
    }

    public final Map HISPj7KHQ7() {
        if (this.combinedHeaders == null) {
            synchronized (this) {
                try {
                    if (this.combinedHeaders == null) {
                        this.combinedHeaders = Collections.unmodifiableMap(Wja3o2vx62());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.combinedHeaders;
    }

    public final HashMap Wja3o2vx62() {
        HashMap hashMap = new HashMap();
        for (Map.Entry next : this.headers.entrySet()) {
            List list = (List) next.getValue();
            StringBuilder sb = new StringBuilder();
            int size = list.size();
            for (int i = 0; i < size; i++) {
                String HISPj7KHQ7 = ((C3673OooOo0) list.get(i)).HISPj7KHQ7();
                if (!TextUtils.isEmpty(HISPj7KHQ7)) {
                    sb.append(HISPj7KHQ7);
                    if (i != list.size() - 1) {
                        sb.append(',');
                    }
                }
            }
            String sb2 = sb.toString();
            if (!TextUtils.isEmpty(sb2)) {
                hashMap.put(next.getKey(), sb2);
            }
        }
        return hashMap;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C3674OooOo0O) {
            return this.headers.equals(((C3674OooOo0O) obj).headers);
        }
        return false;
    }

    public final int hashCode() {
        return this.headers.hashCode();
    }

    public final String toString() {
        return C3038OoooO.OooO0oO(new StringBuilder("LazyHeaders{headers="), this.headers, '}');
    }
}
