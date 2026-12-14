package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class fb6 {
    public final boolean a;

    public final boolean equals(Object obj) {
        if (obj instanceof fb6) {
            return this.a == ((fb6) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a ? 1 : 0);
    }

    public final String toString() {
        return ps4.i("TextHighlightType(value=", this.a ? 1 : 0, ")");
    }
}
