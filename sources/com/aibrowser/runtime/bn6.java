package com.aibrowser.runtime;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class bn6 implements b73, Serializable {
    public z72 k;
    public Object l;

    @Override // com.aibrowser.runtime.b73
    public final Object getValue() {
        Object obj = this.l;
        if (obj != es3.r) {
            return obj;
        }
        z72 z72Var = this.k;
        z72Var.getClass();
        Object objA = z72Var.a();
        this.l = objA;
        this.k = null;
        return objA;
    }

    public final String toString() {
        return this.l != es3.r ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
