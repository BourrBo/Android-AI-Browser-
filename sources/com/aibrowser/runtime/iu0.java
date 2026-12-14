package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class iu0 {
    public final Object a;
    public final fl0 b;
    public final p82 c;
    public final Object d;
    public final Throwable e;

    public /* synthetic */ iu0(Object obj, fl0 fl0Var, p82 p82Var, Throwable th, int i) {
        this(obj, (i & 2) != 0 ? null : fl0Var, (i & 4) != 0 ? null : p82Var, (Object) null, (i & 16) != 0 ? null : th);
    }

    public static iu0 a(iu0 iu0Var, fl0 fl0Var, Throwable th, int i) {
        Object obj = iu0Var.a;
        if ((i & 2) != 0) {
            fl0Var = iu0Var.b;
        }
        fl0 fl0Var2 = fl0Var;
        p82 p82Var = iu0Var.c;
        Object obj2 = iu0Var.d;
        if ((i & 16) != 0) {
            th = iu0Var.e;
        }
        return new iu0(obj, fl0Var2, p82Var, obj2, th);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iu0)) {
            return false;
        }
        iu0 iu0Var = (iu0) obj;
        return qp2.o(this.a, iu0Var.a) && qp2.o(this.b, iu0Var.b) && qp2.o(this.c, iu0Var.c) && qp2.o(this.d, iu0Var.d) && qp2.o(this.e, iu0Var.e);
    }

    public final int hashCode() {
        Object obj = this.a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        fl0 fl0Var = this.b;
        int iHashCode2 = (iHashCode + (fl0Var == null ? 0 : fl0Var.hashCode())) * 31;
        p82 p82Var = this.c;
        int iHashCode3 = (iHashCode2 + (p82Var == null ? 0 : p82Var.hashCode())) * 31;
        Object obj2 = this.d;
        int iHashCode4 = (iHashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.e;
        return iHashCode4 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.a + ", cancelHandler=" + this.b + ", onCancellation=" + this.c + ", idempotentResume=" + this.d + ", cancelCause=" + this.e + ')';
    }

    public iu0(Object obj, fl0 fl0Var, p82 p82Var, Object obj2, Throwable th) {
        this.a = obj;
        this.b = fl0Var;
        this.c = p82Var;
        this.d = obj2;
        this.e = th;
    }
}
