package com.inmobi.media;

import android.media.MediaPlayer;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.HashMap;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class J8 implements MediaPlayer.OnPreparedListener {
    public final /* synthetic */ L8 a;

    public J8(L8 l8) {
        this.a = l8;
    }

    public final void onPrepared(MediaPlayer mediaPlayer) {
        HashMap hashMap;
        E8 e8;
        HashMap hashMap2;
        HashMap hashMap3;
        C8255OooO0o0.OooOOO0(mediaPlayer, CampaignEx.JSON_KEY_AD_MP);
        if (this.a.getMediaPlayer() != null) {
            C5828g8 mediaPlayer2 = this.a.getMediaPlayer();
            if (mediaPlayer2 != null) {
                mediaPlayer2.a = 2;
            }
            L8 l8 = this.a;
            l8.r = true;
            l8.q = true;
            l8.p = true;
            E8 e82 = l8.n;
            if (e82 != null) {
                e82.setEnabled(true);
            }
            this.a.e = mediaPlayer.getVideoWidth();
            this.a.f = mediaPlayer.getVideoHeight();
            Object tag = this.a.getTag();
            Boolean bool = null;
            C8 c8 = tag instanceof C8 ? (C8) tag : null;
            int i = 0;
            if (c8 != null) {
                Object obj = c8.t.get("didCompleteQ4");
                C8255OooO0o0.OooOO0O(obj, "null cannot be cast to non-null type kotlin.Boolean");
                if (((Boolean) obj).booleanValue()) {
                    this.a.a(8, 0);
                    Object obj2 = c8.t.get("placementType");
                    C8255OooO0o0.OooOO0O(obj2, "null cannot be cast to non-null type kotlin.Byte");
                    if (((Byte) obj2).byteValue() == 1) {
                        return;
                    }
                }
            }
            G8 playbackEventListener = this.a.getPlaybackEventListener();
            if (playbackEventListener != null) {
                ((C5738a8) playbackEventListener).a((byte) 0);
            }
            Object obj3 = (c8 == null || (hashMap3 = c8.t) == null) ? null : hashMap3.get("didCompleteQ4");
            if (C8255OooO0o0.OooO0o(obj3 instanceof Boolean ? (Boolean) obj3 : null, Boolean.FALSE)) {
                Object obj4 = c8.t.get("seekPosition");
                C8255OooO0o0.OooOO0O(obj4, "null cannot be cast to non-null type kotlin.Int");
                i = ((Integer) obj4).intValue();
            }
            L8 l82 = this.a;
            if (l82.e == 0 || l82.f == 0) {
                C5828g8 mediaPlayer3 = l82.getMediaPlayer();
                if (mediaPlayer3 != null && 3 == mediaPlayer3.f4500b) {
                    Object obj5 = (c8 == null || (hashMap = c8.t) == null) ? null : hashMap.get("isFullScreen");
                    if (obj5 instanceof Boolean) {
                        bool = (Boolean) obj5;
                    }
                    if (C8255OooO0o0.OooO0o(bool, Boolean.TRUE)) {
                        this.a.start();
                        return;
                    }
                    return;
                }
                return;
            }
            C5828g8 mediaPlayer4 = l82.getMediaPlayer();
            if (mediaPlayer4 != null && 3 == mediaPlayer4.f4500b) {
                Object obj6 = (c8 == null || (hashMap2 = c8.t) == null) ? null : hashMap2.get("isFullScreen");
                if (obj6 instanceof Boolean) {
                    bool = (Boolean) obj6;
                }
                if (C8255OooO0o0.OooO0o(bool, Boolean.TRUE)) {
                    this.a.start();
                }
                E8 e83 = this.a.n;
                if (e83 != null) {
                    e83.d();
                }
            } else if (this.a.isPlaying()) {
            } else {
                if ((i != 0 || this.a.getCurrentPosition() > 0) && (e8 = this.a.n) != null) {
                    e8.d();
                }
            }
        }
    }
}
