package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
@tn5
public final class v80 {
    public static final u80 Companion = new u80();
    public final String a;

    public /* synthetic */ v80(int i, String str) {
        if ((i & 1) == 0) {
            this.a = "about:blank";
        } else {
            this.a = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof v80) && qp2.o(this.a, ((v80) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return ps4.l("BrowserDestination(initialUrl=", this.a, ")");
    }

    public v80(String str) {
        this.a = str;
    }
}
