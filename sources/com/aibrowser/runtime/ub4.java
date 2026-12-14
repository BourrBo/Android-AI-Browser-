package com.aibrowser.runtime;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ub4 implements hi0 {
    public final int k;
    public final float[] l;

    public ub4(rh0 rh0Var, int i) {
        this.l = rh0Var.n0();
        this.k = i;
    }

    @Override // com.aibrowser.runtime.hi0
    public final th0 G() {
        rh0 rh0Var = new rh0();
        rh0 rh0Var2 = new rh0();
        rh0Var2.k.clear();
        for (float f : this.l) {
            rh0Var2.f0(new yh0(f));
        }
        rh0Var.f0(rh0Var2);
        rh0Var.f0(bi0.j0(this.k));
        return rh0Var;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PDLineDashPattern{array=");
        sb.append(Arrays.toString(this.l));
        sb.append(", phase=");
        return gt2.k(sb, this.k, "}");
    }

    public ub4() {
        this.l = new float[0];
        this.k = 0;
    }
}
