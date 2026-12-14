package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class qz1 extends um4 {
    public final /* synthetic */ byte p;

    public qz1(int i, int i2, byte b) {
        this.p = b;
        switch (b) {
            case 1:
                j0((((long) i2) & 4294967295L) | (((long) i) << 32));
                break;
            default:
                j0((((long) i2) & 4294967295L) | (((long) i) << 32));
                break;
        }
    }

    @Override // com.aibrowser.runtime.um4
    public final int W(cb cbVar) {
        switch (this.p) {
        }
        return Integer.MIN_VALUE;
    }

    @Override // com.aibrowser.runtime.um4
    public final void h0(long j, float f, k82 k82Var) {
        byte b = this.p;
    }

    private final void n0(long j, float f, k82 k82Var) {
    }

    private final void p0(long j, float f, k82 k82Var) {
    }
}
