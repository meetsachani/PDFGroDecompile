package oOOO0O0O.oO0OOoOo;

import java.util.ArrayList;
import java.util.List;

public class OooO0OO<T> {
    private List<T> objects;
    private List<Integer> revisionNumbers;

    private List<Integer> BsUTWEAMAI() {
        if (this.revisionNumbers == null) {
            this.revisionNumbers = new ArrayList();
        }
        return this.revisionNumbers;
    }

    private List<T> eyd3OXAZgV() {
        if (this.objects == null) {
            this.objects = new ArrayList();
        }
        return this.objects;
    }

    public int DxDJysLV5r(int i) {
        return BsUTWEAMAI().get(i).intValue();
    }

    public void HISPj7KHQ7(T t, int i) {
        eyd3OXAZgV().add(t);
        BsUTWEAMAI().add(Integer.valueOf(i));
    }

    public void R7N8DF4OVS(T t, int i) {
        int indexOf = eyd3OXAZgV().indexOf(t);
        if (indexOf > -1) {
            BsUTWEAMAI().set(indexOf, Integer.valueOf(i));
        }
    }

    public T Wja3o2vx62(int i) {
        return eyd3OXAZgV().get(i);
    }

    public int cWbN6pumKk() {
        return eyd3OXAZgV().size();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < eyd3OXAZgV().size(); i++) {
            if (i > 0) {
                sb.append("; ");
            }
            sb.append("object=");
            sb.append(eyd3OXAZgV().get(i));
            sb.append(", revisionNumber=");
            sb.append(DxDJysLV5r(i));
        }
        return sb.toString();
    }
}
