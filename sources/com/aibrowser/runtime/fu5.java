package com.aibrowser.runtime;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class fu5 implements Map.Entry {
    public final int k;
    public final /* synthetic */ gu5 l;

    public fu5(gu5 gu5Var, int i) {
        this.l = gu5Var;
        this.k = i;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!(obj instanceof fu5)) {
            return false;
        }
        fu5 fu5Var = (fu5) obj;
        return getKey().equals(fu5Var.getKey()) && getValue().equals(fu5Var.getValue());
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.l.k[this.k];
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.l.k[this.k + 1];
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return getKey().hashCode();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (obj == null) {
            zu3.f("Key or value must not be null.");
            return null;
        }
        Object value = getValue();
        this.l.k[this.k + 1] = obj;
        return value;
    }
}
