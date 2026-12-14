package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class sg6 implements k82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ pg6 l;

    public /* synthetic */ sg6(pg6 pg6Var, byte b) {
        this.k = b;
        this.l = pg6Var;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        byte b = this.k;
        pg6 pg6Var = this.l;
        switch (b) {
            case 0:
                return new dj(pg6Var, (byte) 8);
            default:
                return new dj((rg6) pg6Var, (byte) 9);
        }
    }
}
