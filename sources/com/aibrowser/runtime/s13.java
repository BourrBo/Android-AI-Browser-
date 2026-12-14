package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class s13 extends q13 {
    public final short a;

    public s13(short s) {
        this.a = s;
    }

    @Override // com.aibrowser.runtime.q13
    public final Object a() {
        return Short.valueOf(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof s13) && this.a == ((s13) obj).a;
    }

    public final int hashCode() {
        return Short.hashCode(this.a);
    }
}
