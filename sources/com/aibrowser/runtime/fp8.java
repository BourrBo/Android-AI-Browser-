package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class fp8 {
    public static final int b(gj3 gj3Var, cb cbVar) {
        gj3 gj3VarT0 = gj3Var.t0();
        if (gj3VarT0 == null) {
            rl2.b("Child of " + gj3Var + " cannot be null when calculating alignment line");
        }
        if (gj3Var.A0().c().containsKey(cbVar)) {
            Integer num = (Integer) gj3Var.A0().c().get(cbVar);
            if (num != null) {
                return num.intValue();
            }
        } else {
            int iW = gj3VarT0.W(cbVar);
            if (iW != Integer.MIN_VALUE) {
                boolean z = gj3Var.x;
                boolean z2 = gj3Var.y;
                gj3VarT0.x = true;
                gj3Var.y = true;
                gj3Var.L0();
                gj3VarT0.x = z;
                gj3Var.y = z2;
                return iW + ((int) (cbVar instanceof fg2 ? gj3VarT0.E0() & 4294967295L : gj3VarT0.E0() >> 32));
            }
        }
        return Integer.MIN_VALUE;
    }
}
