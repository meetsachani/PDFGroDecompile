package com.inmobi.media;

import android.view.View;
import android.view.ViewGroup;
import com.iab.omid.library.inmobi.adsession.AdEvents;
import com.iab.omid.library.inmobi.adsession.AdSession;
import com.iab.omid.library.inmobi.adsession.AdSessionContext;
import com.iab.omid.library.inmobi.adsession.ErrorType;
import com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose;
import com.iab.omid.library.inmobi.adsession.ImpressionType;
import com.iab.omid.library.inmobi.adsession.media.InteractionType;
import com.iab.omid.library.inmobi.adsession.media.MediaEvents;
import com.iab.omid.library.inmobi.adsession.media.PlayerState;
import com.iab.omid.library.inmobi.adsession.media.VastProperties;
import java.util.Map;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOO000oo.C8900eyd3OXAZgV;

/* renamed from: com.inmobi.media.z9  reason: case insensitive filesystem */
public final class C6104z9 {
    public final String a;

    /* renamed from: b  reason: collision with root package name */
    public final ImpressionType f4599b;
    public AdSessionContext c;
    public final boolean d;
    public byte e;
    public AdSession f;
    public C6080y g;

    public C6104z9(String str, ImpressionType impressionType, AdSessionContext adSessionContext, boolean z) {
        C8255OooO0o0.OooOOO0(str, "mAdSessionType");
        C8255OooO0o0.OooOOO0(impressionType, "impressionType");
        this.a = str;
        this.f4599b = impressionType;
        this.c = adSessionContext;
        this.d = z;
    }

    public static boolean a(byte b2, byte b3) {
        if (b2 == b3) {
            return true;
        }
        C6058w5 w5Var = C6058w5.a;
        C6058w5.d.a(new C5777d2(new Exception(C8900eyd3OXAZgV.eyd3OXAZgV(b2, b3, "Omid AdSession State Error currentState :: ", ", expectedState :: "))));
        return false;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0065, code lost:
        r0 = com.iab.omid.library.inmobi.adsession.AdSession.createAdSession(com.iab.omid.library.inmobi.adsession.AdSessionConfiguration.createAdSessionConfiguration(r4, r7.f4599b, r2, r3, r0), r7.c);
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, "createAdSession(...)");
        r7.f = r0;
        r7.g = new com.inmobi.media.C6080y(r0, r7.a);
        r7.e = 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0027, code lost:
        r4 = r3;
        r3 = r2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(android.view.View r8, java.util.Map r9, android.view.View r10) {
        /*
            r7 = this;
            java.lang.String r0 = "trackingView"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r8, r0)
            com.iab.omid.library.inmobi.adsession.AdSession r0 = r7.f
            r1 = 1
            if (r0 == 0) goto L_0x000c
            goto L_0x0083
        L_0x000c:
            boolean r0 = r7.d
            com.iab.omid.library.inmobi.adsession.Owner r2 = com.iab.omid.library.inmobi.adsession.Owner.JAVASCRIPT
            com.iab.omid.library.inmobi.adsession.CreativeType r3 = com.iab.omid.library.inmobi.adsession.CreativeType.DEFINED_BY_JAVASCRIPT
            java.lang.String r4 = r7.a
            int r5 = r4.hashCode()
            switch(r5) {
                case -2139264536: goto L_0x0052;
                case -1329992236: goto L_0x0044;
                case -1191784049: goto L_0x0036;
                case 363190080: goto L_0x002a;
                case 538665083: goto L_0x001c;
                default: goto L_0x001b;
            }
        L_0x001b:
            goto L_0x005a
        L_0x001c:
            java.lang.String r5 = "html_video_ad"
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L_0x0025
            goto L_0x005a
        L_0x0025:
            com.iab.omid.library.inmobi.adsession.CreativeType r3 = com.iab.omid.library.inmobi.adsession.CreativeType.VIDEO
        L_0x0027:
            r4 = r3
            r3 = r2
            goto L_0x0065
        L_0x002a:
            java.lang.String r5 = "html_audio_ad"
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L_0x0033
            goto L_0x005a
        L_0x0033:
            com.iab.omid.library.inmobi.adsession.CreativeType r3 = com.iab.omid.library.inmobi.adsession.CreativeType.AUDIO
            goto L_0x0027
        L_0x0036:
            java.lang.String r5 = "native_video_ad"
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L_0x003f
            goto L_0x005a
        L_0x003f:
            com.iab.omid.library.inmobi.adsession.Owner r2 = com.iab.omid.library.inmobi.adsession.Owner.NATIVE
            com.iab.omid.library.inmobi.adsession.CreativeType r3 = com.iab.omid.library.inmobi.adsession.CreativeType.VIDEO
            goto L_0x0027
        L_0x0044:
            java.lang.String r5 = "html_display_ad"
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L_0x004d
            goto L_0x005a
        L_0x004d:
            com.iab.omid.library.inmobi.adsession.Owner r3 = com.iab.omid.library.inmobi.adsession.Owner.NONE
            com.iab.omid.library.inmobi.adsession.CreativeType r4 = com.iab.omid.library.inmobi.adsession.CreativeType.HTML_DISPLAY
            goto L_0x0065
        L_0x0052:
            java.lang.String r5 = "native_display_ad"
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L_0x005f
        L_0x005a:
            r4 = 0
            r6 = r4
            r4 = r3
            r3 = r6
            goto L_0x0065
        L_0x005f:
            com.iab.omid.library.inmobi.adsession.Owner r2 = com.iab.omid.library.inmobi.adsession.Owner.NATIVE
            com.iab.omid.library.inmobi.adsession.Owner r3 = com.iab.omid.library.inmobi.adsession.Owner.NONE
            com.iab.omid.library.inmobi.adsession.CreativeType r4 = com.iab.omid.library.inmobi.adsession.CreativeType.NATIVE_DISPLAY
        L_0x0065:
            com.iab.omid.library.inmobi.adsession.ImpressionType r5 = r7.f4599b
            com.iab.omid.library.inmobi.adsession.AdSessionConfiguration r0 = com.iab.omid.library.inmobi.adsession.AdSessionConfiguration.createAdSessionConfiguration(r4, r5, r2, r3, r0)
            com.iab.omid.library.inmobi.adsession.AdSessionContext r2 = r7.c
            com.iab.omid.library.inmobi.adsession.AdSession r0 = com.iab.omid.library.inmobi.adsession.AdSession.createAdSession(r0, r2)
            java.lang.String r2 = "createAdSession(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r2)
            r7.f = r0
            com.inmobi.media.y r2 = new com.inmobi.media.y
            java.lang.String r3 = r7.a
            r2.<init>(r0, r3)
            r7.g = r2
            r7.e = r1
        L_0x0083:
            byte r0 = r7.e
            boolean r0 = a((byte) r0, (byte) r1)
            if (r0 == 0) goto L_0x0092
            com.iab.omid.library.inmobi.adsession.AdSession r0 = r7.f
            if (r0 == 0) goto L_0x0092
            r0.registerAdView(r8)
        L_0x0092:
            if (r9 == 0) goto L_0x00b8
            java.util.Set r0 = r9.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L_0x009c:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x00b8
            java.lang.Object r2 = r0.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r3 = r2.getKey()
            android.view.View r3 = (android.view.View) r3
            java.lang.Object r2 = r2.getValue()
            com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose r2 = (com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose) r2
            r7.a((android.view.View) r3, (com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose) r2)
            goto L_0x009c
        L_0x00b8:
            if (r10 == 0) goto L_0x00c3
            boolean r0 = r10 instanceof android.view.ViewGroup
            if (r0 == 0) goto L_0x00c3
            android.view.ViewGroup r10 = (android.view.ViewGroup) r10
            r7.a((android.view.View) r8, (java.util.Map) r9, (android.view.ViewGroup) r10)
        L_0x00c3:
            byte r8 = r7.e
            boolean r8 = a((byte) r8, (byte) r1)
            if (r8 == 0) goto L_0x00d5
            com.iab.omid.library.inmobi.adsession.AdSession r8 = r7.f
            if (r8 == 0) goto L_0x00d2
            r8.start()
        L_0x00d2:
            r8 = 2
            r7.e = r8
        L_0x00d5:
            com.iab.omid.library.inmobi.adsession.AdSession r8 = r7.f
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r8)
            r8.getAdSessionId()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C6104z9.a(android.view.View, java.util.Map, android.view.View):void");
    }

    public final void a(int i, int i2, float f2, VastProperties vastProperties) {
        MediaEvents mediaEvents;
        C6080y yVar;
        AdEvents adEvents;
        AdSession adSession;
        C8255OooO0o0.OooOOO0(vastProperties, "vastProperties");
        if (a(this.e, (byte) 2)) {
            byte b2 = (byte) i;
            if (b2 == 17) {
                ErrorType errorType = ErrorType.VIDEO;
                C8255OooO0o0.OooOOO0(errorType, "errorType");
                if (a(this.e, (byte) 2) && (adSession = this.f) != null) {
                    adSession.error(errorType, "Unknown Player error");
                }
            } else if (!(b2 != 0 || (yVar = this.g) == null || (adEvents = yVar.a) == null)) {
                adEvents.impressionOccurred();
            }
            C6080y yVar2 = this.g;
            if (yVar2 != null && (mediaEvents = yVar2.f4592b) != null) {
                if (b2 == 7) {
                    mediaEvents.pause();
                } else if (b2 == 5) {
                    AdEvents adEvents2 = yVar2.a;
                    if (adEvents2 != null) {
                        adEvents2.loaded(vastProperties);
                    }
                } else if (b2 == 6) {
                    mediaEvents.start((float) i2, f2);
                } else if (b2 == 8 || b2 == 16) {
                    mediaEvents.resume();
                } else if (b2 == 15) {
                    mediaEvents.skipped();
                } else if (b2 == 9) {
                    mediaEvents.firstQuartile();
                } else if (b2 == 10) {
                    mediaEvents.midpoint();
                } else if (b2 == 11) {
                    mediaEvents.thirdQuartile();
                } else if (b2 == 12) {
                    mediaEvents.complete();
                } else if (b2 == 13) {
                    mediaEvents.volumeChange(0.0f);
                } else if (b2 == 14) {
                    mediaEvents.volumeChange(f2);
                } else if (b2 == 1) {
                    mediaEvents.playerStateChange(PlayerState.FULLSCREEN);
                } else if (b2 == 2) {
                    mediaEvents.playerStateChange(PlayerState.NORMAL);
                } else if (b2 == 4) {
                    mediaEvents.adUserInteraction(InteractionType.CLICK);
                } else if (b2 == 18) {
                    mediaEvents.adUserInteraction(InteractionType.INVITATION_ACCEPTED);
                }
            }
        }
    }

    public final void a(View view, FriendlyObstructionPurpose friendlyObstructionPurpose) {
        C8255OooO0o0.OooOOO0(view, "childView");
        C8255OooO0o0.OooOOO0(friendlyObstructionPurpose, "obstructionCode");
        byte b2 = this.e;
        if (b2 > 0) {
            AdSession adSession = this.f;
            if (adSession != null) {
                adSession.addFriendlyObstruction(view, friendlyObstructionPurpose, (String) null);
                return;
            }
            return;
        }
        C6058w5 w5Var = C6058w5.a;
        C6058w5.d.a(new C5777d2(new Exception(OooOOO0.SJowARcXwM("Omid AdSession State Error currentState :: ", b2, ", expectedState :: 1"))));
    }

    public final void a() {
        AdSession adSession = this.f;
        if (adSession != null) {
            adSession.getAdSessionId();
        }
        if (a(this.e, (byte) 2)) {
            AdSession adSession2 = this.f;
            if (adSession2 != null) {
                adSession2.finish();
            }
            this.f = null;
            this.e = 3;
        }
    }

    public final void a(View view, Map map, ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (!C8255OooO0o0.OooO0o(childAt, view)) {
                if (map == null || !map.containsKey(childAt)) {
                    C8255OooO0o0.OooOO0(childAt);
                    a(childAt, FriendlyObstructionPurpose.OTHER);
                }
                if (childAt instanceof ViewGroup) {
                    ViewGroup viewGroup2 = (ViewGroup) childAt;
                    if (viewGroup2.getChildCount() > 0) {
                        a(view, map, viewGroup2);
                    }
                }
            }
        }
    }
}
