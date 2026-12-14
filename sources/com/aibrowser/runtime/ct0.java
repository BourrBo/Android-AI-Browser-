package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class ct0 implements db6 {
    public final long a;

    public ct0(long j) {
        this.a = j;
        if (j != 16) {
            return;
        }
        sl2.a("ColorStyle value must be specified, use TextForegroundStyle.Unspecified instead.");
    }

    @Override // com.aibrowser.runtime.db6
    public final long a() {
        return this.a;
    }

    @Override // com.aibrowser.runtime.db6
    public final ed0 b() {
        return null;
    }

    @Override // com.aibrowser.runtime.db6
    public final float c() {
        return ps0.c(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ct0)) {
            return false;
        }
        long j = ((ct0) obj).a;
        int i = ps0.h;
        return pl6.a(this.a, j);
    }

    public final int hashCode() {
        int i = ps0.h;
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return ps4.l("ColorStyle(value=", ps0.h(this.a), ")");
    }
}
