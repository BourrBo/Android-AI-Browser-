package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class x70 extends kq3 implements o70, m53 {
    public j01 y;
    public boolean z;

    public static final c15 e1(x70 x70Var, qz3 qz3Var, f8 f8Var) {
        c15 c15Var;
        if (x70Var.x && x70Var.z) {
            qz3 qz3VarP = t60.P(x70Var);
            if (!qz3Var.Y0().x) {
                qz3Var = null;
            }
            if (qz3Var != null && (c15Var = (c15) f8Var.a()) != null) {
                return v98.a(qz3VarP, qz3Var, c15Var);
            }
        }
        return null;
    }

    @Override // com.aibrowser.runtime.kq3
    public final boolean T0() {
        return false;
    }

    @Override // com.aibrowser.runtime.m53
    public final void j0(o53 o53Var) {
        this.z = true;
    }

    @Override // com.aibrowser.runtime.o70
    public final Object x0(qz3 qz3Var, f8 f8Var, h11 h11Var) {
        Object objE = qp2.E(new w70(this, qz3Var, f8Var, new f30(this, qz3Var, f8Var, (byte) 1), null), h11Var);
        return objE == e31.k ? objE : nm6.a;
    }
}
