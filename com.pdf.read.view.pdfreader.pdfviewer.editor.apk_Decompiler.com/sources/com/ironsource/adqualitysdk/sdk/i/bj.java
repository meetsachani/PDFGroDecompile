package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.PointF;
import android.media.AudioTrack;
import android.os.Bundle;
import android.os.Process;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import androidx.datastore.preferences.protobuf.DescriptorProtos$Edition;
import com.amazon.aps.ads.ApsAd;
import com.amazon.aps.ads.ApsAdRequest;
import com.amazon.aps.ads.model.ApsAdFormat;
import com.amazon.device.ads.AdRegistration;
import com.amazon.device.ads.AdType;
import com.amazon.device.ads.DTBAdResponse;
import com.amazon.device.ads.DTBAdSize;
import com.amazon.device.ads.DTBAdView;
import com.amazon.device.ads.DTBFetchFactory;
import com.amazon.device.ads.DTBFetchManager;
import com.ironsource.adqualitysdk.sdk.i.bg;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONObject;

public final class bj extends bg {

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static char[] f811 = null;

    /* renamed from: ｋ  reason: contains not printable characters */
    private static int f812 = 1;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static long f813 = 7391298023995904841L;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static int f814;

    public class a extends HashMap<String, DTBFetchManager> implements hg<HashMap<String, DTBFetchManager>> {

        /* renamed from: ｋ  reason: contains not printable characters */
        private static int f838 = 1;

        /* renamed from: ﾇ  reason: contains not printable characters */
        private static long f839 = 8917010822505236717L;

        /* renamed from: ﾒ  reason: contains not printable characters */
        private static int f840;

        /* renamed from: ﻛ  reason: contains not printable characters */
        private ch f842;

        public a(HashMap<String, DTBFetchManager> hashMap, ch chVar) {
            super(hashMap);
            this.f842 = chVar;
        }

        /* renamed from: ｋ  reason: contains not printable characters */
        private HashMap<String, DTBFetchManager> m1173() {
            int i = f838 + 55;
            f840 = i % 128;
            if (i % 2 != 0) {
                int i2 = 33 / 0;
            }
            return this;
        }

        public /* synthetic */ Object put(Object obj, Object obj2) {
            f840 = (f838 + 57) % 128;
            DTBFetchManager r2 = m1171((String) obj, (DTBFetchManager) obj2);
            f840 = (f838 + 7) % 128;
            return r2;
        }

        /* renamed from: ﻛ  reason: contains not printable characters */
        public final /* synthetic */ Object m1174() {
            f840 = (f838 + 45) % 128;
            HashMap<String, DTBFetchManager> r0 = m1173();
            f840 = (f838 + 115) % 128;
            return r0;
        }

        /* renamed from: ﻛ  reason: contains not printable characters */
        private DTBFetchManager m1171(String str, DTBFetchManager dTBFetchManager) {
            f838 = (f840 + 71) % 128;
            bj.this.m1017(this, this.f842, m1172("ࢩ쥴謵䷌ྼ솘艀䐞ۈ?骁孃ᴖ?醩厅ᑵ협ꣴ檲Ⲥ꼃憨⎥ꙋ", 49612 - TextUtils.indexOf("", '0', 0, 0)).intern(), str, dTBFetchManager);
            DTBFetchManager dTBFetchManager2 = (DTBFetchManager) super.put(str, dTBFetchManager);
            int i = f840 + 79;
            f838 = i % 128;
            if (i % 2 == 0) {
                int i2 = 5 / 0;
            }
            return dTBFetchManager2;
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v1, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v5, resolved type: char[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v6, resolved type: java.lang.String} */
        /* JADX WARNING: Failed to insert additional move for type inference */
        /* JADX WARNING: Multi-variable type inference failed */
        /* renamed from: ｋ  reason: contains not printable characters */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private static java.lang.String m1172(java.lang.String r6, int r7) {
            /*
                if (r6 == 0) goto L_0x0006
                char[] r6 = r6.toCharArray()
            L_0x0006:
                char[] r6 = (char[]) r6
                java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.g.f2077
                monitor-enter(r0)
                com.ironsource.adqualitysdk.sdk.i.g.f2078 = r7     // Catch:{ all -> 0x002d }
                int r7 = r6.length     // Catch:{ all -> 0x002d }
                char[] r7 = new char[r7]     // Catch:{ all -> 0x002d }
                r1 = 0
                com.ironsource.adqualitysdk.sdk.i.g.f2076 = r1     // Catch:{ all -> 0x002d }
            L_0x0013:
                int r1 = com.ironsource.adqualitysdk.sdk.i.g.f2076     // Catch:{ all -> 0x002d }
                int r2 = r6.length     // Catch:{ all -> 0x002d }
                if (r1 >= r2) goto L_0x002f
                char r2 = r6[r1]     // Catch:{ all -> 0x002d }
                int r3 = com.ironsource.adqualitysdk.sdk.i.g.f2078     // Catch:{ all -> 0x002d }
                int r3 = r3 * r1
                r2 = r2 ^ r3
                long r2 = (long) r2     // Catch:{ all -> 0x002d }
                long r4 = f839     // Catch:{ all -> 0x002d }
                long r2 = r2 ^ r4
                int r2 = (int) r2     // Catch:{ all -> 0x002d }
                char r2 = (char) r2     // Catch:{ all -> 0x002d }
                r7[r1] = r2     // Catch:{ all -> 0x002d }
                int r1 = com.ironsource.adqualitysdk.sdk.i.g.f2076     // Catch:{ all -> 0x002d }
                int r1 = r1 + 1
                com.ironsource.adqualitysdk.sdk.i.g.f2076 = r1     // Catch:{ all -> 0x002d }
                goto L_0x0013
            L_0x002d:
                r6 = move-exception
                goto L_0x0036
            L_0x002f:
                java.lang.String r6 = new java.lang.String     // Catch:{ all -> 0x002d }
                r6.<init>(r7)     // Catch:{ all -> 0x002d }
                monitor-exit(r0)     // Catch:{ all -> 0x002d }
                return r6
            L_0x0036:
                monitor-exit(r0)
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.bj.a.m1172(java.lang.String, int):java.lang.String");
        }
    }

    public class d extends ThreadPoolExecutor implements hg<ThreadPoolExecutor> {

        /* renamed from: ﻐ  reason: contains not printable characters */
        private static char[] f843 = {'2', 'l', 't', 'l', 'd', 'n', 'n', 'I', 'I', 'd', 'f', 'o', 't', 'k', '\\', 'b', 'p', 'q', 't', 'l', 'd', 'n', '^', 'C', 'K'};

        /* renamed from: ｋ  reason: contains not printable characters */
        private static int f844 = 1;

        /* renamed from: ﾇ  reason: contains not printable characters */
        private static int f845;

        /* renamed from: ﾒ  reason: contains not printable characters */
        private ch f847;

        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public d(java.util.concurrent.ThreadPoolExecutor r9, com.ironsource.adqualitysdk.sdk.i.ch r10) {
            /*
                r7 = this;
                com.ironsource.adqualitysdk.sdk.i.bj.this = r8
                int r1 = r9.getCorePoolSize()
                int r2 = r9.getMaximumPoolSize()
                java.util.concurrent.TimeUnit r5 = java.util.concurrent.TimeUnit.MILLISECONDS
                long r3 = r9.getKeepAliveTime(r5)
                java.util.concurrent.BlockingQueue r6 = r9.getQueue()
                r0 = r7
                r0.<init>(r1, r2, r3, r5, r6)
                r7.f847 = r10
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.bj.d.<init>(com.ironsource.adqualitysdk.sdk.i.bj, java.util.concurrent.ThreadPoolExecutor, com.ironsource.adqualitysdk.sdk.i.ch):void");
        }

        /* renamed from: ﻐ  reason: contains not printable characters */
        private ThreadPoolExecutor m1175() {
            int i = f845;
            int i2 = i + 13;
            f844 = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 69 / 0;
            }
            int i4 = i + 99;
            f844 = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 83 / 0;
            }
            return this;
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v1, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v9, resolved type: byte[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v10, resolved type: java.lang.String} */
        /* JADX WARNING: Failed to insert additional move for type inference */
        /* JADX WARNING: Incorrect type for immutable var: ssa=char, code=int, for r8v3, types: [char] */
        /* JADX WARNING: Multi-variable type inference failed */
        /* renamed from: ｋ  reason: contains not printable characters */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private static java.lang.String m1176(boolean r12, int[] r13, java.lang.String r14) {
            /*
                if (r14 == 0) goto L_0x0008
                java.lang.String r0 = "ISO-8859-1"
                byte[] r14 = r14.getBytes(r0)
            L_0x0008:
                byte[] r14 = (byte[]) r14
                java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.h.f2208
                monitor-enter(r0)
                r1 = 0
                r2 = r13[r1]     // Catch:{ all -> 0x0038 }
                r3 = 1
                r4 = r13[r3]     // Catch:{ all -> 0x0038 }
                r5 = 2
                r6 = r13[r5]     // Catch:{ all -> 0x0038 }
                r7 = 3
                r7 = r13[r7]     // Catch:{ all -> 0x0038 }
                char[] r8 = f843     // Catch:{ all -> 0x0038 }
                char[] r9 = new char[r4]     // Catch:{ all -> 0x0038 }
                java.lang.System.arraycopy(r8, r2, r9, r1, r4)     // Catch:{ all -> 0x0038 }
                if (r14 == 0) goto L_0x0049
                char[] r2 = new char[r4]     // Catch:{ all -> 0x0038 }
                com.ironsource.adqualitysdk.sdk.i.h.f2207 = r1     // Catch:{ all -> 0x0038 }
                r8 = r1
            L_0x0027:
                int r10 = com.ironsource.adqualitysdk.sdk.i.h.f2207     // Catch:{ all -> 0x0038 }
                if (r10 >= r4) goto L_0x0048
                byte r11 = r14[r10]     // Catch:{ all -> 0x0038 }
                if (r11 != r3) goto L_0x003a
                char r11 = r9[r10]     // Catch:{ all -> 0x0038 }
                int r11 = r11 << r3
                int r11 = r11 + r3
                int r11 = r11 - r8
                char r8 = (char) r11     // Catch:{ all -> 0x0038 }
                r2[r10] = r8     // Catch:{ all -> 0x0038 }
                goto L_0x0041
            L_0x0038:
                r12 = move-exception
                goto L_0x008b
            L_0x003a:
                char r11 = r9[r10]     // Catch:{ all -> 0x0038 }
                int r11 = r11 << r3
                int r11 = r11 - r8
                char r8 = (char) r11     // Catch:{ all -> 0x0038 }
                r2[r10] = r8     // Catch:{ all -> 0x0038 }
            L_0x0041:
                char r8 = r2[r10]     // Catch:{ all -> 0x0038 }
                int r10 = r10 + 1
                com.ironsource.adqualitysdk.sdk.i.h.f2207 = r10     // Catch:{ all -> 0x0038 }
                goto L_0x0027
            L_0x0048:
                r9 = r2
            L_0x0049:
                if (r7 <= 0) goto L_0x0058
                char[] r14 = new char[r4]     // Catch:{ all -> 0x0038 }
                java.lang.System.arraycopy(r9, r1, r14, r1, r4)     // Catch:{ all -> 0x0038 }
                int r2 = r4 - r7
                java.lang.System.arraycopy(r14, r1, r9, r2, r7)     // Catch:{ all -> 0x0038 }
                java.lang.System.arraycopy(r14, r7, r9, r1, r2)     // Catch:{ all -> 0x0038 }
            L_0x0058:
                if (r12 == 0) goto L_0x006f
                char[] r12 = new char[r4]     // Catch:{ all -> 0x0038 }
                com.ironsource.adqualitysdk.sdk.i.h.f2207 = r1     // Catch:{ all -> 0x0038 }
            L_0x005e:
                int r14 = com.ironsource.adqualitysdk.sdk.i.h.f2207     // Catch:{ all -> 0x0038 }
                if (r14 >= r4) goto L_0x006e
                int r2 = r4 - r14
                int r2 = r2 - r3
                char r2 = r9[r2]     // Catch:{ all -> 0x0038 }
                r12[r14] = r2     // Catch:{ all -> 0x0038 }
                int r14 = r14 + 1
                com.ironsource.adqualitysdk.sdk.i.h.f2207 = r14     // Catch:{ all -> 0x0038 }
                goto L_0x005e
            L_0x006e:
                r9 = r12
            L_0x006f:
                if (r6 <= 0) goto L_0x0084
                com.ironsource.adqualitysdk.sdk.i.h.f2207 = r1     // Catch:{ all -> 0x0038 }
            L_0x0073:
                int r12 = com.ironsource.adqualitysdk.sdk.i.h.f2207     // Catch:{ all -> 0x0038 }
                if (r12 >= r4) goto L_0x0084
                char r14 = r9[r12]     // Catch:{ all -> 0x0038 }
                r1 = r13[r5]     // Catch:{ all -> 0x0038 }
                int r14 = r14 - r1
                char r14 = (char) r14     // Catch:{ all -> 0x0038 }
                r9[r12] = r14     // Catch:{ all -> 0x0038 }
                int r12 = r12 + 1
                com.ironsource.adqualitysdk.sdk.i.h.f2207 = r12     // Catch:{ all -> 0x0038 }
                goto L_0x0073
            L_0x0084:
                java.lang.String r12 = new java.lang.String     // Catch:{ all -> 0x0038 }
                r12.<init>(r9)     // Catch:{ all -> 0x0038 }
                monitor-exit(r0)     // Catch:{ all -> 0x0038 }
                return r12
            L_0x008b:
                monitor-exit(r0)
                throw r12
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.bj.d.m1176(boolean, int[], java.lang.String):java.lang.String");
        }

        public void execute(Runnable runnable) {
            int i = f845 + 31;
            f844 = i % 128;
            if (i % 2 == 0) {
                bj bjVar = bj.this;
                ch chVar = this.f847;
                String intern = m1176(false, new int[]{0, 25, 0, 0}, "\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000").intern();
                Object[] objArr = new Object[0];
                objArr[0] = runnable;
                bjVar.m1017(this, chVar, intern, objArr);
            } else {
                bj.this.m1017(this, this.f847, m1176(true, new int[]{0, 25, 0, 0}, "\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000").intern(), runnable);
            }
            super.execute(runnable);
            f844 = (f845 + 115) % 128;
        }

        /* renamed from: ﻛ  reason: contains not printable characters */
        public final /* synthetic */ Object m1177() {
            f844 = (f845 + 65) % 128;
            ThreadPoolExecutor r0 = m1175();
            int i = f844 + 61;
            f845 = i % 128;
            if (i % 2 == 0) {
                return r0;
            }
            throw null;
        }
    }

    static {
        char[] cArr = new char[1191];
        ByteBuffer.wrap("KqØ<màò¬\u0006 «n8MÑJfå¬\u001fR¬\u0019¿S,?Ò\u0006¬òQ_\u0016Ì×¹%(â¼ëXX\u0011ÅÉ÷\u0012dKÑNÌº\u0011\u0017OñßmwÚ³7õÕ~F;óâlèX5\u001d¦ÊÓO:øâ\u0015éZ2\u0014¯ÞØt9áè\u0012ê^;\u0012TÚÁÎ}\u001fîÆ\u001b·} \u0014]ÚÎz.ú\u0000¾¼D\u000b\u0018R­2ÝÆ\u0005kVøÂ\u0011t¦ªKüß\u0018lJñÝ*I¿¼LâÐ\u0004eR\nÆ#p\u0000\u0007B&¹M!àds³\u0006áC-ÀT#çmz§\ró¡@4Ç['îk£\u0014·¨f;¿Îþb\fõ`£\u001bý¯SBÕÇi-üy¿\"þ¶LI¨ÜÑp\u000f\u0003e£)÷½SPÌ}_$êéu£y,\u0015¿ìÊ²V\u0018áÞ\fn+,\u0000c&&ÿ¹õMEà\u0000s×\u0006'-ÿÀôTGç\tzÃ\r¡$4õÇ÷[Cî\u000fÇ\u0014Ó¨\u0002;ÛÎb`õ\u000eò\u001b¯1BçÕ¡iIü\u001dËÖ\u0006³B,\bØÒu¶æJ\u0019\u000f¿¸qU;ÁÅrïS\u00054´¡n\u0012.w4º«ð_*òKa³\u0014ôF?ÒÂ\u0000D\u001d&Ð¹M@à?sÓ\u0006=-ôÀ©TW\u0000D\u001d&Ð¹M@à?sÓ\u00068-þÀ´TPç\t\u0000D\u001d&Ð¹M@à;sß\u0006?\u0000c&&ÿ¹õMEà\u0000s×\u0006'-ÿÀôTGç\tzÃ\r¡$4õÇ÷[Cî\u000fÇ\u0014Ó¨\u0002;ÛÎb`õ\u000eå\u001b¯ Bùdñ÷¨BeÝ/)õ\u0017jb0þu\næSSÌÔ8\u000eu\u0006sÔïqXµá!\u001dR\u000fxÂÔ}A²û.\u0005@ôaÇ\u0000D\u001d&Ð¹MAà\u0019sÕ\u0006\u000e-ðÀ¹TWç\u0003zÇ\r=ã®º\u001bw:pæÝ¾Nr;0§¢\u0010Wý\u0013iåÚ¬Gw0+\u0000D\u001d&Ð¹MAà\u0003sÒ\u0006:-ôÀ¨\u0000D\u001d&Ð¹M@à/s×\u0006&-ôÀ¨Toç\u0005zÆ\r¡\"4þÇ¼[Pì±èÊ%Uo¡µ\fÚ\"êyvØÁ&,N¸¸\u000b÷%áyMþØ\f+_·£\u0002ûm/ømDÁ\u0000D\u001d&Ð¹M@à/s×\u0006--ØÀ´TWç\tzÇ\r¡34ùÇ­[Kî\nØ\u0014±¨/;üÎ¬bDõ\u0004Ö\u001b\u0000D\u001d&Ð¹M@à.s×\u0006$-óÀ»T@ç\u0007\u0000D\u001d&Ð¹M@à(sÎ\u0006)-ÿÀ¾TFç\bzù\r¡44äÇ¼[Lî\u000eÆ\u0000D\u001d&Ð¹M@à$sØ\u0006--ãÀ©TWç\u0005zÁ\r¡&4üÇ[Kî\u0018À\u0014¨(;êÎªLâß»jvõ<\u0001æ¬?yJ*ÖaR\u0012\u0018à«¸]¾Îá{5äP\u0010 ½æ.;[pÇÐp3Q\tººî'\u0012PuüÝº9)fº\u0003Î÷,ZcÉ®¼æ Jzäî+]sÀ®·ú\u001bI²\u000fÊº\u0012%aÑ¹|êï ~\u0006È±\u0016\\@È¤{öæ'a=õ¨\u0000[^Ç¸rî\u001d.z4Ì\u0000c&&ÿ¹õMEà\u0000s×\u0006'-ÿÀôTBç\u001czÆ\rÐ¡&4ôÇª[\fî\n×\u0014¨/;ùÎ±bUõ\u0013\u001b½¯5BýÕiNü\u001d×\"¶7IùÜ¿pk\u0003\u0001Ð)½\u0002Pïã¡ww\n\u0011Ù0Ä;\u0011\\$7ü¨\\]ñ1bÈ\u0017<<úÑ®EJö\b\u0000c&&ÿ¹õMEà\u0000s×\u0006'-ÿÀôTBç\u001czÆ\rÐ¡&4ôÇª[\fî\n×\u0014¨/;ùÎ±bUõ\u0013\u001b½¯5BýÕiDü(Ñ\"¶-IûÜ¿pk\u0003\u0011§\f4t¬\u001e×ê\rGvÔ¡×=rD%×]bÓ\u001c«©s6\bÂÒ{iè\u0011]ÉÂ²6h\u0006\bñ}¹á\u0014VË»/g(\u0001øv¤\u0000A9&á¹M@à!sß\u0006<-ôÀ´TFç\u001e\u0018É±>i¡\u0012UÈø·k[\u001e\u0006µ5|Ø!Lßÿ¨bT\u0015\u0005¹»,}ß?CÏö\u000f_')ÿ¶B^ï5|Ç\t;\"îÏ°\u0000A9&á¹M@à9sÏ\u0006-\u0000A9&á¹M@à?sÓ\u0006=-ôÀ©TW\u0000g,&æ¹MTà\u001dsý\u00061NºÝñh;÷@\u0003®Ä=\bHJÔÓc-d\u001a©Þ4\u001aCZïÓz#w\u0015 ×Ï\u0007ZCæþ\u0000g,&æ¹M@à?sÓ\u00068-þÀ´TPç\tz÷\r¡#4ÙÇ½\u0006<w ½¿ÁK\u001bædu\u0000×c+¥ÆïR\u000báR|­\u000b×§y2ªÁö]\u0010èF\u0012ï®y\u0010Þ¥\u0014:hÎ²cÍð!~\u0019Ê®\fCF×¢dûù\u000ea\"Å·\u0010DNØ£mê\u0002/`+Ú¸(MXá¿eöÌC\u0006Üz( ß\u00163clÿØH\u001e¥T1°é\u001f\u0007h{ÄÉQ\u0014¢\\>°âä:qzÍë^\u000e«H\u0000g,&æ¹M@à?sÓ\u00068-þÀ´TPç\tzç\r¡)4ôÇ¼[Pî\u0002Ú\u0014¨\u0004;úÎ¶bEõ\u0006Ö\u0000g,&æ¹MAà\u000bs×\u0006$-åÀTJç\bzÐ\r¡\u00064ôÇª[pî\u000eÅ\u0014¨#;üÎ¬bbõ\u001fÀ\u001b¯*BãÕiAü\u001bÓ\"¶7\u0000g,&æ¹M@à?sÓ\u00068-þÀ´TPç\tzô\r¡4\"ã±¨\u0004b\u001eoÄÂ»QW$\b¸¼\u000fzâ0vÔÅXa/\bª\u0016wå8yöÌ£Y6\u0017¶\u0000g,&æ¹M@à>sß\u0006--ÂÀ¶TLç\u0018zà\r«¡\u000e4Ô\u0000g,&æ¹M@à>sß\u0006--ÐÀ¾Twç\u0015zÅ\r\u0000g,&æ¹M@à>sß\u0006--ÁÀ¯TAç?zÐ\r¡34ùÇ·[Eî\u0018\u000fn=)Ô¶¸Bpï\u0003|Ë\t\u0006\"øÏ©[Aè\u0019uÁ\u0002®);ãÈ·TDá\u0000ò\u001b\u0000c;&÷¹ºMPà\bsâ\u0006½\u000e-ôÀ®T@ç\u0004zó\r¡$4äÇ¶[Pî\u0012ù\u0014¨(;îÎ¿bDõ\u0018þ\u001b¯5\u0000c;&÷¹ºMPà\bsâ\u0006½\r-éÀ¿T@ç\u0019zÁ\r¡54ÃÇ¼[Pî\u001dÝ\u0014¨#\u0000g,&æ¹MTà\u001es÷\u0006\u001a-ôÀ«TVç\tzÆ\r®\u0018å­/2PÆkÀø6X\u0011ç¦7\u0000g,&æ¹MVà\u0004sÕ\u0006\u0018-þÀ³TMç\u0018ÚFI\rüÇc©i:#©ãÜ@\u001c÷Ù\u001a,Y¿\u0012\nØ¤ajÌ _É*¥¶0\u0001ÀìxpË3Vÿ\u001a=v<¼£ÀW\u001aú{i\u001cÄv7®ÚòSäÀ¯ueê\u0019\u001eÃ³¸ \\U\u0019É¼".getBytes("ISO-8859-1")).asCharBuffer().get(cArr, 0, 1191);
        f811 = cArr;
    }

    public bj(String str) {
        super(str);
    }

    /* renamed from: ﭖ  reason: contains not printable characters */
    private static DTBFetchFactory m1098() {
        DTBFetchFactory dTBFetchFactory;
        int i = f814 + 9;
        f812 = i % 128;
        if (i % 2 == 0) {
            dTBFetchFactory = DTBFetchFactory.getInstance();
            int i2 = 43 / 0;
        } else {
            dTBFetchFactory = DTBFetchFactory.getInstance();
        }
        int i3 = f814 + 83;
        f812 = i3 % 128;
        if (i3 % 2 != 0) {
            return dTBFetchFactory;
        }
        throw null;
    }

    /* renamed from: ﭴ  reason: contains not printable characters */
    private static String m1101() {
        int i = f812 + 23;
        f814 = i % 128;
        if (i % 2 == 0) {
            return AdRegistration.getAppKey();
        }
        int i2 = 2 / 0;
        return AdRegistration.getAppKey();
    }

    /* renamed from: ﭸ  reason: contains not printable characters */
    private static ApsAdFormat m1103(ApsAd apsAd) {
        int i = f814 + 63;
        f812 = i % 128;
        if (i % 2 != 0) {
            ApsAdFormat apsAdFormat = apsAd.getApsAdFormat();
            f812 = (f814 + 73) % 128;
            return apsAdFormat;
        }
        apsAd.getApsAdFormat();
        throw null;
    }

    /* renamed from: ﮉ  reason: contains not printable characters */
    private static List<DTBAdSize> m1105(DTBAdResponse dTBAdResponse) {
        f812 = (f814 + 97) % 128;
        List<DTBAdSize> dTBAds = dTBAdResponse.getDTBAds();
        int i = f814 + 51;
        f812 = i % 128;
        if (i % 2 == 0) {
            int i2 = 67 / 0;
        }
        return dTBAds;
    }

    /* renamed from: ﮌ  reason: contains not printable characters */
    private static Bundle m1106(DTBAdResponse dTBAdResponse) {
        int i = f814 + 85;
        f812 = i % 128;
        int i2 = i % 2;
        Bundle renderingBundle = dTBAdResponse.getRenderingBundle();
        if (i2 == 0) {
            int i3 = 99 / 0;
        }
        int i4 = f812 + 29;
        f814 = i4 % 128;
        if (i4 % 2 == 0) {
            return renderingBundle;
        }
        throw null;
    }

    /* renamed from: ﮐ  reason: contains not printable characters */
    public static /* synthetic */ DTBAdView m1107(ApsAd apsAd) {
        int i = f814 + 41;
        f812 = i % 128;
        if (i % 2 != 0) {
            DTBAdView r3 = m1100(apsAd);
            int i2 = f812 + 51;
            f814 = i2 % 128;
            if (i2 % 2 == 0) {
                return r3;
            }
            throw null;
        }
        m1100(apsAd);
        throw null;
    }

    /* renamed from: ﱟ  reason: contains not printable characters */
    private static String m1111(DTBAdResponse dTBAdResponse) {
        f814 = (f812 + 45) % 128;
        String bidId = dTBAdResponse.getBidId();
        f814 = (f812 + 95) % 128;
        return bidId;
    }

    /* renamed from: ﱡ  reason: contains not printable characters */
    public static /* synthetic */ String m1115() {
        int i = f814 + 7;
        f812 = i % 128;
        if (i % 2 != 0) {
            return m1101();
        }
        int i2 = 2 / 0;
        return m1101();
    }

    /* renamed from: ﺙ  reason: contains not printable characters */
    public static /* synthetic */ ApsAdRequest m1117(ApsAd apsAd) {
        f814 = (f812 + 95) % 128;
        ApsAdRequest r2 = m1097(apsAd);
        int i = f814 + 101;
        f812 = i % 128;
        if (i % 2 == 0) {
            int i2 = 4 / 0;
        }
        return r2;
    }

    /* renamed from: ﻏ  reason: contains not printable characters */
    public static /* synthetic */ List m1121(DTBAdResponse dTBAdResponse) {
        f812 = (f814 + 71) % 128;
        List<DTBAdSize> r1 = m1105(dTBAdResponse);
        f814 = (f812 + Sdk$SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE) % 128;
        return r1;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public static /* synthetic */ AdType m1122(DTBAdSize dTBAdSize) {
        f812 = (f814 + 107) % 128;
        AdType r2 = m1114(dTBAdSize);
        int i = f812 + 97;
        f814 = i % 128;
        if (i % 2 == 0) {
            return r2;
        }
        throw null;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public static /* synthetic */ String m1126(ApsAd apsAd) {
        int i = f812 + 25;
        f814 = i % 128;
        int i2 = i % 2;
        String r2 = m1120(apsAd);
        if (i2 != 0) {
            int i3 = 71 / 0;
        }
        return r2;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public static /* synthetic */ ApsAdFormat m1130(ApsAd apsAd) {
        int i = f814 + 87;
        f812 = i % 128;
        int i2 = i % 2;
        ApsAdFormat r2 = m1103(apsAd);
        if (i2 == 0) {
            int i3 = 14 / 0;
        }
        return r2;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public static /* synthetic */ Bundle m1134(DTBAdResponse dTBAdResponse) {
        int i = f814 + 9;
        f812 = i % 128;
        int i2 = i % 2;
        Bundle r2 = m1106(dTBAdResponse);
        if (i2 == 0) {
            int i3 = 54 / 0;
        }
        f814 = (f812 + 89) % 128;
        return r2;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public static /* synthetic */ ApsAdRequest m1138(ApsAd apsAd) {
        f814 = (f812 + 107) % 128;
        ApsAdRequest r2 = m1113(apsAd);
        int i = f812 + 63;
        f814 = i % 128;
        if (i % 2 != 0) {
            int i2 = 65 / 0;
        }
        return r2;
    }

    /* renamed from: ﭖ  reason: contains not printable characters */
    private static Map<String, String> m1099(DTBAdResponse dTBAdResponse) {
        int i = f814 + 23;
        f812 = i % 128;
        if (i % 2 != 0) {
            Map<String, String> defaultVideoAdsRequestCustomParams = dTBAdResponse.getDefaultVideoAdsRequestCustomParams();
            f814 = (f812 + 47) % 128;
            return defaultVideoAdsRequestCustomParams;
        }
        dTBAdResponse.getDefaultVideoAdsRequestCustomParams();
        throw null;
    }

    /* renamed from: ﭴ  reason: contains not printable characters */
    private static HashMap<String, Object> m1102(DTBAdResponse dTBAdResponse) {
        f812 = (f814 + Sdk$SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE) % 128;
        HashMap<String, Object> renderingMap = dTBAdResponse.getRenderingMap();
        int i = f812 + 39;
        f814 = i % 128;
        if (i % 2 != 0) {
            int i2 = 5 / 0;
        }
        return renderingMap;
    }

    /* renamed from: ﮉ  reason: contains not printable characters */
    private static String m1104(ApsAd apsAd) {
        f814 = (f812 + 115) % 128;
        String slotUuid = apsAd.getSlotUuid();
        f814 = (f812 + 17) % 128;
        return slotUuid;
    }

    /* renamed from: ﮐ  reason: contains not printable characters */
    public static /* synthetic */ DTBFetchFactory m1108() {
        int i = f814 + 105;
        f812 = i % 128;
        if (i % 2 != 0) {
            return m1098();
        }
        m1098();
        throw null;
    }

    /* renamed from: ﱟ  reason: contains not printable characters */
    private static boolean m1112(DTBAdSize dTBAdSize) {
        int i = f814 + 41;
        f812 = i % 128;
        if (i % 2 != 0) {
            boolean isInterstitialAd = dTBAdSize.isInterstitialAd();
            int i2 = f812 + 29;
            f814 = i2 % 128;
            if (i2 % 2 == 0) {
                return isInterstitialAd;
            }
            throw null;
        }
        dTBAdSize.isInterstitialAd();
        throw null;
    }

    /* renamed from: ﱡ  reason: contains not printable characters */
    private static String m1116(DTBAdResponse dTBAdResponse) {
        int i = f814 + 33;
        f812 = i % 128;
        if (i % 2 != 0) {
            String crid = dTBAdResponse.getCrid();
            f812 = (f814 + 11) % 128;
            return crid;
        }
        dTBAdResponse.getCrid();
        throw null;
    }

    /* renamed from: ﺙ  reason: contains not printable characters */
    private static String m1118(DTBAdResponse dTBAdResponse) {
        f812 = (f814 + 61) % 128;
        String impressionUrl = dTBAdResponse.getImpressionUrl();
        f814 = (f812 + Sdk$SDKError.Reason.TPAT_ERROR_VALUE) % 128;
        return impressionUrl;
    }

    /* renamed from: ﻏ  reason: contains not printable characters */
    private static String m1120(ApsAd apsAd) {
        f812 = (f814 + 35) % 128;
        String bidInfo = apsAd.getBidInfo();
        f814 = (f812 + 79) % 128;
        return bidInfo;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public static /* synthetic */ String m1124(ApsAd apsAd) {
        int i = f812 + 63;
        f814 = i % 128;
        if (i % 2 == 0) {
            String r2 = m1104(apsAd);
            f814 = (f812 + 51) % 128;
            return r2;
        }
        m1104(apsAd);
        throw null;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public static /* synthetic */ String m1127(DTBAdResponse dTBAdResponse) {
        int i = f814 + 23;
        f812 = i % 128;
        if (i % 2 != 0) {
            return m1111(dTBAdResponse);
        }
        m1111(dTBAdResponse);
        throw null;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public static /* synthetic */ HashMap m1132(DTBAdResponse dTBAdResponse) {
        f814 = (f812 + 73) % 128;
        HashMap<String, Object> r2 = m1102(dTBAdResponse);
        int i = f814 + 25;
        f812 = i % 128;
        if (i % 2 == 0) {
            int i2 = 74 / 0;
        }
        return r2;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public static /* synthetic */ String m1136(ApsAd apsAd) {
        f814 = (f812 + 55) % 128;
        String r2 = m1110(apsAd);
        int i = f812 + 7;
        f814 = i % 128;
        if (i % 2 == 0) {
            return r2;
        }
        throw null;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public static /* synthetic */ a m1139(bj bjVar, HashMap hashMap, ch chVar) {
        int i = f814 + 13;
        f812 = i % 128;
        if (i % 2 != 0) {
            return bjVar.m1123(hashMap, chVar);
        }
        bjVar.m1123(hashMap, chVar);
        throw null;
    }

    /* renamed from: ﭖ  reason: contains not printable characters */
    private static ApsAdRequest m1097(ApsAd apsAd) {
        int i = f812 + 37;
        f814 = i % 128;
        int i2 = i % 2;
        ApsAdRequest adLoader = apsAd.getAdLoader();
        if (i2 != 0) {
            int i3 = 91 / 0;
        }
        return adLoader;
    }

    /* renamed from: ﭴ  reason: contains not printable characters */
    private static DTBAdView m1100(ApsAd apsAd) {
        f814 = (f812 + 53) % 128;
        DTBAdView adView = apsAd.getAdView();
        f814 = (f812 + 35) % 128;
        return adView;
    }

    /* renamed from: ﮐ  reason: contains not printable characters */
    public static /* synthetic */ Map m1109(DTBAdResponse dTBAdResponse) {
        int i = f814 + 97;
        f812 = i % 128;
        int i2 = i % 2;
        Map<String, String> r2 = m1099(dTBAdResponse);
        if (i2 == 0) {
            int i3 = 54 / 0;
        }
        int i4 = f812 + 69;
        f814 = i4 % 128;
        if (i4 % 2 == 0) {
            return r2;
        }
        throw null;
    }

    /* renamed from: ﱟ  reason: contains not printable characters */
    private static String m1110(ApsAd apsAd) {
        int i = f814 + 73;
        f812 = i % 128;
        if (i % 2 != 0) {
            return apsAd.getPricePoint();
        }
        apsAd.getPricePoint();
        throw null;
    }

    /* renamed from: ﱡ  reason: contains not printable characters */
    private static AdType m1114(DTBAdSize dTBAdSize) {
        f812 = (f814 + 37) % 128;
        AdType dTBAdType = dTBAdSize.getDTBAdType();
        int i = f812 + 7;
        f814 = i % 128;
        if (i % 2 == 0) {
            return dTBAdType;
        }
        throw null;
    }

    /* renamed from: ﺙ  reason: contains not printable characters */
    private static JSONObject m1119(DTBAdSize dTBAdSize) {
        f814 = (f812 + 11) % 128;
        JSONObject pubSettings = dTBAdSize.getPubSettings();
        f812 = (f814 + 29) % 128;
        return pubSettings;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public static /* synthetic */ String m1125(DTBAdResponse dTBAdResponse) {
        int i = f814 + 3;
        f812 = i % 128;
        if (i % 2 != 0) {
            String r2 = m1116(dTBAdResponse);
            f814 = (f812 + 9) % 128;
            return r2;
        }
        m1116(dTBAdResponse);
        throw null;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public static /* synthetic */ String m1128(DTBAdResponse dTBAdResponse, DTBAdSize dTBAdSize) {
        f814 = (f812 + 19) % 128;
        String r1 = m1131(dTBAdResponse, dTBAdSize);
        f814 = (f812 + 103) % 128;
        return r1;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public static /* synthetic */ boolean m1133(DTBAdSize dTBAdSize) {
        int i = f812 + 37;
        f814 = i % 128;
        if (i % 2 == 0) {
            boolean r2 = m1112(dTBAdSize);
            f814 = (f812 + 69) % 128;
            return r2;
        }
        m1112(dTBAdSize);
        throw null;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public static /* synthetic */ String m1137(DTBAdSize dTBAdSize) {
        int i = f814 + 107;
        f812 = i % 128;
        if (i % 2 != 0) {
            return m1143(dTBAdSize);
        }
        m1143(dTBAdSize);
        throw null;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public static /* synthetic */ d m1140(bj bjVar, ThreadPoolExecutor threadPoolExecutor, ch chVar) {
        f814 = (f812 + 91) % 128;
        d r1 = bjVar.m1141(threadPoolExecutor, chVar);
        int i = f812 + 107;
        f814 = i % 128;
        if (i % 2 == 0) {
            return r1;
        }
        throw null;
    }

    /* renamed from: ﱡ  reason: contains not printable characters */
    private static ApsAdRequest m1113(ApsAd apsAd) {
        int i = f812 + 67;
        f814 = i % 128;
        int i2 = i % 2;
        ApsAdRequest apsAdRequest = apsAd.getApsAdRequest();
        if (i2 != 0) {
            int i3 = 24 / 0;
        }
        return apsAdRequest;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    private a m1123(HashMap<String, DTBFetchManager> hashMap, ch chVar) {
        a aVar = new a(hashMap, chVar);
        f814 = (f812 + 113) % 128;
        return aVar;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public static /* synthetic */ JSONObject m1129(DTBAdSize dTBAdSize) {
        int i = f814 + 99;
        f812 = i % 128;
        int i2 = i % 2;
        JSONObject r2 = m1119(dTBAdSize);
        if (i2 == 0) {
            int i3 = 96 / 0;
        }
        return r2;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public static /* synthetic */ String m1142(DTBAdResponse dTBAdResponse) {
        int i = f812 + 101;
        f814 = i % 128;
        int i2 = i % 2;
        String r2 = m1118(dTBAdResponse);
        if (i2 != 0) {
            int i3 = 96 / 0;
        }
        f812 = (f814 + 59) % 128;
        return r2;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:10:0x007c, code lost:
        if (r0.equals(m1135(31 - android.widget.ExpandableListView.getPackedPositionGroup(0), 249 - android.widget.ExpandableListView.getPackedPositionGroup(0), (char) (1 - (android.os.Process.getElapsedCpuTime() > 0 ? 1 : (android.os.Process.getElapsedCpuTime() == 0 ? 0 : -1)))).intern()) != false) goto L_0x007e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:132:0x06c6, code lost:
        if (r0.equals(m1135(11 - ((android.os.Process.getThreadPriority(0) + 20) >> 6), (android.view.ViewConfiguration.getScrollDefaultDelay() >> 16) + 204, (char) (4714 - android.text.TextUtils.getOffsetBefore("", 0))).intern()) != false) goto L_0x06c8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:133:0x06c8, code lost:
        switch(r2) {
            case 0: goto L_0x0730;
            case 1: goto L_0x072d;
            case 2: goto L_0x072d;
            case 3: goto L_0x072a;
            case 4: goto L_0x072a;
            case 5: goto L_0x0727;
            case 6: goto L_0x0727;
            case 7: goto L_0x0724;
            case 8: goto L_0x0721;
            case 9: goto L_0x071e;
            case 10: goto L_0x071b;
            case 11: goto L_0x0718;
            case 12: goto L_0x0718;
            case 13: goto L_0x0715;
            case 14: goto L_0x0712;
            case 15: goto L_0x070f;
            case 16: goto L_0x070c;
            case 17: goto L_0x0709;
            case 18: goto L_0x0706;
            case 19: goto L_0x0703;
            case 20: goto L_0x0700;
            case 21: goto L_0x06fd;
            case 22: goto L_0x06fa;
            case 23: goto L_0x06f7;
            case 24: goto L_0x06f4;
            case 25: goto L_0x06f1;
            case 26: goto L_0x06ee;
            case 27: goto L_0x06eb;
            case 28: goto L_0x06eb;
            case 29: goto L_0x06e8;
            case 30: goto L_0x06e8;
            case 31: goto L_0x06e5;
            case 32: goto L_0x06e2;
            case 33: goto L_0x06df;
            case 34: goto L_0x06dc;
            case 35: goto L_0x06d9;
            case 36: goto L_0x06d6;
            case 37: goto L_0x06d3;
            case 38: goto L_0x06d0;
            case 39: goto L_0x06cd;
            default: goto L_0x06cb;
        };
     */
    /* JADX WARNING: Code restructure failed: missing block: B:134:0x06cb, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:135:0x06cd, code lost:
        return com.amazon.aps.ads.ApsAdRequest.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:136:0x06d0, code lost:
        return com.amazon.aps.ads.model.ApsAdType.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:137:0x06d3, code lost:
        return com.amazon.aps.ads.model.ApsAdFormat.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:138:0x06d6, code lost:
        return com.amazon.aps.ads.listeners.ApsAdRequestListener.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:139:0x06d9, code lost:
        return com.amazon.aps.ads.listeners.ApsAdListener.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:140:0x06dc, code lost:
        return com.amazon.aps.ads.ApsAdController.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:141:0x06df, code lost:
        return com.amazon.aps.ads.ApsAd.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:142:0x06e2, code lost:
        return com.amazon.aps.ads.Aps.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:143:0x06e5, code lost:
        return com.amazon.aps.ads.ApsAdView.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:144:0x06e8, code lost:
        return com.amazon.aps.ads.activity.ApsAdActivity.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:145:0x06eb, code lost:
        return com.amazon.aps.ads.activity.ApsInterstitialActivity.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:146:0x06ee, code lost:
        return com.ironsource.adqualitysdk.sdk.i.bj.d.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:147:0x06f1, code lost:
        return com.ironsource.adqualitysdk.sdk.i.bj.a.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:148:0x06f4, code lost:
        return com.amazon.device.ads.DTBAdListener.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:149:0x06f7, code lost:
        return com.amazon.device.ads.DTBAdInterstitialListener.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:150:0x06fa, code lost:
        return com.amazon.device.ads.DTBAdExpandedListener.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:151:0x06fd, code lost:
        return com.amazon.device.ads.DTBAdCallback.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:152:0x0700, code lost:
        return com.amazon.device.ads.DTBAdBaseInterstitialListener.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:153:0x0703, code lost:
        return com.amazon.device.ads.DTBAdBaseBannerListener.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:154:0x0706, code lost:
        return com.amazon.device.ads.DTBAdBannerListener.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:155:0x0709, code lost:
        return com.amazon.device.ads.DTBRenderer.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:156:0x070c, code lost:
        return com.amazon.device.ads.DTBFetchManager.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:157:0x070f, code lost:
        return com.amazon.device.ads.DTBFetchFactory.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:158:0x0712, code lost:
        return com.amazon.device.ads.DTBAdViewSupportClient.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:159:0x0715, code lost:
        return com.amazon.device.ads.DTBAdSize.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:160:0x0718, code lost:
        return com.amazon.device.ads.DTBAdView.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:161:0x071b, code lost:
        return com.amazon.device.ads.DTBAdResponse.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:162:0x071e, code lost:
        return com.amazon.device.ads.DTBAdRequest.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:163:0x0721, code lost:
        return com.amazon.device.ads.DTBAdLoader.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:164:0x0724, code lost:
        return com.amazon.device.ads.DTBAdInterstitial.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:165:0x0727, code lost:
        return com.amazon.device.ads.DTBAdActivity.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:166:0x072a, code lost:
        return com.amazon.device.ads.DTBInterstitialActivity.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:167:0x072d, code lost:
        return com.amazon.device.ads.DTBActivity.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:168:0x0730, code lost:
        return com.amazon.device.ads.AdRegistration.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:88:0x0455, code lost:
        if (r0.equals(m1135((android.os.SystemClock.elapsedRealtime() > 0 ? 1 : (android.os.SystemClock.elapsedRealtime() == 0 ? 0 : -1)) + 10, (android.widget.ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (android.widget.ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1)) + 342, (char) (android.util.TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (android.util.TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1))).intern()) != false) goto L_0x06c8;
     */
    /* renamed from: ｋ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Class m1145(java.lang.String r21) {
        /*
            r20 = this;
            r0 = r21
            int r1 = r21.hashCode()
            r2 = 17
            r5 = 12
            r6 = 22
            r8 = 9
            r9 = 20
            r10 = 14
            r11 = 2
            r12 = 13
            r15 = -1
            r7 = 1
            r14 = 48
            r17 = 0
            r3 = 0
            r19 = 16
            java.lang.String r4 = ""
            r13 = 0
            switch(r1) {
                case -2137858584: goto L_0x069d;
                case -2133119933: goto L_0x0674;
                case -1987686071: goto L_0x064e;
                case -1885106463: goto L_0x0623;
                case -1879113962: goto L_0x05fa;
                case -1879025222: goto L_0x05d2;
                case -1554728876: goto L_0x05a2;
                case -1464660218: goto L_0x057d;
                case -1358954558: goto L_0x0554;
                case -1293925587: goto L_0x0524;
                case -1291566264: goto L_0x04f4;
                case -1092884085: goto L_0x04ce;
                case -1090060454: goto L_0x04a7;
                case -832298225: goto L_0x0482;
                case -791598050: goto L_0x0459;
                case -723985259: goto L_0x0432;
                case -696695160: goto L_0x040a;
                case -694845532: goto L_0x03e2;
                case -466918522: goto L_0x03a8;
                case -341719851: goto L_0x037d;
                case -300800492: goto L_0x0349;
                case -197992833: goto L_0x031f;
                case -27446238: goto L_0x02f7;
                case 66052: goto L_0x02be;
                case 63478087: goto L_0x0293;
                case 355568411: goto L_0x026d;
                case 568188517: goto L_0x023d;
                case 620798166: goto L_0x0214;
                case 788901082: goto L_0x01ea;
                case 1036908700: goto L_0x01c0;
                case 1251356764: goto L_0x019b;
                case 1306698049: goto L_0x0174;
                case 1328085269: goto L_0x014d;
                case 1340383521: goto L_0x0129;
                case 1340427404: goto L_0x0103;
                case 1600627740: goto L_0x00db;
                case 1648408950: goto L_0x00a8;
                case 1713728997: goto L_0x0081;
                case 2019413793: goto L_0x005c;
                case 2144664800: goto L_0x0027;
                default: goto L_0x0025;
            }
        L_0x0025:
            r5 = -1
            goto L_0x007e
        L_0x0027:
            int r1 = android.graphics.Color.alpha(r13)
            int r6 = r6 - r1
            int r1 = android.view.ViewConfiguration.getScrollDefaultDelay()
            int r1 = r1 >> 16
            int r1 = 289 - r1
            float r2 = android.media.AudioTrack.getMaxVolume()
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            int r2 = r2 + 30029
            char r2 = (char) r2
            java.lang.String r1 = m1135(r6, r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0025
            int r0 = f814
            int r0 = r0 + r12
            int r1 = r0 % 128
            f812 = r1
            int r0 = r0 % r11
            if (r0 != 0) goto L_0x0059
            r2 = 103(0x67, float:1.44E-43)
            goto L_0x06c8
        L_0x0059:
            r2 = r10
            goto L_0x06c8
        L_0x005c:
            int r1 = android.widget.ExpandableListView.getPackedPositionGroup(r17)
            int r1 = 31 - r1
            int r2 = android.widget.ExpandableListView.getPackedPositionGroup(r17)
            int r2 = 249 - r2
            long r3 = android.os.Process.getElapsedCpuTime()
            int r3 = (r3 > r17 ? 1 : (r3 == r17 ? 0 : -1))
            int r7 = r7 - r3
            char r3 = (char) r7
            java.lang.String r1 = m1135(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0025
        L_0x007e:
            r2 = r5
            goto L_0x06c8
        L_0x0081:
            int r1 = android.view.View.combineMeasuredStates(r13, r13)
            int r1 = 51 - r1
            int r2 = android.view.ViewConfiguration.getJumpTapTimeout()
            int r2 = r2 >> 16
            int r2 = r2 + 551
            int r3 = android.view.ViewConfiguration.getDoubleTapTimeout()
            int r3 = r3 >> 16
            char r3 = (char) r3
            java.lang.String r1 = m1135(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0025
            r2 = 28
            goto L_0x06c8
        L_0x00a8:
            int r1 = android.text.TextUtils.getOffsetBefore(r4, r13)
            int r12 = r12 - r1
            int r1 = android.os.Process.getGidForName(r4)
            int r1 = 601 - r1
            int r2 = android.graphics.Color.blue(r13)
            int r2 = r2 + 4381
            char r2 = (char) r2
            java.lang.String r1 = m1135(r12, r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0025
            int r0 = f814
            int r0 = r0 + 79
            int r1 = r0 % 128
            f812 = r1
            int r0 = r0 % r11
            if (r0 != 0) goto L_0x00d7
            r2 = 99
            goto L_0x06c8
        L_0x00d7:
            r2 = 29
            goto L_0x06c8
        L_0x00db:
            float r1 = android.util.TypedValue.complexToFraction(r13, r3, r3)
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            int r1 = r1 + r9
            int r2 = android.graphics.Color.argb(r13, r13, r13, r13)
            int r2 = 701 - r2
            float r4 = android.media.AudioTrack.getMaxVolume()
            int r3 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            int r3 = r3 + 6279
            char r3 = (char) r3
            java.lang.String r1 = m1135(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0025
            r2 = 36
            goto L_0x06c8
        L_0x0103:
            int r1 = android.graphics.Color.argb(r13, r13, r13, r13)
            int r1 = r1 + r8
            int r2 = android.text.TextUtils.lastIndexOf(r4, r14)
            int r2 = 655 - r2
            r3 = 42829(0xa74d, float:6.0016E-41)
            int r4 = android.widget.ExpandableListView.getPackedPositionType(r17)
            int r4 = r4 + r3
            char r3 = (char) r4
            java.lang.String r1 = m1135(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0025
            r2 = 31
            goto L_0x06c8
        L_0x0129:
            int r1 = android.graphics.Color.red(r13)
            int r8 = r8 - r1
            float r1 = android.util.TypedValue.complexToFraction(r13, r3, r3)
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            int r1 = 732 - r1
            int r2 = android.view.View.MeasureSpec.getMode(r13)
            char r2 = (char) r2
            java.lang.String r1 = m1135(r8, r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0025
            r2 = 38
            goto L_0x06c8
        L_0x014d:
            int r1 = android.text.TextUtils.lastIndexOf(r4, r14, r13)
            int r1 = r1 + 26
            long r2 = android.os.SystemClock.currentThreadTimeMillis()
            int r2 = (r2 > r15 ? 1 : (r2 == r15 ? 0 : -1))
            int r2 = r2 + 456
            int r3 = android.view.ViewConfiguration.getLongPressTimeout()
            int r3 = r3 >> 16
            char r3 = (char) r3
            java.lang.String r1 = m1135(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0025
            r2 = 23
            goto L_0x06c8
        L_0x0174:
            int r1 = android.widget.ExpandableListView.getPackedPositionGroup(r17)
            int r1 = r1 + r2
            int r2 = android.view.KeyEvent.keyCodeFromString(r4)
            int r2 = 187 - r2
            int r3 = android.view.ViewConfiguration.getScrollDefaultDelay()
            int r3 = r3 >> 16
            r4 = 38290(0x9592, float:5.3656E-41)
            int r3 = r3 + r4
            char r3 = (char) r3
            java.lang.String r1 = m1135(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0025
            r2 = 7
            goto L_0x06c8
        L_0x019b:
            int r1 = android.view.KeyEvent.keyCodeFromString(r4)
            int r1 = r1 + 41
            int r2 = android.view.ViewConfiguration.getFadingEdgeLength()
            int r2 = r2 >> 16
            int r2 = 615 - r2
            int r3 = android.view.View.resolveSizeAndState(r13, r13, r13)
            char r3 = (char) r3
            java.lang.String r1 = m1135(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0025
            r2 = 30
            goto L_0x06c8
        L_0x01c0:
            float r1 = android.graphics.PointF.length(r3, r3)
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            int r10 = r10 - r1
            int r1 = android.view.ViewConfiguration.getScrollBarFadeDuration()
            int r1 = r1 >> 16
            int r1 = r1 + r12
            int r2 = android.view.ViewConfiguration.getKeyRepeatTimeout()
            int r2 = r2 >> 16
            r3 = 48914(0xbf12, float:6.8543E-41)
            int r3 = r3 - r2
            char r2 = (char) r3
            java.lang.String r1 = m1135(r10, r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0025
            r2 = r13
            goto L_0x06c8
        L_0x01ea:
            int r1 = android.text.TextUtils.indexOf(r4, r4, r13)
            int r12 = r12 - r1
            int r1 = android.view.View.combineMeasuredStates(r13, r13)
            int r1 = 423 - r1
            int r2 = android.text.TextUtils.getTrimmedLength(r4)
            char r2 = (char) r2
            java.lang.String r1 = m1135(r12, r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0025
            int r0 = f812
            int r0 = r0 + 107
            int r0 = r0 % 128
            f814 = r0
            r2 = 21
            goto L_0x06c8
        L_0x0214:
            long r1 = android.os.SystemClock.currentThreadTimeMillis()
            int r1 = (r1 > r15 ? 1 : (r1 == r15 ? 0 : -1))
            int r1 = r1 + r5
            int r2 = android.view.KeyEvent.getMaxKeyCode()
            int r2 = r2 >> 16
            int r2 = r2 + 227
            int r3 = android.text.TextUtils.lastIndexOf(r4, r14, r13, r13)
            r4 = -1
            int r13 = -1 - r3
            char r3 = (char) r13
            java.lang.String r1 = m1135(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0025
            r2 = 10
            goto L_0x06c8
        L_0x023d:
            long r1 = android.widget.ExpandableListView.getPackedPositionForChild(r13, r13)
            int r1 = (r1 > r17 ? 1 : (r1 == r17 ? 0 : -1))
            int r1 = r1 + 16
            int r2 = android.view.View.resolveSize(r13, r13)
            int r2 = r2 + 326
            int r3 = android.view.View.combineMeasuredStates(r13, r13)
            int r3 = r3 + 15783
            char r3 = (char) r3
            java.lang.String r1 = m1135(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0025
            int r0 = f812
            r1 = 99
            int r0 = r0 + r1
            int r0 = r0 % 128
            f814 = r0
            r2 = r19
            goto L_0x06c8
        L_0x026d:
            int r1 = android.text.TextUtils.lastIndexOf(r4, r14)
            int r5 = r5 - r1
            long r1 = android.os.SystemClock.currentThreadTimeMillis()
            int r1 = (r1 > r15 ? 1 : (r1 == r15 ? 0 : -1))
            int r1 = 689 - r1
            int r2 = android.view.KeyEvent.getModifierMetaStateMask()
            byte r2 = (byte) r2
            int r2 = r2 + r7
            char r2 = (char) r2
            java.lang.String r1 = m1135(r5, r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0025
            r2 = 35
            goto L_0x06c8
        L_0x0293:
            float r1 = android.view.ViewConfiguration.getScrollFriction()
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            int r1 = r1 + 4
            int r2 = android.view.ViewConfiguration.getScrollDefaultDelay()
            int r2 = r2 >> 16
            int r2 = 668 - r2
            r3 = 36754(0x8f92, float:5.1503E-41)
            int r4 = android.graphics.drawable.Drawable.resolveOpacity(r13, r13)
            int r4 = r4 + r3
            char r3 = (char) r4
            java.lang.String r1 = m1135(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0025
            r2 = 33
            goto L_0x06c8
        L_0x02be:
            float r1 = android.util.TypedValue.complexToFraction(r13, r3, r3)
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            int r1 = r1 + 3
            int r2 = android.os.Process.getThreadPriority(r13)
            int r2 = r2 + r9
            int r2 = r2 >> 6
            int r2 = 665 - r2
            int r3 = android.view.View.resolveSize(r13, r13)
            int r3 = r3 + 17508
            char r3 = (char) r3
            java.lang.String r1 = m1135(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0025
            int r0 = f812
            int r0 = r0 + 111
            int r1 = r0 % 128
            f814 = r1
            int r0 = r0 % r11
            if (r0 == 0) goto L_0x02f3
            r2 = 119(0x77, float:1.67E-43)
            goto L_0x06c8
        L_0x02f3:
            r2 = 32
            goto L_0x06c8
        L_0x02f7:
            int r1 = android.view.ViewConfiguration.getMinimumFlingVelocity()
            int r1 = r1 >> 16
            int r1 = r1 + 21
            int r2 = android.view.ViewConfiguration.getFadingEdgeLength()
            int r2 = r2 >> 16
            int r2 = r2 + 436
            long r3 = android.widget.ExpandableListView.getPackedPositionForGroup(r13)
            int r3 = (r3 > r17 ? 1 : (r3 == r17 ? 0 : -1))
            char r3 = (char) r3
            java.lang.String r1 = m1135(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0025
            r2 = r6
            goto L_0x06c8
        L_0x031f:
            int r1 = android.text.TextUtils.indexOf(r4, r14, r13)
            int r6 = r6 - r1
            int r1 = android.view.ViewConfiguration.getMinimumFlingVelocity()
            int r1 = r1 >> 16
            int r1 = 528 - r1
            long r2 = android.os.SystemClock.currentThreadTimeMillis()
            int r2 = (r2 > r15 ? 1 : (r2 == r15 ? 0 : -1))
            r3 = 40178(0x9cf2, float:5.6301E-41)
            int r2 = r2 + r3
            char r2 = (char) r2
            java.lang.String r1 = m1135(r6, r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0025
            r2 = 27
            goto L_0x06c8
        L_0x0349:
            int r1 = android.widget.ExpandableListView.getPackedPositionType(r17)
            int r2 = r2 - r1
            int r1 = android.view.ViewConfiguration.getMinimumFlingVelocity()
            int r1 = r1 >> 16
            int r1 = 511 - r1
            long r3 = android.widget.ExpandableListView.getPackedPositionForChild(r13, r13)
            int r3 = (r3 > r17 ? 1 : (r3 == r17 ? 0 : -1))
            r4 = 47726(0xba6e, float:6.6878E-41)
            int r3 = r3 + r4
            char r3 = (char) r3
            java.lang.String r1 = m1135(r2, r1, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == r7) goto L_0x0371
            goto L_0x0025
        L_0x0371:
            int r0 = f812
            int r0 = r0 + 93
            int r0 = r0 % 128
            f814 = r0
            r2 = 26
            goto L_0x06c8
        L_0x037d:
            int r1 = android.widget.ExpandableListView.getPackedPositionGroup(r17)
            int r1 = r1 + 19
            int r2 = android.view.ViewConfiguration.getScrollBarFadeDuration()
            int r2 = r2 >> 16
            int r2 = r2 + 352
            long r3 = android.os.SystemClock.currentThreadTimeMillis()
            int r3 = (r3 > r15 ? 1 : (r3 == r15 ? 0 : -1))
            r4 = -1
            int r3 = r3 + r4
            char r3 = (char) r3
            java.lang.String r1 = m1135(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == r7) goto L_0x03a4
            goto L_0x0025
        L_0x03a4:
            r2 = 18
            goto L_0x06c8
        L_0x03a8:
            int r1 = android.text.TextUtils.indexOf(r4, r4)
            r2 = 23
            int r3 = 23 - r1
            int r1 = android.view.ViewConfiguration.getFadingEdgeLength()
            int r1 = r1 >> 16
            int r1 = 371 - r1
            r2 = 60661(0xecf5, float:8.5004E-41)
            int r4 = android.view.View.resolveSizeAndState(r13, r13, r13)
            int r4 = r4 + r2
            char r2 = (char) r4
            java.lang.String r1 = m1135(r3, r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0025
            int r0 = f814
            int r0 = r0 + 125
            int r1 = r0 % 128
            f812 = r1
            int r0 = r0 % r11
            if (r0 != 0) goto L_0x03de
            r2 = 125(0x7d, float:1.75E-43)
            goto L_0x06c8
        L_0x03de:
            r2 = 19
            goto L_0x06c8
        L_0x03e2:
            int r1 = android.view.KeyEvent.getModifierMetaStateMask()
            byte r1 = (byte) r1
            int r1 = r1 + r10
            long r2 = android.os.SystemClock.uptimeMillis()
            int r2 = (r2 > r17 ? 1 : (r2 == r17 ? 0 : -1))
            int r2 = r2 + 138
            r3 = 52281(0xcc39, float:7.3261E-41)
            int r4 = android.text.TextUtils.getTrimmedLength(r4)
            int r4 = r4 + r3
            char r3 = (char) r4
            java.lang.String r1 = m1135(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0025
            r2 = 5
            goto L_0x06c8
        L_0x040a:
            int r1 = android.view.Gravity.getAbsoluteGravity(r13, r13)
            int r1 = r1 + 33
            long r2 = android.os.SystemClock.elapsedRealtime()
            int r2 = (r2 > r17 ? 1 : (r2 == r17 ? 0 : -1))
            int r2 = 39 - r2
            r3 = 54557(0xd51d, float:7.645E-41)
            int r4 = android.graphics.Color.argb(r13, r13, r13, r13)
            int r4 = r4 + r3
            char r3 = (char) r4
            java.lang.String r1 = m1135(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0025
            r2 = r11
            goto L_0x06c8
        L_0x0432:
            long r4 = android.os.SystemClock.elapsedRealtime()
            int r1 = (r4 > r17 ? 1 : (r4 == r17 ? 0 : -1))
            int r1 = r1 + 10
            long r4 = android.widget.ExpandableListView.getPackedPositionForChild(r13, r13)
            int r4 = (r4 > r17 ? 1 : (r4 == r17 ? 0 : -1))
            int r4 = r4 + 342
            float r5 = android.util.TypedValue.complexToFraction(r13, r3, r3)
            int r3 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            char r3 = (char) r3
            java.lang.String r1 = m1135(r1, r4, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0025
            goto L_0x06c8
        L_0x0459:
            int r1 = android.view.ViewConfiguration.getScrollBarFadeDuration()
            int r1 = r1 >> 16
            r2 = 11
            int r1 = 11 - r1
            int r2 = android.view.View.getDefaultSize(r13, r13)
            int r2 = r2 + 721
            int r3 = android.text.TextUtils.indexOf(r4, r14)
            int r3 = 3869 - r3
            char r3 = (char) r3
            java.lang.String r1 = m1135(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0025
            r2 = 37
            goto L_0x06c8
        L_0x0482:
            char r1 = android.text.AndroidCharacter.getMirror(r14)
            int r1 = 64 - r1
            int r2 = android.view.MotionEvent.axisFromString(r4)
            int r2 = r2 + 496
            int r3 = android.graphics.Color.green(r13)
            int r3 = r3 + 24042
            char r3 = (char) r3
            java.lang.String r1 = m1135(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0025
            r2 = 25
            goto L_0x06c8
        L_0x04a7:
            int r1 = android.text.TextUtils.lastIndexOf(r4, r14, r13)
            r2 = 11
            int r1 = 11 - r1
            int r2 = android.text.TextUtils.lastIndexOf(r4, r14, r13, r13)
            int r2 = r2 + 216
            int r3 = android.view.View.MeasureSpec.getSize(r13)
            char r3 = (char) r3
            java.lang.String r1 = m1135(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            r0 = r0 ^ r7
            if (r0 == 0) goto L_0x04cb
            goto L_0x0025
        L_0x04cb:
            r2 = r8
            goto L_0x06c8
        L_0x04ce:
            float r1 = android.util.TypedValue.complexToFloat(r13)
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            int r1 = r1 + 35
            int r2 = android.view.ViewConfiguration.getKeyRepeatTimeout()
            int r2 = r2 >> 16
            int r2 = r2 + 152
            int r3 = android.text.TextUtils.getOffsetBefore(r4, r13)
            char r3 = (char) r3
            java.lang.String r1 = m1135(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0025
            r2 = 6
            goto L_0x06c8
        L_0x04f4:
            int r1 = android.view.MotionEvent.axisFromString(r4)
            r2 = 11
            int r14 = 11 - r1
            int r1 = android.view.View.resolveSize(r13, r13)
            int r1 = 741 - r1
            r2 = 16777216(0x1000000, float:2.3509887E-38)
            int r3 = android.graphics.Color.rgb(r13, r13, r13)
            int r3 = r3 + r2
            char r2 = (char) r3
            java.lang.String r1 = m1135(r14, r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0025
            int r0 = f812
            int r0 = r0 + 69
            int r0 = r0 % 128
            f814 = r0
            r2 = 39
            goto L_0x06c8
        L_0x0524:
            int r1 = android.graphics.Color.green(r13)
            r2 = 23
            int r3 = 23 - r1
            int r1 = android.text.TextUtils.indexOf(r4, r4, r13, r13)
            int r1 = r1 + 71
            r2 = 35663(0x8b4f, float:4.9975E-41)
            int r4 = android.view.Gravity.getAbsoluteGravity(r13, r13)
            int r2 = r2 - r4
            char r2 = (char) r2
            java.lang.String r1 = m1135(r3, r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0025
            int r0 = f812
            int r0 = r0 + 55
            int r0 = r0 % 128
            f814 = r0
            r2 = 3
            goto L_0x06c8
        L_0x0554:
            char r1 = android.text.AndroidCharacter.getMirror(r14)
            int r1 = r1 + -33
            long r2 = android.widget.ExpandableListView.getPackedPositionForChild(r13, r13)
            int r2 = (r2 > r17 ? 1 : (r2 == r17 ? 0 : -1))
            int r2 = r2 + 312
            long r3 = android.os.SystemClock.currentThreadTimeMillis()
            int r3 = (r3 > r15 ? 1 : (r3 == r15 ? 0 : -1))
            r4 = -1
            int r3 = r3 + r4
            char r3 = (char) r3
            java.lang.String r1 = m1135(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0025
            r2 = 15
            goto L_0x06c8
        L_0x057d:
            int r1 = android.os.Process.getGidForName(r4)
            int r1 = 28 - r1
            int r2 = android.view.KeyEvent.normalizeMetaState(r13)
            int r2 = r2 + 394
            int r3 = android.os.Process.getGidForName(r4)
            r5 = -1
            int r13 = -1 - r3
            char r3 = (char) r13
            java.lang.String r1 = m1135(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x007e
            r2 = r9
            goto L_0x06c8
        L_0x05a2:
            r5 = -1
            int r1 = android.text.TextUtils.lastIndexOf(r4, r14, r13, r13)
            int r1 = r1 + 46
            int r2 = android.view.ViewConfiguration.getFadingEdgeLength()
            int r2 = r2 >> 16
            int r2 = 94 - r2
            int r3 = android.view.View.getDefaultSize(r13, r13)
            int r3 = r3 + 100
            char r3 = (char) r3
            java.lang.String r1 = m1135(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x007e
            int r0 = f812
            r1 = 99
            int r0 = r0 + r1
            int r0 = r0 % 128
            f814 = r0
            r2 = 4
            goto L_0x06c8
        L_0x05d2:
            r5 = -1
            int r1 = android.text.TextUtils.indexOf(r4, r14, r13)
            r2 = 8
            int r7 = 8 - r1
            long r1 = android.widget.ExpandableListView.getPackedPositionForChild(r13, r13)
            int r1 = (r1 > r17 ? 1 : (r1 == r17 ? 0 : -1))
            int r1 = r1 + 241
            int r2 = android.view.View.MeasureSpec.getMode(r13)
            char r2 = (char) r2
            java.lang.String r1 = m1135(r7, r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x007e
            r2 = 11
            goto L_0x06c8
        L_0x05fa:
            r5 = -1
            int r1 = android.view.ViewConfiguration.getScrollBarSize()
            r2 = 8
            int r1 = r1 >> r2
            int r8 = r8 - r1
            int r1 = android.widget.ExpandableListView.getPackedPositionGroup(r17)
            int r1 = 280 - r1
            int r2 = android.view.ViewConfiguration.getLongPressTimeout()
            int r2 = r2 >> 16
            int r2 = 25781 - r2
            char r2 = (char) r2
            java.lang.String r1 = m1135(r8, r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x007e
            r2 = r12
            goto L_0x06c8
        L_0x0623:
            r5 = -1
            int r1 = android.view.ViewConfiguration.getTouchSlop()
            r2 = 8
            int r1 = r1 >> r2
            r2 = 11
            int r1 = r1 + r2
            int r2 = android.view.KeyEvent.keyCodeFromString(r4)
            int r2 = 27 - r2
            r3 = 63318(0xf756, float:8.8727E-41)
            int r4 = android.graphics.Color.green(r13)
            int r4 = r4 + r3
            char r3 = (char) r4
            java.lang.String r1 = m1135(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x007e
            r2 = r7
            goto L_0x06c8
        L_0x064e:
            r5 = -1
            int r1 = android.text.TextUtils.indexOf(r4, r14)
            int r1 = r1 + r10
            int r2 = android.view.View.MeasureSpec.getMode(r13)
            int r2 = r2 + 482
            int r3 = android.view.ViewConfiguration.getJumpTapTimeout()
            int r3 = r3 >> 16
            int r3 = r3 + 19622
            char r3 = (char) r3
            java.lang.String r1 = m1135(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x007e
            r2 = 24
            goto L_0x06c8
        L_0x0674:
            r5 = -1
            int r1 = android.view.View.MeasureSpec.getSize(r13)
            int r1 = 15 - r1
            float r2 = android.util.TypedValue.complexToFraction(r13, r3, r3)
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            int r2 = r2 + 673
            float r4 = android.util.TypedValue.complexToFloat(r13)
            int r3 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            int r3 = r3 + 31528
            char r3 = (char) r3
            java.lang.String r1 = m1135(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x007e
            r2 = 34
            goto L_0x06c8
        L_0x069d:
            r2 = 8
            r5 = -1
            int r1 = android.os.Process.getThreadPriority(r13)
            int r1 = r1 + r9
            int r1 = r1 >> 6
            r3 = 11
            int r14 = 11 - r1
            int r1 = android.view.ViewConfiguration.getScrollDefaultDelay()
            int r1 = r1 >> 16
            int r1 = r1 + 204
            int r3 = android.text.TextUtils.getOffsetBefore(r4, r13)
            int r3 = 4714 - r3
            char r3 = (char) r3
            java.lang.String r1 = m1135(r14, r1, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x007e
        L_0x06c8:
            switch(r2) {
                case 0: goto L_0x0730;
                case 1: goto L_0x072d;
                case 2: goto L_0x072d;
                case 3: goto L_0x072a;
                case 4: goto L_0x072a;
                case 5: goto L_0x0727;
                case 6: goto L_0x0727;
                case 7: goto L_0x0724;
                case 8: goto L_0x0721;
                case 9: goto L_0x071e;
                case 10: goto L_0x071b;
                case 11: goto L_0x0718;
                case 12: goto L_0x0718;
                case 13: goto L_0x0715;
                case 14: goto L_0x0712;
                case 15: goto L_0x070f;
                case 16: goto L_0x070c;
                case 17: goto L_0x0709;
                case 18: goto L_0x0706;
                case 19: goto L_0x0703;
                case 20: goto L_0x0700;
                case 21: goto L_0x06fd;
                case 22: goto L_0x06fa;
                case 23: goto L_0x06f7;
                case 24: goto L_0x06f4;
                case 25: goto L_0x06f1;
                case 26: goto L_0x06ee;
                case 27: goto L_0x06eb;
                case 28: goto L_0x06eb;
                case 29: goto L_0x06e8;
                case 30: goto L_0x06e8;
                case 31: goto L_0x06e5;
                case 32: goto L_0x06e2;
                case 33: goto L_0x06df;
                case 34: goto L_0x06dc;
                case 35: goto L_0x06d9;
                case 36: goto L_0x06d6;
                case 37: goto L_0x06d3;
                case 38: goto L_0x06d0;
                case 39: goto L_0x06cd;
                default: goto L_0x06cb;
            }
        L_0x06cb:
            r0 = 0
            return r0
        L_0x06cd:
            java.lang.Class<com.amazon.aps.ads.ApsAdRequest> r0 = com.amazon.aps.ads.ApsAdRequest.class
            return r0
        L_0x06d0:
            java.lang.Class<com.amazon.aps.ads.model.ApsAdType> r0 = com.amazon.aps.ads.model.ApsAdType.class
            return r0
        L_0x06d3:
            java.lang.Class<com.amazon.aps.ads.model.ApsAdFormat> r0 = com.amazon.aps.ads.model.ApsAdFormat.class
            return r0
        L_0x06d6:
            java.lang.Class<com.amazon.aps.ads.listeners.ApsAdRequestListener> r0 = com.amazon.aps.ads.listeners.ApsAdRequestListener.class
            return r0
        L_0x06d9:
            java.lang.Class<com.amazon.aps.ads.listeners.ApsAdListener> r0 = com.amazon.aps.ads.listeners.ApsAdListener.class
            return r0
        L_0x06dc:
            java.lang.Class<com.amazon.aps.ads.ApsAdController> r0 = com.amazon.aps.ads.ApsAdController.class
            return r0
        L_0x06df:
            java.lang.Class<com.amazon.aps.ads.ApsAd> r0 = com.amazon.aps.ads.ApsAd.class
            return r0
        L_0x06e2:
            java.lang.Class<com.amazon.aps.ads.Aps> r0 = com.amazon.aps.ads.Aps.class
            return r0
        L_0x06e5:
            java.lang.Class<com.amazon.aps.ads.ApsAdView> r0 = com.amazon.aps.ads.ApsAdView.class
            return r0
        L_0x06e8:
            java.lang.Class<com.amazon.aps.ads.activity.ApsAdActivity> r0 = com.amazon.aps.ads.activity.ApsAdActivity.class
            return r0
        L_0x06eb:
            java.lang.Class<com.amazon.aps.ads.activity.ApsInterstitialActivity> r0 = com.amazon.aps.ads.activity.ApsInterstitialActivity.class
            return r0
        L_0x06ee:
            java.lang.Class<com.ironsource.adqualitysdk.sdk.i.bj$d> r0 = com.ironsource.adqualitysdk.sdk.i.bj.d.class
            return r0
        L_0x06f1:
            java.lang.Class<com.ironsource.adqualitysdk.sdk.i.bj$a> r0 = com.ironsource.adqualitysdk.sdk.i.bj.a.class
            return r0
        L_0x06f4:
            java.lang.Class<com.amazon.device.ads.DTBAdListener> r0 = com.amazon.device.ads.DTBAdListener.class
            return r0
        L_0x06f7:
            java.lang.Class<com.amazon.device.ads.DTBAdInterstitialListener> r0 = com.amazon.device.ads.DTBAdInterstitialListener.class
            return r0
        L_0x06fa:
            java.lang.Class<com.amazon.device.ads.DTBAdExpandedListener> r0 = com.amazon.device.ads.DTBAdExpandedListener.class
            return r0
        L_0x06fd:
            java.lang.Class<com.amazon.device.ads.DTBAdCallback> r0 = com.amazon.device.ads.DTBAdCallback.class
            return r0
        L_0x0700:
            java.lang.Class<com.amazon.device.ads.DTBAdBaseInterstitialListener> r0 = com.amazon.device.ads.DTBAdBaseInterstitialListener.class
            return r0
        L_0x0703:
            java.lang.Class<com.amazon.device.ads.DTBAdBaseBannerListener> r0 = com.amazon.device.ads.DTBAdBaseBannerListener.class
            return r0
        L_0x0706:
            java.lang.Class<com.amazon.device.ads.DTBAdBannerListener> r0 = com.amazon.device.ads.DTBAdBannerListener.class
            return r0
        L_0x0709:
            java.lang.Class<com.amazon.device.ads.DTBRenderer> r0 = com.amazon.device.ads.DTBRenderer.class
            return r0
        L_0x070c:
            java.lang.Class<com.amazon.device.ads.DTBFetchManager> r0 = com.amazon.device.ads.DTBFetchManager.class
            return r0
        L_0x070f:
            java.lang.Class<com.amazon.device.ads.DTBFetchFactory> r0 = com.amazon.device.ads.DTBFetchFactory.class
            return r0
        L_0x0712:
            java.lang.Class<com.amazon.device.ads.DTBAdViewSupportClient> r0 = com.amazon.device.ads.DTBAdViewSupportClient.class
            return r0
        L_0x0715:
            java.lang.Class<com.amazon.device.ads.DTBAdSize> r0 = com.amazon.device.ads.DTBAdSize.class
            return r0
        L_0x0718:
            java.lang.Class<com.amazon.device.ads.DTBAdView> r0 = com.amazon.device.ads.DTBAdView.class
            return r0
        L_0x071b:
            java.lang.Class<com.amazon.device.ads.DTBAdResponse> r0 = com.amazon.device.ads.DTBAdResponse.class
            return r0
        L_0x071e:
            java.lang.Class<com.amazon.device.ads.DTBAdRequest> r0 = com.amazon.device.ads.DTBAdRequest.class
            return r0
        L_0x0721:
            java.lang.Class<com.amazon.device.ads.DTBAdLoader> r0 = com.amazon.device.ads.DTBAdLoader.class
            return r0
        L_0x0724:
            java.lang.Class<com.amazon.device.ads.DTBAdInterstitial> r0 = com.amazon.device.ads.DTBAdInterstitial.class
            return r0
        L_0x0727:
            java.lang.Class<com.amazon.device.ads.DTBAdActivity> r0 = com.amazon.device.ads.DTBAdActivity.class
            return r0
        L_0x072a:
            java.lang.Class<com.amazon.device.ads.DTBInterstitialActivity> r0 = com.amazon.device.ads.DTBInterstitialActivity.class
            return r0
        L_0x072d:
            java.lang.Class<com.amazon.device.ads.DTBActivity> r0 = com.amazon.device.ads.DTBActivity.class
            return r0
        L_0x0730:
            java.lang.Class<com.amazon.device.ads.AdRegistration> r0 = com.amazon.device.ads.AdRegistration.class
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.bj.m1145(java.lang.String):java.lang.Class");
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final String m1146() {
        int i = f814 + 89;
        f812 = i % 128;
        if (i % 2 != 0) {
            return AdRegistration.getVersion();
        }
        AdRegistration.getVersion();
        throw null;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static String m1135(int i, int i2, char c) {
        String str;
        synchronized (a.f90) {
            try {
                char[] cArr = new char[i];
                a.f91 = 0;
                while (true) {
                    int i3 = a.f91;
                    if (i3 < i) {
                        cArr[i3] = (char) ((int) ((((long) f811[i2 + i3]) ^ (((long) i3) * f813)) ^ ((long) c)));
                        a.f91 = i3 + 1;
                    } else {
                        str = new String(cArr);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final Map<String, bg.b> m1144() {
        HashMap hashMap = new HashMap();
        hashMap.put(m1135((ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1)) + 10, 753 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), (char) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) - 1)).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1165(List<Object> list, ch chVar) {
                return bj.m1115();
            }
        });
        hashMap.put(m1135(23 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), 762 - (ViewConfiguration.getLongPressTimeout() >> 16), (char) (20189 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)))).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1154(List<Object> list, ch chVar) {
                return bj.m1108();
            }
        });
        hashMap.put(m1135(18 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), (ViewConfiguration.getScrollDefaultDelay() >> 16) + 785, (char) (ViewConfiguration.getTouchSlop() >> 8)).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1158(List<Object> list, ch chVar) {
                return bj.m1127((DTBAdResponse) list.get(0));
            }
        });
        hashMap.put(m1135(TextUtils.indexOf("", '0', 0) + 24, 802 - TextUtils.indexOf("", '0', 0), (char) (TextUtils.getTrimmedLength("") + 1627)).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1157(List<Object> list, ch chVar) {
                return bj.m1125((DTBAdResponse) list.get(0));
            }
        });
        hashMap.put(m1135(TextUtils.getTrimmedLength("") + 26, Color.argb(0, 0, 0, 0) + 826, (char) (View.MeasureSpec.makeMeasureSpec(0, 0) + 33778)).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1156(List<Object> list, ch chVar) {
                return bj.m1142((DTBAdResponse) list.get(0));
            }
        });
        hashMap.put(m1135(25 - (Process.myTid() >> 22), 852 - (KeyEvent.getMaxKeyCode() >> 16), (char) ((KeyEvent.getMaxKeyCode() >> 16) + 26080)).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1160(List<Object> list, ch chVar) {
                return bj.m1132((DTBAdResponse) list.get(0));
            }
        });
        hashMap.put(m1135(28 - Color.red(0), 877 - TextUtils.getCapsMode("", 0, 0), (char) (-16777216 - Color.rgb(0, 0, 0))).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1161(List<Object> list, ch chVar) {
                return bj.m1134((DTBAdResponse) list.get(0));
            }
        });
        hashMap.put(m1135(37 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 905, (char) (-1 - ExpandableListView.getPackedPositionChild(0))).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1162(List<Object> list, ch chVar) {
                return bj.m1109((DTBAdResponse) list.get(0));
            }
        });
        hashMap.put(m1135(16 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), 941 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1)), (char) (TextUtils.indexOf("", '0', 0) + 1)).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1163(List<Object> list, ch chVar) {
                return bj.m1121((DTBAdResponse) list.get(0));
            }
        });
        hashMap.put(m1135(23 - (ViewConfiguration.getScrollBarSize() >> 8), TextUtils.indexOf("", '0', 0, 0) + 959, (char) (TextUtils.lastIndexOf("", '0', 0, 0) + 8837)).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1148(List<Object> list, ch chVar) {
                return bj.m1128((DTBAdResponse) list.get(0), (DTBAdSize) list.get(1));
            }
        });
        hashMap.put(m1135(((Process.getThreadPriority(0) + 20) >> 6) + 17, 981 - Gravity.getAbsoluteGravity(0, 0), (char) (ViewConfiguration.getMaximumFlingVelocity() >> 16)).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1164(List<Object> list, ch chVar) {
                return bj.m1137((DTBAdSize) list.get(0));
            }
        });
        hashMap.put(m1135((ViewConfiguration.getScrollBarFadeDuration() >> 16) + 15, (ViewConfiguration.getPressedStateDuration() >> 16) + DescriptorProtos$Edition.EDITION_PROTO2_VALUE, (char) (1 - (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1)))).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1159(List<Object> list, ch chVar) {
                return bj.m1122((DTBAdSize) list.get(0));
            }
        });
        hashMap.put(m1135(Color.blue(0) + 20, 1013 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), (char) (ViewConfiguration.getTapTimeout() >> 16)).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1166(List<Object> list, ch chVar) {
                return bj.m1129((DTBAdSize) list.get(0));
            }
        });
        hashMap.put(m1135(21 - TextUtils.lastIndexOf("", '0', 0, 0), TextUtils.lastIndexOf("", '0', 0, 0) + IronSourceError.ERROR_RV_LOAD_UNEXPECTED_CALLBACK, (char) ((ViewConfiguration.getKeyRepeatDelay() >> 16) + 3847)).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1168(List<Object> list, ch chVar) {
                return Boolean.valueOf(bj.m1133((DTBAdSize) list.get(0)));
            }
        });
        hashMap.put(m1135(29 - ExpandableListView.getPackedPositionChild(0), Color.alpha(0) + 1055, (char) (ViewConfiguration.getMinimumFlingVelocity() >> 16)).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1170(List<Object> list, ch chVar) {
                return bj.m1139(bj.this, (HashMap) list.get(0), chVar);
            }
        });
        hashMap.put(m1135(23 - (Process.myPid() >> 22), TextUtils.getOffsetAfter("", 0) + 1085, (char) (AndroidCharacter.getMirror('0') - '0')).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1169(List<Object> list, ch chVar) {
                return bj.m1140(bj.this, (ThreadPoolExecutor) list.get(0), chVar);
            }
        });
        hashMap.put(m1135(KeyEvent.normalizeMetaState(0) + 15, View.combineMeasuredStates(0, 0) + 1108, (char) Color.argb(0, 0, 0, 0)).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1167(List<Object> list, ch chVar) {
                return bj.m1138((ApsAd) list.get(0));
            }
        });
        hashMap.put(m1135(9 - ((byte) KeyEvent.getModifierMetaStateMask()), (ViewConfiguration.getTapTimeout() >> 16) + 1123, (char) (35785 - View.MeasureSpec.makeMeasureSpec(0, 0))).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1149(List<Object> list, ch chVar) {
                return bj.m1126((ApsAd) list.get(0));
            }
        });
        hashMap.put(m1135(TextUtils.getOffsetAfter("", 0) + 13, 1132 - Process.getGidForName(""), (char) View.resolveSizeAndState(0, 0, 0)).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1151(List<Object> list, ch chVar) {
                return bj.m1136((ApsAd) list.get(0));
            }
        });
        hashMap.put(m1135(TextUtils.indexOf("", '0', 0) + 12, (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 1146, (char) (View.resolveSize(0, 0) + 55841)).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1150(List<Object> list, ch chVar) {
                return bj.m1124((ApsAd) list.get(0));
            }
        });
        hashMap.put(m1135(TextUtils.getTrimmedLength("") + 14, (ViewConfiguration.getScrollBarSize() >> 8) + 1157, (char) (11325 - TextUtils.indexOf("", '0', 0))).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1153(List<Object> list, ch chVar) {
                return bj.m1130((ApsAd) list.get(0));
            }
        });
        hashMap.put(m1135(11 - TextUtils.getOffsetAfter("", 0), (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 1170, (char) (View.combineMeasuredStates(0, 0) + 6746)).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1152(List<Object> list, ch chVar) {
                return bj.m1117((ApsAd) list.get(0));
            }
        });
        hashMap.put(m1135((ViewConfiguration.getJumpTapTimeout() >> 16) + 9, Color.blue(0) + 1182, (char) (21379 - KeyEvent.getDeadChar(0, 0))).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1155(List<Object> list, ch chVar) {
                return bj.m1107((ApsAd) list.get(0));
            }
        });
        int i = f812 + 109;
        f814 = i % 128;
        if (i % 2 == 0) {
            return hashMap;
        }
        throw null;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public final String m1147() {
        Matcher matcher = Pattern.compile(m1135(13 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), Color.alpha(0), (char) ((ViewConfiguration.getTapTimeout() >> 16) + 19295)).intern()).matcher(m1146());
        if (!matcher.matches()) {
            int i = f812 + 3;
            f814 = i % 128;
            if (i % 2 == 0) {
                return null;
            }
            throw null;
        }
        int i2 = f814 + 85;
        f812 = i2 % 128;
        return i2 % 2 == 0 ? matcher.group(1) : matcher.group(1);
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static String m1143(DTBAdSize dTBAdSize) {
        f812 = (f814 + 45) % 128;
        String slotUUID = dTBAdSize.getSlotUUID();
        int i = f814 + 103;
        f812 = i % 128;
        if (i % 2 != 0) {
            return slotUUID;
        }
        throw null;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private d m1141(ThreadPoolExecutor threadPoolExecutor, ch chVar) {
        d dVar = new d(threadPoolExecutor, chVar);
        int i = f814 + 5;
        f812 = i % 128;
        if (i % 2 != 0) {
            return dVar;
        }
        throw null;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private static String m1131(DTBAdResponse dTBAdResponse, DTBAdSize dTBAdSize) {
        f812 = (f814 + Sdk$SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE) % 128;
        String pricePoints = dTBAdResponse.getPricePoints(dTBAdSize);
        f814 = (f812 + 35) % 128;
        return pricePoints;
    }
}
