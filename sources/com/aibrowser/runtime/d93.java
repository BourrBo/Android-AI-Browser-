package com.aibrowser.runtime;

import java.util.Collection;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class d93 extends ne8 {
    public final /* synthetic */ uq3 a;
    public final /* synthetic */ Set b;
    public final /* synthetic */ k82 c;

    public d93(uq3 uq3Var, Set set, k82 k82Var) {
        this.a = uq3Var;
        this.b = set;
        this.c = k82Var;
    }

    @Override // com.aibrowser.runtime.ne8
    public final boolean b(Object obj) {
        uq3 uq3Var = (uq3) obj;
        uq3Var.getClass();
        if (uq3Var == this.a) {
            return true;
        }
        um3 um3VarO0 = uq3Var.o0();
        um3VarO0.getClass();
        if (!(um3VarO0 instanceof f93)) {
            return true;
        }
        this.b.addAll((Collection) this.c.A(um3VarO0));
        return false;
    }
}
