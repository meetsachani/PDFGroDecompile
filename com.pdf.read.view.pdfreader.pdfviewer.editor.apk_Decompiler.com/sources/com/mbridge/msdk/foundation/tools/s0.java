package com.mbridge.msdk.foundation.tools;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.mbridge.msdk.activity.MBCommonActivity;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.directory.c;
import com.mbridge.msdk.foundation.same.directory.e;
import com.mbridge.msdk.foundation.same.report.metrics.d;
import com.mbridge.msdk.foundation.webview.BrowserView;
import com.mbridge.msdk.out.BaseTrackingListener;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.out.NativeListener;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import oOOO0O0O.OoooOoo.C0810OooO0o;

public class s0 extends v {
    public static char[] a = {'a', 'n', 'd', 'r', 'o', 'i', 'd', 'c', 'o', 'n', 't', 'e', 'n', 't', 'p', 'm', 'g', 'e', 't', 'C', 'o', 'n', 't', 'e', 'x', 't'};

    /* renamed from: b  reason: collision with root package name */
    public static boolean f5647b = false;
    public static LinearLayout c;

    public static class a {
        public static boolean a(Context context, String str, NativeListener.NativeTrackingListener nativeTrackingListener) {
            try {
                List<ResolveInfo> a = a(context);
                if (a != null) {
                    if (a.size() > 0) {
                        String a2 = a(str);
                        if (TextUtils.isEmpty(a2)) {
                            return false;
                        }
                        Intent b2 = b(context);
                        b2.setData(Uri.parse(a2));
                        b2.addFlags(268435456);
                        Iterator<ResolveInfo> it2 = a.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                if (it2.next().activityInfo.packageName.equals("com.android.vending")) {
                                    b2.setPackage("com.android.vending");
                                    break;
                                }
                            } else {
                                break;
                            }
                        }
                        context.startActivity(b2);
                        s0.a((BaseTrackingListener) nativeTrackingListener);
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                o0.b("SDKUtil", Log.getStackTraceString(th));
                return false;
            }
        }

        public static Intent b(Context context) {
            return new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=com.package.name"));
        }

        public static boolean c(String str) {
            Uri parse;
            try {
                if (TextUtils.isEmpty(str) || (parse = Uri.parse(str)) == null || TextUtils.isEmpty(parse.getHost())) {
                    return false;
                }
                return parse.getHost().equals("play.google.com") || parse.getHost().equals("market.android.com");
            } catch (Throwable th) {
                o0.b("SDKUtil", Log.getStackTraceString(th));
            }
            return false;
        }

        public static boolean d(String str) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    return Uri.parse(str).getScheme().equals("market");
                }
                return false;
            } catch (Throwable th) {
                o0.b("SDKUtil", Log.getStackTraceString(th));
                return false;
            }
        }

        public static boolean b(String str) {
            return d(str) || c(str);
        }

        public static List<ResolveInfo> a(Context context) {
            try {
                return context.getPackageManager().queryIntentActivities(b(context), 0);
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }

        public static String a(String str) {
            if (d(str)) {
                return str;
            }
            if (c(str)) {
                return C0810OooO0o.OooO0o("market://", str.substring(str.indexOf("details?id=")));
            }
            return null;
        }
    }

    public static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return new File(e.a(c.MBRIDGE_700_IMG), b(str)).getAbsolutePath();
    }

    public static String b(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (str.lastIndexOf(RemoteSettings.FORWARD_SLASH_STRING) == -1) {
            return str.hashCode() + "";
        }
        return (str.substring(str.lastIndexOf(RemoteSettings.FORWARD_SLASH_STRING) + 1).hashCode() + str.hashCode()) + "";
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(7:13|(2:14|(2:16|(2:27|18))(0))|19|20|21|22|30) */
    /* JADX WARNING: Code restructure failed: missing block: B:32:?, code lost:
        return;
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x006e */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void a(android.content.Context r8, java.lang.String r9, com.mbridge.msdk.out.NativeListener.NativeTrackingListener r10) {
        /*
            java.lang.String r0 = "com.android.vending"
            android.content.Intent r1 = new android.content.Intent     // Catch:{ Exception -> 0x0046 }
            java.lang.String r2 = "android.intent.action.VIEW"
            android.net.Uri r3 = android.net.Uri.parse(r9)     // Catch:{ Exception -> 0x0046 }
            r1.<init>(r2, r3)     // Catch:{ Exception -> 0x0046 }
            r2 = 268435456(0x10000000, float:2.5243549E-29)
            r1.addFlags(r2)     // Catch:{ Exception -> 0x0046 }
            android.content.pm.PackageManager r2 = r8.getPackageManager()     // Catch:{ Exception -> 0x0046 }
            r3 = 0
            java.util.List r2 = r2.queryIntentActivities(r1, r3)     // Catch:{ Exception -> 0x0046 }
            int r4 = r2.size()     // Catch:{ Exception -> 0x0046 }
            if (r4 <= 0) goto L_0x0022
            r3 = 1
        L_0x0022:
            java.lang.String r4 = "market://"
            boolean r4 = r9.startsWith(r4)     // Catch:{ Exception -> 0x0046 }
            java.lang.String r5 = ""
            java.lang.String r6 = "market://details?id="
            java.lang.String r7 = "https://play.google.com/store/apps/details?id="
            if (r4 == 0) goto L_0x0085
            if (r3 != 0) goto L_0x0048
            java.lang.String r9 = r9.replace(r6, r5)     // Catch:{ Exception -> 0x0046 }
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0046 }
            r0.<init>(r7)     // Catch:{ Exception -> 0x0046 }
            r0.append(r9)     // Catch:{ Exception -> 0x0046 }
            java.lang.String r9 = r0.toString()     // Catch:{ Exception -> 0x0046 }
            a((android.content.Context) r8, (java.lang.String) r9, (com.mbridge.msdk.out.BaseTrackingListener) r10)     // Catch:{ Exception -> 0x0046 }
            goto L_0x00aa
        L_0x0046:
            r8 = move-exception
            goto L_0x00a1
        L_0x0048:
            java.util.Iterator r2 = r2.iterator()     // Catch:{ Exception -> 0x0046 }
        L_0x004c:
            boolean r3 = r2.hasNext()     // Catch:{ Exception -> 0x0046 }
            if (r3 == 0) goto L_0x0067
            java.lang.Object r3 = r2.next()     // Catch:{ Exception -> 0x0046 }
            android.content.pm.ResolveInfo r3 = (android.content.pm.ResolveInfo) r3     // Catch:{ Exception -> 0x0046 }
            android.content.pm.ActivityInfo r3 = r3.activityInfo     // Catch:{ Exception -> 0x0046 }
            java.lang.String r3 = r3.packageName     // Catch:{ Exception -> 0x0046 }
            boolean r3 = r3.equals(r0)     // Catch:{ Exception -> 0x0046 }
            if (r3 == 0) goto L_0x004c
            java.lang.String r2 = "com.android.vending.AssetBrowserActivity"
            r1.setClassName(r0, r2)     // Catch:{ Exception -> 0x0046 }
        L_0x0067:
            r8.startActivity(r1)     // Catch:{ Exception -> 0x006e }
            a((com.mbridge.msdk.out.BaseTrackingListener) r10)     // Catch:{ Exception -> 0x006e }
            goto L_0x00aa
        L_0x006e:
            java.lang.String r9 = r9.replace(r6, r5)     // Catch:{ Exception -> 0x0046 }
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0046 }
            r0.<init>()     // Catch:{ Exception -> 0x0046 }
            r0.append(r7)     // Catch:{ Exception -> 0x0046 }
            r0.append(r9)     // Catch:{ Exception -> 0x0046 }
            java.lang.String r9 = r0.toString()     // Catch:{ Exception -> 0x0046 }
            a((android.content.Context) r8, (java.lang.String) r9, (com.mbridge.msdk.out.BaseTrackingListener) r10)     // Catch:{ Exception -> 0x0046 }
            goto L_0x00aa
        L_0x0085:
            java.lang.String r0 = "https://play.google.com/"
            boolean r0 = r9.startsWith(r0)     // Catch:{ Exception -> 0x0046 }
            if (r0 == 0) goto L_0x00aa
            java.lang.String r9 = r9.replace(r7, r5)     // Catch:{ Exception -> 0x0046 }
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0046 }
            r0.<init>(r6)     // Catch:{ Exception -> 0x0046 }
            r0.append(r9)     // Catch:{ Exception -> 0x0046 }
            java.lang.String r9 = r0.toString()     // Catch:{ Exception -> 0x0046 }
            a((android.content.Context) r8, (java.lang.String) r9, (com.mbridge.msdk.out.NativeListener.NativeTrackingListener) r10)     // Catch:{ Exception -> 0x0046 }
            goto L_0x00aa
        L_0x00a1:
            java.lang.String r8 = r8.getMessage()
            java.lang.String r9 = "SDKUtil"
            com.mbridge.msdk.foundation.tools.o0.b(r9, r8)
        L_0x00aa:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.tools.s0.a(android.content.Context, java.lang.String, com.mbridge.msdk.out.NativeListener$NativeTrackingListener):void");
    }

    public static void b(Campaign campaign, ViewGroup viewGroup) {
        a(campaign, viewGroup, 0, 0);
    }

    public static void a(Campaign campaign, ViewGroup viewGroup) {
        if (campaign != null) {
            CampaignEx campaignEx = (CampaignEx) campaign;
            if (campaignEx.getLinkType() != 8 || campaignEx.getAabEntity() == null || campaignEx.getAabEntity().getHlp() != 1) {
                return;
            }
            if (viewGroup == null) {
                o0.d("SDKUtil", "hide linkType==8 loading view failed. viewGroup is null");
                return;
            }
            try {
                LinearLayout linearLayout = c;
                if (linearLayout != null) {
                    viewGroup.removeView(linearLayout);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    public static void a(Context context, String str, BaseTrackingListener baseTrackingListener) {
        a(context, str, baseTrackingListener, (CampaignEx) null, (List<String>) new ArrayList());
    }

    public static void a(Context context, String str, CampaignEx campaignEx, NativeListener.NativeTrackingListener nativeTrackingListener, List<String> list) {
        if (context != null) {
            com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
            if (list != null) {
                list.add("web_view");
            }
            if (f5647b) {
                a(context, str, (BaseTrackingListener) nativeTrackingListener, campaignEx, list);
                return;
            }
            try {
                int i = MBCommonActivity.e;
                Intent intent = new Intent(context, MBCommonActivity.class);
                if (!TextUtils.isEmpty(str)) {
                    if (a.d(str)) {
                        str = "https://play.google.com/store/apps/details?id=" + str.replace("market://details?id=", "");
                    }
                    intent.putExtra("url", str);
                    o0.c("url", "webview url = " + str);
                    intent.setFlags(268435456);
                    intent.putExtra("mvcommon", campaignEx);
                    context.startActivity(intent);
                    eVar.a("result", 1);
                    eVar.a("type", 9);
                    if (list != null) {
                        eVar.a("click_path", list.toString());
                    }
                    d.b().a("2000150", campaignEx, eVar);
                }
            } catch (Exception unused) {
                eVar.a("result", 2);
                a(context, str, (BaseTrackingListener) nativeTrackingListener, campaignEx, list);
            }
        }
    }

    public static void a(Context context, String str, BaseTrackingListener baseTrackingListener, CampaignEx campaignEx, List<String> list) {
        if (str != null && context != null) {
            if (list != null) {
                list.add("browser");
            }
            com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
            try {
                if (a.d(str)) {
                    str = "https://play.google.com/store/apps/details?id=" + str.replace("market://details?id=", "");
                }
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
                intent.setComponent((ComponentName) null);
                intent.setSelector((Intent) null);
                intent.addFlags(268435456);
                ResolveInfo resolveActivity = context.getPackageManager().resolveActivity(intent, 65536);
                if (resolveActivity != null) {
                    ActivityInfo activityInfo = resolveActivity.activityInfo;
                    intent.setClassName(activityInfo.packageName, activityInfo.name);
                }
                context.startActivity(intent);
                a(baseTrackingListener);
                eVar.a("result", 1);
            } catch (Exception e) {
                e.printStackTrace();
                try {
                    Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str));
                    intent2.addFlags(268468224);
                    context.startActivity(intent2);
                    a(baseTrackingListener);
                    eVar.a("result", 1);
                } catch (Exception e2) {
                    e2.printStackTrace();
                    eVar.a("result", 2);
                }
            }
            try {
                eVar.a("type", 5);
                if (list != null) {
                    eVar.a("click_path", list.toString());
                }
                d.b().a("2000150", campaignEx, eVar);
            } catch (Exception unused) {
            }
        }
    }

    public static void a(BaseTrackingListener baseTrackingListener) {
        if (baseTrackingListener instanceof NativeListener.TrackingExListener) {
            ((NativeListener.TrackingExListener) baseTrackingListener).onLeaveApp();
        }
    }

    public static void a(Context context, String str, CampaignEx campaignEx, com.mbridge.msdk.click.a aVar, BaseTrackingListener baseTrackingListener, List<String> list) {
        com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
        eVar.a("type", 9);
        try {
            BrowserView browserView = new BrowserView(com.mbridge.msdk.foundation.controller.c.m().d(), campaignEx);
            browserView.setLayoutParams(new LinearLayout.LayoutParams(k0.n(context), k0.m(context)));
            browserView.setListener(new com.mbridge.msdk.foundation.webview.a(context, campaignEx, aVar, browserView, baseTrackingListener));
            browserView.loadUrl(str);
            eVar.a("result", "1");
        } catch (Exception e) {
            o0.b("SDKUtil", e.getMessage());
            eVar.a("result", "2");
        }
        if (list != null) {
            eVar.a("click_path", list.toString());
        }
        d.b().a("2000150", campaignEx, eVar);
    }

    public static void a(Campaign campaign, ViewGroup viewGroup, int i, int i2) {
        if (campaign != null) {
            CampaignEx campaignEx = (CampaignEx) campaign;
            if (campaignEx.getLinkType() != 8 || campaignEx.getAabEntity() == null || campaignEx.getAabEntity().getHlp() != 1) {
                return;
            }
            if (viewGroup == null) {
                o0.d("SDKUtil", "show linkType==8 loading view failed. viewGroup is null");
                return;
            }
            try {
                if (c == null) {
                    Context d = com.mbridge.msdk.foundation.controller.c.m().d();
                    if (d instanceof Activity) {
                        c = (LinearLayout) LayoutInflater.from(d.getApplicationContext()).inflate(g0.a(d.getApplicationContext(), "mbridge_cm_loading_layout", TtmlNode.TAG_LAYOUT), (ViewGroup) null);
                    } else {
                        c = (LinearLayout) LayoutInflater.from(d).inflate(g0.a(d, "mbridge_cm_loading_layout", TtmlNode.TAG_LAYOUT), (ViewGroup) null);
                    }
                }
                int min = Math.min(viewGroup.getWidth(), viewGroup.getHeight());
                int min2 = Math.min(Math.max(min / 4, 70), min);
                if (viewGroup instanceof FrameLayout) {
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(min2, min2);
                    layoutParams.gravity = 17;
                    c1.a((View) c);
                    viewGroup.addView(c, layoutParams);
                    return;
                }
                RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(min2, min2);
                if (i2 == 0 && i == 0) {
                    layoutParams2.addRule(13);
                } else {
                    layoutParams2.leftMargin = i2;
                    layoutParams2.topMargin = i;
                }
                c1.a((View) c);
                viewGroup.addView(c, layoutParams2);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
