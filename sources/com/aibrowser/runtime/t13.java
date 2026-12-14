package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class t13 extends q13 {
    public final String a;

    public t13(String str) {
        str.getClass();
        this.a = str;
    }

    @Override // com.aibrowser.runtime.q13
    public final Object a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof t13) && qp2.o(this.a, ((t13) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
