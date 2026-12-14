package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class kg3 extends mo0 {
    public static final kg3 b = new kg3(false);

    public final boolean equals(Object obj) {
        if (obj instanceof kg3) {
            return this.a == ((kg3) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return "Loading(endOfPaginationReached=" + this.a + ')';
    }
}
