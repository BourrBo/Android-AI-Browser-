package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class jf2 implements o82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ zf2 l;
    public final /* synthetic */ hf2 m;

    public /* synthetic */ jf2(zf2 zf2Var, hf2 hf2Var, int i, byte b) {
        this.k = b;
        this.l = zf2Var;
        this.m = hf2Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        hf2 hf2Var = this.m;
        zf2 zf2Var = this.l;
        z92 z92Var = (z92) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                xf2.c(zf2Var, hf2Var, z92Var, hw2.z(1));
                break;
            default:
                xf2.h(zf2Var, hf2Var, z92Var, hw2.z(1));
                break;
        }
        return nm6Var;
    }
}
