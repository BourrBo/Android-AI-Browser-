package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class j68 implements r14 {
    public static final j68 a = new j68();
    public static final ay1 b = new ay1("durationMs", ak7.i(ak7.h(lq7.class, new yp7(1))));
    public static final ay1 c = new ay1("errorCode", ak7.i(ak7.h(lq7.class, new yp7(2))));
    public static final ay1 d = new ay1("isColdCall", ak7.i(ak7.h(lq7.class, new yp7(3))));
    public static final ay1 e = new ay1("autoManageModelOnBackground", ak7.i(ak7.h(lq7.class, new yp7(4))));
    public static final ay1 f = new ay1("autoManageModelOnLowMemory", ak7.i(ak7.h(lq7.class, new yp7(5))));
    public static final ay1 g = new ay1("isNnApiEnabled", ak7.i(ak7.h(lq7.class, new yp7(6))));
    public static final ay1 h = new ay1("eventsCount", ak7.i(ak7.h(lq7.class, new yp7(7))));
    public static final ay1 i = new ay1("otherErrors", ak7.i(ak7.h(lq7.class, new yp7(8))));
    public static final ay1 j = new ay1("remoteConfigValueForAcceleration", ak7.i(ak7.h(lq7.class, new yp7(9))));
    public static final ay1 k = new ay1("isAccelerated", ak7.i(ak7.h(lq7.class, new yp7(10))));

    @Override // com.aibrowser.runtime.ar1
    public final void a(Object obj, Object obj2) {
        mm8 mm8Var = (mm8) obj;
        s14 s14Var = (s14) obj2;
        s14Var.a(b, mm8Var.a);
        s14Var.a(c, mm8Var.b);
        s14Var.a(d, mm8Var.c);
        s14Var.a(e, mm8Var.d);
        s14Var.a(f, mm8Var.e);
        s14Var.a(g, null);
        s14Var.a(h, null);
        s14Var.a(i, null);
        s14Var.a(j, null);
        s14Var.a(k, null);
    }
}
