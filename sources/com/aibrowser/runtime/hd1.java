package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public interface hd1 {
    static b20 a(hd1 hd1Var) {
        return new b20("SEQUENCE OF", 0, 16L, new sj3(hd1Var, (byte) 16), false, null, false);
    }

    static b20 b(hd1 hd1Var, long j) {
        hd1Var.getClass();
        return new b20("EXPLICIT", 128, j, new ba1(hd1Var, (Object) null, (byte) 2), false, null, false);
    }

    void c(ld1 ld1Var, Object obj);

    boolean d(id1 id1Var);

    Object e(kd1 kd1Var);
}
