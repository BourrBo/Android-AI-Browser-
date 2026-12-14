package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class da6 extends x26 implements k82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ y96 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ da6(y96 y96Var, g11 g11Var, byte b) {
        super(1, g11Var);
        this.k = b;
        this.l = y96Var;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        g11 g11Var = (g11) obj;
        switch (b) {
            case 0:
                ((da6) create(g11Var)).invokeSuspend(nm6Var);
                break;
            case 1:
                ((da6) create(g11Var)).invokeSuspend(nm6Var);
                break;
            default:
                ((da6) create(g11Var)).invokeSuspend(nm6Var);
                break;
        }
        return nm6Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(g11 g11Var) {
        byte b = this.k;
        y96 y96Var = this.l;
        switch (b) {
            case 0:
                return new da6(y96Var, g11Var, (byte) 0);
            case 1:
                return new da6(y96Var, g11Var, (byte) 1);
            default:
                return new da6(y96Var, g11Var, (byte) 2);
        }
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        y96 y96Var = this.l;
        switch (b) {
            case 0:
                et2.M(obj);
                y96Var.c();
                break;
            case 1:
                et2.M(obj);
                y96Var.a(y96Var.B);
                break;
            default:
                et2.M(obj);
                y96Var.o();
                break;
        }
        return nm6Var;
    }
}
