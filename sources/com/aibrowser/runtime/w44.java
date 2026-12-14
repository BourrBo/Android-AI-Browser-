package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class w44 extends j92 implements p82 {
    public static final w44 r = new w44(3, x44.class, "register", "register(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);

    @Override // com.aibrowser.runtime.p82
    public final Object f(Object obj, Object obj2, Object obj3) {
        x44 x44Var = (x44) obj;
        fk5 fk5Var = (fk5) obj2;
        long j = x44Var.a;
        nm6 nm6Var = nm6.a;
        if (j <= 0) {
            ((ek5) fk5Var).o = nm6Var;
            return nm6Var;
        }
        ke keVar = new ke(fk5Var, x44Var, (byte) 4);
        fk5Var.getClass();
        ek5 ek5Var = (ek5) fk5Var;
        u21 u21Var = ek5Var.k;
        ek5Var.m = he.Y(u21Var).w(j, keVar, u21Var);
        return nm6Var;
    }
}
