package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class l56 {
    public final pt8 a = new pt8();

    public l56(ln3 ln3Var) {
        ev6 ev6Var = new ev6(new ev6(this));
        pt8 pt8Var = (pt8) ln3Var.l;
        pt8Var.b.a(new y28(m56.a, ev6Var));
        pt8Var.k();
    }

    public final boolean a(Exception exc) {
        pt8 pt8Var = this.a;
        pt8Var.getClass();
        ip2.j("Exception must not be null", exc);
        synchronized (pt8Var.a) {
            try {
                if (pt8Var.c) {
                    return false;
                }
                pt8Var.c = true;
                pt8Var.f = exc;
                pt8Var.b.b(pt8Var);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public l56() {
    }
}
