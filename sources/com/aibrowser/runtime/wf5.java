package com.aibrowser.runtime;

import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class wf5 {
    public final String a;
    public final LinkedHashSet b;

    public wf5(String str, LinkedHashSet linkedHashSet) {
        this.a = str;
        this.b = linkedHashSet;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wf5)) {
            return false;
        }
        wf5 wf5Var = (wf5) obj;
        return this.a.equals(wf5Var.a) && this.b.equals(wf5Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "SearchConnectorCapabilities(name=" + this.a + ", categories=" + this.b + ")";
    }
}
