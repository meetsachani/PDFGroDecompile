package oOOO0O0O.oOOOOooO;

import java.util.HashMap;
import java.util.List;
import oOOO0O0O.oO00ooOO.C7545DxDJysLV5r;
import oOOO0O0O.oO00ooOO.C7546HISPj7KHQ7;
import okhttp3.HttpUrl;

public final class o00000OO {
    private final List<o000000O> modules;
    private final String zendeskHost;

    public o00000OO(String str, List list) {
        HttpUrl parse = HttpUrl.parse(str);
        this.zendeskHost = parse != null ? parse.host() : null;
        this.modules = C7546HISPj7KHQ7.eyd3OXAZgV(list);
    }

    public final o000000 HISPj7KHQ7(String str) {
        o000000 o000000;
        String str2;
        if (!C7545DxDJysLV5r.Wja3o2vx62(this.zendeskHost, str)) {
            return new o000000((String) null, (HashMap) null);
        }
        HttpUrl parse = HttpUrl.parse(str);
        if (parse == null || !parse.host().equals(this.zendeskHost)) {
            return new o000000((String) null, (HashMap) null);
        }
        for (o000000O o000000o : this.modules) {
            o000000o.getClass();
            List<String> pathSegments = parse.pathSegments();
            if (pathSegments.size() < 3 || pathSegments.size() > 4) {
                o000000 = new o000000("help_center_view_article", (HashMap) null);
            } else {
                int indexOf = pathSegments.indexOf("articles");
                if ("hc".equals(pathSegments.get(0))) {
                    if (indexOf == 1 || indexOf == 2) {
                        if (indexOf + 2 != pathSegments.size()) {
                            o000000 = new o000000("help_center_view_article", (HashMap) null);
                        } else {
                            String str3 = pathSegments.get(indexOf + 1);
                            String[] split = str3.split("-");
                            if (split == null || split.length == 0) {
                                o000000 = new o000000("help_center_view_article", (HashMap) null);
                            } else {
                                try {
                                    long parseLong = Long.parseLong(split[0]);
                                    StringBuilder sb = new StringBuilder(str3.length());
                                    if (split.length > 1) {
                                        int length = split.length;
                                        for (int i = 1; i < length; i++) {
                                            sb.append(split[i]);
                                            sb.append(' ');
                                        }
                                        str2 = sb.toString().trim();
                                    } else {
                                        str2 = "";
                                    }
                                    HashMap hashMap = new HashMap();
                                    hashMap.put("help_center_article_id", Long.valueOf(parseLong));
                                    hashMap.put("help_center_article_title", str2);
                                    o000000 = new o000000("help_center_view_article", hashMap);
                                } catch (NumberFormatException unused) {
                                    o000000 = new o000000("help_center_view_article", (HashMap) null);
                                }
                            }
                        }
                    }
                }
                o000000 = new o000000("help_center_view_article", (HashMap) null);
            }
            if (o000000.eyd3OXAZgV()) {
                return o000000;
            }
        }
        return new o000000((String) null, (HashMap) null);
    }
}
