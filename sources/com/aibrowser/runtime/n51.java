package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class n51 extends x26 implements o82 {
    public final /* synthetic */ byte k;
    public /* synthetic */ Object l;
    public final /* synthetic */ String m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n51(String str, g11 g11Var, byte b) {
        super(2, g11Var);
        this.k = b;
        this.m = str;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        switch (this.k) {
            case 0:
                n51 n51Var = new n51(this.m, g11Var, (byte) 0);
                n51Var.l = obj;
                return n51Var;
            default:
                n51 n51Var2 = new n51(this.m, g11Var, (byte) 1);
                n51Var2.l = obj;
                return n51Var2;
        }
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        yt3 yt3Var = (yt3) obj;
        g11 g11Var = (g11) obj2;
        switch (b) {
            case 0:
                ((n51) create(yt3Var, g11Var)).invokeSuspend(nm6Var);
                break;
            default:
                ((n51) create(yt3Var, g11Var)).invokeSuspend(nm6Var);
                break;
        }
        return nm6Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        String str = this.m;
        yt3 yt3Var = (yt3) this.l;
        switch (b) {
            case 0:
                et2.M(obj);
                gs4 gs4Var = o51.b;
                if (str != null) {
                    yt3Var.e(gs4Var, str);
                } else {
                    yt3Var.d(gs4Var);
                }
                break;
            default:
                et2.M(obj);
                yt3Var.e(is1.c, str);
                break;
        }
        return nm6Var;
    }
}
