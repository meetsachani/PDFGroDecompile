package com.ironsource;

import com.ironsource.sdk.utils.IronSourceStorageUtils;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONObject;

public class rn {
    private String a;

    public rn(String str) {
        this.a = str;
    }

    private vh a() throws Exception {
        vh vhVar = new vh(this.a, "metadata.json");
        if (!vhVar.exists()) {
            a(vhVar);
        }
        return vhVar;
    }

    public synchronized JSONObject b() throws Exception {
        return new JSONObject(IronSourceStorageUtils.readFile(a()));
    }

    private void a(vh vhVar) throws Exception {
        IronSourceStorageUtils.saveFile(new JSONObject().toString().getBytes(), vhVar.getPath());
    }

    public synchronized boolean b(String str, JSONObject jSONObject) throws Exception {
        JSONObject b2;
        try {
            b2 = b();
            JSONObject optJSONObject = b2.optJSONObject(str);
            if (optJSONObject != null) {
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    optJSONObject.putOpt(next, jSONObject.opt(next));
                }
            } else {
                b2.putOpt(str, jSONObject);
            }
        } catch (Throwable th) {
            throw th;
        }
        return a(b2);
    }

    public synchronized boolean a(String str) throws Exception {
        JSONObject b2 = b();
        if (!b2.has(str)) {
            return true;
        }
        b2.remove(str);
        return a(b2);
    }

    public synchronized boolean a(String str, JSONObject jSONObject) throws Exception {
        JSONObject b2;
        b2 = b();
        b2.put(str, jSONObject);
        return a(b2);
    }

    public boolean a(ArrayList<vh> arrayList) throws Exception {
        Iterator<vh> it2 = arrayList.iterator();
        boolean z = true;
        while (it2.hasNext()) {
            if (!a(it2.next().getName())) {
                z = false;
            }
        }
        return z;
    }

    private boolean a(JSONObject jSONObject) throws Exception {
        return IronSourceStorageUtils.saveFile(jSONObject.toString().getBytes(), a().getPath()) != 0;
    }
}
