package com.aibrowser.runtime;

import com.google.ai.edge.litertlm.R;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class th5 implements p82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ ki5 l;

    public /* synthetic */ th5(ki5 ki5Var, byte b) {
        this.k = b;
        this.l = ki5Var;
    }

    @Override // com.aibrowser.runtime.p82
    public final Object f(Object obj, Object obj2, Object obj3) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        ki5 ki5Var = this.l;
        switch (b) {
            case 0:
                z92 z92Var = (z92) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((h83) obj).getClass();
                if (!z92Var.N(iIntValue & 1, (iIntValue & 17) != 16)) {
                    z92Var.Q();
                } else {
                    bt7.H(ki5Var.x, z92Var, 0);
                }
                break;
            default:
                z92 z92Var2 = (z92) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((ma5) obj).getClass();
                if (!z92Var2.N(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    z92Var2.Q();
                } else {
                    mb6.b(ao2.B(ki5Var.C == lz0.l ? R.string.search_connector_checking : ki5Var.G != null ? R.string.search_connector_update : R.string.search_connector_add, z92Var2), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var2, 0, 0, 262142);
                }
                break;
        }
        return nm6Var;
    }
}
