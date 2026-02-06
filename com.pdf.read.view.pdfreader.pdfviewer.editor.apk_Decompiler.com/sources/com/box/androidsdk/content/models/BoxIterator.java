package com.box.androidsdk.content.models;

import com.box.androidsdk.content.models.BoxJsonObject;
import com.d.a.d;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import oOOO0O0O.o0OoOoOO.C4747eyd3OXAZgV;

public abstract class BoxIterator<E extends BoxJsonObject> extends BoxJsonObject implements Iterable<E> {
    private static final long serialVersionUID = 8036181424029520417L;

    public E a(int i) {
        return a(b(), i);
    }

    public void a_(d dVar) {
        super.a_(dVar);
    }

    public abstract C4747eyd3OXAZgV b();

    public Iterator<E> iterator() {
        return a() == null ? Collections.emptyList().iterator() : a().iterator();
    }

    public E a(C4747eyd3OXAZgV eyd3oxazgv, int i) {
        return (BoxJsonObject) a().get(i);
    }

    public ArrayList<E> a() {
        return a(b(), RemoteConfigConstants.ResponseFieldKey.ENTRIES);
    }
}
