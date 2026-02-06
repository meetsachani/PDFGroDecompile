package com.applovin.impl;

import android.net.Uri;
import android.text.TextUtils;
import com.applovin.impl.k3;
import com.applovin.impl.sdk.ad.AppLovinAdImpl;
import com.applovin.impl.sdk.ad.b;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.m;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinErrorCodes;
import com.applovin.sdk.AppLovinSdkUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.File;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o00ooOO.C3381OooO0Oo;
import oOOO0O0O.oO00oO0.C7449OooOo0;

public abstract class z4 extends w4 implements k3.a {
    protected final b g;
    private AppLovinAdLoadListener h;
    private final m i;
    private final Collection j;
    private boolean k;

    public z4(String str, b bVar, k kVar, AppLovinAdLoadListener appLovinAdLoadListener) {
        super(str, kVar);
        if (bVar != null) {
            this.g = bVar;
            this.h = appLovinAdLoadListener;
            this.i = kVar.H();
            this.j = g();
            return;
        }
        throw new IllegalArgumentException("No ad specified.");
    }

    private Collection g() {
        HashSet hashSet = new HashSet();
        for (char valueOf : ((String) this.a.a(l4.E0)).toCharArray()) {
            hashSet.add(Character.valueOf(valueOf));
        }
        hashSet.add('\"');
        return hashSet;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h() {
        AppLovinAdLoadListener appLovinAdLoadListener = this.h;
        if (appLovinAdLoadListener != null) {
            appLovinAdLoadListener.adReceived(this.g);
            this.h = null;
        }
    }

    public void a(q2 q2Var) {
        if (q2Var.O().equalsIgnoreCase(this.g.M())) {
            if (o.a()) {
                this.c.b(this.f3570b, "Updating flag for timeout...");
            }
            f();
        }
        this.a.Z().b(this);
    }

    public Uri b(String str, List list, boolean z) {
        if (!StringUtils.isValidString(str)) {
            return null;
        }
        if (o.a()) {
            o oVar = this.c;
            String str2 = this.f3570b;
            oVar.a(str2, "Caching video " + str + "...");
        }
        String str3 = str;
        List list2 = list;
        boolean z2 = z;
        String a = this.i.a(a(), str3, this.g.getCachePrefix(), list2, z2, this.a.H().a(str, this.g), this.g.i0(), a2.a((AppLovinAdImpl) this.g));
        if (StringUtils.isValidString(a)) {
            File a2 = this.i.a(a, a());
            if (a2 != null) {
                Uri fromFile = Uri.fromFile(a2);
                if (fromFile != null) {
                    if (o.a()) {
                        o oVar2 = this.c;
                        String str4 = this.f3570b;
                        oVar2.a(str4, "Finish caching video for ad #" + this.g.getAdIdNumber() + ". Updating ad with cachedVideoFilename = " + a);
                    }
                    return fromFile;
                }
                if (o.a()) {
                    o oVar3 = this.c;
                    String str5 = this.f3570b;
                    oVar3.b(str5, "Unable to create URI from cached video file = " + a2);
                }
                this.a.E().a(y1.r0, "extractUriFromVideoFile", (Map) CollectionUtils.hashMap("url", a));
                return null;
            }
            if (o.a()) {
                o oVar4 = this.c;
                String str6 = this.f3570b;
                oVar4.b(str6, "Unable to retrieve File from cached video filename = " + a);
            }
            this.a.E().a(y1.r0, "retrieveVideoFile", (Map) CollectionUtils.hashMap("url", a));
            return null;
        }
        if (o.a()) {
            o oVar5 = this.c;
            String str7 = this.f3570b;
            oVar5.b(str7, "Failed to cache video: " + str);
        }
        this.a.E().a(y1.r0, "cacheVideo", (Map) CollectionUtils.hashMap("url", str));
        a((int) AppLovinErrorCodes.UNABLE_TO_PRECACHE_VIDEO_RESOURCES);
        return null;
    }

    public Uri c(String str) {
        return b(str, this.g.c0(), true);
    }

    public void e() {
        if (o.a()) {
            o oVar = this.c;
            String str = this.f3570b;
            oVar.a(str, "Rendered new ad:" + this.g);
        }
        AppLovinSdkUtils.runOnUiThread(new C3381OooO0Oo(this, 8));
    }

    public void f() {
        this.k = true;
    }

    public void i() {
        if (!k0.d()) {
            if (o.a()) {
                this.c.a(this.f3570b, "Caching mute images...");
            }
            Uri a = a(this.g.Q(), CampaignEx.JSON_NATIVE_VIDEO_MUTE);
            if (a != null) {
                this.g.b(a);
            }
            Uri a2 = a(this.g.j0(), CampaignEx.JSON_NATIVE_VIDEO_UNMUTE);
            if (a2 != null) {
                this.g.c(a2);
            }
            if (o.a()) {
                o oVar = this.c;
                String str = this.f3570b;
                oVar.a(str, "Ad updated with muteImageFilename = " + this.g.Q() + ", unmuteImageFilename = " + this.g.j0());
            }
        }
    }

    public void j() {
        this.a.Z().b(this);
        MaxAdFormat d = this.g.getAdZone().d();
        if (((Boolean) this.a.a(l4.T0)).booleanValue() && d != null && d.isFullscreenAd()) {
            this.a.h().b(this.g);
        }
    }

    public boolean k() {
        return this.k;
    }

    public void run() {
        if (this.g.k1()) {
            if (o.a()) {
                this.c.a(this.f3570b, "Subscribing to timeout events...");
            }
            this.a.Z().a((k3.a) this);
        }
    }

    public String c(String str, List list, boolean z) {
        InputStream a;
        try {
            a = this.i.a(str, list, z, a2.a((AppLovinAdImpl) this.g));
            if (a == null) {
                if (a != null) {
                    a.close();
                }
                return null;
            }
            String a2 = this.i.a(a);
            a.close();
            return a2;
        } catch (Throwable th) {
            if (o.a()) {
                this.c.a(this.f3570b, "Unknown failure to read input stream.", th);
            }
            this.c.a(this.f3570b, th);
            this.a.E().a(this.f3570b, "readInputStreamAsString", th);
            return null;
        }
        throw th;
    }

    public Uri a(Uri uri, String str) {
        if (uri == null) {
            if (o.a()) {
                o oVar = this.c;
                String str2 = this.f3570b;
                oVar.a(str2, "No " + str + " image to cache");
            }
            return null;
        }
        String uri2 = uri.toString();
        if (TextUtils.isEmpty(uri2)) {
            if (o.a()) {
                o oVar2 = this.c;
                String str3 = this.f3570b;
                oVar2.a(str3, "Failed to cache " + str + " image");
            }
            return null;
        }
        if (o.a()) {
            o oVar3 = this.c;
            String str4 = this.f3570b;
            oVar3.a(str4, "Caching " + str + " image...");
        }
        return b(uri2);
    }

    public Uri a(String str, List list, boolean z) {
        String str2 = str;
        try {
            int a = this.a.H().a(str2, this.g);
            Map a2 = a2.a((AppLovinAdImpl) this.g);
            String a3 = this.i.a(a(), str, this.g.getCachePrefix(), list, z, a, this.g.i0(), a2);
            if (StringUtils.isValidString(a3)) {
                File a4 = this.i.a(a3, a());
                if (a4 != null) {
                    Uri fromFile = Uri.fromFile(a4);
                    if (fromFile != null) {
                        return fromFile;
                    }
                    if (o.a()) {
                        this.c.b(this.f3570b, "Unable to extract Uri from image file");
                    }
                    this.a.E().a(y1.r0, "extractUriFromImageFile", (Map) CollectionUtils.hashMap("url", a3));
                    return null;
                }
                if (o.a()) {
                    o oVar = this.c;
                    String str3 = this.f3570b;
                    oVar.b(str3, "Unable to retrieve File from cached image filename = " + a3);
                }
                this.a.E().a(y1.r0, "retrieveImageFile", (Map) CollectionUtils.hashMap("url", a3));
                return null;
            }
            if (o.a()) {
                o oVar2 = this.c;
                String str4 = this.f3570b;
                oVar2.b(str4, "Failed to cache image: " + str2);
            }
            this.a.E().a(y1.r0, "cacheImageResource", (Map) CollectionUtils.hashMap("url", str2));
            return null;
        } catch (Throwable th) {
            if (o.a()) {
                o oVar3 = this.c;
                String str5 = this.f3570b;
                oVar3.a(str5, "Failed to cache image at url = " + str2, th);
            }
            this.a.E().a(this.f3570b, "cacheImageResource", th, (Map) CollectionUtils.hashMap("url", str2));
            return null;
        }
    }

    public Uri b(String str) {
        return a(str, this.g.c0(), true);
    }

    public void a(b bVar) {
        String l0 = bVar.l0();
        if (bVar.V0() && StringUtils.isValidString(l0)) {
            String a = a(l0, bVar.c0(), bVar);
            bVar.c(a);
            o oVar = this.c;
            String str = this.f3570b;
            oVar.f(str, "Ad updated with video button HTML assets cached = " + a);
        }
    }

    public String a(String str, List list, b bVar) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        if (!((Boolean) this.a.a(l4.F0)).booleanValue()) {
            if (o.a()) {
                this.c.a(this.f3570b, "Resource caching is disabled, skipping cache...");
            }
            return str;
        }
        StringBuilder sb = new StringBuilder(str);
        List a0 = bVar.a0();
        List R = bVar.R();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            String str2 = (String) it2.next();
            int i2 = 0;
            int i3 = 0;
            while (i2 < sb.length()) {
                if (k()) {
                    return str;
                }
                i2 = sb.indexOf(str2, i3);
                if (i2 == -1) {
                    continue;
                    break;
                }
                int length = sb.length();
                int i4 = i2;
                while (!this.j.contains(Character.valueOf(sb.charAt(i4))) && i4 < length) {
                    i4++;
                }
                if (i4 <= i2 || i4 == length) {
                    if (o.a()) {
                        this.c.b(this.f3570b, "Unable to cache resource; ad HTML is invalid.");
                    }
                    return str;
                }
                String substring = sb.substring(str2.length() + i2, i4);
                String OyIbF7L6XB = C2371HISPj7KHQ7.OyIbF7L6XB(str2, substring);
                if (StringUtils.isValidString(substring) && !R.contains(OyIbF7L6XB)) {
                    Uri a = a(str2, substring);
                    if (a != null) {
                        sb.replace(i2, i4, a.toString());
                        bVar.a(a);
                    } else {
                        if (a0.contains(OyIbF7L6XB)) {
                            a((int) AppLovinErrorCodes.UNABLE_TO_PRECACHE_HTML_RESOURCES);
                            this.k = true;
                        }
                        if (o.a()) {
                            this.c.b(this.f3570b, "Failed to cache HTML Resource: " + OyIbF7L6XB);
                        }
                        this.a.E().a(y1.r0, "cacheHtmlResource", (Map) CollectionUtils.hashMap("url", OyIbF7L6XB));
                    }
                } else if (o.a()) {
                    C3038OoooO.OooOOO0("Skip caching of optional or non-resource: ", substring, this.c, this.f3570b);
                }
                i3 = i4;
            }
        }
        return sb.toString();
    }

    private Uri a(String str, String str2) {
        File a = this.i.a(a7.a(Uri.parse(str2), this.g.getCachePrefix(), this.a), k.o());
        if (a == null) {
            return null;
        }
        if (((Boolean) this.a.a(l4.m6)).booleanValue() || !this.i.a(a)) {
            String OyIbF7L6XB = C2371HISPj7KHQ7.OyIbF7L6XB(str, str2);
            if (!this.i.a(a, OyIbF7L6XB, Arrays.asList(new String[]{str}), this.a.H().a(OyIbF7L6XB, this.g), this.g.i0(), a2.a((AppLovinAdImpl) this.g))) {
                return null;
            }
            return Uri.parse(C7449OooOo0.FILE_SCHEME + a.getAbsolutePath());
        }
        return Uri.parse(C7449OooOo0.FILE_SCHEME + a.getAbsolutePath());
    }

    public void a(int i2) {
        if (this.h != null) {
            if (o.a()) {
                o oVar = this.c;
                String str = this.f3570b;
                oVar.a(str, "Calling back ad load failed with error code: " + i2);
            }
            this.h.failedToReceiveAd(i2);
            this.h = null;
        }
        f();
    }
}
