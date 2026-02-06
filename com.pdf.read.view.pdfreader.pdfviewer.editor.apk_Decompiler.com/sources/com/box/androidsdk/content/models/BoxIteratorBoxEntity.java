package com.box.androidsdk.content.models;

import com.box.androidsdk.content.models.BoxEntity;
import oOOO0O0O.o0OoOoOO.C4747eyd3OXAZgV;

public class BoxIteratorBoxEntity<E extends BoxEntity> extends BoxIterator<E> {
    private static final long serialVersionUID = 8036181424029520417L;
    private transient C4747eyd3OXAZgV a;

    public C4747eyd3OXAZgV b() {
        C4747eyd3OXAZgV eyd3oxazgv = this.a;
        if (eyd3oxazgv != null) {
            return eyd3oxazgv;
        }
        C4747eyd3OXAZgV c = BoxEntity.c();
        this.a = c;
        return c;
    }
}
