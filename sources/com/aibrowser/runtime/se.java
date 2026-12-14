package com.aibrowser.runtime;

import com.google.ai.edge.litertlm.R;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class se implements o82 {
    public final /* synthetic */ byte k = 0;
    public final /* synthetic */ boolean l;
    public final /* synthetic */ Object m;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ se(lq3 lq3Var, int i, int i2) {
        this.m = lq3Var;
        this.l = i2;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        int i;
        int i2;
        String strC;
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        Object obj3 = this.m;
        boolean z = this.l;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                ve.b((lq3) obj3, (z92) obj, hw2.z(1), z ? 1 : 0);
                break;
            case 1:
                ((Integer) obj2).getClass();
                uc0.s(z, (fx3) obj3, (z92) obj, hw2.z(1));
                break;
            default:
                String str = (String) obj3;
                z92 z92Var = (z92) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!z92Var.N(1 & iIntValue, (iIntValue & 3) != 2)) {
                    z92Var.Q();
                } else {
                    if (!z) {
                        if (str != null) {
                            z92Var.W(-1120112845);
                            strC = ao2.C(R.string.search_domain_active, new Object[]{str}, z92Var);
                            z92Var.p(false);
                        } else {
                            i = -1120009181;
                            i2 = R.string.search_domain_help;
                        }
                        mb6.b(strC, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var, 0, 0, 262142);
                    } else {
                        i = -1120230304;
                        i2 = R.string.search_domain_invalid;
                    }
                    strC = l8.h(z92Var, i, i2, z92Var, false);
                    mb6.b(strC, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var, 0, 0, 262142);
                }
                break;
        }
        return nm6Var;
    }

    public /* synthetic */ se(boolean z, fx3 fx3Var, int i) {
        this.l = z;
        this.m = fx3Var;
    }

    public /* synthetic */ se(boolean z, String str) {
        this.l = z;
        this.m = str;
    }
}
