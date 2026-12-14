package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class q75 implements e12 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ e12 l;

    public /* synthetic */ q75(e12 e12Var, byte b) {
        this.k = b;
        this.l = e12Var;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005c  */
    /* JADX WARN: Code duplicated, block: B:9:0x0022  */
    @Override // com.aibrowser.runtime.e12
    public final Object f0(f12 f12Var, g11 g11Var) {
        o75 o75Var;
        d85 d85Var;
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        e12 e12Var = this.l;
        e31 e31Var = e31.k;
        switch (b) {
            case 0:
                if (g11Var instanceof o75) {
                    o75Var = (o75) g11Var;
                    int i = o75Var.l;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        o75Var.l = i - Integer.MIN_VALUE;
                    } else {
                        o75Var = new o75(this, g11Var);
                    }
                } else {
                    o75Var = new o75(this, g11Var);
                }
                Object obj = o75Var.k;
                int i2 = o75Var.l;
                if (i2 == 0) {
                    et2.M(obj);
                    mj0 mj0Var = new mj0(f12Var, (byte) 6);
                    o75Var.l = 1;
                    return e12Var.f0(mj0Var, o75Var) == e31Var ? e31Var : nm6Var;
                }
                if (i2 == 1) {
                    et2.M(obj);
                    return nm6Var;
                }
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                if (g11Var instanceof d85) {
                    d85Var = (d85) g11Var;
                    int i3 = d85Var.l;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        d85Var.l = i3 - Integer.MIN_VALUE;
                    } else {
                        d85Var = new d85(this, g11Var);
                    }
                } else {
                    d85Var = new d85(this, g11Var);
                }
                Object obj2 = d85Var.k;
                int i4 = d85Var.l;
                if (i4 == 0) {
                    et2.M(obj2);
                    mj0 mj0Var2 = new mj0(f12Var, (byte) 7);
                    d85Var.l = 1;
                    return e12Var.f0(mj0Var2, d85Var) == e31Var ? e31Var : nm6Var;
                }
                if (i4 == 1) {
                    et2.M(obj2);
                    return nm6Var;
                }
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
