package com.inmobi.media;

import androidx.core.app.NotificationCompat;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oO0.C8179OooO0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.g7  reason: case insensitive filesystem */
public final class C5827g7 extends Lambda implements Function1 {
    public final /* synthetic */ int[] a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C5827g7(int[] iArr) {
        super(1);
        this.a = iArr;
    }

    public final Object invoke(Object obj) {
        C5747b2 b2Var = (C5747b2) obj;
        C8255OooO0o0.OooOOO0(b2Var, NotificationCompat.CATEGORY_EVENT);
        return Boolean.valueOf(C8179OooO0oO.OoooOoO(this.a, b2Var.a));
    }
}
