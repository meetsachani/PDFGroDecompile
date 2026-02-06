package com.fasterxml.jackson.core;

import oOOO0O0O.o0OoOoO.C4736DxDJysLV5r;

public class JsonParseException extends JsonProcessingException {
    private static final long serialVersionUID = 2;
    protected transient C4736DxDJysLV5r _processor;

    @Deprecated
    public JsonParseException(String str, JsonLocation jsonLocation) {
        super(str, jsonLocation);
    }

    public JsonParseException withParser(C4736DxDJysLV5r dxDJysLV5r) {
        this._processor = dxDJysLV5r;
        return this;
    }

    @Deprecated
    public JsonParseException(String str, JsonLocation jsonLocation, Throwable th) {
        super(str, jsonLocation, th);
    }

    public C4736DxDJysLV5r getProcessor() {
        return this._processor;
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public JsonParseException(C4736DxDJysLV5r dxDJysLV5r, String str) {
        super(str, dxDJysLV5r == null ? null : dxDJysLV5r.Wja3o2vx62());
        this._processor = dxDJysLV5r;
    }

    public JsonParseException(C4736DxDJysLV5r dxDJysLV5r, String str, JsonLocation jsonLocation) {
        super(str, jsonLocation);
        this._processor = dxDJysLV5r;
    }

    public JsonParseException(C4736DxDJysLV5r dxDJysLV5r, String str, JsonLocation jsonLocation, Throwable th) {
        super(str, jsonLocation, th);
        this._processor = dxDJysLV5r;
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public JsonParseException(C4736DxDJysLV5r dxDJysLV5r, String str, Throwable th) {
        super(str, dxDJysLV5r == null ? null : dxDJysLV5r.Wja3o2vx62(), th);
        this._processor = dxDJysLV5r;
    }
}
