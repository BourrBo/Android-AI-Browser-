package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class ob6 {
    public final an a;
    public final jc6 b;
    public final List c;
    public final int d;
    public final boolean e;
    public final int f;
    public final wc1 g;
    public final p53 h;
    public final g42 i;
    public final long j;

    public ob6(an anVar, jc6 jc6Var, List list, int i, boolean z, int i2, wc1 wc1Var, p53 p53Var, g42 g42Var, long j) {
        this.a = anVar;
        this.b = jc6Var;
        this.c = list;
        this.d = i;
        this.e = z;
        this.f = i2;
        this.g = wc1Var;
        this.h = p53Var;
        this.i = g42Var;
        this.j = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ob6)) {
            return false;
        }
        ob6 ob6Var = (ob6) obj;
        return qp2.o(this.a, ob6Var.a) && qp2.o(this.b, ob6Var.b) && qp2.o(this.c, ob6Var.c) && this.d == ob6Var.d && this.e == ob6Var.e && this.f == ob6Var.f && qp2.o(this.g, ob6Var.g) && this.h == ob6Var.h && qp2.o(this.i, ob6Var.i) && tz0.b(this.j, ob6Var.j);
    }

    public final int hashCode() {
        return Long.hashCode(this.j) + ((this.i.hashCode() + ((this.h.hashCode() + ((this.g.hashCode() + ps4.b(this.f, gt2.f((gt2.e(gt2.h(this.b, this.a.hashCode() * 31, 31), 31, this.c) + this.d) * 31, 31, this.e), 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        String str;
        int i = this.f;
        if (i == 1) {
            str = "Clip";
        } else if (i == 2) {
            str = "Ellipsis";
        } else if (i == 5) {
            str = "MiddleEllipsis";
        } else if (i == 3) {
            str = "Visible";
        } else {
            str = i == 4 ? "StartEllipsis" : "Invalid";
        }
        return "TextLayoutInput(text=" + ((Object) this.a) + ", style=" + this.b + ", placeholders=" + this.c + ", maxLines=" + this.d + ", softWrap=" + this.e + ", overflow=" + str + ", density=" + this.g + ", layoutDirection=" + this.h + ", fontFamilyResolver=" + this.i + ", constraints=" + tz0.l(this.j) + ")";
    }
}
