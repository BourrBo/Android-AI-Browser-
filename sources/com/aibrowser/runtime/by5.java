package com.aibrowser.runtime;

import java.io.Serializable;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class by5 {
    public static final a03 a;
    public static final a03 b;
    public static final a03 c;
    public static final a03 d;
    public static final wr5 e;

    static {
        g35 g35Var = f35.a;
        gy2 gy2VarB = g35Var.b(Object.class);
        List list = Collections.EMPTY_LIST;
        a = g35Var.k(gy2VarB, list, false);
        b = g35Var.k(g35Var.b(Object.class), list, true);
        c = g35Var.k(g35Var.b(Cloneable.class), list, false);
        d = g35Var.k(g35Var.b(Serializable.class), list, false);
        gy2 gy2VarB2 = g35Var.b(nm6.class);
        ke0 ke0Var = ke0.w;
        lq1 lq1Var = lq1.k;
        e = new wr5(gy2VarB2, lq1Var, false, lq1Var, null, false, false, false, null, ke0Var);
    }
}
