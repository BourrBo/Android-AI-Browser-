package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class j13 extends q13 {
    public final byte a;

    public j13(byte b) {
        this.a = b;
    }

    @Override // com.aibrowser.runtime.q13
    public final Object a() {
        return Byte.valueOf(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof j13) && this.a == ((j13) obj).a;
    }

    public final int hashCode() {
        return Byte.hashCode(this.a);
    }
}
