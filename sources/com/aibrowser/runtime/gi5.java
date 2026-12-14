package com.aibrowser.runtime;

import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class gi5 {
    public final String a;
    public final int b;
    public final LinkedHashSet c;
    public final int d;

    public gi5(String str, int i, LinkedHashSet linkedHashSet, int i2) {
        this.a = str;
        this.b = i;
        this.c = linkedHashSet;
        this.d = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gi5)) {
            return false;
        }
        gi5 gi5Var = (gi5) obj;
        return this.a.equals(gi5Var.a) && this.b == gi5Var.b && this.c.equals(gi5Var.c) && this.d == gi5Var.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + ((this.c.hashCode() + ps4.b(this.b, this.a.hashCode() * 31, 31)) * 31);
    }

    public final String toString() {
        return "SearchServiceCapabilities(instanceName=" + this.a + ", enabledEngineCount=" + this.b + ", categories=" + this.c + ", localeCount=" + this.d + ")";
    }
}
