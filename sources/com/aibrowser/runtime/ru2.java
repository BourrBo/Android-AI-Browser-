package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ru2 extends ev2 {
    public final boolean k;
    public final String l;

    public ru2(String str, boolean z) {
        str.getClass();
        this.k = z;
        this.l = str.toString();
    }

    @Override // com.aibrowser.runtime.ev2
    public final String a() {
        return this.l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ru2.class != obj.getClass()) {
            return false;
        }
        ru2 ru2Var = (ru2) obj;
        return this.k == ru2Var.k && qp2.o(this.l, ru2Var.l);
    }

    public final int hashCode() {
        return this.l.hashCode() + (Boolean.hashCode(this.k) * 31);
    }

    @Override // com.aibrowser.runtime.ev2
    public final String toString() {
        boolean z = this.k;
        String str = this.l;
        if (!z) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        d06.a(sb, str);
        return sb.toString();
    }
}
