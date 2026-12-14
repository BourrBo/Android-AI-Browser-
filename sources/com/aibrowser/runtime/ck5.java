package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ck5 {
    public final Object a;
    public final p82 b;
    public final p82 c;
    public final Object d;
    public final x26 e;
    public final p82 f;
    public Object g;
    public int h = -1;
    public final /* synthetic */ ek5 i;

    public ck5(ek5 ek5Var, Object obj, p82 p82Var, p82 p82Var2, Object obj2, x26 x26Var, p82 p82Var3) {
        this.i = ek5Var;
        this.a = obj;
        this.b = p82Var;
        this.c = p82Var2;
        this.d = obj2;
        this.e = x26Var;
        this.f = p82Var3;
    }

    public final void a() {
        Object obj = this.g;
        if (obj instanceof yj5) {
            ((yj5) obj).h(this.h, this.i.k);
            return;
        }
        gj1 gj1Var = obj instanceof gj1 ? (gj1) obj : null;
        if (gj1Var != null) {
            gj1Var.a();
        }
    }
}
