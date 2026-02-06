package com.bytedance.adsdk.vDE.EM;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;

public interface EM extends Closeable {
    String EM();

    String Eq();

    boolean Is();

    InputStream vDE() throws IOException;
}
