package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class u44 extends kq3 implements dm3 {
    public k82 y;
    public long z;

    @Override // com.aibrowser.runtime.kq3
    public final boolean T0() {
        return true;
    }

    @Override // com.aibrowser.runtime.dm3
    public final void b(long j) {
        if (eo2.a(this.z, j)) {
            return;
        }
        this.y.A(new eo2(j));
        this.z = j;
    }
}
