package oOOO0O0O.o0O0o00o;

import com.crashlytics.android.answers.CustomEvent;
import java.util.HashMap;
import java.util.Map;

public final class eyd3OXAZgV {
    private final String a;

    /* renamed from: b  reason: collision with root package name */
    private final Map<String, Object> f4102b = new HashMap();

    public eyd3OXAZgV(String str) {
        this.a = str;
    }

    public final CustomEvent HISPj7KHQ7() {
        CustomEvent customEvent = new CustomEvent(this.a);
        for (String next : this.f4102b.keySet()) {
            Object obj = this.f4102b.get(next);
            if (obj instanceof String) {
                customEvent.putCustomAttribute(next, (String) obj);
            } else if (obj instanceof Number) {
                customEvent.putCustomAttribute(next, (Number) obj);
            }
        }
        return customEvent;
    }
}
