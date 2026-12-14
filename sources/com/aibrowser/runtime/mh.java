package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class mh implements yo4 {
    public final short b;

    /* JADX WARN: Multi-variable type inference failed */
    public mh(int i) {
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!mh.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        return this.b == ((mh) obj).b;
    }

    public final int hashCode() {
        return this.b;
    }

    public final String toString() {
        return ps4.i("AndroidPointerIcon(type=", this.b, ")");
    }
}
