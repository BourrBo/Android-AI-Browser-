package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class x13 extends q13 {
    public final short a;

    public x13(short s) {
        this.a = s;
    }

    @Override // com.aibrowser.runtime.q13
    public final Object a() {
        return new vl6(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof x13) && this.a == ((x13) obj).a;
    }

    public final int hashCode() {
        return Short.hashCode(this.a);
    }
}
