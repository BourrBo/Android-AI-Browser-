package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
@tn5
public final class eu6 {
    public static final du6 Companion = new du6();
    public final String a;

    public /* synthetic */ eu6(int i, String str) {
        if (1 == (i & 1)) {
            this.a = str;
        } else {
            ll7.a(i, 1, cu6.a.d());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof eu6) && qp2.o(this.a, ((eu6) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return ps4.l("WebAppDestination(initialUrl=", this.a, ")");
    }

    public eu6(String str) {
        str.getClass();
        this.a = str;
    }
}
