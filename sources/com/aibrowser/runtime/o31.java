package com.aibrowser.runtime;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class o31 {
    public final LinkedHashMap a = new LinkedHashMap();

    public Object a(n31 n31Var) {
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof o31) {
            return this.a.equals(((o31) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "CreationExtras(extras=" + this.a + ")";
    }
}
