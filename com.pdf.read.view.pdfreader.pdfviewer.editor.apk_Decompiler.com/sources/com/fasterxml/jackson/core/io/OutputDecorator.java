package com.fasterxml.jackson.core.io;

import java.io.IOException;
import java.io.OutputStream;
import java.io.Serializable;
import java.io.Writer;
import oOOO0O0O.o0OO0O0.Wja3o2vx62;

public abstract class OutputDecorator implements Serializable {
    public abstract OutputStream decorate(Wja3o2vx62 wja3o2vx62, OutputStream outputStream) throws IOException;

    public abstract Writer decorate(Wja3o2vx62 wja3o2vx62, Writer writer) throws IOException;
}
