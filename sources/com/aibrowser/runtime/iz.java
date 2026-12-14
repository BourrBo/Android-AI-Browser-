package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class iz implements r14 {
    public static final iz a = new iz();
    public static final ay1 b = ay1.c("sdkVersion");
    public static final ay1 c = ay1.c("model");
    public static final ay1 d = ay1.c("hardware");
    public static final ay1 e = ay1.c("device");
    public static final ay1 f = ay1.c("product");
    public static final ay1 g = ay1.c("osBuild");
    public static final ay1 h = ay1.c("manufacturer");
    public static final ay1 i = ay1.c("fingerprint");
    public static final ay1 j = ay1.c("locale");
    public static final ay1 k = ay1.c("country");
    public static final ay1 l = ay1.c("mccMnc");
    public static final ay1 m = ay1.c("applicationBuild");

    @Override // com.aibrowser.runtime.ar1
    public final void a(Object obj, Object obj2) {
        xc xcVar = (xc) obj;
        s14 s14Var = (s14) obj2;
        s14Var.a(b, ((rz) xcVar).a);
        rz rzVar = (rz) xcVar;
        s14Var.a(c, rzVar.b);
        s14Var.a(d, rzVar.c);
        s14Var.a(e, rzVar.d);
        s14Var.a(f, rzVar.e);
        s14Var.a(g, rzVar.f);
        s14Var.a(h, rzVar.g);
        s14Var.a(i, rzVar.h);
        s14Var.a(j, rzVar.i);
        s14Var.a(k, rzVar.j);
        s14Var.a(l, rzVar.k);
        s14Var.a(m, rzVar.l);
    }
}
