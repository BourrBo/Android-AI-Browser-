package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class f75 {
    public final long a = ps0.g;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f75)) {
            return false;
        }
        long j = ((f75) obj).a;
        int i = ps0.h;
        return pl6.a(this.a, j);
    }

    public final int hashCode() {
        int i = ps0.h;
        return Long.hashCode(this.a) * 31;
    }

    public final String toString() {
        return "RippleConfiguration(color=" + ((Object) ps0.h(this.a)) + ", rippleAlpha=null)";
    }
}
