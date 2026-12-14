package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ur0 implements sr0 {
    public int a;
    public int b;
    public long c;
    public int[] d;
    public final HashMap e = new HashMap();
    public HashMap f = new HashMap();

    public static int[] d(int i) {
        int[] iArr = new int[i];
        Arrays.fill(iArr, -1);
        return iArr;
    }

    @Override // com.aibrowser.runtime.sr0
    public final ArrayList a(int i) {
        int[] iArr;
        int i2 = (i < 0 || (iArr = this.d) == null || i >= iArr.length) ? -1 : iArr[i];
        if (i2 == -1) {
            return null;
        }
        if (i2 != Integer.MIN_VALUE) {
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(Integer.valueOf(i2));
            return arrayList;
        }
        List list = (List) this.e.get(Integer.valueOf(i));
        if (list == null) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList(list);
        Collections.sort(arrayList2);
        return arrayList2;
    }

    @Override // com.aibrowser.runtime.sr0
    public final int b(int i) {
        Integer num = (Integer) this.f.get(Integer.valueOf(i));
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public final void c(int i) {
        this.d = d(i + 1);
        for (Map.Entry entry : this.f.entrySet()) {
            if (this.d[((Integer) entry.getValue()).intValue()] == -1) {
                this.d[((Integer) entry.getValue()).intValue()] = ((Integer) entry.getKey()).intValue();
            } else {
                Object value = entry.getValue();
                HashMap map = this.e;
                List list = (List) map.get(value);
                List list2 = list;
                if (list == null) {
                    ArrayList arrayList = new ArrayList();
                    map.put(entry.getValue(), arrayList);
                    arrayList.add(Integer.valueOf(this.d[((Integer) entry.getValue()).intValue()]));
                    this.d[((Integer) entry.getValue()).intValue()] = Integer.MIN_VALUE;
                    list2 = arrayList;
                }
                list2.add(entry.getKey());
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("{");
        sb.append(this.a);
        sb.append(" ");
        return gt2.k(sb, this.b, "}");
    }
}
