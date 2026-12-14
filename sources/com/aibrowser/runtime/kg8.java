package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class kg8 implements r14 {
    public static final kg8 a = new kg8();
    public static final ay1 b = new ay1("inferenceCommonLogEvent", ak7.i(ak7.h(lq7.class, new yp7(1))));
    public static final ay1 c = new ay1("imageInfo", ak7.i(ak7.h(lq7.class, new yp7(2))));
    public static final ay1 d = new ay1("recognizerOptions", ak7.i(ak7.h(lq7.class, new yp7(3))));

    @Override // com.aibrowser.runtime.ar1
    public final void a(Object obj, Object obj2) {
        wq8 wq8Var = (wq8) obj;
        s14 s14Var = (s14) obj2;
        s14Var.a(b, wq8Var.a);
        s14Var.a(c, wq8Var.b);
        s14Var.a(d, wq8Var.c);
    }
}
