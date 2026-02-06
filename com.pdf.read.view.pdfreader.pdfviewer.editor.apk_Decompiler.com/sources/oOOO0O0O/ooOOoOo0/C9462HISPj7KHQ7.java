package oOOO0O0O.oOOOOoo0;

import android.content.Intent;
import android.os.Bundle;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import zendesk.commonui.i;

/* renamed from: oOOO0O0O.oOOOOoo0.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C9462HISPj7KHQ7 {
    private static String a = "ZENDESK_UI_CONFIG";

    public static void BsUTWEAMAI(Intent intent, i iVar) {
        intent.putExtra(a, iVar);
    }

    public static i DxDJysLV5r(Map map) {
        if (map == null || !map.containsKey(a)) {
            return null;
        }
        Object obj = map.get(a);
        if (i.class.isInstance(obj)) {
            return (i) obj;
        }
        return null;
    }

    public static ArrayList HISPj7KHQ7(List list, i iVar) {
        ArrayList arrayList = new ArrayList(list);
        if (eyd3OXAZgV(iVar.getClass(), list) == null) {
            arrayList.add(iVar);
        }
        return arrayList;
    }

    public static void R7N8DF4OVS(Map map, i iVar) {
        map.put(a, iVar);
    }

    public static i Wja3o2vx62(Bundle bundle, Class cls) {
        if (bundle == null || !bundle.containsKey(a)) {
            return null;
        }
        Serializable serializable = bundle.getSerializable(a);
        if (cls.isInstance(serializable)) {
            return (i) serializable;
        }
        return null;
    }

    public static i eyd3OXAZgV(Class cls, List list) {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            i iVar = (i) it2.next();
            if (cls.isInstance(iVar)) {
                return iVar;
            }
        }
        return null;
    }
}
