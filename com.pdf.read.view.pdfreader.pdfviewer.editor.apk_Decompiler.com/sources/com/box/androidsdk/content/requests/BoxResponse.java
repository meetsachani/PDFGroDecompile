package com.box.androidsdk.content.requests;

import com.box.androidsdk.content.models.BoxObject;
import java.io.Serializable;

public class BoxResponse<E extends BoxObject> implements Serializable {
    protected final Exception mException;
    protected final BoxRequest mRequest;
    protected final E mResult;

    public BoxResponse(E e, Exception exc, BoxRequest boxRequest) {
        this.mResult = e;
        this.mException = exc;
        this.mRequest = boxRequest;
    }

    public E a() {
        return this.mResult;
    }

    public Exception b() {
        return this.mException;
    }

    public boolean c() {
        return this.mException == null;
    }
}
