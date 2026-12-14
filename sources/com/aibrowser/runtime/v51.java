package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class v51 extends x26 implements o82 {
    public final /* synthetic */ byte k;
    public /* synthetic */ Object l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v51(int i, g11 g11Var, byte b) {
        super(i, g11Var);
        this.k = b;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        switch (this.k) {
            case 0:
                v51 v51Var = new v51(2, g11Var, (byte) 0);
                v51Var.l = obj;
                return v51Var;
            case 1:
                v51 v51Var2 = new v51(2, g11Var, (byte) 1);
                v51Var2.l = obj;
                return v51Var2;
            default:
                v51 v51Var3 = new v51(2, g11Var, (byte) 2);
                v51Var3.l = obj;
                return v51Var3;
        }
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        switch (b) {
            case 0:
                return ((v51) create((sy5) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 1:
                return ((v51) create((v05) obj, (g11) obj2)).invokeSuspend(nm6Var);
            default:
                return ((v51) create((pq5) obj, (g11) obj2)).invokeSuspend(nm6Var);
        }
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        switch (this.k) {
            case 0:
                et2.M(obj);
                return Boolean.valueOf(!(((sy5) this.l) instanceof gz1));
            case 1:
                et2.M(obj);
                return Boolean.valueOf(((v05) this.l) == v05.k);
            default:
                pq5 pq5Var = (pq5) this.l;
                et2.M(obj);
                return Boolean.valueOf(pq5Var != pq5.k);
        }
    }
}
