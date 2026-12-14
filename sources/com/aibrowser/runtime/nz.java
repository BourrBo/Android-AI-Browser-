package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class nz implements r14 {
    public static final nz a = new nz();
    public static final ay1 b = ay1.c("networkType");
    public static final ay1 c = ay1.c("mobileSubtype");

    @Override // com.aibrowser.runtime.ar1
    public final void a(Object obj, Object obj2) {
        jy3 jy3Var = (jy3) obj;
        s14 s14Var = (s14) obj2;
        s14Var.a(b, ((d00) jy3Var).a);
        s14Var.a(c, ((d00) jy3Var).b);
    }
}
