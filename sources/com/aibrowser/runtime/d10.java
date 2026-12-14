package com.aibrowser.runtime;

import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class d10 extends gs6 {
    public final String b;
    public yt6 c;

    public d10(ac5 ac5Var) {
        String string = (String) ac5Var.a("SaveableStateHolder_BackStackEntryKey");
        if (string == null) {
            string = UUID.randomUUID().toString();
            ac5Var.c("SaveableStateHolder_BackStackEntryKey", string);
        }
        this.b = string;
    }

    @Override // com.aibrowser.runtime.gs6
    public final void d() {
        yt6 yt6Var = this.c;
        if (yt6Var == null) {
            qp2.m0("saveableStateHolderRef");
            throw null;
        }
        rb5 rb5Var = (rb5) yt6Var.a.get();
        if (rb5Var != null) {
            rb5Var.a(this.b);
        }
        yt6 yt6Var2 = this.c;
        if (yt6Var2 != null) {
            yt6Var2.a.clear();
        } else {
            qp2.m0("saveableStateHolderRef");
            throw null;
        }
    }
}
