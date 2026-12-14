package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class zm {
    public final Object a;
    public final int b;
    public final int c;
    public final String d;

    public zm(Object obj, int i, int i2, String str) {
        this.a = obj;
        this.b = i;
        this.c = i2;
        this.d = str;
        if (i <= i2) {
            return;
        }
        sl2.a("Reversed range is not supported");
    }

    public static zm a(zm zmVar, mh4 mh4Var, int i, int i2, int i3) {
        Object obj = mh4Var;
        if ((i3 & 1) != 0) {
            obj = zmVar.a;
        }
        if ((i3 & 2) != 0) {
            i = zmVar.b;
        }
        if ((i3 & 4) != 0) {
            i2 = zmVar.c;
        }
        return new zm(obj, i, i2, zmVar.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zm)) {
            return false;
        }
        zm zmVar = (zm) obj;
        return qp2.o(this.a, zmVar.a) && this.b == zmVar.b && this.c == zmVar.c && qp2.o(this.d, zmVar.d);
    }

    public final int hashCode() {
        Object obj = this.a;
        return this.d.hashCode() + ps4.b(this.c, ps4.b(this.b, (obj == null ? 0 : obj.hashCode()) * 31, 31), 31);
    }

    public final String toString() {
        return "Range(item=" + this.a + ", start=" + this.b + ", end=" + this.c + ", tag=" + this.d + ")";
    }

    public zm(int i, int i2, Object obj) {
        this(obj, i, i2, "");
    }
}
