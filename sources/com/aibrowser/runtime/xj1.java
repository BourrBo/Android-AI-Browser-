package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class xj1 implements sx4 {
    public static final Object c = new Object();
    public volatile sx4 a;
    public volatile Object b = c;

    public xj1(sx4 sx4Var) {
        this.a = sx4Var;
    }

    public static sx4 a(sx4 sx4Var) {
        return sx4Var instanceof xj1 ? sx4Var : new xj1(sx4Var);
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
        }
        return obj;
    }
}
