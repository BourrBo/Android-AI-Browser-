package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class yh3 {
    public final Object a;
    public final z72 b;

    public yh3(Object obj, z72 z72Var) {
        this.a = obj;
        this.b = z72Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && yh3.class == obj.getClass() && this.a.equals(((yh3) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
