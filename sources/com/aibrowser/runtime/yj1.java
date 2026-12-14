package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class yj1 implements tx4 {
    public static final Object c = new Object();
    public volatile tx4 a;
    public volatile Object b;

    public static tx4 a(tx4 tx4Var) {
        if (tx4Var instanceof yj1) {
            return tx4Var;
        }
        yj1 yj1Var = new yj1();
        yj1Var.b = c;
        yj1Var.a = tx4Var;
        return yj1Var;
    }

    @Override // com.aibrowser.runtime.tx4
    public final Object get() {
        Object obj;
        Object obj2 = this.b;
        Object obj3 = c;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            try {
                obj = this.b;
                if (obj == obj3) {
                    obj = this.a.get();
                    Object obj4 = this.b;
                    if (obj4 != obj3 && obj4 != obj) {
                        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj4 + " & " + obj + ". This is likely due to a circular dependency.");
                    }
                    this.b = obj;
                    this.a = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }
}
