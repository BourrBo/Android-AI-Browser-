package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class lt7 implements r14 {
    public static final lt7 a = new lt7();
    public static final ay1 b = new ay1("supportedFormats", ak7.i(ak7.f(xj7.class, new kj7(1))));
    public static final ay1 c = new ay1("durationMs", ak7.i(ak7.f(xj7.class, new kj7(2))));
    public static final ay1 d = new ay1("errorCode", ak7.i(ak7.f(xj7.class, new kj7(3))));
    public static final ay1 e = new ay1("allowManualInput", ak7.i(ak7.f(xj7.class, new kj7(4))));

    @Override // com.aibrowser.runtime.ar1
    public final void a(Object obj, Object obj2) {
        k88 k88Var = (k88) obj;
        s14 s14Var = (s14) obj2;
        s14Var.a(b, k88Var.a);
        s14Var.a(c, k88Var.b);
        s14Var.a(d, k88Var.c);
        s14Var.a(e, k88Var.d);
    }
}
