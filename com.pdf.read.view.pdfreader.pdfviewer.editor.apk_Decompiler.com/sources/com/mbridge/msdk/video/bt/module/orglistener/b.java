package com.mbridge.msdk.video.bt.module.orglistener;

import com.mbridge.msdk.foundation.same.report.metrics.c;
import com.mbridge.msdk.foundation.tools.o0;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;

public class b implements h {
    private Boolean a = null;

    /* renamed from: b  reason: collision with root package name */
    private Boolean f6057b = null;

    public void a() {
        this.f6057b = Boolean.TRUE;
    }

    public void b() {
        this.a = Boolean.TRUE;
    }

    public Boolean c() {
        return this.f6057b;
    }

    public Boolean d() {
        return this.a;
    }

    public void a(c cVar) {
        o0.a("ShowRewardListener", "onAdShow");
        this.a = Boolean.TRUE;
    }

    public void b(String str, String str2) {
        C5436HISPj7KHQ7.OooO("onVideoComplete: ", str2, "ShowRewardListener");
    }

    public void a(c cVar, boolean z, com.mbridge.msdk.videocommon.entity.c cVar2) {
        o0.a("ShowRewardListener", "onAdClose:isCompleteView:" + z + ",reward:" + cVar2);
    }

    public void a(c cVar, String str) {
        C5436HISPj7KHQ7.OooO("onShowFail:", str, "ShowRewardListener");
        this.f6057b = Boolean.TRUE;
    }

    public void a(boolean z, String str, String str2) {
        C5436HISPj7KHQ7.OooO("onVideoAdClicked:", str2, "ShowRewardListener");
    }

    public void a(boolean z, int i) {
        o0.a("ShowRewardListener", "onAdCloseWithIVReward: " + z + "  " + i);
    }

    public void a(String str, String str2) {
        C5436HISPj7KHQ7.OooO("onEndcardShow: ", str2, "ShowRewardListener");
    }

    public void a(int i, String str, String str2) {
        C5436HISPj7KHQ7.OooO("onAutoLoad: ", str2, "ShowRewardListener");
    }
}
