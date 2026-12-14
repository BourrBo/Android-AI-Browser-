package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class w13 extends q13 {
    public final long a;

    public w13(long j) {
        this.a = j;
    }

    @Override // com.aibrowser.runtime.q13
    public final Object a() {
        return new pl6(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof w13) && this.a == ((w13) obj).a;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }
}
