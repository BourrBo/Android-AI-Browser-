package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class i13 extends q13 {
    public final boolean a;

    public i13(boolean z) {
        this.a = z;
    }

    @Override // com.aibrowser.runtime.q13
    public final Object a() {
        return Boolean.valueOf(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i13) && this.a == ((i13) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }
}
