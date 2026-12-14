package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class mz implements r14 {
    public static final mz a = new mz();
    public static final ay1 b = ay1.c("requestTimeMs");
    public static final ay1 c = ay1.c("requestUptimeMs");
    public static final ay1 d = ay1.c("clientInfo");
    public static final ay1 e = ay1.c("logSource");
    public static final ay1 f = ay1.c("logSourceName");
    public static final ay1 g = ay1.c("logEvent");
    public static final ay1 h = ay1.c("qosTier");

    @Override // com.aibrowser.runtime.ar1
    public final void a(Object obj, Object obj2) {
        ji3 ji3Var = (ji3) obj;
        s14 s14Var = (s14) obj2;
        s14Var.d(b, ((b00) ji3Var).a);
        b00 b00Var = (b00) ji3Var;
        s14Var.d(c, b00Var.b);
        s14Var.a(d, b00Var.c);
        s14Var.a(e, b00Var.d);
        s14Var.a(f, b00Var.e);
        s14Var.a(g, b00Var.f);
        s14Var.a(h, cy4.k);
    }
}
