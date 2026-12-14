package com.aibrowser.runtime;

import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ww1 {
    public final List a;
    public final Set b;
    public final boolean c;

    public ww1(List list, Set set, boolean z) {
        list.getClass();
        set.getClass();
        this.a = list;
        this.b = set;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ww1)) {
            return false;
        }
        ww1 ww1Var = (ww1) obj;
        return qp2.o(this.a, ww1Var.a) && qp2.o(this.b, ww1Var.b) && this.c == ww1Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "ExtensionsUiState(extensions=" + this.a + ", enabledIds=" + this.b + ", isLoaded=" + this.c + ")";
    }
}
