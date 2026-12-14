package com.aibrowser.runtime;

import android.util.SparseArray;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class pt4 {
    public static final SparseArray a = new SparseArray();
    public static final HashMap b;

    static {
        HashMap map = new HashMap();
        b = map;
        map.put(ot4.k, 0);
        map.put(ot4.l, 1);
        map.put(ot4.m, 2);
        for (ot4 ot4Var : map.keySet()) {
            a.append(((Integer) b.get(ot4Var)).intValue(), ot4Var);
        }
    }

    public static int a(ot4 ot4Var) {
        Integer num = (Integer) b.get(ot4Var);
        if (num != null) {
            return num.intValue();
        }
        lw.o("PriorityMapping is missing known Priority value ", ot4Var);
        return 0;
    }

    public static ot4 b(int i) {
        ot4 ot4Var = (ot4) a.get(i);
        if (ot4Var != null) {
            return ot4Var;
        }
        lw.n(ps4.h(i, "Unknown Priority for value "));
        return null;
    }
}
