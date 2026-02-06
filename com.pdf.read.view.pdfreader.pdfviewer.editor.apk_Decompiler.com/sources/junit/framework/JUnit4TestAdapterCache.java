package junit.framework;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import oOOO0O0O.oOOOOO.C9257eyd3OXAZgV;
import oOOO0O0O.oOo00O0O.C9756BsUTWEAMAI;
import oOOO0O0O.oOo00O0O.C9757DxDJysLV5r;
import oOOO0O0O.oOo00O0O.C9759Wja3o2vx62;
import oOOO0O0O.oOo00O0O.R7N8DF4OVS;
import oOOO0O0O.oOo00O0O.cWbN6pumKk;
import org.junit.runner.Description;

public class JUnit4TestAdapterCache extends HashMap<Description, C9756BsUTWEAMAI> {
    private static final JUnit4TestAdapterCache fInstance = new JUnit4TestAdapterCache();
    private static final long serialVersionUID = 1;

    public static JUnit4TestAdapterCache getDefault() {
        return fInstance;
    }

    public C9756BsUTWEAMAI asTest(Description description) {
        if (description.isSuite()) {
            return createTest(description);
        }
        if (!containsKey(description)) {
            put(description, createTest(description));
        }
        return (C9756BsUTWEAMAI) get(description);
    }

    public List<C9756BsUTWEAMAI> asTestList(Description description) {
        if (description.isTest()) {
            return Arrays.asList(new C9756BsUTWEAMAI[]{asTest(description)});
        }
        ArrayList arrayList = new ArrayList();
        Iterator<Description> it2 = description.getChildren().iterator();
        while (it2.hasNext()) {
            arrayList.add(asTest(it2.next()));
        }
        return arrayList;
    }

    public C9756BsUTWEAMAI createTest(Description description) {
        if (description.isTest()) {
            return new C9757DxDJysLV5r(description);
        }
        cWbN6pumKk cwbn6pumkk = new cWbN6pumKk(description.getDisplayName());
        Iterator<Description> it2 = description.getChildren().iterator();
        while (it2.hasNext()) {
            cwbn6pumkk.HISPj7KHQ7(asTest(it2.next()));
        }
        return cwbn6pumkk;
    }

    /* JADX WARNING: type inference failed for: r2v1, types: [oOOO0O0O.oOo00O0O.eyd3OXAZgV, java.lang.Object] */
    public C9257eyd3OXAZgV getNotifier(R7N8DF4OVS r7n8df4ovs, C9759Wja3o2vx62 wja3o2vx62) {
        C9257eyd3OXAZgV eyd3oxazgv = new C9257eyd3OXAZgV();
        eyd3oxazgv.HISPj7KHQ7(new Object());
        return eyd3oxazgv;
    }
}
