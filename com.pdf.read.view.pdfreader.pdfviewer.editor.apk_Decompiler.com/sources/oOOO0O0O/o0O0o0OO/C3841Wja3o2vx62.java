package oOOO0O0O.o0O0o0OO;

import java.io.InputStream;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* renamed from: oOOO0O0O.o0O0o0OO.Wja3o2vx62  reason: case insensitive filesystem */
public final class C3841Wja3o2vx62 {
    private final int a;

    /* renamed from: b  reason: collision with root package name */
    private final InputStream f4114b;
    private final Map<String, List<String>> c;

    public C3841Wja3o2vx62(int i, InputStream inputStream, Map map) {
        this.a = i;
        this.f4114b = inputStream;
        TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        for (Map.Entry entry : map.entrySet()) {
            if (!(entry.getKey() == null || ((String) entry.getKey()).trim().length() == 0)) {
                treeMap.put(entry.getKey(), Collections.unmodifiableList((List) entry.getValue()));
            }
        }
        this.c = Collections.unmodifiableMap(treeMap);
    }

    public final int HISPj7KHQ7() {
        return this.a;
    }

    public final InputStream Wja3o2vx62() {
        return this.f4114b;
    }

    public final Map eyd3OXAZgV() {
        return this.c;
    }
}
