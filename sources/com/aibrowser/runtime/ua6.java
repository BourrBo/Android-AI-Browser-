package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class ua6 {
    public p53 a;
    public wc1 b;
    public g42 c;
    public jc6 d;
    public Object e;
    public final hi4 f = ip2.A(Boolean.TRUE);
    public long g = 0;

    public ua6(p53 p53Var, wc1 wc1Var, g42 g42Var, jc6 jc6Var, Object obj) {
        this.a = p53Var;
        this.b = wc1Var;
        this.c = g42Var;
        this.d = jc6Var;
        this.e = obj;
    }

    public static void a(ua6 ua6Var, p53 p53Var, wc1 wc1Var, jc6 jc6Var, int i) {
        if ((i & 1) != 0) {
            p53Var = ua6Var.a;
        }
        if ((i & 2) != 0) {
            wc1Var = ua6Var.b;
        }
        g42 g42Var = ua6Var.c;
        if ((i & 8) != 0) {
            jc6Var = ua6Var.d;
        }
        Object obj = ua6Var.e;
        p53 p53Var2 = ua6Var.a;
        hi4 hi4Var = ua6Var.f;
        if (p53Var == p53Var2 && qp2.o(wc1Var, ua6Var.b) && qp2.o(g42Var, ua6Var.c) && qp2.o(jc6Var, ua6Var.d)) {
            if (qp2.o(obj, ua6Var.e)) {
                return;
            }
            ua6Var.e = obj;
            hi4Var.setValue(Boolean.TRUE);
            return;
        }
        ua6Var.a = p53Var;
        ua6Var.b = wc1Var;
        ua6Var.c = g42Var;
        ua6Var.d = jc6Var;
        hi4Var.setValue(Boolean.TRUE);
    }
}
