package com.box.androidsdk.content.requests;

import com.box.androidsdk.content.BoxException;
import com.box.androidsdk.content.models.BoxJsonObject;
import com.box.androidsdk.content.models.BoxSession;
import com.box.androidsdk.content.requests.BoxRequest;
import java.util.Locale;

public abstract class BoxRequestItem<E extends BoxJsonObject, R extends BoxRequest<E, R>> extends BoxRequest<E, R> {
    protected static String c = "fields";
    protected String mId = null;

    public BoxRequestItem(Class<E> cls, String str, String str2, BoxSession boxSession) {
        super(cls, str2, boxSession);
        this.mContentType = BoxRequest.ContentTypes.JSON;
        this.mId = str;
    }

    public R a(String... strArr) {
        if (strArr.length == 1 && strArr[0] == null) {
            this.mQueryMap.remove(c);
            return this;
        }
        if (strArr.length > 0) {
            StringBuilder sb = new StringBuilder();
            sb.append(strArr[0]);
            for (int i = 1; i < strArr.length; i++) {
                Locale locale = Locale.ENGLISH;
                String str = strArr[i];
                sb.append("," + str);
            }
            this.mQueryMap.put(c, sb.toString());
        }
        return this;
    }

    public void a(BoxResponse<E> boxResponse) throws BoxException {
        super.a(boxResponse);
        super.b(boxResponse);
    }
}
