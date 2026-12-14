package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class p04 extends lc1 {
    public final /* synthetic */ byte m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p04(zr5 zr5Var, byte b) {
        super(zr5Var);
        this.m = b;
    }

    @Override // com.aibrowser.runtime.kc1, com.aibrowser.runtime.s43
    public final boolean p0() {
        switch (this.m) {
            case 0:
                return false;
            default:
                return true;
        }
    }

    @Override // com.aibrowser.runtime.kc1
    public final kc1 z0(zr5 zr5Var) {
        switch (this.m) {
            case 0:
                return new p04(zr5Var, (byte) 0);
            default:
                return new p04(zr5Var, (byte) 1);
        }
    }
}
