package com.aibrowser.runtime;

import com.google.ai.edge.litertlm.R;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class al4 implements o82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ ml4 l;

    public /* synthetic */ al4(ml4 ml4Var, byte b) {
        this.k = b;
        this.l = ml4Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        ml4 ml4Var = this.l;
        switch (b) {
            case 0:
                z92 z92Var = (z92) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!z92Var.N(iIntValue & 1, (iIntValue & 3) != 2)) {
                    z92Var.Q();
                } else if (!ml4Var.h) {
                    z92Var.W(489406720);
                    li2.a(ev7.a(), ao2.B(R.string.pdf_ask_ai, z92Var), null, 0L, z92Var, 0, 12);
                    z92Var.p(false);
                } else {
                    z92Var.W(489284549);
                    ou4.a(ds3.W(iq3.k, 12.0f), 0L, 0.0f, 0L, 0, 0.0f, z92Var, 6, 62);
                    z92Var.p(false);
                }
                break;
            default:
                z92 z92Var2 = (z92) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!z92Var2.N(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    z92Var2.Q();
                } else {
                    mb6.b(ml4Var.b, null, 0L, 0L, null, 0L, null, 0L, 2, false, 1, 0, null, z92Var2, 0, 24960, 241662);
                }
                break;
        }
        return nm6Var;
    }
}
