package com.aibrowser.runtime;

import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class m93 implements yz2 {
    public final b73 k;

    public m93(z72 z72Var) {
        this.k = hw2.t(fc3.k, z72Var);
    }

    public final boolean equals(Object obj) {
        return qp2.o(w(), obj);
    }

    @Override // com.aibrowser.runtime.ey2
    public final List g() {
        return w().g();
    }

    @Override // com.aibrowser.runtime.dy2
    public final List getAnnotations() {
        return w().getAnnotations();
    }

    public final int hashCode() {
        return w().hashCode();
    }

    @Override // com.aibrowser.runtime.ey2
    public final a03 k() {
        return w().k();
    }

    public final String toString() {
        return w().toString();
    }

    @Override // com.aibrowser.runtime.ey2
    public final Object u(LinkedHashMap linkedHashMap) {
        return w().u(linkedHashMap);
    }

    public final yz2 w() {
        return (yz2) this.k.getValue();
    }
}
