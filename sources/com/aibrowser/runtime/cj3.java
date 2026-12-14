package com.aibrowser.runtime;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class cj3 extends gb {
    @Override // com.aibrowser.runtime.gb
    public final long b(qz3 qz3Var, long j) {
        ij3 ij3VarW0 = qz3Var.W0();
        ij3VarW0.getClass();
        long j2 = ij3VarW0.F;
        return c34.f((((long) Float.floatToRawIntBits((int) (j2 & 4294967295L))) & 4294967295L) | (Float.floatToRawIntBits((int) (j2 >> 32)) << 32), j);
    }

    @Override // com.aibrowser.runtime.gb
    public final Map c(qz3 qz3Var) {
        ij3 ij3VarW0 = qz3Var.W0();
        ij3VarW0.getClass();
        return ij3VarW0.A0().c();
    }

    @Override // com.aibrowser.runtime.gb
    public final int d(qz3 qz3Var, cb cbVar) {
        ij3 ij3VarW0 = qz3Var.W0();
        ij3VarW0.getClass();
        return ij3VarW0.W(cbVar);
    }
}
