package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class y85 implements e12 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ oz5 l;

    public /* synthetic */ y85(oz5 oz5Var, byte b) {
        this.k = b;
        this.l = oz5Var;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005d  */
    /* JADX WARN: Code duplicated, block: B:9:0x0022  */
    @Override // com.aibrowser.runtime.e12
    public final Object f0(f12 f12Var, g11 g11Var) {
        w85 w85Var;
        e95 e95Var;
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        oz5 oz5Var = this.l;
        e31 e31Var = e31.k;
        switch (b) {
            case 0:
                if (g11Var instanceof w85) {
                    w85Var = (w85) g11Var;
                    int i = w85Var.l;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        w85Var.l = i - Integer.MIN_VALUE;
                    } else {
                        w85Var = new w85(this, g11Var);
                    }
                } else {
                    w85Var = new w85(this, g11Var);
                }
                Object obj = w85Var.k;
                int i2 = w85Var.l;
                if (i2 == 0) {
                    et2.M(obj);
                    mj0 mj0Var = new mj0(f12Var, (byte) 11);
                    w85Var.l = 1;
                    return oz5Var.f0(mj0Var, w85Var) == e31Var ? e31Var : nm6Var;
                }
                if (i2 == 1) {
                    et2.M(obj);
                    return nm6Var;
                }
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                if (g11Var instanceof e95) {
                    e95Var = (e95) g11Var;
                    int i3 = e95Var.l;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        e95Var.l = i3 - Integer.MIN_VALUE;
                    } else {
                        e95Var = new e95(this, g11Var);
                    }
                } else {
                    e95Var = new e95(this, g11Var);
                }
                Object obj2 = e95Var.k;
                int i4 = e95Var.l;
                if (i4 == 0) {
                    et2.M(obj2);
                    mj0 mj0Var2 = new mj0(f12Var, (byte) 13);
                    e95Var.l = 1;
                    return oz5Var.f0(mj0Var2, e95Var) == e31Var ? e31Var : nm6Var;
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
