package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class f28 implements r14 {
    public static final f28 a = new f28();
    public static final ay1 b = new ay1("appId", ak7.i(ak7.g(zj7.class, new mj7(1))));
    public static final ay1 c = new ay1("appVersion", ak7.i(ak7.g(zj7.class, new mj7(2))));
    public static final ay1 d = new ay1("firebaseProjectId", ak7.i(ak7.g(zj7.class, new mj7(3))));
    public static final ay1 e = new ay1("mlSdkVersion", ak7.i(ak7.g(zj7.class, new mj7(4))));
    public static final ay1 f = new ay1("tfliteSchemaVersion", ak7.i(ak7.g(zj7.class, new mj7(5))));
    public static final ay1 g = new ay1("gcmSenderId", ak7.i(ak7.g(zj7.class, new mj7(6))));
    public static final ay1 h = new ay1("apiKey", ak7.i(ak7.g(zj7.class, new mj7(7))));
    public static final ay1 i = new ay1("languages", ak7.i(ak7.g(zj7.class, new mj7(8))));
    public static final ay1 j = new ay1("mlSdkInstanceId", ak7.i(ak7.g(zj7.class, new mj7(9))));
    public static final ay1 k = new ay1("isClearcutClient", ak7.i(ak7.g(zj7.class, new mj7(10))));
    public static final ay1 l = new ay1("isStandaloneMlkit", ak7.i(ak7.g(zj7.class, new mj7(11))));
    public static final ay1 m = new ay1("isJsonLogging", ak7.i(ak7.g(zj7.class, new mj7(12))));
    public static final ay1 n = new ay1("buildLevel", ak7.i(ak7.g(zj7.class, new mj7(13))));
    public static final ay1 o = new ay1("optionalModuleVersion", ak7.i(ak7.g(zj7.class, new mj7(14))));

    @Override // com.aibrowser.runtime.ar1
    public final void a(Object obj, Object obj2) {
        we8 we8Var = (we8) obj;
        s14 s14Var = (s14) obj2;
        s14Var.a(b, we8Var.a);
        s14Var.a(c, we8Var.b);
        s14Var.a(d, null);
        s14Var.a(e, we8Var.c);
        s14Var.a(f, we8Var.d);
        s14Var.a(g, null);
        s14Var.a(h, null);
        s14Var.a(i, we8Var.e);
        s14Var.a(j, we8Var.f);
        s14Var.a(k, we8Var.g);
        s14Var.a(l, we8Var.h);
        s14Var.a(m, we8Var.i);
        s14Var.a(n, we8Var.j);
        s14Var.a(o, we8Var.k);
    }
}
