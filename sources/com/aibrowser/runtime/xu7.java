package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class xu7 implements r14 {
    public static final xu7 a = new xu7();
    public static final ay1 b = new ay1("durationMs", ak7.i(ak7.g(zj7.class, new mj7(1))));
    public static final ay1 c = new ay1("imageSource", ak7.i(ak7.g(zj7.class, new mj7(2))));
    public static final ay1 d = new ay1("imageFormat", ak7.i(ak7.g(zj7.class, new mj7(3))));
    public static final ay1 e = new ay1("imageByteSize", ak7.i(ak7.g(zj7.class, new mj7(4))));
    public static final ay1 f = new ay1("imageWidth", ak7.i(ak7.g(zj7.class, new mj7(5))));
    public static final ay1 g = new ay1("imageHeight", ak7.i(ak7.g(zj7.class, new mj7(6))));
    public static final ay1 h = new ay1("rotationDegrees", ak7.i(ak7.g(zj7.class, new mj7(7))));

    @Override // com.aibrowser.runtime.ar1
    public final void a(Object obj, Object obj2) {
        s78 s78Var = (s78) obj;
        s14 s14Var = (s14) obj2;
        s14Var.a(b, s78Var.a);
        s14Var.a(c, s78Var.b);
        s14Var.a(d, s78Var.c);
        s14Var.a(e, s78Var.d);
        s14Var.a(f, s78Var.e);
        s14Var.a(g, s78Var.f);
        s14Var.a(h, s78Var.g);
    }
}
