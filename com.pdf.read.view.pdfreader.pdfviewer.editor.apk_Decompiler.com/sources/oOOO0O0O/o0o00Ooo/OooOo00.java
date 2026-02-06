package oOOO0O0O.o0O00Ooo;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class OooOo00 {
    private static final Map<String, List<C3673OooOo0>> DEFAULT_HEADERS;
    private static final String DEFAULT_USER_AGENT;
    private static final String USER_AGENT_HEADER = "User-Agent";
    private boolean copyOnModify = true;
    private Map<String, List<C3673OooOo0>> headers = DEFAULT_HEADERS;
    private boolean isUserAgentDefault = true;

    static {
        String property = System.getProperty("http.agent");
        if (!TextUtils.isEmpty(property)) {
            int length = property.length();
            StringBuilder sb = new StringBuilder(property.length());
            for (int i = 0; i < length; i++) {
                char charAt = property.charAt(i);
                if ((charAt > 31 || charAt == 9) && charAt < 127) {
                    sb.append(charAt);
                } else {
                    sb.append('?');
                }
            }
            property = sb.toString();
        }
        DEFAULT_USER_AGENT = property;
        HashMap hashMap = new HashMap(2);
        if (!TextUtils.isEmpty(property)) {
            hashMap.put("User-Agent", Collections.singletonList(new C3673OooOo0(property)));
        }
        DEFAULT_HEADERS = Collections.unmodifiableMap(hashMap);
    }

    public final void HISPj7KHQ7() {
        C3673OooOo0 oooOo0 = new C3673OooOo0("image/*");
        eyd3OXAZgV();
        List list = this.headers.get("Accept");
        if (list == null) {
            list = new ArrayList();
            this.headers.put("Accept", list);
        }
        list.add(oooOo0);
    }

    public final C3674OooOo0O Wja3o2vx62() {
        this.copyOnModify = true;
        return new C3674OooOo0O(this.headers);
    }

    public final void eyd3OXAZgV() {
        if (this.copyOnModify) {
            this.copyOnModify = false;
            HashMap hashMap = new HashMap(this.headers.size());
            for (Map.Entry next : this.headers.entrySet()) {
                hashMap.put(next.getKey(), new ArrayList((Collection) next.getValue()));
            }
            this.headers = hashMap;
        }
    }
}
