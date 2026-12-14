package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class il extends a53 implements o82 {
    public final /* synthetic */ gw1 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public il(gw1 gw1Var) {
        super(2);
        this.l = gw1Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        xs1 xs1Var = (xs1) obj;
        xs1 xs1Var2 = (xs1) obj2;
        xs1 xs1Var3 = xs1.m;
        return Boolean.valueOf(xs1Var == xs1Var3 && xs1Var2 == xs1Var3 && !this.l.a.e);
    }
}
