package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class df6 implements eq4 {
    public final int k;

    public df6(int i) {
        this.k = i;
    }

    @Override // com.aibrowser.runtime.eq4
    public final long M(zn2 zn2Var, long j, p53 p53Var, long j2) {
        int i = (int) (j2 >> 32);
        int iC = ((zn2Var.c() - i) / 2) + zn2Var.a;
        if (iC < 0) {
            iC = zn2Var.a;
        } else if (iC + i > ((int) (j >> 32))) {
            iC = zn2Var.c - i;
        }
        int i2 = zn2Var.b - ((int) (j2 & 4294967295L));
        int i3 = this.k;
        int i4 = i2 - i3;
        if (i4 < 0) {
            i4 = zn2Var.d + i3;
        }
        return (((long) iC) << 32) | (((long) i4) & 4294967295L);
    }
}
