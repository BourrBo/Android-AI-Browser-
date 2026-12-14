package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class kz4 implements iq5, e12, r92 {
    private final bt2 job;
    public final /* synthetic */ lq5 k;

    public kz4(lq5 lq5Var, vx5 vx5Var) {
        this.k = lq5Var;
        this.job = vx5Var;
    }

    @Override // com.aibrowser.runtime.r92
    public final e12 U(u21 u21Var, int i, kd0 kd0Var) {
        return y75.x(this, u21Var, i, kd0Var);
    }

    @Override // com.aibrowser.runtime.iq5
    public final List e() {
        return this.k.e();
    }

    @Override // com.aibrowser.runtime.e12
    public final Object f0(f12 f12Var, g11 g11Var) {
        this.k.f0(f12Var, g11Var);
        return e31.k;
    }
}
