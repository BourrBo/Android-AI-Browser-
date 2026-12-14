package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class dc6 {
    public final long a;
    public final long b;

    public dc6(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dc6)) {
            return false;
        }
        dc6 dc6Var = (dc6) obj;
        long j = dc6Var.a;
        int i = ps0.h;
        return pl6.a(this.a, j) && pl6.a(this.b, dc6Var.b);
    }

    public final int hashCode() {
        int i = ps0.h;
        return Long.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return ps4.m("SelectionColors(selectionHandleColor=", ps0.h(this.a), ", selectionBackgroundColor=", ps0.h(this.b), ")");
    }
}
