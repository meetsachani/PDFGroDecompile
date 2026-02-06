package com.mbridge.msdk.dycreator.binding.base;

import com.mbridge.msdk.dycreator.listener.action.EAction;
import com.mbridge.msdk.dycreator.viewdata.base.a;

public class ActionData {
    private a a;

    /* renamed from: b  reason: collision with root package name */
    private EAction f5493b;

    public a getBaseViewData() {
        return this.a;
    }

    public EAction geteAction() {
        return this.f5493b;
    }

    public void setBaseViewData(a aVar) {
        this.a = aVar;
    }

    public void seteAction(EAction eAction) {
        this.f5493b = eAction;
    }
}
