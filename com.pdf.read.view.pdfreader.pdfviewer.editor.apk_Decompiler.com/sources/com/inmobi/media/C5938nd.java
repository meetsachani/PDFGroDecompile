package com.inmobi.media;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.nd  reason: case insensitive filesystem */
public final class C5938nd extends C5923md {
    public final Ya e;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C5938nd(Ya ya) {
        super(ya);
        C8255OooO0o0.OooOOO0(ya, "mRenderView");
        this.e = ya;
    }

    public final void a(byte b2) {
    }

    public final View d() {
        this.c = new WeakReference(this.e);
        return this.e;
    }

    public final void e() {
    }

    public final void a(HashMap hashMap) {
    }

    public final void a(View view, FriendlyObstructionPurpose friendlyObstructionPurpose) {
        C8255OooO0o0.OooOOO0(view, "childView");
        C8255OooO0o0.OooOOO0(friendlyObstructionPurpose, "obstructionCode");
    }

    public final void a(Context context, byte b2) {
        C8255OooO0o0.OooOOO0(context, "context");
    }

    public final void a(View view) {
        C8255OooO0o0.OooOOO0(view, "childView");
    }

    public final View a(View view, ViewGroup viewGroup, boolean z) {
        C8255OooO0o0.OooOOO0(viewGroup, "parent");
        return d();
    }
}
