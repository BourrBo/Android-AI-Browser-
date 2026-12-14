package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class bc extends ew7 {
    public final int a;

    public bc(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof bc) && ((bc) obj).a == this.a;
    }

    public final int hashCode() {
        return this.a * 31;
    }
}
