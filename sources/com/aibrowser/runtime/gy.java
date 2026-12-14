package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class gy {
    public final Object a;
    public final ux b;
    public final zz4 c;

    public gy(Object obj, ux uxVar, zz4 zz4Var) {
        this.a = obj;
        this.b = uxVar;
        this.c = zz4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gy)) {
            return false;
        }
        gy gyVar = (gy) obj;
        ux uxVar = gyVar.b;
        ux uxVar2 = this.b;
        return qp2.o(uxVar2, uxVar) && uxVar2.a(this.a, gyVar.a) && this.c == gyVar.c;
    }

    public final int hashCode() {
        ux uxVar = this.b;
        return this.c.hashCode() + ((uxVar.b(this.a) + (uxVar.hashCode() * 31)) * 31);
    }
}
