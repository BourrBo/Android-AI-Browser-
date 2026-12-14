package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class dg4 extends x26 implements o82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ eg4 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dg4(eg4 eg4Var, g11 g11Var, byte b) {
        super(2, g11Var);
        this.k = b;
        this.l = eg4Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        byte b = this.k;
        eg4 eg4Var = this.l;
        switch (b) {
            case 0:
                return new dg4(eg4Var, g11Var, (byte) 0);
            default:
                return new dg4(eg4Var, g11Var, (byte) 1);
        }
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        f12 f12Var = (f12) obj;
        g11 g11Var = (g11) obj2;
        switch (b) {
            case 0:
                ((dg4) create(f12Var, g11Var)).invokeSuspend(nm6Var);
                break;
            default:
                ((dg4) create(f12Var, g11Var)).invokeSuspend(nm6Var);
                break;
        }
        return nm6Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        eg4 eg4Var = this.l;
        switch (b) {
            case 0:
                et2.M(obj);
                eg4Var.i.l(new Integer(0));
                break;
            default:
                et2.M(obj);
                eg4Var.h.l(new Integer(0));
                break;
        }
        return nm6Var;
    }
}
