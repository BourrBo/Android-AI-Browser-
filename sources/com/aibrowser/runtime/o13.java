package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class o13 extends q13 {
    public final int a;

    public o13(int i) {
        this.a = i;
    }

    @Override // com.aibrowser.runtime.q13
    public final Object a() {
        return Integer.valueOf(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof o13) && this.a == ((o13) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }
}
