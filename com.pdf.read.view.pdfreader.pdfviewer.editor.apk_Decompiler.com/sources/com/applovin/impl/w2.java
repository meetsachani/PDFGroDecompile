package com.applovin.impl;

import android.content.Context;
import android.os.Bundle;
import android.widget.ListView;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.impl.d;
import com.applovin.impl.k2;
import com.applovin.impl.sdk.k;
import com.applovin.impl.v2;
import com.applovin.impl.x2;
import com.applovin.mediation.MaxDebuggerMultiAdActivity;
import com.applovin.sdk.R;

public abstract class w2 extends d3 {
    /* access modifiers changed from: private */
    public x2 a;

    /* renamed from: b  reason: collision with root package name */
    private ListView f3567b;

    public class a implements k2.a {
        final /* synthetic */ v2 a;

        /* renamed from: com.applovin.impl.w2$a$a  reason: collision with other inner class name */
        public class C0023a implements d.b {
            public C0023a() {
            }

            public void a(MaxDebuggerMultiAdActivity maxDebuggerMultiAdActivity) {
                maxDebuggerMultiAdActivity.initialize(a.this.a);
            }
        }

        public a(v2 v2Var) {
            this.a = v2Var;
        }

        public void a(d2 d2Var, j2 j2Var) {
            if (d2Var.b() == x2.a.TEST_ADS.ordinal()) {
                k o = this.a.o();
                v2.b y = this.a.y();
                if (!w2.this.a.a(d2Var)) {
                    a7.a(j2Var.c(), j2Var.b(), (Context) w2.this);
                } else if (v2.b.READY == y) {
                    d.a(w2.this, MaxDebuggerMultiAdActivity.class, o.e(), new C0023a());
                } else if (v2.b.DISABLED == y) {
                    o.s0().a();
                    a7.a(j2Var.c(), j2Var.b(), (Context) w2.this);
                } else {
                    a7.a(j2Var.c(), j2Var.b(), (Context) w2.this);
                }
            } else {
                a7.a(j2Var.c(), j2Var.b(), (Context) w2.this);
            }
        }
    }

    public w2() {
        this.communicatorTopics.add("adapter_initialization_status");
        this.communicatorTopics.add("network_sdk_version_updated");
    }

    public k getSdk() {
        x2 x2Var = this.a;
        if (x2Var != null) {
            return x2Var.h().o();
        }
        return null;
    }

    public void initialize(v2 v2Var) {
        setTitle(v2Var.g());
        x2 x2Var = new x2(v2Var, this);
        this.a = x2Var;
        x2Var.a((k2.a) new a(v2Var));
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.mediation_debugger_list_view);
        ListView listView = (ListView) findViewById(R.id.listView);
        this.f3567b = listView;
        listView.setAdapter(this.a);
    }

    public void onMessageReceived(AppLovinCommunicatorMessage appLovinCommunicatorMessage) {
        if (this.a.h().b().equals(appLovinCommunicatorMessage.getMessageData().getString("adapter_class", ""))) {
            this.a.k();
            this.a.c();
        }
    }
}
