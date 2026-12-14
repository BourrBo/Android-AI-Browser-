package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class c83 extends x26 implements o82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ int l;
    public final /* synthetic */ bf5 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c83(bf5 bf5Var, int i, g11 g11Var, byte b) {
        super(2, g11Var);
        this.k = b;
        this.m = bf5Var;
        this.l = i;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        switch (this.k) {
            case 0:
                return new c83((d83) this.m, this.l, g11Var, (byte) 0);
            default:
                return new c83((nb3) this.m, this.l, g11Var, (byte) 1);
        }
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        je5 je5Var = (je5) obj;
        g11 g11Var = (g11) obj2;
        switch (b) {
            case 0:
                ((c83) create(je5Var, g11Var)).invokeSuspend(nm6Var);
                break;
            default:
                ((c83) create(je5Var, g11Var)).invokeSuspend(nm6Var);
                break;
        }
        return nm6Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        int i = this.l;
        bf5 bf5Var = this.m;
        switch (b) {
            case 0:
                et2.M(obj);
                d83 d83Var = (d83) bf5Var;
                ti tiVar = d83Var.d;
                if (((ei4) tiVar.b).g() != i || ((ei4) tiVar.c).g() != 0) {
                    v93 v93Var = d83Var.m;
                    v93Var.d();
                    v93Var.b = null;
                }
                tiVar.h(i, 0);
                tiVar.d = null;
                i63 i63Var = d83Var.j;
                if (i63Var != null) {
                    i63Var.k();
                }
                break;
            default:
                et2.M(obj);
                ((nb3) bf5Var).m(i);
                break;
        }
        return nm6Var;
    }
}
