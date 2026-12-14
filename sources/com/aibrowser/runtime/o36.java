package com.aibrowser.runtime;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class o36 implements b73, Serializable {
    public z72 k;
    public volatile Object l;
    public final Object m;

    public o36(z72 z72Var) {
        z72Var.getClass();
        this.k = z72Var;
        this.l = es3.r;
        this.m = this;
    }

    @Override // com.aibrowser.runtime.b73
    public final Object getValue() {
        Object objA;
        Object obj = this.l;
        es3 es3Var = es3.r;
        if (obj != es3Var) {
            return obj;
        }
        synchronized (this.m) {
            objA = this.l;
            if (objA == es3Var) {
                z72 z72Var = this.k;
                z72Var.getClass();
                objA = z72Var.a();
                this.l = objA;
                this.k = null;
            }
        }
        return objA;
    }

    public final String toString() {
        return this.l != es3.r ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
