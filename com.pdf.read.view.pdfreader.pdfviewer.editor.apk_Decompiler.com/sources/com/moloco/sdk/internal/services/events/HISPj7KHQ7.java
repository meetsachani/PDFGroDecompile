package com.moloco.sdk.internal.services.events;

import com.moloco.sdk.internal.services.C6899OooO0o0;
import com.moloco.sdk.internal.services.OooO;
import com.moloco.sdk.internal.services.OooO0OO;
import com.moloco.sdk.internal.services.cWbN6pumKk;
import com.moloco.sdk.internal.services.usertracker.Wja3o2vx62;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.OyIbF7L6XB;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class HISPj7KHQ7 implements OyIbF7L6XB {
    public final Wja3o2vx62 BsUTWEAMAI;
    public final OooO0OO DxDJysLV5r;
    public final OooO HISPj7KHQ7;
    public final com.moloco.sdk.internal.services.OyIbF7L6XB R7N8DF4OVS;
    public final eyd3OXAZgV SJowARcXwM;
    public final cWbN6pumKk Wja3o2vx62;
    public final com.moloco.sdk.internal.services.proto.HISPj7KHQ7 cWbN6pumKk;
    public final C6899OooO0o0 eyd3OXAZgV;

    public HISPj7KHQ7(OooO oooO, cWbN6pumKk cwbn6pumkk, C6899OooO0o0 oooO0o0, OooO0OO oooO0OO, Wja3o2vx62 wja3o2vx62, com.moloco.sdk.internal.services.OyIbF7L6XB oyIbF7L6XB, com.moloco.sdk.internal.services.proto.HISPj7KHQ7 hISPj7KHQ7, eyd3OXAZgV eyd3oxazgv) {
        C8255OooO0o0.OooOOO0(oooO, "appInfoService");
        C8255OooO0o0.OooOOO0(cwbn6pumkk, "networkInfoService");
        C8255OooO0o0.OooOOO0(oooO0o0, "deviceInfoService");
        C8255OooO0o0.OooOOO0(oooO0OO, "screenInfoService");
        C8255OooO0o0.OooOOO0(wja3o2vx62, "userIdentifierService");
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "adDataService");
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "encoderService");
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "userEventConfigService");
        this.HISPj7KHQ7 = oooO;
        this.Wja3o2vx62 = cwbn6pumkk;
        this.eyd3OXAZgV = oooO0o0;
        this.DxDJysLV5r = oooO0OO;
        this.BsUTWEAMAI = wja3o2vx62;
        this.R7N8DF4OVS = oyIbF7L6XB;
        this.cWbN6pumKk = hISPj7KHQ7;
        this.SJowARcXwM = eyd3oxazgv;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v7, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v2, resolved type: java.lang.String} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0034  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object HISPj7KHQ7(long r11, com.moloco.sdk.xenoss.sdkdevkit.android.core.services.SJowARcXwM r13, java.lang.String r14, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r15) {
        /*
            r10 = this;
            boolean r0 = r15 instanceof com.moloco.sdk.internal.services.events.a$b
            if (r0 == 0) goto L_0x0013
            r0 = r15
            com.moloco.sdk.internal.services.events.a$b r0 = (com.moloco.sdk.internal.services.events.a$b) r0
            int r1 = r0.d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.d = r1
            goto L_0x0018
        L_0x0013:
            com.moloco.sdk.internal.services.events.a$b r0 = new com.moloco.sdk.internal.services.events.a$b
            r0.<init>(r10, r15)
        L_0x0018:
            java.lang.Object r15 = r0.f6386b
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.d
            r3 = 1
            if (r2 == 0) goto L_0x0034
            if (r2 != r3) goto L_0x002c
            java.lang.Object r11 = r0.a
            r14 = r11
            java.lang.String r14 = (java.lang.String) r14
            kotlin.Wja3o2vx62.Wja3o2vx62(r15)
            goto L_0x0057
        L_0x002c:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L_0x0034:
            kotlin.Wja3o2vx62.Wja3o2vx62(r15)
            com.moloco.sdk.internal.services.events.eyd3OXAZgV r15 = r10.SJowARcXwM
            com.moloco.sdk.internal.services.events.BsUTWEAMAI r15 = r15.HISPj7KHQ7
            boolean r15 = r15.HISPj7KHQ7
            if (r15 != 0) goto L_0x004c
            com.moloco.sdk.internal.MolocoLogger r4 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            r8 = 4
            r9 = 0
            java.lang.String r5 = "CustomUserEventBuilderServiceImpl"
            java.lang.String r6 = "Event reporting config disabled, UserAdInteractionExt not reporting"
            r7 = 0
            com.moloco.sdk.internal.MolocoLogger.debug$default(r4, r5, r6, r7, r8, r9)
            return r14
        L_0x004c:
            r0.a = r14
            r0.d = r3
            java.lang.Object r15 = r10.Wja3o2vx62(r11, r13, r0)
            if (r15 != r1) goto L_0x0057
            return r1
        L_0x0057:
            java.lang.String r15 = (java.lang.String) r15
            android.net.Uri r11 = android.net.Uri.parse(r14)
            android.net.Uri$Builder r11 = r11.buildUpon()
            java.lang.String r12 = "user_ad_interaction_ext"
            android.net.Uri$Builder r11 = r11.appendQueryParameter(r12, r15)
            android.net.Uri r11 = r11.build()
            java.lang.String r11 = r11.toString()
            java.lang.String r12 = "parse(\n            url\n …     ).build().toString()"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r11, r12)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.services.events.HISPj7KHQ7.HISPj7KHQ7(long, com.moloco.sdk.xenoss.sdkdevkit.android.core.services.SJowARcXwM, java.lang.String, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0045  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0087  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x008f  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x00b0  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x00bf  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x01fd  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x020a  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object Wja3o2vx62(long r9, com.moloco.sdk.xenoss.sdkdevkit.android.core.services.SJowARcXwM r11, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r12) {
        /*
            r8 = this;
            boolean r0 = r12 instanceof com.moloco.sdk.internal.services.events.a$a
            if (r0 == 0) goto L_0x0013
            r0 = r12
            com.moloco.sdk.internal.services.events.a$a r0 = (com.moloco.sdk.internal.services.events.a$a) r0
            int r1 = r0.i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.i = r1
            goto L_0x0018
        L_0x0013:
            com.moloco.sdk.internal.services.events.a$a r0 = new com.moloco.sdk.internal.services.events.a$a
            r0.<init>(r8, r12)
        L_0x0018:
            java.lang.Object r12 = r0.g
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.i
            r3 = 1
            if (r2 == 0) goto L_0x0045
            if (r2 != r3) goto L_0x003d
            long r9 = r0.f
            java.lang.Object r11 = r0.e
            com.moloco.sdk.o000000 r11 = (com.moloco.sdk.o000000) r11
            java.lang.Object r1 = r0.d
            com.moloco.sdk.o000000 r1 = (com.moloco.sdk.o000000) r1
            java.lang.Object r2 = r0.c
            com.moloco.sdk.o000000 r2 = (com.moloco.sdk.o000000) r2
            java.lang.Object r3 = r0.f6385b
            com.moloco.sdk.xenoss.sdkdevkit.android.core.services.SJowARcXwM r3 = (com.moloco.sdk.xenoss.sdkdevkit.android.core.services.SJowARcXwM) r3
            java.lang.Object r0 = r0.a
            com.moloco.sdk.internal.services.events.HISPj7KHQ7 r0 = (com.moloco.sdk.internal.services.events.HISPj7KHQ7) r0
            kotlin.Wja3o2vx62.Wja3o2vx62(r12)
            goto L_0x0071
        L_0x003d:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L_0x0045:
            kotlin.Wja3o2vx62.Wja3o2vx62(r12)
            com.moloco.sdk.o000000 r12 = com.moloco.sdk.o0000O0O.OooO0Oo()
            com.moloco.sdk.internal.services.events.eyd3OXAZgV r2 = r8.SJowARcXwM
            com.moloco.sdk.internal.services.events.BsUTWEAMAI r2 = r2.HISPj7KHQ7
            boolean r2 = r2.Wja3o2vx62
            if (r2 == 0) goto L_0x0079
            r0.a = r8
            r0.f6385b = r11
            r0.c = r12
            r0.d = r12
            r0.e = r12
            r0.f = r9
            r0.i = r3
            com.moloco.sdk.internal.services.usertracker.Wja3o2vx62 r2 = r8.BsUTWEAMAI
            java.lang.Object r0 = r2.HISPj7KHQ7(r0)
            if (r0 != r1) goto L_0x006b
            return r1
        L_0x006b:
            r3 = r11
            r11 = r12
            r1 = r11
            r2 = r1
            r12 = r0
            r0 = r8
        L_0x0071:
            java.lang.String r12 = (java.lang.String) r12
            r11.OyIbF7L6XB(r12)
            r12 = r1
            r11 = r3
            goto L_0x007b
        L_0x0079:
            r0 = r8
            r2 = r12
        L_0x007b:
            com.moloco.sdk.internal.services.OyIbF7L6XB r1 = r0.R7N8DF4OVS
            com.moloco.sdk.internal.services.OooO0O0 r1 = (com.moloco.sdk.internal.services.OooO0O0) r1
            oOOO0O0O.oO0oOO0O.OooO0o0 r1 = r1.HISPj7KHQ7()
            boolean r3 = r1 instanceof com.moloco.sdk.internal.services.BsUTWEAMAI
            if (r3 == 0) goto L_0x008f
            com.moloco.sdk.internal.services.BsUTWEAMAI r1 = (com.moloco.sdk.internal.services.BsUTWEAMAI) r1
            java.lang.String r1 = r1.HISPj7KHQ7
            r12.HISPj7KHQ7(r1)
            goto L_0x0091
        L_0x008f:
            boolean r1 = r1 instanceof com.moloco.sdk.internal.services.R7N8DF4OVS
        L_0x0091:
            r12.R7N8DF4OVS(r9)
            com.moloco.sdk.o0000Ooo r9 = com.moloco.sdk.C4997o00000oO.eyd3OXAZgV()
            r9.HISPj7KHQ7()
            com.google.protobuf.OooOooO r9 = r9.build()
            com.moloco.sdk.o00000oO r9 = (com.moloco.sdk.C4997o00000oO) r9
            r12.OooO0O0(r9)
            com.moloco.sdk.internal.services.OooO0OO r9 = r0.DxDJysLV5r
            com.moloco.sdk.internal.services.OooO00o r9 = r9.HISPj7KHQ7()
            boolean r10 = r11 instanceof com.moloco.sdk.xenoss.sdkdevkit.android.core.services.BsUTWEAMAI
            r1 = 10
            if (r10 == 0) goto L_0x00bf
            com.moloco.sdk.o00000Oo r9 = com.moloco.sdk.C4996o00000o0.Wja3o2vx62()
            com.google.protobuf.OooOooO r9 = r9.build()
            com.moloco.sdk.o00000o0 r9 = (com.moloco.sdk.C4996o00000o0) r9
            r12.SJowARcXwM(r9)
            goto L_0x01ab
        L_0x00bf:
            boolean r10 = r11 instanceof com.moloco.sdk.xenoss.sdkdevkit.android.core.services.DxDJysLV5r
            if (r10 == 0) goto L_0x0181
            com.moloco.sdk.o00000 r10 = com.moloco.sdk.o00000O0.cWbN6pumKk()
            com.moloco.sdk.xenoss.sdkdevkit.android.core.services.DxDJysLV5r r11 = (com.moloco.sdk.xenoss.sdkdevkit.android.core.services.DxDJysLV5r) r11
            com.moloco.sdk.xenoss.sdkdevkit.android.core.services.R7N8DF4OVS r3 = r11.HISPj7KHQ7
            com.moloco.sdk.o0000oo r3 = oOOO0O0O.oO0oOO0O.C8258OooOO0.eyd3OXAZgV(r3)
            r10.Wja3o2vx62(r3)
            com.moloco.sdk.o0000oO r3 = com.moloco.sdk.o0000O0.DxDJysLV5r()
            float r4 = r9.Wja3o2vx62
            r3.Wja3o2vx62(r4)
            float r9 = r9.DxDJysLV5r
            r3.HISPj7KHQ7(r9)
            com.google.protobuf.OooOooO r9 = r3.build()
            java.lang.String r3 = "newBuilder().apply {\n   …eenHeightDp\n    }.build()"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r9, r3)
            com.moloco.sdk.o0000O0 r9 = (com.moloco.sdk.o0000O0) r9
            r10.eyd3OXAZgV(r9)
            com.moloco.sdk.xenoss.sdkdevkit.android.core.services.cWbN6pumKk r9 = r11.eyd3OXAZgV
            if (r9 == 0) goto L_0x00f9
            com.moloco.sdk.o0000O0 r9 = oOOO0O0O.oO0oOO0O.C8258OooOO0.DxDJysLV5r(r9)
            r10.BsUTWEAMAI(r9)
        L_0x00f9:
            com.moloco.sdk.xenoss.sdkdevkit.android.core.services.R7N8DF4OVS r9 = r11.Wja3o2vx62
            if (r9 == 0) goto L_0x0104
            com.moloco.sdk.o0000oo r9 = oOOO0O0O.oO0oOO0O.C8258OooOO0.eyd3OXAZgV(r9)
            r10.DxDJysLV5r(r9)
        L_0x0104:
            java.util.ArrayList r9 = new java.util.ArrayList
            java.util.List r11 = r11.DxDJysLV5r
            int r3 = oOOO0O0O.oO0oO0.C8181OooOO0o.o0ooOO0(r11, r1)
            r9.<init>(r3)
            java.util.Iterator r11 = r11.iterator()
        L_0x0113:
            boolean r3 = r11.hasNext()
            if (r3 == 0) goto L_0x0174
            java.lang.Object r3 = r11.next()
            com.moloco.sdk.xenoss.sdkdevkit.android.core.services.eyd3OXAZgV r3 = (com.moloco.sdk.xenoss.sdkdevkit.android.core.services.eyd3OXAZgV) r3
            com.moloco.sdk.o000000O r4 = com.moloco.sdk.C4994o000000o.BsUTWEAMAI()
            com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a$a$c$a r5 = r3.HISPj7KHQ7
            java.lang.String r6 = "<this>"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r5, r6)
            int[] r6 = com.moloco.sdk.internal.services.events.Wja3o2vx62.HISPj7KHQ7
            int r5 = r5.ordinal()
            r5 = r6[r5]
            switch(r5) {
                case 1: goto L_0x0153;
                case 2: goto L_0x0150;
                case 3: goto L_0x014d;
                case 4: goto L_0x014a;
                case 5: goto L_0x0147;
                case 6: goto L_0x0144;
                case 7: goto L_0x0141;
                case 8: goto L_0x013e;
                case 9: goto L_0x013b;
                default: goto L_0x0135;
            }
        L_0x0135:
            kotlin.NoWhenBranchMatchedException r9 = new kotlin.NoWhenBranchMatchedException
            r9.<init>()
            throw r9
        L_0x013b:
            com.moloco.sdk.UserIntent$UserAdInteractionExt$Button$Type r5 = com.moloco.sdk.UserIntent$UserAdInteractionExt$Button$Type.AD_BADGE
            goto L_0x0155
        L_0x013e:
            com.moloco.sdk.UserIntent$UserAdInteractionExt$Button$Type r5 = com.moloco.sdk.UserIntent$UserAdInteractionExt$Button$Type.REPLAY
            goto L_0x0155
        L_0x0141:
            com.moloco.sdk.UserIntent$UserAdInteractionExt$Button$Type r5 = com.moloco.sdk.UserIntent$UserAdInteractionExt$Button$Type.CTA
            goto L_0x0155
        L_0x0144:
            com.moloco.sdk.UserIntent$UserAdInteractionExt$Button$Type r5 = com.moloco.sdk.UserIntent$UserAdInteractionExt$Button$Type.UNMUTE
            goto L_0x0155
        L_0x0147:
            com.moloco.sdk.UserIntent$UserAdInteractionExt$Button$Type r5 = com.moloco.sdk.UserIntent$UserAdInteractionExt$Button$Type.MUTE
            goto L_0x0155
        L_0x014a:
            com.moloco.sdk.UserIntent$UserAdInteractionExt$Button$Type r5 = com.moloco.sdk.UserIntent$UserAdInteractionExt$Button$Type.DEC_SKIP
            goto L_0x0155
        L_0x014d:
            com.moloco.sdk.UserIntent$UserAdInteractionExt$Button$Type r5 = com.moloco.sdk.UserIntent$UserAdInteractionExt$Button$Type.SKIP
            goto L_0x0155
        L_0x0150:
            com.moloco.sdk.UserIntent$UserAdInteractionExt$Button$Type r5 = com.moloco.sdk.UserIntent$UserAdInteractionExt$Button$Type.CLOSE
            goto L_0x0155
        L_0x0153:
            com.moloco.sdk.UserIntent$UserAdInteractionExt$Button$Type r5 = com.moloco.sdk.UserIntent$UserAdInteractionExt$Button$Type.NONE
        L_0x0155:
            r4.eyd3OXAZgV(r5)
            com.moloco.sdk.xenoss.sdkdevkit.android.core.services.R7N8DF4OVS r5 = r3.Wja3o2vx62
            com.moloco.sdk.o0000oo r5 = oOOO0O0O.oO0oOO0O.C8258OooOO0.eyd3OXAZgV(r5)
            r4.HISPj7KHQ7(r5)
            com.moloco.sdk.xenoss.sdkdevkit.android.core.services.cWbN6pumKk r3 = r3.eyd3OXAZgV
            com.moloco.sdk.o0000O0 r3 = oOOO0O0O.oO0oOO0O.C8258OooOO0.DxDJysLV5r(r3)
            r4.Wja3o2vx62(r3)
            com.google.protobuf.OooOooO r3 = r4.build()
            com.moloco.sdk.o000000o r3 = (com.moloco.sdk.C4994o000000o) r3
            r9.add(r3)
            goto L_0x0113
        L_0x0174:
            r10.HISPj7KHQ7(r9)
            com.google.protobuf.OooOooO r9 = r10.build()
            com.moloco.sdk.o00000O0 r9 = (com.moloco.sdk.o00000O0) r9
            r12.BsUTWEAMAI(r9)
            goto L_0x01ab
        L_0x0181:
            boolean r9 = r11 instanceof com.moloco.sdk.xenoss.sdkdevkit.android.core.services.Wja3o2vx62
            if (r9 == 0) goto L_0x019a
            com.moloco.sdk.o0O0O00 r9 = com.moloco.sdk.o000OOo.eyd3OXAZgV()
            com.moloco.sdk.xenoss.sdkdevkit.android.core.services.Wja3o2vx62 r11 = (com.moloco.sdk.xenoss.sdkdevkit.android.core.services.Wja3o2vx62) r11
            long r10 = r11.HISPj7KHQ7
            r9.HISPj7KHQ7(r10)
            com.google.protobuf.OooOooO r9 = r9.build()
            com.moloco.sdk.o000OOo r9 = (com.moloco.sdk.o000OOo) r9
            r12.DxDJysLV5r(r9)
            goto L_0x01ab
        L_0x019a:
            boolean r9 = r11 instanceof com.moloco.sdk.xenoss.sdkdevkit.android.core.services.HISPj7KHQ7
            if (r9 == 0) goto L_0x01ab
            com.moloco.sdk.o0OO00O r9 = com.moloco.sdk.oo0o0Oo.Wja3o2vx62()
            com.google.protobuf.OooOooO r9 = r9.build()
            com.moloco.sdk.oo0o0Oo r9 = (com.moloco.sdk.oo0o0Oo) r9
            r12.eyd3OXAZgV(r9)
        L_0x01ab:
            com.moloco.sdk.internal.services.OooO r9 = r0.HISPj7KHQ7
            com.moloco.sdk.internal.services.OooO0oO r9 = r9.HISPj7KHQ7()
            com.moloco.sdk.o0OOO0o r10 = com.moloco.sdk.o0Oo0oo.DxDJysLV5r()
            java.lang.String r11 = r9.HISPj7KHQ7
            r10.HISPj7KHQ7(r11)
            java.lang.String r9 = r9.Wja3o2vx62
            r10.Wja3o2vx62(r9)
            com.google.protobuf.OooOooO r9 = r10.build()
            com.moloco.sdk.o0Oo0oo r9 = (com.moloco.sdk.o0Oo0oo) r9
            r12.Wja3o2vx62(r9)
            com.moloco.sdk.internal.services.OooO0o0 r9 = r0.eyd3OXAZgV
            com.moloco.sdk.internal.services.OooOOOO r9 = r9.HISPj7KHQ7()
            com.moloco.sdk.o00000O r10 = com.moloco.sdk.o00000OO.R7N8DF4OVS()
            java.lang.String r11 = r9.BsUTWEAMAI
            r10.eyd3OXAZgV(r11)
            java.lang.String r11 = r9.Wja3o2vx62
            r10.HISPj7KHQ7(r11)
            com.moloco.sdk.UserIntent$UserAdInteractionExt$Device$OsType r11 = com.moloco.sdk.UserIntent$UserAdInteractionExt$Device$OsType.ANDROID
            r10.Wja3o2vx62(r11)
            float r9 = r9.OyIbF7L6XB
            r10.DxDJysLV5r(r9)
            com.google.protobuf.OooOooO r9 = r10.build()
            com.moloco.sdk.o00000OO r9 = (com.moloco.sdk.o00000OO) r9
            r12.cWbN6pumKk(r9)
            com.moloco.sdk.internal.services.cWbN6pumKk r9 = r0.Wja3o2vx62
            oOOO0O0O.oO0oOO0O.OooO0OO r9 = r9.HISPj7KHQ7()
            com.moloco.sdk.o00000oo r10 = com.moloco.sdk.o0000.DxDJysLV5r()
            boolean r11 = r9 instanceof com.moloco.sdk.internal.services.Wja3o2vx62
            if (r11 == 0) goto L_0x020a
            com.moloco.sdk.UserIntent$UserAdInteractionExt$Network$ConnectionType r11 = com.moloco.sdk.UserIntent$UserAdInteractionExt$Network$ConnectionType.CELLULAR
            r10.Wja3o2vx62(r11)
            com.moloco.sdk.internal.services.Wja3o2vx62 r9 = (com.moloco.sdk.internal.services.Wja3o2vx62) r9
            java.lang.String r9 = r9.HISPj7KHQ7
            r10.HISPj7KHQ7(r9)
            goto L_0x0225
        L_0x020a:
            com.moloco.sdk.internal.services.eyd3OXAZgV r11 = com.moloco.sdk.internal.services.eyd3OXAZgV.HISPj7KHQ7
            boolean r11 = r9.equals(r11)
            if (r11 == 0) goto L_0x0218
            com.moloco.sdk.UserIntent$UserAdInteractionExt$Network$ConnectionType r9 = com.moloco.sdk.UserIntent$UserAdInteractionExt$Network$ConnectionType.UNKNOWN
            r10.Wja3o2vx62(r9)
            goto L_0x0225
        L_0x0218:
            com.moloco.sdk.internal.services.eyd3OXAZgV r11 = com.moloco.sdk.internal.services.eyd3OXAZgV.Wja3o2vx62
            boolean r9 = r9.equals(r11)
            if (r9 == 0) goto L_0x0225
            com.moloco.sdk.UserIntent$UserAdInteractionExt$Network$ConnectionType r9 = com.moloco.sdk.UserIntent$UserAdInteractionExt$Network$ConnectionType.WIFI
            r10.Wja3o2vx62(r9)
        L_0x0225:
            com.google.protobuf.OooOooO r9 = r10.build()
            com.moloco.sdk.o0000 r9 = (com.moloco.sdk.o0000) r9
            r12.OooO00o(r9)
            com.google.protobuf.OooOooO r9 = r2.build()
            com.moloco.sdk.o0000O0O r9 = (com.moloco.sdk.o0000O0O) r9
            com.moloco.sdk.internal.MolocoLogger r10 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r12 = "Encoding protobuf UserAdInteractionExt: "
            r11.<init>(r12)
            r11.append(r9)
            java.lang.String r4 = r11.toString()
            java.lang.String r3 = "CustomUserEventBuilderServiceImpl"
            r5 = 0
            r6 = 4
            r7 = 0
            r2 = r10
            com.moloco.sdk.internal.MolocoLogger.debug$default(r2, r3, r4, r5, r6, r7)
            java.lang.String r11 = "userAdInteractionExt"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r9, r11)
            com.moloco.sdk.internal.services.proto.HISPj7KHQ7 r11 = r0.cWbN6pumKk
            r11.getClass()
            byte[] r9 = r9.toByteArray()
            java.lang.String r9 = android.util.Base64.encodeToString(r9, r1)
            java.lang.String r11 = "encodeToString(input.toByteArray(), flags)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r9, r11)
            java.lang.String r11 = "Successfully built userAdInteractionExt as base64 string: "
            java.lang.String r4 = r11.concat(r9)
            java.lang.String r3 = "CustomUserEventBuilderServiceImpl"
            r5 = 0
            r6 = 4
            r7 = 0
            r2 = r10
            com.moloco.sdk.internal.MolocoLogger.debug$default(r2, r3, r4, r5, r6, r7)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.services.events.HISPj7KHQ7.Wja3o2vx62(long, com.moloco.sdk.xenoss.sdkdevkit.android.core.services.SJowARcXwM, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }
}
