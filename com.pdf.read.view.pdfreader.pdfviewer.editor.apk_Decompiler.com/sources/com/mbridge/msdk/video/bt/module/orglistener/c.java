package com.mbridge.msdk.video.bt.module.orglistener;

import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.video.bt.module.listener.b;

public class c extends b {
    private b c;
    private String d;

    public c(b bVar, String str) {
        this.c = bVar;
        this.d = str;
    }

    public void a(com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
        if (this.c != null) {
            o0.a("H5ShowRewardListener", "onAdShow");
            this.c.a(this.d);
        }
    }

    public void b(String str, String str2) {
        if (this.c != null) {
            o0.a("H5ShowRewardListener", "onVideoComplete");
            this.c.a(this.d, str, str2);
        }
    }

    public void a(com.mbridge.msdk.foundation.same.report.metrics.c cVar, boolean z, com.mbridge.msdk.videocommon.entity.c cVar2) {
        if (this.c != null) {
            o0.a("H5ShowRewardListener", "onAdClose");
            this.c.a(this.d, z, cVar2);
        }
    }

    public void a(com.mbridge.msdk.foundation.same.report.metrics.c cVar, String str) {
        if (this.c != null) {
            o0.a("H5ShowRewardListener", "onShowFail");
            this.c.a(this.d, str);
        }
    }

    public void a(boolean z, String str, String str2) {
        if (this.c != null) {
            o0.a("H5ShowRewardListener", "onVideoAdClicked");
            this.c.b(this.d, str, str2);
        }
    }

    public void a(String str, String str2) {
        if (this.c != null) {
            o0.a("H5ShowRewardListener", "onEndcardShow");
            this.c.c(this.d, str, str2);
        }
    }

    public void a(int i, String str, String str2) {
        if (this.c != null) {
            o0.a("H5ShowRewardListener", "onAutoLoad");
            this.c.a(this.d, i, str, str2);
        }
    }
}
