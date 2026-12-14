package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class be0 implements m11 {
    public static final w1 k = new w1(0);

    public static final Throwable a(Throwable th, m64 m64Var, eu5 eu5Var, t92 t92Var) {
        if (m64Var == null) {
            return th;
        }
        jd8.b(th, new f30((Object) t92Var, (Object) eu5Var, (Object) m64Var, (byte) 10));
        return th;
    }

    public static final d14 b(m64 m64Var, eu5 eu5Var) {
        return new d14((byte) 3, m64Var, eu5Var, false);
    }

    public static final void c(eu5 eu5Var, dw dwVar, int i) {
        while (true) {
            int i2 = eu5Var.v;
            if (i > i2 && i < eu5Var.u) {
                return;
            }
            if (i2 == 0 && i == 0) {
                return;
            }
            eu5Var.L();
            if (eu5Var.x(eu5Var.v)) {
                dwVar.q();
            }
            eu5Var.i();
        }
    }
}
