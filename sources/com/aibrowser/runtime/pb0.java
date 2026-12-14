package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class pb0 implements k82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ j84 l;

    public /* synthetic */ pb0(j84 j84Var, byte b) {
        this.k = b;
        this.l = j84Var;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        byte b = this.k;
        j84 j84Var = this.l;
        switch (b) {
            case 0:
                z72 z72Var = (z72) obj;
                z72Var.getClass();
                i8 i8Var = new i8(z72Var, (byte) 2);
                j84Var.getClass();
                j84Var.d(true, new ik3(i8Var, (byte) 29));
                return nm6.a;
            default:
                ((ej1) obj).getClass();
                return new ze(j84Var, (byte) 12);
        }
    }
}
