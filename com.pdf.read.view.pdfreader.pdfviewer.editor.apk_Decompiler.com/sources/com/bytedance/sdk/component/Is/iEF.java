package com.bytedance.sdk.component.Is;

public enum iEF {
    PUBLIC,
    PROTECTED,
    PRIVATE;

    public String toString() {
        return this == PRIVATE ? "private" : this == PROTECTED ? "protected" : "public";
    }
}
