package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class rh implements am3 {
    public final /* synthetic */ cq4 a;
    public final /* synthetic */ p53 b;

    public rh(cq4 cq4Var, p53 p53Var) {
        this.a = cq4Var;
        this.b = p53Var;
    }

    @Override // com.aibrowser.runtime.am3
    public final bm3 i(cm3 cm3Var, List list, long j) {
        this.a.setParentLayoutDirection(this.b);
        return cm3Var.Z(0, 0, mq1.k, new w1((byte) 16));
    }
}
