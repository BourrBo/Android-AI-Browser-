package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class sr {
    public final long a;
    public final u95 b;
    public final xu c;

    public sr(long j, u95 u95Var, xu xuVar) {
        this.a = j;
        this.b = u95Var;
        this.c = xuVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof sr) {
            sr srVar = (sr) obj;
            if (this.a == srVar.a && this.b == srVar.b && this.c == srVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (Long.hashCode(this.a) * 31)) * 31);
    }

    public final String toString() {
        return "BackgroundSignal(at=" + this.a + ", absence=" + this.b + ", timeout=" + this.c + ")";
    }
}
