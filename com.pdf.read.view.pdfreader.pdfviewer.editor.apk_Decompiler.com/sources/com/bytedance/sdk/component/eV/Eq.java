package com.bytedance.sdk.component.eV;

import java.io.InputStream;

public interface Eq extends Is<String, byte[]> {
    InputStream Is(String str);
}
