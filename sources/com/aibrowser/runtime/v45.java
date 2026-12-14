package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class v45 extends w45 {
    public final /* synthetic */ im3 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ byte[] d;

    public v45(im3 im3Var, int i, byte[] bArr) {
        this.b = im3Var;
        this.c = i;
        this.d = bArr;
    }

    @Override // com.aibrowser.runtime.w45
    public final long a() {
        return this.c;
    }

    @Override // com.aibrowser.runtime.w45
    public final im3 b() {
        return this.b;
    }

    @Override // com.aibrowser.runtime.w45
    public final void d(nz4 nz4Var) {
        if (nz4Var.m) {
            lw.r("closed");
        } else {
            nz4Var.l.j0(this.c, this.d);
            nz4Var.a();
        }
    }
}
