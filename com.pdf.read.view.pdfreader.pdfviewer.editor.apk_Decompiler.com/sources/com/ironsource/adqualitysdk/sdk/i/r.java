package com.ironsource.adqualitysdk.sdk.i;

import android.app.Activity;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.ironsource.adqualitysdk.sdk.ISAdQualityAdListener;
import com.ironsource.adqualitysdk.sdk.ISAdQualityConfig;
import com.ironsource.adqualitysdk.sdk.ISAdQualityInitError;
import com.ironsource.adqualitysdk.sdk.ISAdQualityInitListener;
import com.ironsource.adqualitysdk.sdk.ISAdQualityLogLevel;
import com.ironsource.adqualitysdk.sdk.ISAdQualitySegment;
import com.ironsource.adqualitysdk.sdk.IronSourceAdQuality;
import com.ironsource.adqualitysdk.sdk.i.je;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.nio.ByteBuffer;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import org.json.JSONException;
import org.json.JSONObject;

public class r extends IronSourceAdQuality {

    /* renamed from: リ  reason: contains not printable characters */
    private static int f2902 = 0;

    /* renamed from: ヮ  reason: contains not printable characters */
    private static char[] f2903 = null;

    /* renamed from: ヶ  reason: contains not printable characters */
    private static long f2904 = 0;

    /* renamed from: 乁  reason: contains not printable characters */
    private static int f2905 = 1;

    /* renamed from: ｋ  reason: contains not printable characters */
    private static r f2906 = null;

    /* renamed from: 爫  reason: contains not printable characters */
    private ix f2907;

    /* renamed from: ﬤ  reason: contains not printable characters */
    private final Set<ISAdQualityInitListener> f2908 = new CopyOnWriteArraySet();

    /* renamed from: טּ  reason: contains not printable characters */
    private je f2909;

    /* renamed from: סּ  reason: contains not printable characters */
    private ak f2910;

    /* renamed from: ףּ  reason: contains not printable characters */
    private al f2911;

    /* renamed from: ﭖ  reason: contains not printable characters */
    private ISAdQualityAdListener f2912;

    /* renamed from: ﭴ  reason: contains not printable characters */
    private ax f2913;

    /* renamed from: ﭸ  reason: contains not printable characters */
    private final aj f2914 = new aj();

    /* renamed from: ﮉ  reason: contains not printable characters */
    private ai f2915;

    /* renamed from: ﮌ  reason: contains not printable characters */
    private iw f2916;

    /* renamed from: ﮐ  reason: contains not printable characters */
    private ISAdQualityLogLevel f2917 = ISAdQualityLogLevel.INFO;

    /* renamed from: ﱟ  reason: contains not printable characters */
    private boolean f2918 = false;

    /* renamed from: ﱡ  reason: contains not printable characters */
    private boolean f2919 = false;

    /* renamed from: ﺙ  reason: contains not printable characters */
    private Context f2920;

    /* renamed from: ﻏ  reason: contains not printable characters */
    private boolean f2921 = false;

    /* renamed from: ﻐ  reason: contains not printable characters */
    private boolean f2922 = false;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private boolean f2923 = false;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private ISAdQualityConfig f2924;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private final ao f2925 = new ao();

    static {
        m3995();
        int i = f2902 + 15;
        f2905 = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    private r() {
    }

    /* renamed from: 爫  reason: contains not printable characters */
    public static /* synthetic */ al m3982(r rVar) {
        int i = f2905;
        f2902 = (i + 117) % 128;
        al alVar = rVar.f2911;
        int i2 = i + 113;
        f2902 = i2 % 128;
        if (i2 % 2 == 0) {
            return alVar;
        }
        throw null;
    }

    /* renamed from: טּ  reason: contains not printable characters */
    public static /* synthetic */ Set m3983(r rVar) {
        int i = f2902;
        f2905 = (i + 65) % 128;
        Set<ISAdQualityInitListener> set = rVar.f2908;
        f2905 = (i + 17) % 128;
        return set;
    }

    /* renamed from: ﭖ  reason: contains not printable characters */
    public static /* synthetic */ void m3985(r rVar) {
        int i = f2902 + 95;
        f2905 = i % 128;
        rVar.m4012(i % 2 != 0);
        int i2 = f2905 + 105;
        f2902 = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    /* renamed from: ﭴ  reason: contains not printable characters */
    public static /* synthetic */ je m3986(r rVar) {
        int i = f2905 + 31;
        f2902 = i % 128;
        int i2 = i % 2;
        je jeVar = rVar.f2909;
        if (i2 == 0) {
            return jeVar;
        }
        throw null;
    }

    /* renamed from: ﭸ  reason: contains not printable characters */
    public static /* synthetic */ ISAdQualityAdListener m3987(r rVar) {
        int i = f2902 + 27;
        f2905 = i % 128;
        int i2 = i % 2;
        ISAdQualityAdListener iSAdQualityAdListener = rVar.f2912;
        if (i2 != 0) {
            return iSAdQualityAdListener;
        }
        throw null;
    }

    /* renamed from: ﮉ  reason: contains not printable characters */
    public static /* synthetic */ boolean m3989(r rVar) {
        f2902 = (f2905 + 27) % 128;
        boolean r2 = rVar.m3988();
        int i = f2902 + 105;
        f2905 = i % 128;
        if (i % 2 == 0) {
            int i2 = 32 / 0;
        }
        return r2;
    }

    /* renamed from: ﮌ  reason: contains not printable characters */
    public static /* synthetic */ void m3990(r rVar) {
        f2905 = (f2902 + 19) % 128;
        rVar.m4036(false);
        int i = f2905 + 1;
        f2902 = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    /* renamed from: ﮐ  reason: contains not printable characters */
    public static /* synthetic */ ix m3992(r rVar) {
        int i = f2905 + 25;
        f2902 = i % 128;
        int i2 = i % 2;
        ix ixVar = rVar.f2907;
        if (i2 != 0) {
            int i3 = 15 / 0;
        }
        return ixVar;
    }

    /* renamed from: ﱟ  reason: contains not printable characters */
    public static void m3995() {
        char[] cArr = new char[1582];
        ByteBuffer.wrap("\u0000IµkÛ!\u0003×etB¯ø÷®\u0001dA\u001a{ÏØ;\"ñ\u0018§j\\¾\u0012ôÈ\u001e~^4eé½÷U\u0011\u000b]Á%v±,ðâ\u0002MNc\u0003«¹ÔoM%[Ûu³Fü\u0003²Nh{\u001d¡Ó\r?Yõ)ª¹`Å\u0016PÌIs7§íÁ£QY\u000fhÄ¬zÌ0\u0004æVxQ \u0007½2s0)}Þ¶ÎJ\u0017\u0000 ¶zk²!Ç×\u001bX\u0004íì3yW\u0010Õ(\u001aâ ªöT<#B\u0003Á\u0000IµkÛ!\u0003×etB¯ø÷®\u0001dA\u001a{ÏØ;\"ñ\u0018§j\\¾\u0012ôÈ\u001e~^4eé½÷U\u0011\u000b]Á%v³,óâ\u001e\\Ng\u0003·¹ÙoM%YÛf¸FÍü\u000b²_\u0000IµkÛ!\u0003×etB¯ø÷®\u0001dA\u001a{ÏïÏ;-ñ}§#\\¹\u0012óÈ\u0003~C4mé°òU\u0002\u000bBÁ`vò,òâ\tMNn\u0003¼¹ÄoM%YÛfºFü\f²^h(\u001d°ÓÚ\n?_õ|ª¢`Æ\u0016\u0014Ì\u001de7¹íÈ£\bY\u001e\u000fdÄ¶zÆ0\u0017^¬ëC5\u001b¯¯ÓÎ\u001cH¦\u001aðî:®DAÛ\u001feï¯£ù\u0002\u001fL_¥ j¸·Á\u0015\u000bÕU¢(Qr\u0019¼÷Æ¯\u0010É]oç\u000b1É{õÎZ\u0018=¢¡ì§6CO9×äa¼«ôW>b\u0000Cµ¬kô!@×@!B§øõ®\u0001dA\u001akÏ®ð;\u0000ñL§f\\ð\u0012ÔÈ9~v4`éëU\n\u000bTÁlv¦,æâLjNB\u0003¹o\u001a%SÛs¼Fü\u0000²Nhd\u001d¹Ó\u0000?Nõ)ª³`Î\u0016\u0000ÌIs7÷íÑ£\u0002Y[\u000fyÄøzÌ0\u0016æ\u0011\u0000Cµ¬kô!@×@!B§øõ®\u0001dA\u001akÏ®ð;\u0000ñL§f\\ð\u0012°ÈJ~V4té¡ÕU\u000e\u000bAÁ%v±,þâ\u0002\u001eNr\u0003ó¹Âo\b%\u001aÛi¡FÍü\u0002²\u001bhg\u001d§Ó\n?Qõyª¢`Ú\u0016^\u0000IµkÛ!\u0003×etB¯ø÷®\u0001dA\u001a{ÏØ;\"ñ\u0016§t\\±\u0012îÈJ~V4hé£ûU\n\u000b\\Á|vò,ìâ\u0004LNr\u0003·¹Ïo\u001a%TÛ)\u0000IµkÛ!\u0003×etB¯ø÷®\u0001dA\u001a{ÏØ;\"ñ\u0016§t\\±\u0012îÈJ~Y4aé§ûU\u0019\u000b\u0018Álv¼,öâ\u0018PNg\u0003¿¹Éo\u0017%_ÛcôFüN²Uhg\u001dõÓÌ\n?Yõmªö`×\u0016\u001fÌ\u001dy7¿íÑ£\u0005YZ\u000fdÄ¯zË0\\o\u0003ÚÔ\u0004NI¸/â>-å½ÁK\u000b\u000bu1 ¥êTg7Èi3í}¶§S\u0011][=óð¡:Ud\u0016® \u0019ïC»\u0000 µ«kè!\b×Y!Bøÿ®9d@\u001acÏ£õ;\u001dñO§#\\ \u0012ñÈ\u000b~C4bé¾ìU\u0006\u0000sµ¢kõ!\n×X`\u0000 µºkó!\u0013×\\!B¼øþ®\tdF\u001amÏ¡¦;IC*öÐ(bg)ÎN\u0001Ò»ír'.Y\u0019ÉÆxa²yä\b\u001fÐQkeÀÐ:\u000emD²Ãè¤'8{Ë\u0001Äîª$à~^ÌÆÂõ90wj­¦\u001bÖQ¡\u0000Cµ¬kô!@×@!B­øó®\td[\u001aeÏª¼;\u001cñE§f\\¢\u0012½È\u0003~S4$éü¾U\"\u000bkÁDv¶,Îâ\u0019XNj\u0003º¹Ôo\u0014%\u001aÛTFêüN²Lhi\u001d¦Ó\u001c?Tõ|ª¢`Ç\u0016\u001fÌJd7ùÎ{y¥4ï\u0019C¯f64`ªÔ·\u0001}K3õÛ?i´bÜ<\u0006Ô°Ìú'YQ\u0004ÔÅ²\u000f«¸hâ(,ÞV¤Í(w(¡òëª\u0015ü^m\u001f2Ó|¦¡Ók\u001dYG×ñ;¾da®\u0011ØÅ\u0002Lñù+#\u001cmÂÁ¾\nd´\u001bþü(R²pÉ4sÌ½¼ÒZg¼¹ùóS\u0005U_f¿*ý|\\¶HÈr\u001dûWëé\u001c#Lu0°À©\u001a\u001c¬Fæ0;«Mÿ\u0013Ù@\u00131¤©þù0XJHÑ·kÀ½\u0000\u0000EµkÈ!(×f Bîøî®\u001bdP\u001apÏïÕ;-ñ\u0016§j\\£\u0012½È\u0004~B4hé½°UK\u000bhÁiv·,þâ\u001f\\N&\u0003¾¹Áo\u0006%_Û'§FÔü\u001c²^h(\u001d¡ÓÍO?Lõhª¥`Ð\u0016PÌ\\*7¡íÅ£\u001dYW\u000foÄøzË0\u001dæQ!Q·\u0007Ó½\u001fs,)-Þ¯ÔJ\u0011\u00003¶.k!ì×U6C`øü®àd%\u001a\u0002Ðt;ßñ\u0016§(]x\u0012ªÈÒ~X4\u0016êVU\u0000aµ£kã!\u0013×\\hB øü®EdL\u001amÏº±;\u001eñW§m\\¤\u0000EµkÈ!(×f BîøÂ®\u0007d@\u001a%Ï½ù;IñC§p\\¹\u0012óÈ\r~\u00174pé¹ûUK\u000b\\Á`v´,þâ\u0019UNr\u0003ó¹Õo\u001e%_ÛuôFèü*²\u001b\u0000.µíkÊ!\u000b×Q`B½øþ®HdX\u001acÏ¤ù;IñE§v\\¢\u0012øÈJ~C4kéñîU\n\u000bKÁvvò,þâLLNh\u0003º¹Ño\u0018%_Û'¡FÒü\u000b²Ih(\u001dÓæO?Zõfª¤`\u0016\u0015Ì\\i7¿í£\u0004YM\u000fnÄªz0\u0006æP,Q\u0007õ½2s$)\\Þ¯ÆJ\u0018\u0000(¶zk¢!×&\u0006CDøòòÕG.cÓ%Ä°\u0011\nV\\èèû=\"w|É\u0003ÎUö®|àB:¢ðÆ¨\u001b(ma§ùÆ3©\u0017ÞW\u0010ÀjÜ¼ùñeK\fù01îs¤ RÅ\b÷Ç?}w+¯áÏöJ8\u0000f|aÉ«\u0017æ]A«Oñl>µàÒ)\u0018Y\u0000tµ¿kû!\u0004×QcB¯øø®\u0003d\u001b\u001aiÏ¹²;\rñT§-\\±\u0012óÈ\u000b~[4}é¥÷U\b\u000bKe:Ðë\u000e¼DC²\u0011è)'ª¡ËD\u0001\u001f9ªãà¡^\rKÂ+9÷wµ­O\u001b\u0007Q9ñú´0Qä©QF\u001eÅª3ªiË¦W\u001c\u0014Jöÿþ+Ka\u0002ßæ\u0015®C¸[ö\u001b, ©Ð\rH{\u0000±¡ï¿%\\È\u0010\u0006¦|þªÌçp]\u0019ÆÁ´?¼tK¢*\u0018èV¸ùF7hmÖÛ\u0011¨N\u001c>òû(¤fÀÓN\t&Gî½ ë ]8Ôö\u0002û\u0000Mµ¸ké!\u0013×\u0014rB«øï®Hd\\\u001alÏ»ù;\u001bñX§b\\¼\u0012½È\u001e~R4wé¥¾U\u0006\u000bWÁav·,¿â\u000e\\N`\u0003¼¹Òo\b%\u001aÛnºFÈü\u001a²Rhi\u001d¹ÓË\u0015?Uõgª±`\u0000aµ£kþ!\u0015×[hBªøµ®\u0001d[\u001avÏªò;\u001dñ\u0018§b\\³\u0012éÈ\u0003~X4jéÿÜU*\u000blÁQv,Íâ5fNE\u0003¹áo#%}ÛB\u0000Fµ¬kó!\u000b×QeBîøï®\u0007d\u0015\u001apÏªû;\u0000ñE§w\\µ\u0012ïÈJ~U4eé¥êU\u000e\u000bJÁ|vò,íâ\tZNc\u0003º¹Öo\b%H\u0000Cµ¬kô!@×@!B½øþ®\u001cd\u0015\u001acÏ«¼;\u0005ñ_§p\\¤\u0012øÈ\u0004~R4véñ³UK\u000bqÁVv,ûâ=LNg\u0003¿¹Éo\u0019%CÛ'Fåü%²\u001bh\u001d´ÓÑO?Oõaª£`×\u0016\u0014ÌR}7¹í\u0000Cµ¬kô!@×@!B½øþ®\u0006dQ\u001a\"Ï¬é;\u001añB§l\\½\u0012½È\u0007~R4`é¸ÿU\u001f\u000bQÁjv¼,¿â\u001e\\Np\u0003¶¹Îo\u0018%_Û'ùFü'²hhI\u001d±Óó\u001a?]õeª¿`×\u0016\tÌ\u001dY7íï£QYI\u000fjÄ«z0\u0001æWyQ­\u0007Â½\u001cs7)cÞôñ:\u001eäF®òXò\u0002Í\u000fwL!´ëã@\u001e\n[´¨~ð(ÞÓ\u000f\u000fGµñà»Òf\n\u0010MÚ­ãNØù\u000e£\rm¬\u0017îÁÂ\u00046|àªªíT\u001fKÉ3s=Úçû\u0003\\A\u0006¨°ïz×%\rïe»C¯\rë¸!b],ãÖåÊKJõy¿¯iù\u0013Þ\u0002z2¨ü¦ÖQ\t\u001byÅ¯9Ùä\r®4\u0000Cµ¬kô!@×@!B½øþ®\u001cd\u0015\u001aqÏªû;\u0004ñS§m\\¤\u0012½ÈG~\u00174MéßU\u000f\u000biÁpv³,óâ\u0005MN\u0003ó¹óo)%qÛ'£FÀü\u001d²\u001bh{\u001d½Ó×\u001b?Xõfª¡`Í\u0016^\u0000Cµ¬kô!@×@!B½øþ®\u001cd\u0015\u001aaÏ ò;\u000fñ_§d\\ð\u0012°ÈJ~~4WéúU:\u000bMÁdv¾,öâ\u0018@N&\u0003¹äo&%\u001aÛpµFÒüN²Hh`\u001d ÓÖ\u000b?Sõ~ª¸`\u0000Cµ¬kô!@×@!B½øþ®\u001cd\u0015\u001aaÏ ò;\u000fñ_§d\\ð\u0012°ÈJ~~4WéúU:\u000bMÁdv¾,öâ\u0018@N&\u0003¹äo&%\u001aÛn§Fü\u000f²Whz\u001d°ÓÃ\u000b?Eõ)ª¿`Í\u0016\u0019ÌIc7¶íÈ£\u0018YD\u000fnÄ¼z\u0000iµªkô!\b×FdBøë®\u001adP\u001a]Ï¦ò;\u0000ñB§\\\\³\u0012òÈ\u0004~Q4mé¶".getBytes("ISO-8859-1")).asCharBuffer().get(cArr, 0, 1582);
        f2903 = cArr;
        f2904 = 7159271710447023565L;
    }

    /* renamed from: ﱡ  reason: contains not printable characters */
    public static /* synthetic */ Context m3996(r rVar) {
        int i = (f2905 + Sdk$SDKError.Reason.TPAT_ERROR_VALUE) % 128;
        f2902 = i;
        Context context = rVar.f2920;
        int i2 = i + 25;
        f2905 = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 1 / 0;
        }
        return context;
    }

    /* renamed from: ﺙ  reason: contains not printable characters */
    public static /* synthetic */ ai m3998(r rVar) {
        int i = (f2905 + 9) % 128;
        f2902 = i;
        ai aiVar = rVar.f2915;
        f2905 = (i + 59) % 128;
        return aiVar;
    }

    /* renamed from: ﻏ  reason: contains not printable characters */
    public static /* synthetic */ void m4000(r rVar) {
        f2905 = (f2902 + 83) % 128;
        rVar.m3984();
        int i = f2905 + 99;
        f2902 = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public static /* synthetic */ ao m4001(r rVar) {
        f2902 = (f2905 + 93) % 128;
        ao r2 = rVar.m3997();
        int i = f2902 + 75;
        f2905 = i % 128;
        if (i % 2 != 0) {
            return r2;
        }
        throw null;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public static /* synthetic */ ai m4007(r rVar, ai aiVar) {
        int i = (f2905 + 73) % 128;
        f2902 = i;
        rVar.f2915 = aiVar;
        f2905 = (i + 85) % 128;
        return aiVar;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public static /* synthetic */ ak m4015(r rVar, ak akVar) {
        int i = f2905 + 79;
        f2902 = i % 128;
        int i2 = i % 2;
        rVar.f2910 = akVar;
        if (i2 == 0) {
            return akVar;
        }
        throw null;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public static /* synthetic */ al m4026(r rVar, al alVar) {
        int i = (f2902 + 61) % 128;
        f2905 = i;
        rVar.f2911 = alVar;
        f2902 = (i + 1) % 128;
        return alVar;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public static /* synthetic */ Context m4032(r rVar, Context context) {
        int i = (f2905 + 95) % 128;
        f2902 = i;
        rVar.f2920 = context;
        f2905 = (i + 75) % 128;
        return context;
    }

    public void changeUserId(String str) {
        try {
            if (m4006(str)) {
                boolean z = !str.equals(m3997().m514());
                boolean r7 = ji.m3669().m3673();
                if (z) {
                    int i = f2902;
                    f2905 = (i + 93) % 128;
                    if (r7) {
                        int i2 = i + 101;
                        f2905 = i2 % 128;
                        if (i2 % 2 != 0) {
                            this.f2915.m433();
                        } else {
                            this.f2915.m433();
                            throw null;
                        }
                    }
                }
                m4003(this.f2920, str, z, true, r7);
            }
        } catch (Exception e) {
            kb.m3858(m4019((char) (TextUtils.getOffsetAfter("", 0) + 22597), (ViewConfiguration.getJumpTapTimeout() >> 16) + 74, View.MeasureSpec.getMode(0) + 12).intern(), C5436HISPj7KHQ7.cWbN6pumKk(new StringBuilder(), m4019((char) ((SystemClock.currentThreadTimeMillis() > -1 ? 1 : (SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1)) + 25988), 527 - TextUtils.lastIndexOf("", '0'), 21 - TextUtils.indexOf("", "")), str), e, true, false, true);
        }
    }

    public void initialize(Context context, String str) {
        f2902 = (f2905 + 29) % 128;
        initialize(context, str, (ISAdQualityConfig) null);
        int i = f2902 + 47;
        f2905 = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0078, code lost:
        com.ironsource.adqualitysdk.sdk.i.n.m3954(m4019((char) ((android.view.KeyEvent.getMaxKeyCode() >> 16) + 22597), 74 - (android.view.ViewConfiguration.getJumpTapTimeout() >> 16), 11 - android.text.TextUtils.lastIndexOf("", '0')).intern(), m4019((char) (-1 - ((byte) android.view.KeyEvent.getModifierMetaStateMask())), (android.view.ViewConfiguration.getKeyRepeatDelay() >> 16) + 1265, android.view.View.MeasureSpec.makeMeasureSpec(0, 0) + 67).intern());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x00bc, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0014, code lost:
        if (m4039() != false) goto L_0x0078;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x001d, code lost:
        if ((!m4039()) != false) goto L_0x001f;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void sendCustomMediationRevenue(com.ironsource.adqualitysdk.sdk.ISAdQualityCustomMediationRevenue r5) {
        /*
            r4 = this;
            int r0 = f2905
            int r0 = r0 + 5
            int r1 = r0 % 128
            f2902 = r1
            int r0 = r0 % 2
            r1 = 0
            if (r0 == 0) goto L_0x0017
            boolean r0 = r4.m4039()
            r2 = 18
            int r2 = r2 / r1
            if (r0 == 0) goto L_0x001f
            goto L_0x0078
        L_0x0017:
            boolean r0 = r4.m4039()
            r0 = r0 ^ 1
            if (r0 == 0) goto L_0x0078
        L_0x001f:
            boolean r0 = r4.m3988()
            if (r0 == 0) goto L_0x0033
            com.ironsource.adqualitysdk.sdk.i.ak r0 = r4.f2910
            r0.m488((com.ironsource.adqualitysdk.sdk.ISAdQualityCustomMediationRevenue) r5)
            int r5 = f2902
            int r5 = r5 + 67
            int r5 = r5 % 128
            f2905 = r5
            return
        L_0x0033:
            float r5 = android.media.AudioTrack.getMaxVolume()
            r0 = 0
            int r5 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            int r5 = 22598 - r5
            char r5 = (char) r5
            r2 = 0
            int r2 = android.widget.ExpandableListView.getPackedPositionGroup(r2)
            int r2 = 74 - r2
            int r3 = android.view.ViewConfiguration.getScrollDefaultDelay()
            int r3 = r3 >> 16
            int r3 = 12 - r3
            java.lang.String r5 = m4019((char) r5, (int) r2, (int) r3)
            java.lang.String r5 = r5.intern()
            r2 = 36786(0x8fb2, float:5.1548E-41)
            int r3 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r1)
            int r2 = r2 - r3
            char r2 = (char) r2
            int r3 = android.view.KeyEvent.getDeadChar(r1, r1)
            int r3 = 1332 - r3
            float r1 = android.util.TypedValue.complexToFloat(r1)
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            int r0 = 73 - r0
            java.lang.String r0 = m4019((char) r2, (int) r3, (int) r0)
            java.lang.String r0 = r0.intern()
            com.ironsource.adqualitysdk.sdk.i.n.m3954(r5, r0)
            return
        L_0x0078:
            int r5 = android.view.KeyEvent.getMaxKeyCode()
            int r5 = r5 >> 16
            int r5 = r5 + 22597
            char r5 = (char) r5
            int r0 = android.view.ViewConfiguration.getJumpTapTimeout()
            int r0 = r0 >> 16
            int r0 = 74 - r0
            java.lang.String r2 = ""
            r3 = 48
            int r2 = android.text.TextUtils.lastIndexOf(r2, r3)
            int r2 = 11 - r2
            java.lang.String r5 = m4019((char) r5, (int) r0, (int) r2)
            java.lang.String r5 = r5.intern()
            int r0 = android.view.KeyEvent.getModifierMetaStateMask()
            byte r0 = (byte) r0
            int r0 = -1 - r0
            char r0 = (char) r0
            int r2 = android.view.ViewConfiguration.getKeyRepeatDelay()
            int r2 = r2 >> 16
            int r2 = r2 + 1265
            int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r1)
            int r1 = r1 + 67
            java.lang.String r0 = m4019((char) r0, (int) r2, (int) r1)
            java.lang.String r0 = r0.intern()
            com.ironsource.adqualitysdk.sdk.i.n.m3954(r5, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.r.sendCustomMediationRevenue(com.ironsource.adqualitysdk.sdk.ISAdQualityCustomMediationRevenue):void");
    }

    public void setAdListener(ISAdQualityAdListener iSAdQualityAdListener) {
        if (!(!m4039())) {
            f2902 = (f2905 + 19) % 128;
            n.m3954(m4019((char) (Color.argb(0, 0, 0, 0) + 22597), 73 - ImageFormat.getBitsPerPixel(0), 11 - TextUtils.lastIndexOf("", '0', 0, 0)).intern(), m4019((char) (ViewConfiguration.getDoubleTapTimeout() >> 16), (ViewConfiguration.getPressedStateDuration() >> 16) + 1212, 53 - View.getDefaultSize(0, 0)).intern());
            int i = f2905 + 69;
            f2902 = i % 128;
            if (i % 2 != 0) {
                throw null;
            }
            return;
        }
        this.f2912 = iSAdQualityAdListener;
        f2902 = (f2905 + 37) % 128;
    }

    public void setConfig(ISAdQualityConfig iSAdQualityConfig) {
        if (m4039()) {
            f2902 = (f2905 + 45) % 128;
            n.m3954(m4019((char) (22597 - KeyEvent.getDeadChar(0, 0)), TextUtils.indexOf("", '0', 0, 0) + 75, 13 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))).intern(), m4019((char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), 1454 - Color.green(0), 48 - (Process.myPid() >> 22)).intern());
        } else if (m3991()) {
            f2905 = (f2902 + 119) % 128;
            n.m3954(m4019((char) (22597 - View.resolveSize(0, 0)), KeyEvent.keyCodeFromString("") + 74, Drawable.resolveOpacity(0, 0) + 12).intern(), m4019((char) View.resolveSizeAndState(0, 0, 0), View.MeasureSpec.getMode(0) + 1502, (ViewConfiguration.getFadingEdgeLength() >> 16) + 58).intern());
        } else {
            this.f2924 = iSAdQualityConfig;
        }
    }

    public void setSegment(final ISAdQualitySegment iSAdQualitySegment) {
        if (!m4039()) {
            s.m4074(new it() {

                /* renamed from: ﱡ  reason: contains not printable characters */
                private static int f2980 = 1;

                /* renamed from: ﻐ  reason: contains not printable characters */
                private static int f2981 = 0;

                /* renamed from: ﻛ  reason: contains not printable characters */
                private static char[] f2982 = {'A', 'd', 'Q', 'u', 'a', 'l', 'i', 't', 'y', 'S', 'D', 'K', 'C', 'n', '\'', ' ', 's', 'e', 'g', 'm', '-', 'I', 'o', 'z', '.'};

                /* renamed from: ﾒ  reason: contains not printable characters */
                private static char f2983 = '\u0005';

                /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.String} */
                /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v3, resolved type: char[]} */
                /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v4, resolved type: java.lang.String} */
                /* JADX WARNING: Failed to insert additional move for type inference */
                /* JADX WARNING: Multi-variable type inference failed */
                /* renamed from: ｋ  reason: contains not printable characters */
                /* Code decompiled incorrectly, please refer to instructions dump. */
                private static java.lang.String m4060(byte r8, java.lang.String r9, int r10) {
                    /*
                        if (r9 == 0) goto L_0x0006
                        char[] r9 = r9.toCharArray()
                    L_0x0006:
                        char[] r9 = (char[]) r9
                        java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.i.f2365
                        monitor-enter(r0)
                        char[] r1 = f2982     // Catch:{ all -> 0x001e }
                        char r2 = f2983     // Catch:{ all -> 0x001e }
                        char[] r3 = new char[r10]     // Catch:{ all -> 0x001e }
                        int r4 = r10 % 2
                        if (r4 == 0) goto L_0x0021
                        int r10 = r10 + -1
                        char r4 = r9[r10]     // Catch:{ all -> 0x001e }
                        int r4 = r4 - r8
                        char r4 = (char) r4     // Catch:{ all -> 0x001e }
                        r3[r10] = r4     // Catch:{ all -> 0x001e }
                        goto L_0x0021
                    L_0x001e:
                        r8 = move-exception
                        goto L_0x00e8
                    L_0x0021:
                        r4 = 1
                        if (r10 <= r4) goto L_0x00e1
                        r5 = 0
                        com.ironsource.adqualitysdk.sdk.i.i.f2370 = r5     // Catch:{ all -> 0x001e }
                    L_0x0027:
                        int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
                        if (r5 >= r10) goto L_0x00e1
                        char r5 = r9[r5]     // Catch:{ all -> 0x001e }
                        com.ironsource.adqualitysdk.sdk.i.i.f2369 = r5     // Catch:{ all -> 0x001e }
                        int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
                        int r5 = r5 + r4
                        char r5 = r9[r5]     // Catch:{ all -> 0x001e }
                        com.ironsource.adqualitysdk.sdk.i.i.f2367 = r5     // Catch:{ all -> 0x001e }
                        char r5 = com.ironsource.adqualitysdk.sdk.i.i.f2369     // Catch:{ all -> 0x001e }
                        char r6 = com.ironsource.adqualitysdk.sdk.i.i.f2367     // Catch:{ all -> 0x001e }
                        if (r5 != r6) goto L_0x004f
                        int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
                        char r6 = com.ironsource.adqualitysdk.sdk.i.i.f2369     // Catch:{ all -> 0x001e }
                        int r6 = r6 - r8
                        char r6 = (char) r6     // Catch:{ all -> 0x001e }
                        r3[r5] = r6     // Catch:{ all -> 0x001e }
                        int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
                        int r5 = r5 + r4
                        char r6 = com.ironsource.adqualitysdk.sdk.i.i.f2367     // Catch:{ all -> 0x001e }
                        int r6 = r6 - r8
                        char r6 = (char) r6     // Catch:{ all -> 0x001e }
                        r3[r5] = r6     // Catch:{ all -> 0x001e }
                        goto L_0x00d9
                    L_0x004f:
                        char r5 = com.ironsource.adqualitysdk.sdk.i.i.f2369     // Catch:{ all -> 0x001e }
                        int r5 = r5 / r2
                        com.ironsource.adqualitysdk.sdk.i.i.f2368 = r5     // Catch:{ all -> 0x001e }
                        char r5 = com.ironsource.adqualitysdk.sdk.i.i.f2369     // Catch:{ all -> 0x001e }
                        int r5 = r5 % r2
                        com.ironsource.adqualitysdk.sdk.i.i.f2364 = r5     // Catch:{ all -> 0x001e }
                        char r5 = com.ironsource.adqualitysdk.sdk.i.i.f2367     // Catch:{ all -> 0x001e }
                        int r5 = r5 / r2
                        com.ironsource.adqualitysdk.sdk.i.i.f2366 = r5     // Catch:{ all -> 0x001e }
                        char r5 = com.ironsource.adqualitysdk.sdk.i.i.f2367     // Catch:{ all -> 0x001e }
                        int r5 = r5 % r2
                        com.ironsource.adqualitysdk.sdk.i.i.f2363 = r5     // Catch:{ all -> 0x001e }
                        int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2364     // Catch:{ all -> 0x001e }
                        int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2363     // Catch:{ all -> 0x001e }
                        if (r5 != r6) goto L_0x0092
                        int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2368     // Catch:{ all -> 0x001e }
                        int r5 = oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7.Wja3o2vx62(r5, r2, r4, r2)     // Catch:{ all -> 0x001e }
                        com.ironsource.adqualitysdk.sdk.i.i.f2368 = r5     // Catch:{ all -> 0x001e }
                        int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2366     // Catch:{ all -> 0x001e }
                        int r5 = oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7.Wja3o2vx62(r5, r2, r4, r2)     // Catch:{ all -> 0x001e }
                        com.ironsource.adqualitysdk.sdk.i.i.f2366 = r5     // Catch:{ all -> 0x001e }
                        int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2368     // Catch:{ all -> 0x001e }
                        int r5 = r5 * r2
                        int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2364     // Catch:{ all -> 0x001e }
                        int r5 = r5 + r6
                        int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2366     // Catch:{ all -> 0x001e }
                        int r6 = r6 * r2
                        int r7 = com.ironsource.adqualitysdk.sdk.i.i.f2363     // Catch:{ all -> 0x001e }
                        int r6 = r6 + r7
                        int r7 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
                        char r5 = r1[r5]     // Catch:{ all -> 0x001e }
                        r3[r7] = r5     // Catch:{ all -> 0x001e }
                        int r7 = r7 + 1
                        char r5 = r1[r6]     // Catch:{ all -> 0x001e }
                        r3[r7] = r5     // Catch:{ all -> 0x001e }
                        goto L_0x00d9
                    L_0x0092:
                        int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2368     // Catch:{ all -> 0x001e }
                        int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2366     // Catch:{ all -> 0x001e }
                        if (r5 != r6) goto L_0x00c1
                        int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2364     // Catch:{ all -> 0x001e }
                        int r5 = oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7.Wja3o2vx62(r5, r2, r4, r2)     // Catch:{ all -> 0x001e }
                        com.ironsource.adqualitysdk.sdk.i.i.f2364 = r5     // Catch:{ all -> 0x001e }
                        int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2363     // Catch:{ all -> 0x001e }
                        int r5 = oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7.Wja3o2vx62(r5, r2, r4, r2)     // Catch:{ all -> 0x001e }
                        com.ironsource.adqualitysdk.sdk.i.i.f2363 = r5     // Catch:{ all -> 0x001e }
                        int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2368     // Catch:{ all -> 0x001e }
                        int r5 = r5 * r2
                        int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2364     // Catch:{ all -> 0x001e }
                        int r5 = r5 + r6
                        int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2366     // Catch:{ all -> 0x001e }
                        int r6 = r6 * r2
                        int r7 = com.ironsource.adqualitysdk.sdk.i.i.f2363     // Catch:{ all -> 0x001e }
                        int r6 = r6 + r7
                        int r7 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
                        char r5 = r1[r5]     // Catch:{ all -> 0x001e }
                        r3[r7] = r5     // Catch:{ all -> 0x001e }
                        int r7 = r7 + 1
                        char r5 = r1[r6]     // Catch:{ all -> 0x001e }
                        r3[r7] = r5     // Catch:{ all -> 0x001e }
                        goto L_0x00d9
                    L_0x00c1:
                        int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2368     // Catch:{ all -> 0x001e }
                        int r5 = r5 * r2
                        int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2363     // Catch:{ all -> 0x001e }
                        int r5 = r5 + r6
                        int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2366     // Catch:{ all -> 0x001e }
                        int r6 = r6 * r2
                        int r7 = com.ironsource.adqualitysdk.sdk.i.i.f2364     // Catch:{ all -> 0x001e }
                        int r6 = r6 + r7
                        int r7 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
                        char r5 = r1[r5]     // Catch:{ all -> 0x001e }
                        r3[r7] = r5     // Catch:{ all -> 0x001e }
                        int r7 = r7 + 1
                        char r5 = r1[r6]     // Catch:{ all -> 0x001e }
                        r3[r7] = r5     // Catch:{ all -> 0x001e }
                    L_0x00d9:
                        int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
                        int r5 = r5 + 2
                        com.ironsource.adqualitysdk.sdk.i.i.f2370 = r5     // Catch:{ all -> 0x001e }
                        goto L_0x0027
                    L_0x00e1:
                        java.lang.String r8 = new java.lang.String     // Catch:{ all -> 0x001e }
                        r8.<init>(r3)     // Catch:{ all -> 0x001e }
                        monitor-exit(r0)     // Catch:{ all -> 0x001e }
                        return r8
                    L_0x00e8:
                        monitor-exit(r0)
                        throw r8
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.r.AnonymousClass4.m4060(byte, java.lang.String, int):java.lang.String");
                }

                /* renamed from: ﾒ  reason: contains not printable characters */
                public final void m4061() {
                    f2980 = (f2981 + 57) % 128;
                    if (!r.m3989(r.this)) {
                        n.m3954(m4060((byte) (TextUtils.indexOf("", '0') + 116), "\u0001\u0002\u0003\u0004\u0000\t\u0007\b\t\u0005\u000b\f", 12 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24)).intern(), m4060((byte) (Color.rgb(0, 0, 0) + 16777256), "\u000e\u0002\u000e\n\u0005\u0011\u0011\u0012\u0005\u0011\u0011\u0012\u0013\u000f\u0012\f\u0005\u0011\u0000\u0014\u0018\u0006\u0001\u0002\u0003\u0004\u0000\t\u0007\b\u0005\u0012\u0005\u000e\n\u0010\u000b\u0015\u0012\n\u0002\f\u0010\u0005\u000b\b\b\u0007\u0000\t\b\u0015\u0010\u0002V", (ViewConfiguration.getWindowTouchSlop() >> 8) + 55).intern());
                        int i = f2980 + 63;
                        f2981 = i % 128;
                        if (i % 2 != 0) {
                            throw null;
                        }
                    } else if (r.m3982(r.this) != null) {
                        r.m3982(r.this).m495(iSAdQualitySegment);
                    }
                }
            });
            f2902 = (f2905 + 55) % 128;
            return;
        }
        f2902 = (f2905 + 97) % 128;
        n.m3954(m4019((char) (22597 - (ViewConfiguration.getMinimumFlingVelocity() >> 16)), (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 74, TextUtils.indexOf("", '0', 0, 0) + 13).intern(), m4019((char) (ViewConfiguration.getMaximumFlingVelocity() >> 16), 1406 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), 49 - (ViewConfiguration.getMaximumFlingVelocity() >> 16)).intern());
        int i = f2905 + 5;
        f2902 = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    @Deprecated
    public void setUserConsent(boolean z) {
        int i = f2902 + 83;
        f2905 = i % 128;
        if (i % 2 != 0) {
            m3997().m521(z);
            f2902 = (f2905 + 97) % 128;
            return;
        }
        m3997().m521(z);
        throw null;
    }

    public synchronized void shutdown() {
        f2905 = (f2902 + 115) % 128;
        m4005(false);
        int i = f2905 + 105;
        f2902 = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    /* renamed from: ﭖ  reason: contains not printable characters */
    private void m3984() {
        s.m4070(new it() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final void m4062() {
                for (ISAdQualityInitListener iSAdQualityInitListener : r.m3983(r.this)) {
                    if (iSAdQualityInitListener != null) {
                        iSAdQualityInitListener.adQualitySdkInitSuccess();
                    }
                }
                r.m3983(r.this).clear();
            }
        });
        int i = f2902 + 119;
        f2905 = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    /* renamed from: ﮉ  reason: contains not printable characters */
    private synchronized boolean m3988() {
        boolean z;
        int i = f2902;
        int i2 = i + 43;
        f2905 = i2 % 128;
        if (i2 % 2 != 0) {
            z = this.f2922;
            int i3 = i + 87;
            f2905 = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
        } else {
            throw null;
        }
        return z;
    }

    /* renamed from: ﮌ  reason: contains not printable characters */
    private synchronized boolean m3991() {
        int i = f2902;
        boolean z = this.f2923;
        int i2 = i + 43;
        f2905 = i2 % 128;
        if (i2 % 2 != 0) {
            return z;
        }
        int i3 = 24 / 0;
        return z;
    }

    /* renamed from: ﮐ  reason: contains not printable characters */
    private synchronized boolean m3993() {
        boolean z;
        try {
            int i = f2902 + 19;
            f2905 = i % 128;
            if (i % 2 == 0) {
                z = this.f2919;
                int i2 = 53 / 0;
            } else {
                z = this.f2919;
            }
        } catch (Throwable th) {
            throw th;
        }
        return z;
    }

    /* renamed from: ﱟ  reason: contains not printable characters */
    public static /* synthetic */ ax m3994(r rVar) {
        int i = f2905 + 39;
        f2902 = i % 128;
        int i2 = i % 2;
        ax axVar = rVar.f2913;
        if (i2 != 0) {
            int i3 = 51 / 0;
        }
        return axVar;
    }

    /* renamed from: ﱡ  reason: contains not printable characters */
    private synchronized ao m3997() {
        ao aoVar;
        int i = (f2902 + 37) % 128;
        f2905 = i;
        aoVar = this.f2925;
        f2902 = (i + 81) % 128;
        return aoVar;
    }

    /* renamed from: ﻏ  reason: contains not printable characters */
    private JSONObject m3999() {
        int i = f2905 + 21;
        f2902 = i % 128;
        if (i % 2 == 0) {
            Map<String, String> r0 = m3997().m508();
            if (r0 != null && r0.containsKey(m4019((char) (TextUtils.getOffsetBefore("", 0) + 34200), View.MeasureSpec.makeMeasureSpec(0, 0) + 960, 13 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24)).intern())) {
                try {
                    return new JSONObject(r0.get(m4019((char) (34200 - ((Process.getThreadPriority(0) + 20) >> 6)), 960 - (KeyEvent.getMaxKeyCode() >> 16), (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 13).intern()));
                } catch (JSONException unused) {
                }
            }
            int i2 = f2902 + Sdk$SDKError.Reason.TPAT_ERROR_VALUE;
            f2905 = i2 % 128;
            if (i2 % 2 != 0) {
                return null;
            }
            throw null;
        }
        m3997().m508();
        throw null;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public static /* synthetic */ void m4004(r rVar, Context context, String str) {
        f2905 = (f2902 + 39) % 128;
        rVar.m4003(context, str, true, false, true);
        int i = f2902 + 35;
        f2905 = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public static /* synthetic */ void m4010(r rVar, Context context) {
        f2902 = (f2905 + Sdk$SDKError.Reason.TPAT_ERROR_VALUE) % 128;
        rVar.m4002(context);
        int i = f2902 + 87;
        f2905 = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public static /* synthetic */ ax m4016(r rVar, ax axVar) {
        int i = f2905;
        int i2 = i + 27;
        f2902 = i2 % 128;
        int i3 = i2 % 2;
        rVar.f2913 = axVar;
        if (i3 != 0) {
            int i4 = 45 / 0;
        }
        int i5 = i + Sdk$SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE;
        f2902 = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 13 / 0;
        }
        return axVar;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public static /* synthetic */ iw m4027(r rVar) {
        int i = f2902;
        f2905 = (i + 105) % 128;
        iw iwVar = rVar.f2916;
        int i2 = i + 49;
        f2905 = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 50 / 0;
        }
        return iwVar;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public static /* synthetic */ aj m4033(r rVar) {
        int i = f2905 + Sdk$SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE;
        f2902 = i % 128;
        int i2 = i % 2;
        aj ajVar = rVar.f2914;
        if (i2 != 0) {
            int i3 = 98 / 0;
        }
        return ajVar;
    }

    public void initialize(Context context, String str, ISAdQualityConfig iSAdQualityConfig) {
        if (context instanceof Application) {
            int i = f2905 + 103;
            f2902 = i % 128;
            if (i % 2 == 0) {
                m4009((Application) context, str, iSAdQualityConfig);
            } else {
                m4009((Application) context, str, iSAdQualityConfig);
                throw null;
            }
        } else if (context != null && !(!(context.getApplicationContext() instanceof Application))) {
            m4009((Application) context.getApplicationContext(), str, iSAdQualityConfig);
        } else if (context instanceof Activity) {
            m4020((Activity) context, str, iSAdQualityConfig);
            int i2 = f2905 + 25;
            f2902 = i2 % 128;
            if (i2 % 2 != 0) {
                throw null;
            }
        } else {
            String intern = m4019((char) (Process.myPid() >> 22), (SystemClock.uptimeMillis() > 0 ? 1 : (SystemClock.uptimeMillis() == 0 ? 0 : -1)) - 1, 74 - (ViewConfiguration.getScrollBarSize() >> 8)).intern();
            n.m3954(m4019((char) (22597 - View.resolveSizeAndState(0, 0, 0)), TextUtils.getOffsetBefore("", 0) + 74, 12 - (ViewConfiguration.getPressedStateDuration() >> 16)).intern(), intern);
            m4011(iSAdQualityConfig.getAdQualityInitListeners(), ISAdQualityInitError.EXCEPTION_ON_INIT, intern);
            int i3 = f2902 + 103;
            f2905 = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
        }
    }

    /* renamed from: ﺙ  reason: contains not printable characters */
    public final synchronized ax m4037() {
        ax axVar;
        try {
            int i = f2902 + 117;
            f2905 = i % 128;
            if (i % 2 == 0) {
                axVar = this.f2913;
                int i2 = 46 / 0;
            } else {
                axVar = this.f2913;
            }
        } catch (Throwable th) {
            throw th;
        }
        return axVar;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    private synchronized void m4005(boolean z) {
        f2905 = (f2902 + 97) % 128;
        try {
            if (!(!m4039())) {
                n.m3954(m4019((char) (22597 - View.MeasureSpec.getMode(0)), (SystemClock.currentThreadTimeMillis() > -1 ? 1 : (SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1)) + 73, TextUtils.indexOf("", '0', 0, 0) + 13).intern(), m4019((char) Color.blue(0), TextUtils.getTrimmedLength("") + 342, TextUtils.indexOf("", '0', 0) + 37).intern());
            } else if (!m3988()) {
                f2902 = (f2905 + 91) % 128;
                n.m3954(m4019((char) (22597 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1))), 74 - View.MeasureSpec.getMode(0), TextUtils.indexOf("", '0', 0) + 13).intern(), m4019((char) (MotionEvent.axisFromString("") + 1), TextUtils.indexOf("", "", 0, 0) + 378, 60 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0 ? 0 : -1))).intern());
                f2902 = (f2905 + 27) % 128;
            } else {
                String intern = m4019((char) (View.combineMeasuredStates(0, 0) + 28490), (ViewConfiguration.getGlobalActionKeyTimeout() > 0 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0 ? 0 : -1)) + 436, TextUtils.getTrimmedLength("") + 28).intern();
                if (z) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(intern);
                    sb.append(m4019((char) Color.red(0), 464 - ExpandableListView.getPackedPositionChild(0), KeyEvent.normalizeMetaState(0) + 24).intern());
                    intern = sb.toString();
                }
                String r10 = as.m541().m571(m4019((char) (1 - (ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1))), 489 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), 6 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24)).intern());
                if (!TextUtils.isEmpty(r10)) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(intern);
                    sb2.append(m4019((char) (1 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))), TextUtils.indexOf("", '0', 0, 0) + 496, 14 - TextUtils.indexOf("", "", 0)).intern());
                    sb2.append(r10);
                    intern = sb2.toString();
                }
                n.m3970(m4019((char) (22597 - KeyEvent.keyCodeFromString("")), 73 - ImageFormat.getBitsPerPixel(0), (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 12).intern(), intern);
                m4034(ISAdQualityInitError.AD_QUALITY_SDK_WAS_SHUTDOWN, intern);
                this.f2921 = true;
                as.m541().m550();
                ih.m3430(this.f2920).m3438();
                this.f2913.m748();
                this.f2916.m3492();
                this.f2915.m429();
                hr.m3250();
            }
        } catch (Exception e) {
            kb.m3858(m4019((char) ((ViewConfiguration.getScrollBarSize() >> 8) + 22597), 74 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), 12 - ((Process.getThreadPriority(0) + 20) >> 6)).intern(), m4019((char) (17262 - ((byte) KeyEvent.getModifierMetaStateMask())), (ViewConfiguration.getTapTimeout() >> 16) + IronSourceError.ERROR_CODE_NO_ADS_TO_SHOW, Color.green(0) + 19).intern(), e, true, false, true);
        }
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public static /* synthetic */ boolean m4014(r rVar) {
        f2902 = (f2905 + 99) % 128;
        boolean r2 = rVar.m3993();
        int i = f2905 + 1;
        f2902 = i % 128;
        if (i % 2 == 0) {
            return r2;
        }
        throw null;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public static /* synthetic */ iw m4017(r rVar, iw iwVar) {
        int i = f2902 + 21;
        f2905 = i % 128;
        int i2 = i % 2;
        rVar.f2916 = iwVar;
        if (i2 != 0) {
            return iwVar;
        }
        throw null;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public static /* synthetic */ je m4028(r rVar, je jeVar) {
        int i = f2902 + 119;
        f2905 = i % 128;
        int i2 = i % 2;
        rVar.f2909 = jeVar;
        if (i2 == 0) {
            int i3 = 96 / 0;
        }
        return jeVar;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public static /* synthetic */ void m4035(r rVar, ISAdQualityLogLevel iSAdQualityLogLevel) {
        int i = f2905 + Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE;
        f2902 = i % 128;
        int i2 = i % 2;
        rVar.m4029(iSAdQualityLogLevel);
        if (i2 != 0) {
            throw null;
        }
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public static r m4008() {
        synchronized (r.class) {
            try {
                if (f2906 == null) {
                    f2906 = new r();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f2906;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public static /* synthetic */ ix m4018(r rVar, ix ixVar) {
        int i = f2905 + 39;
        f2902 = i % 128;
        int i2 = i % 2;
        rVar.f2907 = ixVar;
        if (i2 != 0) {
            int i3 = 13 / 0;
        }
        return ixVar;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public static /* synthetic */ void m4030(r rVar, ISAdQualityInitError iSAdQualityInitError, String str) {
        int i = f2905 + 103;
        f2902 = i % 128;
        int i2 = i % 2;
        rVar.m4034(iSAdQualityInitError, str);
        if (i2 != 0) {
            int i3 = 33 / 0;
        }
        f2902 = (f2905 + 7) % 128;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public final synchronized boolean m4041() {
        boolean z;
        try {
            int i = f2905 + 37;
            int i2 = i % 128;
            f2902 = i2;
            if (i % 2 != 0) {
                z = this.f2918;
                int i3 = 81 / 0;
            } else {
                z = this.f2918;
            }
            f2905 = (i2 + 45) % 128;
        } catch (Throwable th) {
            throw th;
        }
        return z;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public static /* synthetic */ void m4023(r rVar) {
        int i = f2905 + 41;
        f2902 = i % 128;
        if (i % 2 != 0) {
            rVar.m4005(false);
        } else {
            rVar.m4005(true);
        }
        int i2 = f2902 + 119;
        f2905 = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 69 / 0;
        }
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    private synchronized void m4031(boolean z) {
        int i = f2905 + 15;
        f2902 = i % 128;
        if (i % 2 == 0) {
            this.f2919 = z;
        } else {
            this.f2919 = z;
            throw null;
        }
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private synchronized void m4036(boolean z) {
        int i = f2905;
        this.f2923 = z;
        int i2 = i + 93;
        f2902 = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public static /* synthetic */ void m4024(r rVar, Context context) {
        f2905 = (f2902 + 89) % 128;
        rVar.m4022(context);
        f2902 = (f2905 + 93) % 128;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private void m4034(ISAdQualityInitError iSAdQualityInitError, String str) {
        f2905 = (f2902 + 93) % 128;
        m4011(this.f2908, iSAdQualityInitError, str);
        int i = f2905 + 87;
        f2902 = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final synchronized ISAdQualityLogLevel m4040() {
        int i = f2905 + 37;
        f2902 = i % 128;
        if (i % 2 == 0) {
        } else {
            throw null;
        }
        return this.f2917;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public static /* synthetic */ void m4025(r rVar, boolean z) {
        int i = f2902 + 37;
        f2905 = i % 128;
        int i2 = i % 2;
        rVar.m4031(z);
        if (i2 != 0) {
            f2905 = (f2902 + 111) % 128;
            return;
        }
        throw null;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    private synchronized void m4029(ISAdQualityLogLevel iSAdQualityLogLevel) {
        int i = f2905;
        this.f2917 = iSAdQualityLogLevel;
        int i2 = i + 1;
        f2902 = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private void m4020(Activity activity, String str, ISAdQualityConfig iSAdQualityConfig) {
        f2902 = (f2905 + 51) % 128;
        m4021(activity.getApplication(), activity, str, iSAdQualityConfig);
        f2905 = (f2902 + 99) % 128;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:27:0x013d, code lost:
        if (r4.isUserIdSet() != false) goto L_0x0148;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0145, code lost:
        if ((!r4.isUserIdSet()) != false) goto L_0x0172;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0030, code lost:
        if (r13 == null) goto L_0x0056;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0054, code lost:
        if (r13 == null) goto L_0x0056;
     */
    /* renamed from: ｋ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void m4021(android.app.Application r10, android.app.Activity r11, java.lang.String r12, @androidx.annotation.Nullable com.ironsource.adqualitysdk.sdk.ISAdQualityConfig r13) {
        /*
            r9 = this;
            int r0 = f2905
            int r0 = r0 + 111
            int r1 = r0 % 128
            f2902 = r1
            int r0 = r0 % 2
            r1 = 1
            if (r0 == 0) goto L_0x0033
            int r0 = android.view.ViewConfiguration.getTapTimeout()
            int r0 = r0 % 66
            r2 = 21716(0x54d4, float:3.043E-41)
            int r0 = r2 >>> r0
            char r0 = (char) r0
            int r2 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()
            int r2 = r2 - r1
            r3 = 108(0x6c, float:1.51E-43)
            int r3 = r3 / r2
            int r2 = android.view.ViewConfiguration.getDoubleTapTimeout()
            int r2 = r2 << 103
            int r2 = r2 + 53
            java.lang.String r0 = m4019((char) r0, (int) r3, (int) r2)
            java.lang.String r0 = r0.intern()
            if (r13 != 0) goto L_0x005f
            goto L_0x0056
        L_0x0033:
            int r0 = android.view.ViewConfiguration.getTapTimeout()
            int r0 = r0 >> 16
            int r0 = 22597 - r0
            char r0 = (char) r0
            int r2 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()
            int r2 = r2 >> 24
            int r2 = r2 + 74
            int r3 = android.view.ViewConfiguration.getDoubleTapTimeout()
            int r3 = r3 >> 16
            int r3 = 12 - r3
            java.lang.String r0 = m4019((char) r0, (int) r2, (int) r3)
            java.lang.String r0 = r0.intern()
            if (r13 != 0) goto L_0x005f
        L_0x0056:
            com.ironsource.adqualitysdk.sdk.ISAdQualityConfig$Builder r13 = new com.ironsource.adqualitysdk.sdk.ISAdQualityConfig$Builder
            r13.<init>()
            com.ironsource.adqualitysdk.sdk.ISAdQualityConfig r13 = r13.build()
        L_0x005f:
            boolean r2 = r9.m4013((com.ironsource.adqualitysdk.sdk.ISAdQualityConfig) r13)
            if (r2 != 0) goto L_0x0073
            int r2 = f2902
            int r2 = r2 + 115
            int r2 = r2 % 128
            f2905 = r2
            com.ironsource.adqualitysdk.sdk.ISAdQualityConfig r2 = r9.f2924
            com.ironsource.adqualitysdk.sdk.ISAdQualityConfig r13 = com.ironsource.adqualitysdk.sdk.ISAdQualityConfig.merge(r2, r13)
        L_0x0073:
            r4 = r13
            boolean r13 = r9.m3991()
            r2 = 0
            if (r13 == 0) goto L_0x00a5
            int r10 = android.view.ViewConfiguration.getDoubleTapTimeout()
            int r10 = r10 >> 16
            char r10 = (char) r10
            int r11 = android.view.Gravity.getAbsoluteGravity(r2, r2)
            int r11 = 86 - r11
            int r12 = android.view.ViewConfiguration.getPressedStateDuration()
            int r12 = r12 >> 16
            int r12 = r12 + 40
            java.lang.String r10 = m4019((char) r10, (int) r11, (int) r12)
            java.lang.String r10 = r10.intern()
            com.ironsource.adqualitysdk.sdk.i.n.m3970(r0, r10)
            java.util.Set r11 = r4.getAdQualityInitListeners()
            com.ironsource.adqualitysdk.sdk.ISAdQualityInitError r12 = com.ironsource.adqualitysdk.sdk.ISAdQualityInitError.AD_QUALITY_ALREADY_INITIALIZED
            r9.m4011((java.util.Set<com.ironsource.adqualitysdk.sdk.ISAdQualityInitListener>) r11, (com.ironsource.adqualitysdk.sdk.ISAdQualityInitError) r12, (java.lang.String) r10)
            return
        L_0x00a5:
            boolean r13 = r9.m3988()
            r5 = 0
            if (r13 == 0) goto L_0x00e1
            int r10 = f2905
            int r10 = r10 + 37
            int r10 = r10 % 128
            f2902 = r10
            float r10 = android.view.ViewConfiguration.getScrollFriction()
            r11 = 0
            int r10 = (r10 > r11 ? 1 : (r10 == r11 ? 0 : -1))
            int r1 = r1 - r10
            char r10 = (char) r1
            int r11 = android.view.ViewConfiguration.getMaximumFlingVelocity()
            int r11 = r11 >> 16
            int r11 = 126 - r11
            int r12 = android.widget.ExpandableListView.getPackedPositionChild(r5)
            int r12 = 58 - r12
            java.lang.String r10 = m4019((char) r10, (int) r11, (int) r12)
            java.lang.String r10 = r10.intern()
            com.ironsource.adqualitysdk.sdk.i.n.m3970(r0, r10)
            java.util.Set r11 = r4.getAdQualityInitListeners()
            com.ironsource.adqualitysdk.sdk.ISAdQualityInitError r12 = com.ironsource.adqualitysdk.sdk.ISAdQualityInitError.AD_QUALITY_ALREADY_INITIALIZED
            r9.m4011((java.util.Set<com.ironsource.adqualitysdk.sdk.ISAdQualityInitListener>) r11, (com.ironsource.adqualitysdk.sdk.ISAdQualityInitError) r12, (java.lang.String) r10)
            return
        L_0x00e1:
            boolean r13 = r9.m4039()
            r3 = 48
            java.lang.String r7 = ""
            if (r13 == 0) goto L_0x0120
            int r10 = f2902
            int r10 = r10 + 109
            int r10 = r10 % 128
            f2905 = r10
            int r10 = android.text.TextUtils.getOffsetBefore(r7, r2)
            int r10 = r10 + 24303
            char r10 = (char) r10
            long r11 = android.os.SystemClock.currentThreadTimeMillis()
            r1 = -1
            int r11 = (r11 > r1 ? 1 : (r11 == r1 ? 0 : -1))
            int r11 = r11 + 184
            int r12 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()
            int r12 = r12 >> 24
            int r12 = r12 + r3
            java.lang.String r10 = m4019((char) r10, (int) r11, (int) r12)
            java.lang.String r10 = r10.intern()
            com.ironsource.adqualitysdk.sdk.i.n.m3954(r0, r10)
            java.util.Set r11 = r4.getAdQualityInitListeners()
            com.ironsource.adqualitysdk.sdk.ISAdQualityInitError r12 = com.ironsource.adqualitysdk.sdk.ISAdQualityInitError.AD_QUALITY_SDK_WAS_SHUTDOWN
            r9.m4011((java.util.Set<com.ironsource.adqualitysdk.sdk.ISAdQualityInitListener>) r11, (com.ironsource.adqualitysdk.sdk.ISAdQualityInitError) r12, (java.lang.String) r10)
            return
        L_0x0120:
            java.lang.String r13 = r4.getUserId()
            boolean r13 = android.text.TextUtils.isEmpty(r13)
            if (r13 == 0) goto L_0x0172
            int r13 = f2902
            int r13 = r13 + 41
            int r8 = r13 % 128
            f2905 = r8
            int r13 = r13 % 2
            if (r13 != 0) goto L_0x0140
            boolean r13 = r4.isUserIdSet()
            r8 = 23
            int r8 = r8 / r2
            if (r13 == 0) goto L_0x0172
            goto L_0x0148
        L_0x0140:
            boolean r13 = r4.isUserIdSet()
            r13 = r13 ^ r1
            if (r13 == 0) goto L_0x0148
            goto L_0x0172
        L_0x0148:
            int r10 = android.text.TextUtils.getOffsetBefore(r7, r2)
            char r10 = (char) r10
            int r11 = android.view.ViewConfiguration.getFadingEdgeLength()
            int r11 = r11 >> 16
            int r11 = r11 + 233
            int r12 = android.view.ViewConfiguration.getTouchSlop()
            int r12 = r12 >> 8
            int r12 = r12 + 60
            java.lang.String r10 = m4019((char) r10, (int) r11, (int) r12)
            java.lang.String r10 = r10.intern()
            com.ironsource.adqualitysdk.sdk.i.n.m3954(r0, r10)
            java.util.Set r11 = r4.getAdQualityInitListeners()
            com.ironsource.adqualitysdk.sdk.ISAdQualityInitError r12 = com.ironsource.adqualitysdk.sdk.ISAdQualityInitError.ILLEGAL_USER_ID
            r9.m4011((java.util.Set<com.ironsource.adqualitysdk.sdk.ISAdQualityInitListener>) r11, (com.ironsource.adqualitysdk.sdk.ISAdQualityInitError) r12, (java.lang.String) r10)
            return
        L_0x0172:
            boolean r13 = android.text.TextUtils.isEmpty(r12)
            if (r13 == 0) goto L_0x01a0
            int r10 = android.os.Process.myPid()
            int r10 = r10 >> 22
            char r10 = (char) r10
            int r11 = android.text.TextUtils.indexOf(r7, r3)
            int r11 = 292 - r11
            int r12 = android.widget.ExpandableListView.getPackedPositionGroup(r5)
            int r12 = 49 - r12
            java.lang.String r10 = m4019((char) r10, (int) r11, (int) r12)
            java.lang.String r10 = r10.intern()
            com.ironsource.adqualitysdk.sdk.i.n.m3954(r0, r10)
            java.util.Set r11 = r4.getAdQualityInitListeners()
            com.ironsource.adqualitysdk.sdk.ISAdQualityInitError r12 = com.ironsource.adqualitysdk.sdk.ISAdQualityInitError.ILLEGAL_APP_KEY
            r9.m4011((java.util.Set<com.ironsource.adqualitysdk.sdk.ISAdQualityInitListener>) r11, (com.ironsource.adqualitysdk.sdk.ISAdQualityInitError) r12, (java.lang.String) r10)
            return
        L_0x01a0:
            java.util.Set<com.ironsource.adqualitysdk.sdk.ISAdQualityInitListener> r13 = r9.f2908
            java.util.Set r0 = r4.getAdQualityInitListeners()
            r13.addAll(r0)
            r9.m4036((boolean) r1)
            com.ironsource.adqualitysdk.sdk.i.ji r13 = com.ironsource.adqualitysdk.sdk.i.ji.m3669()
            r13.m3674(r10, r11)
            com.ironsource.adqualitysdk.sdk.i.jc r13 = com.ironsource.adqualitysdk.sdk.i.jc.m3586()
            r13.m3595()
            com.ironsource.adqualitysdk.sdk.i.jg r13 = com.ironsource.adqualitysdk.sdk.i.jg.m3643()
            r13.m3657()
            com.ironsource.adqualitysdk.sdk.i.r$2 r13 = new com.ironsource.adqualitysdk.sdk.i.r$2
            r2 = r13
            r3 = r9
            r5 = r12
            r6 = r10
            r7 = r11
            r2.<init>(r4, r5, r6, r7)
            com.ironsource.adqualitysdk.sdk.i.s.m4074(r13)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.r.m4021(android.app.Application, android.app.Activity, java.lang.String, com.ironsource.adqualitysdk.sdk.ISAdQualityConfig):void");
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    private void m4009(Application application, String str, ISAdQualityConfig iSAdQualityConfig) {
        f2902 = (f2905 + 81) % 128;
        m4021(application, (Activity) null, str, iSAdQualityConfig);
        f2902 = (f2905 + 9) % 128;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    private synchronized void m4012(boolean z) {
        try {
            int i = f2905 + 89;
            f2902 = i % 128;
            if (i % 2 != 0) {
                this.f2922 = false;
            } else {
                this.f2922 = true;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    private void m4011(final Set<ISAdQualityInitListener> set, final ISAdQualityInitError iSAdQualityInitError, final String str) {
        s.m4070(new it() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final void m4063() {
                for (ISAdQualityInitListener iSAdQualityInitListener : set) {
                    if (iSAdQualityInitListener != null) {
                        iSAdQualityInitListener.adQualitySdkInitFailed(iSAdQualityInitError, str);
                    }
                }
                set.clear();
            }
        });
        int i = f2905 + 37;
        f2902 = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    private boolean m4013(ISAdQualityConfig iSAdQualityConfig) {
        f2905 = (f2902 + Sdk$SDKError.Reason.TPAT_ERROR_VALUE) % 128;
        if (this.f2924 == null) {
            return true;
        }
        try {
            String str = iSAdQualityConfig.getMetaData().get(m4019((char) (TextUtils.indexOf("", '0', 0) + 34201), Gravity.getAbsoluteGravity(0, 0) + 960, (ViewConfiguration.getPressedStateDuration() >> 16) + 13).intern());
            if (!TextUtils.isEmpty(str)) {
                return new JSONObject(str).optBoolean(m4019((char) ExpandableListView.getPackedPositionGroup(0), 1559 - TextUtils.indexOf("", '0'), ExpandableListView.getPackedPositionType(0) + 22).intern());
            }
            f2905 = (f2902 + 105) % 128;
            return false;
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    private boolean m4006(String str) {
        if (m4039()) {
            n.m3954(m4019((char) (22598 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))), TextUtils.indexOf("", '0', 0, 0) + 75, 13 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))).intern(), m4019((char) (Process.myPid() >> 22), (ViewConfiguration.getTapTimeout() >> 16) + 549, 51 - ImageFormat.getBitsPerPixel(0)).intern());
            f2905 = (f2902 + 85) % 128;
            return false;
        } else if (!m3988()) {
            n.m3954(m4019((char) (22597 - (ViewConfiguration.getLongPressTimeout() >> 16)), KeyEvent.keyCodeFromString("") + 74, (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 12).intern(), m4019((char) (MotionEvent.axisFromString("") + 52956), 602 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), 65 - (ViewConfiguration.getMinimumFlingVelocity() >> 16)).intern());
            int i = f2902 + 49;
            f2905 = i % 128;
            if (i % 2 != 0) {
                return false;
            }
            throw null;
        } else if (TextUtils.isEmpty(str)) {
            n.m3954(m4019((char) ((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 22597), 74 - TextUtils.getOffsetBefore("", 0), 12 - Color.red(0)).intern(), m4019((char) ((ViewConfiguration.getTapTimeout() >> 16) + 53780), 666 - (ViewConfiguration.getWindowTouchSlop() >> 8), (ViewConfiguration.getScrollBarSize() >> 8) + 34).intern());
            int i2 = f2905 + 33;
            f2902 = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 30 / 0;
            }
            return false;
        } else {
            f2905 = (f2902 + 83) % 128;
            return true;
        }
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    private void m4003(Context context, String str, boolean z, boolean z2, boolean z3) {
        String str2 = str;
        int i = f2905 + 17;
        f2902 = i % 128;
        if (i % 2 == 0) {
            final String r8 = m3997().m514();
            m3997().m520(str);
            if (str2 == null) {
                n.m3954(m4019((char) (TextUtils.lastIndexOf("", '0', 0) + 22598), TextUtils.getOffsetAfter("", 0) + 74, 11 - TextUtils.lastIndexOf("", '0', 0, 0)).intern(), m4019((char) (1 - (SystemClock.currentThreadTimeMillis() > -1 ? 1 : (SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1))), 701 - (SystemClock.currentThreadTimeMillis() > -1 ? 1 : (SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1)), 92 - Process.getGidForName("")).intern());
            } else if (str.equals(m4019((char) TextUtils.getOffsetBefore("", 0), 792 - TextUtils.lastIndexOf("", '0'), (ViewConfiguration.getPressedStateDuration() >> 16) + 17).intern())) {
                String intern = m4019((char) (22597 - TextUtils.getOffsetBefore("", 0)), 74 - Drawable.resolveOpacity(0, 0), (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 12).intern();
                StringBuilder sb = new StringBuilder();
                sb.append(m4019((char) (ExpandableListView.getPackedPositionChild(0) + 1), Color.rgb(0, 0, 0) + 16778026, TextUtils.getOffsetAfter("", 0) + 40).intern());
                sb.append(str);
                sb.append(m4019((char) View.MeasureSpec.getSize(0), 851 - (SystemClock.currentThreadTimeMillis() > -1 ? 1 : (SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1)), 77 - TextUtils.getOffsetAfter("", 0)).intern());
                n.m3954(intern, sb.toString());
            } else {
                String intern2 = m4019((char) (22596 - TextUtils.lastIndexOf("", '0')), 74 - Color.alpha(0), 11 - TextUtils.indexOf("", '0', 0, 0)).intern();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(m4019((char) (62092 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1))), 927 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), 33 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1))).intern());
                sb2.append(str);
                n.m3956(intern2, sb2.toString());
            }
            final boolean z4 = z;
            final Context context2 = context;
            final boolean z5 = z2;
            final boolean z6 = z3;
            as.m541().m569((at) new at() {
                /* renamed from: ﾒ  reason: contains not printable characters */
                public final void m4052() {
                    s.m4074(new it() {
                        /* renamed from: ﾒ  reason: contains not printable characters */
                        public final void m4053() {
                            AnonymousClass3 r0 = AnonymousClass3.this;
                            if (z4) {
                                r.m3994(r.this).m745(context2, (Runnable) new it() {

                                    /* renamed from: ﮐ  reason: contains not printable characters */
                                    private static int f2964 = 1;

                                    /* renamed from: ﻐ  reason: contains not printable characters */
                                    private static char f2965 = '믬';

                                    /* renamed from: ｋ  reason: contains not printable characters */
                                    private static long f2966;

                                    /* renamed from: ﾇ  reason: contains not printable characters */
                                    private static int f2967;

                                    /* renamed from: ﾒ  reason: contains not printable characters */
                                    private static int f2968;

                                    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v1, resolved type: java.lang.String} */
                                    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v1, resolved type: java.lang.String} */
                                    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v1, resolved type: java.lang.String} */
                                    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v5, resolved type: char[]} */
                                    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v5, resolved type: char[]} */
                                    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v5, resolved type: char[]} */
                                    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v6, resolved type: java.lang.String} */
                                    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v6, resolved type: java.lang.String} */
                                    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v7, resolved type: java.lang.String} */
                                    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v7, resolved type: java.lang.String} */
                                    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v6, resolved type: java.lang.String} */
                                    /* JADX WARNING: Failed to insert additional move for type inference */
                                    /* JADX WARNING: Multi-variable type inference failed */
                                    /* renamed from: ｋ  reason: contains not printable characters */
                                    /* Code decompiled incorrectly, please refer to instructions dump. */
                                    private static java.lang.String m4054(java.lang.String r7, char r8, int r9, java.lang.String r10, java.lang.String r11) {
                                        /*
                                            if (r11 == 0) goto L_0x0006
                                            char[] r11 = r11.toCharArray()
                                        L_0x0006:
                                            char[] r11 = (char[]) r11
                                            if (r10 == 0) goto L_0x000e
                                            char[] r10 = r10.toCharArray()
                                        L_0x000e:
                                            char[] r10 = (char[]) r10
                                            if (r7 == 0) goto L_0x0016
                                            char[] r7 = r7.toCharArray()
                                        L_0x0016:
                                            char[] r7 = (char[]) r7
                                            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.j.f2591
                                            monitor-enter(r0)
                                            java.lang.Object r11 = r11.clone()     // Catch:{ all -> 0x007c }
                                            char[] r11 = (char[]) r11     // Catch:{ all -> 0x007c }
                                            java.lang.Object r10 = r10.clone()     // Catch:{ all -> 0x007c }
                                            char[] r10 = (char[]) r10     // Catch:{ all -> 0x007c }
                                            r1 = 0
                                            char r2 = r11[r1]     // Catch:{ all -> 0x007c }
                                            r8 = r8 ^ r2
                                            char r8 = (char) r8     // Catch:{ all -> 0x007c }
                                            r11[r1] = r8     // Catch:{ all -> 0x007c }
                                            r8 = 2
                                            char r2 = r10[r8]     // Catch:{ all -> 0x007c }
                                            char r9 = (char) r9     // Catch:{ all -> 0x007c }
                                            int r2 = r2 + r9
                                            char r9 = (char) r2     // Catch:{ all -> 0x007c }
                                            r10[r8] = r9     // Catch:{ all -> 0x007c }
                                            int r8 = r7.length     // Catch:{ all -> 0x007c }
                                            char[] r9 = new char[r8]     // Catch:{ all -> 0x007c }
                                            com.ironsource.adqualitysdk.sdk.i.j.f2589 = r1     // Catch:{ all -> 0x007c }
                                        L_0x003b:
                                            int r1 = com.ironsource.adqualitysdk.sdk.i.j.f2589     // Catch:{ all -> 0x007c }
                                            if (r1 >= r8) goto L_0x007e
                                            int r2 = r1 + 2
                                            int r2 = r2 % 4
                                            int r3 = r1 + 3
                                            int r3 = r3 % 4
                                            int r1 = r1 % 4
                                            char r1 = r11[r1]     // Catch:{ all -> 0x007c }
                                            int r1 = r1 * 32718
                                            char r2 = r10[r2]     // Catch:{ all -> 0x007c }
                                            int r1 = r1 + r2
                                            r4 = 65535(0xffff, float:9.1834E-41)
                                            int r1 = r1 % r4
                                            char r1 = (char) r1     // Catch:{ all -> 0x007c }
                                            com.ironsource.adqualitysdk.sdk.i.j.f2590 = r1     // Catch:{ all -> 0x007c }
                                            char r5 = r11[r3]     // Catch:{ all -> 0x007c }
                                            int r5 = r5 * 32718
                                            int r5 = r5 + r2
                                            int r5 = r5 / r4
                                            char r2 = (char) r5     // Catch:{ all -> 0x007c }
                                            r10[r3] = r2     // Catch:{ all -> 0x007c }
                                            r11[r3] = r1     // Catch:{ all -> 0x007c }
                                            int r2 = com.ironsource.adqualitysdk.sdk.i.j.f2589     // Catch:{ all -> 0x007c }
                                            char r3 = r7[r2]     // Catch:{ all -> 0x007c }
                                            r1 = r1 ^ r3
                                            long r3 = (long) r1     // Catch:{ all -> 0x007c }
                                            long r5 = f2966     // Catch:{ all -> 0x007c }
                                            long r3 = r3 ^ r5
                                            int r1 = f2968     // Catch:{ all -> 0x007c }
                                            long r5 = (long) r1     // Catch:{ all -> 0x007c }
                                            long r3 = r3 ^ r5
                                            char r1 = f2965     // Catch:{ all -> 0x007c }
                                            long r5 = (long) r1     // Catch:{ all -> 0x007c }
                                            long r3 = r3 ^ r5
                                            int r1 = (int) r3     // Catch:{ all -> 0x007c }
                                            char r1 = (char) r1     // Catch:{ all -> 0x007c }
                                            r9[r2] = r1     // Catch:{ all -> 0x007c }
                                            int r2 = r2 + 1
                                            com.ironsource.adqualitysdk.sdk.i.j.f2589 = r2     // Catch:{ all -> 0x007c }
                                            goto L_0x003b
                                        L_0x007c:
                                            r7 = move-exception
                                            goto L_0x0085
                                        L_0x007e:
                                            java.lang.String r7 = new java.lang.String     // Catch:{ all -> 0x007c }
                                            r7.<init>(r9)     // Catch:{ all -> 0x007c }
                                            monitor-exit(r0)     // Catch:{ all -> 0x007c }
                                            return r7
                                        L_0x0085:
                                            monitor-exit(r0)
                                            throw r7
                                        */
                                        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.r.AnonymousClass3.AnonymousClass4.AnonymousClass2.m4054(java.lang.String, char, int, java.lang.String, java.lang.String):java.lang.String");
                                    }

                                    /* renamed from: ﾒ  reason: contains not printable characters */
                                    public final void m4055() {
                                        r.m3986(r.this).m3623(m4054("敊㵾ⲫ팸꘤躵㼱㣩팓?镆낓밞⒁", (char) (View.combineMeasuredStates(0, 0) + 4464), 1 - (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1)), "\u0000\u0000\u0000\u0000", "띚灦向").intern(), (je.c) new je.c() {

                                            /* renamed from: ﻐ  reason: contains not printable characters */
                                            private static int f2970 = 0;

                                            /* renamed from: ﻛ  reason: contains not printable characters */
                                            private static int f2971 = 1;

                                            /* renamed from: ｋ  reason: contains not printable characters */
                                            private static char f2972 = '\u0004';

                                            /* renamed from: ﾇ  reason: contains not printable characters */
                                            private static char[] f2973 = {'f', 'l', 'a', 'g', '.', 'i', 'r', 's', 't', 'S', 'e', 'n', 'h', 'j', 'k', 'm'};

                                            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.String} */
                                            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v3, resolved type: char[]} */
                                            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v4, resolved type: java.lang.String} */
                                            /* JADX WARNING: Failed to insert additional move for type inference */
                                            /* JADX WARNING: Multi-variable type inference failed */
                                            /* renamed from: ﻛ  reason: contains not printable characters */
                                            /* Code decompiled incorrectly, please refer to instructions dump. */
                                            private static java.lang.String m4056(byte r8, java.lang.String r9, int r10) {
                                                /*
                                                    if (r9 == 0) goto L_0x0006
                                                    char[] r9 = r9.toCharArray()
                                                L_0x0006:
                                                    char[] r9 = (char[]) r9
                                                    java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.i.f2365
                                                    monitor-enter(r0)
                                                    char[] r1 = f2973     // Catch:{ all -> 0x001e }
                                                    char r2 = f2972     // Catch:{ all -> 0x001e }
                                                    char[] r3 = new char[r10]     // Catch:{ all -> 0x001e }
                                                    int r4 = r10 % 2
                                                    if (r4 == 0) goto L_0x0021
                                                    int r10 = r10 + -1
                                                    char r4 = r9[r10]     // Catch:{ all -> 0x001e }
                                                    int r4 = r4 - r8
                                                    char r4 = (char) r4     // Catch:{ all -> 0x001e }
                                                    r3[r10] = r4     // Catch:{ all -> 0x001e }
                                                    goto L_0x0021
                                                L_0x001e:
                                                    r8 = move-exception
                                                    goto L_0x00e8
                                                L_0x0021:
                                                    r4 = 1
                                                    if (r10 <= r4) goto L_0x00e1
                                                    r5 = 0
                                                    com.ironsource.adqualitysdk.sdk.i.i.f2370 = r5     // Catch:{ all -> 0x001e }
                                                L_0x0027:
                                                    int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
                                                    if (r5 >= r10) goto L_0x00e1
                                                    char r5 = r9[r5]     // Catch:{ all -> 0x001e }
                                                    com.ironsource.adqualitysdk.sdk.i.i.f2369 = r5     // Catch:{ all -> 0x001e }
                                                    int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
                                                    int r5 = r5 + r4
                                                    char r5 = r9[r5]     // Catch:{ all -> 0x001e }
                                                    com.ironsource.adqualitysdk.sdk.i.i.f2367 = r5     // Catch:{ all -> 0x001e }
                                                    char r5 = com.ironsource.adqualitysdk.sdk.i.i.f2369     // Catch:{ all -> 0x001e }
                                                    char r6 = com.ironsource.adqualitysdk.sdk.i.i.f2367     // Catch:{ all -> 0x001e }
                                                    if (r5 != r6) goto L_0x004f
                                                    int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
                                                    char r6 = com.ironsource.adqualitysdk.sdk.i.i.f2369     // Catch:{ all -> 0x001e }
                                                    int r6 = r6 - r8
                                                    char r6 = (char) r6     // Catch:{ all -> 0x001e }
                                                    r3[r5] = r6     // Catch:{ all -> 0x001e }
                                                    int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
                                                    int r5 = r5 + r4
                                                    char r6 = com.ironsource.adqualitysdk.sdk.i.i.f2367     // Catch:{ all -> 0x001e }
                                                    int r6 = r6 - r8
                                                    char r6 = (char) r6     // Catch:{ all -> 0x001e }
                                                    r3[r5] = r6     // Catch:{ all -> 0x001e }
                                                    goto L_0x00d9
                                                L_0x004f:
                                                    char r5 = com.ironsource.adqualitysdk.sdk.i.i.f2369     // Catch:{ all -> 0x001e }
                                                    int r5 = r5 / r2
                                                    com.ironsource.adqualitysdk.sdk.i.i.f2368 = r5     // Catch:{ all -> 0x001e }
                                                    char r5 = com.ironsource.adqualitysdk.sdk.i.i.f2369     // Catch:{ all -> 0x001e }
                                                    int r5 = r5 % r2
                                                    com.ironsource.adqualitysdk.sdk.i.i.f2364 = r5     // Catch:{ all -> 0x001e }
                                                    char r5 = com.ironsource.adqualitysdk.sdk.i.i.f2367     // Catch:{ all -> 0x001e }
                                                    int r5 = r5 / r2
                                                    com.ironsource.adqualitysdk.sdk.i.i.f2366 = r5     // Catch:{ all -> 0x001e }
                                                    char r5 = com.ironsource.adqualitysdk.sdk.i.i.f2367     // Catch:{ all -> 0x001e }
                                                    int r5 = r5 % r2
                                                    com.ironsource.adqualitysdk.sdk.i.i.f2363 = r5     // Catch:{ all -> 0x001e }
                                                    int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2364     // Catch:{ all -> 0x001e }
                                                    int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2363     // Catch:{ all -> 0x001e }
                                                    if (r5 != r6) goto L_0x0092
                                                    int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2368     // Catch:{ all -> 0x001e }
                                                    int r5 = oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7.Wja3o2vx62(r5, r2, r4, r2)     // Catch:{ all -> 0x001e }
                                                    com.ironsource.adqualitysdk.sdk.i.i.f2368 = r5     // Catch:{ all -> 0x001e }
                                                    int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2366     // Catch:{ all -> 0x001e }
                                                    int r5 = oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7.Wja3o2vx62(r5, r2, r4, r2)     // Catch:{ all -> 0x001e }
                                                    com.ironsource.adqualitysdk.sdk.i.i.f2366 = r5     // Catch:{ all -> 0x001e }
                                                    int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2368     // Catch:{ all -> 0x001e }
                                                    int r5 = r5 * r2
                                                    int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2364     // Catch:{ all -> 0x001e }
                                                    int r5 = r5 + r6
                                                    int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2366     // Catch:{ all -> 0x001e }
                                                    int r6 = r6 * r2
                                                    int r7 = com.ironsource.adqualitysdk.sdk.i.i.f2363     // Catch:{ all -> 0x001e }
                                                    int r6 = r6 + r7
                                                    int r7 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
                                                    char r5 = r1[r5]     // Catch:{ all -> 0x001e }
                                                    r3[r7] = r5     // Catch:{ all -> 0x001e }
                                                    int r7 = r7 + 1
                                                    char r5 = r1[r6]     // Catch:{ all -> 0x001e }
                                                    r3[r7] = r5     // Catch:{ all -> 0x001e }
                                                    goto L_0x00d9
                                                L_0x0092:
                                                    int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2368     // Catch:{ all -> 0x001e }
                                                    int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2366     // Catch:{ all -> 0x001e }
                                                    if (r5 != r6) goto L_0x00c1
                                                    int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2364     // Catch:{ all -> 0x001e }
                                                    int r5 = oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7.Wja3o2vx62(r5, r2, r4, r2)     // Catch:{ all -> 0x001e }
                                                    com.ironsource.adqualitysdk.sdk.i.i.f2364 = r5     // Catch:{ all -> 0x001e }
                                                    int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2363     // Catch:{ all -> 0x001e }
                                                    int r5 = oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7.Wja3o2vx62(r5, r2, r4, r2)     // Catch:{ all -> 0x001e }
                                                    com.ironsource.adqualitysdk.sdk.i.i.f2363 = r5     // Catch:{ all -> 0x001e }
                                                    int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2368     // Catch:{ all -> 0x001e }
                                                    int r5 = r5 * r2
                                                    int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2364     // Catch:{ all -> 0x001e }
                                                    int r5 = r5 + r6
                                                    int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2366     // Catch:{ all -> 0x001e }
                                                    int r6 = r6 * r2
                                                    int r7 = com.ironsource.adqualitysdk.sdk.i.i.f2363     // Catch:{ all -> 0x001e }
                                                    int r6 = r6 + r7
                                                    int r7 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
                                                    char r5 = r1[r5]     // Catch:{ all -> 0x001e }
                                                    r3[r7] = r5     // Catch:{ all -> 0x001e }
                                                    int r7 = r7 + 1
                                                    char r5 = r1[r6]     // Catch:{ all -> 0x001e }
                                                    r3[r7] = r5     // Catch:{ all -> 0x001e }
                                                    goto L_0x00d9
                                                L_0x00c1:
                                                    int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2368     // Catch:{ all -> 0x001e }
                                                    int r5 = r5 * r2
                                                    int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2363     // Catch:{ all -> 0x001e }
                                                    int r5 = r5 + r6
                                                    int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2366     // Catch:{ all -> 0x001e }
                                                    int r6 = r6 * r2
                                                    int r7 = com.ironsource.adqualitysdk.sdk.i.i.f2364     // Catch:{ all -> 0x001e }
                                                    int r6 = r6 + r7
                                                    int r7 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
                                                    char r5 = r1[r5]     // Catch:{ all -> 0x001e }
                                                    r3[r7] = r5     // Catch:{ all -> 0x001e }
                                                    int r7 = r7 + 1
                                                    char r5 = r1[r6]     // Catch:{ all -> 0x001e }
                                                    r3[r7] = r5     // Catch:{ all -> 0x001e }
                                                L_0x00d9:
                                                    int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
                                                    int r5 = r5 + 2
                                                    com.ironsource.adqualitysdk.sdk.i.i.f2370 = r5     // Catch:{ all -> 0x001e }
                                                    goto L_0x0027
                                                L_0x00e1:
                                                    java.lang.String r8 = new java.lang.String     // Catch:{ all -> 0x001e }
                                                    r8.<init>(r3)     // Catch:{ all -> 0x001e }
                                                    monitor-exit(r0)     // Catch:{ all -> 0x001e }
                                                    return r8
                                                L_0x00e8:
                                                    monitor-exit(r0)
                                                    throw r8
                                                */
                                                throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.r.AnonymousClass3.AnonymousClass4.AnonymousClass2.AnonymousClass2.m4056(byte, java.lang.String, int):java.lang.String");
                                            }

                                            /* JADX WARNING: Code restructure failed: missing block: B:3:0x0014, code lost:
                                                if (r7 != false) goto L_0x001f;
                                             */
                                            /* JADX WARNING: Code restructure failed: missing block: B:5:0x001c, code lost:
                                                if (r7 != true) goto L_0x0072;
                                             */
                                            /* renamed from: ﻐ  reason: contains not printable characters */
                                            /* Code decompiled incorrectly, please refer to instructions dump. */
                                            public final void m4057(java.lang.String r7) {
                                                /*
                                                    r6 = this;
                                                    int r0 = f2971
                                                    int r0 = r0 + 63
                                                    int r1 = r0 % 128
                                                    f2970 = r1
                                                    int r0 = r0 % 2
                                                    if (r0 == 0) goto L_0x0017
                                                    boolean r7 = android.text.TextUtils.isEmpty(r7)
                                                    r0 = 15
                                                    int r0 = r0 / 0
                                                    if (r7 == 0) goto L_0x0072
                                                    goto L_0x001f
                                                L_0x0017:
                                                    boolean r7 = android.text.TextUtils.isEmpty(r7)
                                                    r0 = 1
                                                    if (r7 == r0) goto L_0x001f
                                                    goto L_0x0072
                                                L_0x001f:
                                                    com.ironsource.adqualitysdk.sdk.i.r$3$4$2 r0 = com.ironsource.adqualitysdk.sdk.i.r.AnonymousClass3.AnonymousClass4.AnonymousClass2.this
                                                    com.ironsource.adqualitysdk.sdk.i.r$3$4 r0 = com.ironsource.adqualitysdk.sdk.i.r.AnonymousClass3.AnonymousClass4.this
                                                    com.ironsource.adqualitysdk.sdk.i.r$3 r0 = com.ironsource.adqualitysdk.sdk.i.r.AnonymousClass3.this
                                                    com.ironsource.adqualitysdk.sdk.i.r r0 = com.ironsource.adqualitysdk.sdk.i.r.this
                                                    com.ironsource.adqualitysdk.sdk.i.je r0 = com.ironsource.adqualitysdk.sdk.i.r.m3986(r0)
                                                    int r1 = android.view.ViewConfiguration.getKeyRepeatDelay()
                                                    int r1 = r1 >> 16
                                                    int r1 = r1 + 124
                                                    byte r1 = (byte) r1
                                                    java.lang.String r2 = ""
                                                    r3 = 48
                                                    int r2 = android.text.TextUtils.lastIndexOf(r2, r3)
                                                    int r2 = 13 - r2
                                                    java.lang.String r3 = "\u0001\u0002\u0003\u0000\b\u0004\u0006\u0007\u0004\u000b\n\u000b\u000b\b"
                                                    java.lang.String r1 = m4056(r1, r3, r2)
                                                    java.lang.String r1 = r1.intern()
                                                    long r2 = android.view.ViewConfiguration.getZoomControlsTimeout()
                                                    r4 = 0
                                                    int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                                                    int r2 = 66 - r2
                                                    byte r2 = (byte) r2
                                                    r3 = 0
                                                    float r4 = android.graphics.PointF.length(r3, r3)
                                                    int r3 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
                                                    int r3 = 5 - r3
                                                    java.lang.String r4 = "\u0001\u0003\u0003\u0005¦"
                                                    java.lang.String r2 = m4056(r2, r4, r3)
                                                    java.lang.String r2 = r2.intern()
                                                    r3 = 0
                                                    r0.m3625(r1, r2, r3)
                                                    int r0 = f2971
                                                    int r0 = r0 + 5
                                                    int r0 = r0 % 128
                                                    f2970 = r0
                                                L_0x0072:
                                                    com.ironsource.adqualitysdk.sdk.i.r$3$4$2$2$3 r0 = new com.ironsource.adqualitysdk.sdk.i.r$3$4$2$2$3
                                                    r0.<init>(r7)
                                                    com.ironsource.adqualitysdk.sdk.i.s.m4065(r0)
                                                    return
                                                */
                                                throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.r.AnonymousClass3.AnonymousClass4.AnonymousClass2.AnonymousClass2.m4057(java.lang.String):void");
                                            }
                                        });
                                        int i = f2967 + 81;
                                        f2964 = i % 128;
                                        if (i % 2 == 0) {
                                            throw null;
                                        }
                                    }
                                });
                            }
                        }
                    });
                }
            });
            JSONObject r0 = m3999();
            if (r0 != null) {
                as.m541().m563(r0);
                return;
            }
            Context context3 = context;
            as.m541().m568(context, m3997(), true);
            int i2 = f2905 + 23;
            f2902 = i2 % 128;
            if (i2 % 2 != 0) {
                throw null;
            }
            return;
        }
        m3997().m514();
        m3997().m520(str);
        throw null;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final synchronized boolean m4039() {
        boolean z;
        int i = (f2905 + 55) % 128;
        f2902 = i;
        z = this.f2921;
        f2905 = (i + 49) % 128;
        return z;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private void m4022(Context context) {
        f2902 = (f2905 + 39) % 128;
        String r0 = this.f2909.m3622(m4019((char) (31752 - (ViewConfiguration.getJumpTapTimeout() >> 16)), View.MeasureSpec.getSize(0) + 973, KeyEvent.normalizeMetaState(0) + 10).intern());
        if (!TextUtils.isEmpty(r0)) {
            new je(context, m4019((char) TextUtils.indexOf("", ""), (Process.myTid() >> 22) + 983, 25 - Color.red(0)).intern(), m4019((char) (25929 - (ViewConfiguration.getMinimumFlingVelocity() >> 16)), (SystemClock.currentThreadTimeMillis() > -1 ? 1 : (SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1)) + 1007, 25 - (ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1))).intern()).m3628(m4019((char) (31752 - TextUtils.getOffsetAfter("", 0)), 973 - Gravity.getAbsoluteGravity(0, 0), 9 - Process.getGidForName("")).intern(), r0);
            this.f2909.m3627(m4019((char) (31752 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1))), (ViewConfiguration.getFadingEdgeLength() >> 16) + 973, 10 - TextUtils.getOffsetAfter("", 0)).intern());
            f2902 = (f2905 + 11) % 128;
        }
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final synchronized void m4038() {
        f2902 = (f2905 + 105) % 128;
        if (m4039()) {
            n.m3954(m4019((char) ((ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 22597), TextUtils.lastIndexOf("", '0') + 75, 12 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1))).intern(), m4019((char) (58650 - AndroidCharacter.getMirror('0')), TextUtils.getOffsetBefore("", 0) + IronSourceError.ERROR_RV_INIT_FAILED_TIMEOUT, 60 - (ViewConfiguration.getEdgeSlop() >> 16)).intern());
        } else if (!m3988()) {
            this.f2918 = true;
            f2905 = (f2902 + 45) % 128;
        } else {
            f2905 = (f2902 + Sdk$SDKError.Reason.TPAT_ERROR_VALUE) % 128;
            n.m3954(m4019((char) (22597 - KeyEvent.normalizeMetaState(0)), (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 74, 12 - TextUtils.getTrimmedLength("")).intern(), m4019((char) View.MeasureSpec.makeMeasureSpec(0, 0), (ViewConfiguration.getEdgeSlop() >> 16) + 1092, Color.alpha(0) + 48).intern());
        }
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private static String m4019(char c, int i, int i2) {
        String str;
        synchronized (a.f90) {
            try {
                char[] cArr = new char[i2];
                a.f91 = 0;
                while (true) {
                    int i3 = a.f91;
                    if (i3 < i2) {
                        cArr[i3] = (char) ((int) ((((long) f2903[i + i3]) ^ (((long) i3) * f2904)) ^ ((long) c)));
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

    /* renamed from: ﻐ  reason: contains not printable characters */
    private void m4002(Context context) {
        try {
            context.registerReceiver(new BroadcastReceiver() {
                public final void onReceive(Context context, Intent intent) {
                    jy.m3817(intent);
                }
            }, new IntentFilter(m4019((char) (ViewConfiguration.getMinimumFlingVelocity() >> 16), Color.blue(0) + 1140, TextUtils.lastIndexOf("", '0', 0, 0) + 38).intern()), (String) null, s.m4064());
            f2902 = (f2905 + 109) % 128;
        } catch (Throwable th) {
            n.m3973(m4019((char) ((ViewConfiguration.getKeyRepeatDelay() >> 16) + 22597), (ViewConfiguration.getKeyRepeatDelay() >> 16) + 74, (ViewConfiguration.getPressedStateDuration() >> 16) + 12).intern(), m4019((char) Color.blue(0), View.MeasureSpec.getSize(0) + 1177, 35 - (Process.myPid() >> 22)).intern(), th);
        }
    }
}
