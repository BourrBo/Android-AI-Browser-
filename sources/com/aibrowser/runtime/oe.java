package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class oe {
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ oe(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof oe) {
            return this.a == ((oe) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return ps4.i("AndroidContentDataType(androidAutofillType=", this.a, ")");
    }
}
