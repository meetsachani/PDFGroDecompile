package com.mbridge.msdk.dycreator.binding.response;

import com.mbridge.msdk.dycreator.binding.response.base.BaseRespData;
import com.mbridge.msdk.dycreator.listener.action.EAction;
import com.mbridge.msdk.dycreator.viewdata.base.a;

public class SplashResData extends BaseRespData {
    private a a;

    /* renamed from: b  reason: collision with root package name */
    private EAction f5494b;

    public a getBaseViewData() {
        return this.a;
    }

    public EAction geteAction() {
        return this.f5494b;
    }

    public void setBaseViewData(a aVar) {
        this.a = aVar;
    }

    public void seteAction(EAction eAction) {
        this.f5494b = eAction;
    }
}
