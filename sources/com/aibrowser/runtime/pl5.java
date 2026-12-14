package com.aibrowser.runtime;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class pl5 implements s82 {
    public final /* synthetic */ rl5 k;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.aibrowser.runtime.s82
    public final Object O(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Serializable serializable) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        o53 o53Var = (o53) obj2;
        long j = ((c34) obj3).a;
        rl5 rl5Var = this.k;
        long jA = rl5Var.a(o53Var, j);
        long jA2 = rl5Var.a(o53Var, ((c34) obj4).a);
        rl5Var.o(zBooleanValue);
        return Boolean.valueOf(rl5Var.t(jA, jA2, ((Boolean) obj5).booleanValue(), (rk5) serializable));
    }
}
