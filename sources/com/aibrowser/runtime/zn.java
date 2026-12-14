package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class zn {
    public final wn a;

    public zn(wn wnVar) {
        wnVar.getClass();
        this.a = wnVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zn) {
            return qp2.o(((zn) obj).a, this.a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
