package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class os6 {
    public final Object a;
    public final ms6 b;
    public boolean c;

    public os6(Object obj) {
        ms6 ms6Var = new ms6();
        this.a = obj;
        this.b = ms6Var;
        this.c = false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof os6) {
            os6 os6Var = (os6) obj;
            if (this.a.equals(os6Var.a) && this.b == os6Var.b && this.c == os6Var.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + ps4.b(0, (this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31);
    }

    public final String toString() {
        return "Entry(key=" + this.a + ", store=" + this.b + ", refCount=0, isDisposable=" + this.c + ")";
    }
}
