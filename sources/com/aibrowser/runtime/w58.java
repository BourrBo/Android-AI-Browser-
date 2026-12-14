package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class w58 implements r14 {
    public static final w58 a = new w58();
    public static final ay1 b = new ay1("imageFormat", ak7.i(ak7.h(lq7.class, new yp7(1))));
    public static final ay1 c = new ay1("originalImageSize", ak7.i(ak7.h(lq7.class, new yp7(2))));
    public static final ay1 d = new ay1("compressedImageSize", ak7.i(ak7.h(lq7.class, new yp7(3))));
    public static final ay1 e = new ay1("isOdmlImage", ak7.i(ak7.h(lq7.class, new yp7(4))));

    @Override // com.aibrowser.runtime.ar1
    public final void a(Object obj, Object obj2) {
        hm8 hm8Var = (hm8) obj;
        s14 s14Var = (s14) obj2;
        s14Var.a(b, hm8Var.a);
        s14Var.a(c, hm8Var.b);
        s14Var.a(d, null);
        s14Var.a(e, null);
    }
}
