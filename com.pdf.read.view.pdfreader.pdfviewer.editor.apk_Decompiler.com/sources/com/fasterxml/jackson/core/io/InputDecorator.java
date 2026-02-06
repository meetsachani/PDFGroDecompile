package com.fasterxml.jackson.core.io;

import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.io.Serializable;
import oOOO0O0O.o0OO0O0.Wja3o2vx62;

public abstract class InputDecorator implements Serializable {
    private static final long serialVersionUID = 1;

    public abstract InputStream decorate(Wja3o2vx62 wja3o2vx62, InputStream inputStream) throws IOException;

    public abstract InputStream decorate(Wja3o2vx62 wja3o2vx62, byte[] bArr, int i, int i2) throws IOException;

    public abstract Reader decorate(Wja3o2vx62 wja3o2vx62, Reader reader) throws IOException;
}
