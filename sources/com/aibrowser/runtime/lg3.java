package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class lg3 extends mo0 {
    public static final lg3 b = new lg3(true);
    public static final lg3 c = new lg3(false);

    public final boolean equals(Object obj) {
        if (obj instanceof lg3) {
            return this.a == ((lg3) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return "NotLoading(endOfPaginationReached=" + this.a + ')';
    }
}
