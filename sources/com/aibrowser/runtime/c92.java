package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class c92 extends hb2 {
    public final /* synthetic */ byte e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c92(ci3 ci3Var, s sVar, byte b) {
        super(ci3Var, sVar);
        this.e = b;
    }

    @Override // com.aibrowser.runtime.hb2
    public final List h() {
        byte b = this.e;
        lq1 lq1Var = lq1.k;
        switch (b) {
            case 0:
                a92 a92Var = (a92) this.b;
                o92 o92Var = a92Var.q;
                if (qp2.o(o92Var, k92.d)) {
                    return qp2.V(wj8.a(a92Var, false));
                }
                return qp2.o(o92Var, n92.d) ? qp2.V(wj8.a(a92Var, true)) : lq1Var;
            default:
                return lq1Var;
        }
    }
}
