package com.bytedance.sdk.component.Is;

import java.lang.reflect.Type;

public interface eAq {
    <T> T Is(String str, Type type);

    <T> String Is(T t);
}
