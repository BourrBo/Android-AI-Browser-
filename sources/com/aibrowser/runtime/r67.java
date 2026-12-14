package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class r67 {
    public final byte a;
    public final tb7 b;

    /* JADX WARN: Multi-variable type inference failed */
    public r67(int i, tb7 tb7Var) {
        this.a = i;
        this.b = tb7Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof r67)) {
            return false;
        }
        r67 r67Var = (r67) obj;
        return this.a == r67Var.a && this.b.equals(r67Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() ^ ((this.a ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "VkpStatus{exceptionType=" + ((int) this.a) + ", remoteException=" + this.b.toString() + "}";
    }
}
