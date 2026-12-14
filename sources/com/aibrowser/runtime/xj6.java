package com.aibrowser.runtime;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class xj6 {
    public static final xj6 d = new xj6(lq1.k, mq1.k, null);
    public final List a;
    public final Map b;
    public final xj6 c;

    public xj6(List list, Map map, xj6 xj6Var) {
        this.a = list;
        this.b = map;
        this.c = xj6Var;
    }

    public final c03 a(int i) {
        c03 c03Var = (c03) this.b.get(Integer.valueOf(i));
        if (c03Var != null) {
            return c03Var;
        }
        xj6 xj6Var = this.c;
        if (xj6Var != null) {
            return xj6Var.a(i);
        }
        return null;
    }
}
