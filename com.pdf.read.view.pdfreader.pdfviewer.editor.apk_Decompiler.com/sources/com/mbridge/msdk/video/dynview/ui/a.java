package com.mbridge.msdk.video.dynview.ui;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.mbridge.msdk.dycreator.wrapper.DyAdType;
import com.mbridge.msdk.dycreator.wrapper.DyOption;
import com.mbridge.msdk.dycreator.wrapper.DynamicViewCreator;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.g0;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.video.dynview.energize.b;
import com.mbridge.msdk.video.dynview.listener.e;
import com.mbridge.msdk.video.dynview.listener.h;
import com.mbridge.msdk.video.dynview.wrapper.c;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class a {
    /* access modifiers changed from: private */
    public static boolean a = false;

    public a(Context context, List<CampaignEx> list, h hVar, Map<String, Object> map) {
        a(new c().a(context, list), hVar, map);
    }

    private void a(com.mbridge.msdk.video.dynview.c cVar, h hVar, Map<String, Object> map) {
        View view;
        if (hVar != null) {
            if (cVar == null) {
                hVar.a(com.mbridge.msdk.video.dynview.error.a.NOT_FOUND_VIEWOPTION);
            } else if (cVar.c() == null) {
                hVar.a(com.mbridge.msdk.video.dynview.error.a.NOT_FOUND_CONTEXT);
            } else if (TextUtils.isEmpty(cVar.f())) {
                hVar.a(com.mbridge.msdk.video.dynview.error.a.NOT_FOUND_LAYOUTNAME);
            } else {
                try {
                    if (cVar.d() != null) {
                        view = DynamicViewCreator.getInstance().createDynamicView(new DyOption.Builder().campaignEx((cVar.b() == null || cVar.b().size() <= 0) ? null : cVar.b().get(0)).fileDirs(cVar.d()).dyAdType(DyAdType.REWARD).orientation(cVar.h()).templateType(cVar.g()).build());
                        if (view != null) {
                            a = true;
                        } else {
                            a = false;
                            view = LayoutInflater.from(cVar.c()).inflate(g0.a(cVar.c(), cVar.f(), TtmlNode.TAG_LAYOUT), (ViewGroup) null);
                        }
                    } else {
                        a = false;
                        view = LayoutInflater.from(cVar.c()).inflate(g0.a(cVar.c(), cVar.f(), TtmlNode.TAG_LAYOUT), (ViewGroup) null);
                    }
                    if (map == null) {
                        map = new HashMap<>();
                    }
                    map.put("is_dy_success", Boolean.valueOf(a));
                    b.a().a(view, cVar, map);
                    com.mbridge.msdk.video.dynview.energize.a.a().a(view, cVar, (Map) map, (e) new C0247a(hVar));
                } catch (Exception e) {
                    o0.b("MBridgeUI", e.getMessage());
                    hVar.a(com.mbridge.msdk.video.dynview.error.a.VIEW_CREATE_ERROR);
                }
            }
        }
    }

    public a(com.mbridge.msdk.video.dynview.c cVar, h hVar, Map<String, Object> map) {
        a(cVar, hVar, map);
    }

    /* renamed from: com.mbridge.msdk.video.dynview.ui.a$a  reason: collision with other inner class name */
    public class C0247a implements e {
        final /* synthetic */ h a;

        public C0247a(h hVar) {
            this.a = hVar;
        }

        public void a(View view, List<View> list) {
            com.mbridge.msdk.video.dynview.a aVar = new com.mbridge.msdk.video.dynview.a();
            aVar.a(view);
            aVar.a(list);
            aVar.a(a.a);
            this.a.a(aVar);
        }

        public void a(com.mbridge.msdk.video.dynview.error.a aVar) {
            this.a.a(aVar);
        }
    }
}
