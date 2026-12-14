package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class e46 {
    public final x75 a;
    public final g9 b = new g9((byte) 11);
    public final ek1 c = new ek1((byte) 6);

    public e46(x75 x75Var) {
        this.a = x75Var;
    }

    public final Object a(String str, long j, x26 x26Var) {
        Object objB = ke8.b(x26Var, new f9((byte) 1, j, str), this.a, false, true);
        return objB == e31.k ? objB : nm6.a;
    }

    public final Object b(h11 h11Var) {
        Object objB = ke8.b(h11Var, new xn5((byte) 10), this.a, false, true);
        return objB == e31.k ? objB : nm6.a;
    }

    public final Object c(String str, h11 h11Var) {
        return ke8.b(h11Var, new h30(str, (byte) 18), this.a, true, false);
    }

    public final Object d(f46 f46Var, h11 h11Var) {
        Object objB = ke8.b(h11Var, new d46(this, f46Var, (byte) 1), this.a, false, true);
        return objB == e31.k ? objB : nm6.a;
    }
}
