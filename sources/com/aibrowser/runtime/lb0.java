package com.aibrowser.runtime;

import com.google.ai.edge.litertlm.R;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class lb0 implements o82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ q90 l;

    public /* synthetic */ lb0(q90 q90Var, byte b) {
        this.k = b;
        this.l = q90Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        q90 q90Var = this.l;
        switch (b) {
            case 0:
                z92 z92Var = (z92) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!z92Var.N(iIntValue & 1, (iIntValue & 3) != 2)) {
                    z92Var.Q();
                } else {
                    li2.a(q90Var.d ? z38.a() : gn7.a(), ao2.B(q90Var.d ? R.string.browser_stop : R.string.browser_reload, z92Var), null, 0L, z92Var, 0, 12);
                }
                break;
            default:
                z92 z92Var2 = (z92) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!z92Var2.N(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    z92Var2.Q();
                } else {
                    li2.a(q90Var.i == hg4.k ? bq8.a() : kt7.a(), uc0.V(q90Var.i), qt5.h(iq3.k, 20.0f), 0L, z92Var2, 384, 8);
                }
                break;
        }
        return nm6Var;
    }
}
