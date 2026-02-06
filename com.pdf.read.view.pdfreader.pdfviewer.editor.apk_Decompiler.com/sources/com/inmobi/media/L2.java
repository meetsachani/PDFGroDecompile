package com.inmobi.media;

import android.content.ContentValues;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class L2 extends Lambda implements Function1 {
    public static final L2 a = new L2();

    public L2() {
        super(1);
    }

    public final Object invoke(Object obj) {
        ContentValues contentValues = (ContentValues) obj;
        C8255OooO0o0.OooOOO0(contentValues, "contentValues");
        if (contentValues.getAsString("config_value") != null) {
            return contentValues.getAsLong("update_ts");
        }
        return null;
    }
}
