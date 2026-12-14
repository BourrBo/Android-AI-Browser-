package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class e58 implements r14 {
    public static final e58 a = new e58();
    public static final ay1 b = new ay1("maxMs", ak7.i(ak7.h(lq7.class, new yp7(1))));
    public static final ay1 c = new ay1("minMs", ak7.i(ak7.h(lq7.class, new yp7(2))));
    public static final ay1 d = new ay1("avgMs", ak7.i(ak7.h(lq7.class, new yp7(3))));
    public static final ay1 e = new ay1("firstQuartileMs", ak7.i(ak7.h(lq7.class, new yp7(4))));
    public static final ay1 f = new ay1("medianMs", ak7.i(ak7.h(lq7.class, new yp7(5))));
    public static final ay1 g = new ay1("thirdQuartileMs", ak7.i(ak7.h(lq7.class, new yp7(6))));

    @Override // com.aibrowser.runtime.ar1
    public final void a(Object obj, Object obj2) {
        vl8 vl8Var = (vl8) obj;
        s14 s14Var = (s14) obj2;
        s14Var.a(b, vl8Var.a);
        s14Var.a(c, vl8Var.b);
        s14Var.a(d, vl8Var.c);
        s14Var.a(e, vl8Var.d);
        s14Var.a(f, vl8Var.e);
        s14Var.a(g, vl8Var.f);
    }
}
