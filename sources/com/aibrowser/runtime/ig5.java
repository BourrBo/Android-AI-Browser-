package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
@tn5
public final class ig5 {
    public static final hg5 Companion = new hg5();
    public final String a;

    public /* synthetic */ ig5(int i, String str) {
        if ((i & 1) == 0) {
            this.a = "";
        } else {
            this.a = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ig5) && qp2.o(this.a, ((ig5) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return ps4.l("SearchDestination(initialQuery=", this.a, ")");
    }

    public ig5(String str) {
        this.a = str;
    }
}
