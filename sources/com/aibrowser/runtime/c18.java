package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class c18 implements r14 {
    public static final c18 a = new c18();
    public static final ay1 b = new ay1("errorCode", ak7.i(ak7.h(lq7.class, new yp7(1))));
    public static final ay1 c = new ay1("hasResult", ak7.i(ak7.h(lq7.class, new yp7(2))));
    public static final ay1 d = new ay1("isColdCall", ak7.i(ak7.h(lq7.class, new yp7(3))));
    public static final ay1 e = new ay1("imageInfo", ak7.i(ak7.h(lq7.class, new yp7(4))));
    public static final ay1 f = new ay1("recognizerOptions", ak7.i(ak7.h(lq7.class, new yp7(5))));

    @Override // com.aibrowser.runtime.ar1
    public final void a(Object obj, Object obj2) {
        wv7 wv7Var = (wv7) obj;
        s14 s14Var = (s14) obj2;
        s14Var.a(b, wv7Var.a);
        s14Var.a(c, null);
        s14Var.a(d, wv7Var.b);
        s14Var.a(e, null);
        s14Var.a(f, wv7Var.c);
    }
}
