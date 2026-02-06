package com.box.androidsdk.content.requests;

import com.box.androidsdk.content.models.BoxItem;
import com.box.androidsdk.content.models.BoxSession;
import com.box.androidsdk.content.requests.BoxRequest;
import com.d.a.d;
import java.util.Map;

public abstract class BoxRequestItemUpdate<E extends BoxItem, R extends BoxRequest<E, R>> extends BoxRequestItem<E, R> {
    public BoxRequestItemUpdate(Class<E> cls, String str, String str2, BoxSession boxSession) {
        super(cls, str, str2, boxSession);
        this.mRequestMethod = BoxRequest.Methods.PUT;
    }

    public R a(String str) {
        this.mBodyMap.put("name", str);
        return this;
    }

    public void a(d dVar, Map.Entry<String, Object> entry) {
        if (entry.getKey().equals("parent")) {
            dVar.a(entry.getKey(), a(entry.getValue()));
        } else if (!entry.getKey().equals("shared_link")) {
            super.a(dVar, entry);
        } else if (entry.getValue() == null) {
            dVar.a(entry.getKey(), (String) null);
        } else {
            dVar.a(entry.getKey(), a(entry.getValue()));
        }
    }
}
