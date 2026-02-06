package com.fasterxml.jackson.core;

import oOOO0O0O.o0OoOoO.C4741eyd3OXAZgV;

public class JsonGenerationException extends JsonProcessingException {
    private static final long serialVersionUID = 123;
    protected transient C4741eyd3OXAZgV _processor;

    @Deprecated
    public JsonGenerationException(String str) {
        super(str, (JsonLocation) null);
    }

    public JsonGenerationException withGenerator(C4741eyd3OXAZgV eyd3oxazgv) {
        this._processor = eyd3oxazgv;
        return this;
    }

    @Deprecated
    public JsonGenerationException(String str, Throwable th) {
        super(str, (JsonLocation) null, th);
    }

    public C4741eyd3OXAZgV getProcessor() {
        return this._processor;
    }

    public JsonGenerationException(String str, Throwable th, C4741eyd3OXAZgV eyd3oxazgv) {
        super(str, (JsonLocation) null, th);
        this._processor = eyd3oxazgv;
    }

    public JsonGenerationException(String str, C4741eyd3OXAZgV eyd3oxazgv) {
        super(str, (JsonLocation) null);
        this._processor = eyd3oxazgv;
    }

    @Deprecated
    public JsonGenerationException(Throwable th) {
        super(th);
    }

    public JsonGenerationException(Throwable th, C4741eyd3OXAZgV eyd3oxazgv) {
        super(th);
        this._processor = eyd3oxazgv;
    }
}
