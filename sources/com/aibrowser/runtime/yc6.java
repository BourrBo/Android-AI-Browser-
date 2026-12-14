package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class yc6 implements xc6 {
    public final Object k;
    public final ThreadLocal l;
    public final ad6 m;

    public yc6(Object obj, ThreadLocal threadLocal) {
        this.k = obj;
        this.l = threadLocal;
        this.m = new ad6(threadLocal);
    }

    @Override // com.aibrowser.runtime.xc6
    public final Object D() {
        ThreadLocal threadLocal = this.l;
        Object obj = threadLocal.get();
        threadLocal.set(this.k);
        return obj;
    }

    @Override // com.aibrowser.runtime.u21
    public final u21 J(t21 t21Var) {
        return this.m.equals(t21Var) ? iq1.k : this;
    }

    @Override // com.aibrowser.runtime.xc6
    public final void P(Object obj) {
        this.l.set(obj);
    }

    @Override // com.aibrowser.runtime.u21
    public final Object S(o82 o82Var, Object obj) {
        return o82Var.invoke(obj, this);
    }

    @Override // com.aibrowser.runtime.u21
    public final u21 T(u21 u21Var) {
        return t60.L(this, u21Var);
    }

    @Override // com.aibrowser.runtime.u21
    public final s21 b0(t21 t21Var) {
        if (this.m.equals(t21Var)) {
            return this;
        }
        return null;
    }

    @Override // com.aibrowser.runtime.s21
    public final t21 getKey() {
        return this.m;
    }

    public final String toString() {
        return "ThreadLocal(value=" + this.k + ", threadLocal = " + this.l + ')';
    }
}
