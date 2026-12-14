package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class wo1 {
    public final ti4 a;
    public int b;
    public int c;
    public int d;
    public int e;

    public wo1(an anVar, long j) {
        String str = anVar.l;
        ti4 ti4Var = new ti4();
        ti4Var.a = str;
        ti4Var.c = -1;
        ti4Var.d = -1;
        this.a = ti4Var;
        this.b = zb6.g(j);
        this.c = zb6.f(j);
        this.d = -1;
        this.e = -1;
        int iG = zb6.g(j);
        int iF = zb6.f(j);
        if (iG < 0 || iG > str.length()) {
            lw.f(ps4.g(iG, str.length(), "start (", ") offset is outside of text region "));
            throw null;
        }
        if (iF < 0 || iF > str.length()) {
            lw.f(ps4.g(iF, str.length(), "end (", ") offset is outside of text region "));
            throw null;
        }
        if (iG <= iF) {
            return;
        }
        lw.n(ps4.g(iG, iF, "Do not set reversed range: ", " > "));
        throw null;
    }

    public final void a(int i, int i2) {
        long jD = fo2.d(i, i2);
        this.a.b(i, "", i2);
        long jA = sg8.a(fo2.d(this.b, this.c), jD);
        h(zb6.g(jA));
        g(zb6.f(jA));
        int i3 = this.d;
        if (i3 != -1) {
            long jA2 = sg8.a(fo2.d(i3, this.e), jD);
            if (zb6.d(jA2)) {
                this.d = -1;
                this.e = -1;
            } else {
                this.d = zb6.g(jA2);
                this.e = zb6.f(jA2);
            }
        }
    }

    public final char b(int i) {
        ti4 ti4Var = this.a;
        u92 u92Var = ti4Var.b;
        if (u92Var == null) {
            return ti4Var.a.charAt(i);
        }
        if (i < ti4Var.c) {
            return ti4Var.a.charAt(i);
        }
        int iD = u92Var.d();
        int i2 = ti4Var.c;
        return i < iD + i2 ? u92Var.c(i - i2) : ti4Var.a.charAt(i - ((iD - ti4Var.d) + i2));
    }

    public final zb6 c() {
        int i = this.d;
        if (i != -1) {
            return new zb6(fo2.d(i, this.e));
        }
        return null;
    }

    public final void d(int i, String str, int i2) {
        ti4 ti4Var = this.a;
        if (i < 0 || i > ti4Var.a()) {
            lw.f(ps4.g(i, ti4Var.a(), "start (", ") offset is outside of text region "));
            return;
        }
        if (i2 < 0 || i2 > ti4Var.a()) {
            lw.f(ps4.g(i2, ti4Var.a(), "end (", ") offset is outside of text region "));
            return;
        }
        if (i > i2) {
            lw.n(ps4.g(i, i2, "Do not set reversed range: ", " > "));
            return;
        }
        ti4Var.b(i, str, i2);
        h(str.length() + i);
        g(str.length() + i);
        this.d = -1;
        this.e = -1;
    }

    public final void e(int i, int i2) {
        ti4 ti4Var = this.a;
        if (i < 0 || i > ti4Var.a()) {
            lw.f(ps4.g(i, ti4Var.a(), "start (", ") offset is outside of text region "));
            return;
        }
        if (i2 < 0 || i2 > ti4Var.a()) {
            lw.f(ps4.g(i2, ti4Var.a(), "end (", ") offset is outside of text region "));
        } else if (i >= i2) {
            lw.n(ps4.g(i, i2, "Do not set reversed or empty range: ", " > "));
        } else {
            this.d = i;
            this.e = i2;
        }
    }

    public final void f(int i, int i2) {
        ti4 ti4Var = this.a;
        if (i < 0 || i > ti4Var.a()) {
            lw.f(ps4.g(i, ti4Var.a(), "start (", ") offset is outside of text region "));
            return;
        }
        if (i2 < 0 || i2 > ti4Var.a()) {
            lw.f(ps4.g(i2, ti4Var.a(), "end (", ") offset is outside of text region "));
        } else if (i > i2) {
            lw.n(ps4.g(i, i2, "Do not set reversed range: ", " > "));
        } else {
            h(i);
            g(i2);
        }
    }

    public final void g(int i) {
        if (!(i >= 0)) {
            sl2.a("Cannot set selectionEnd to a negative value: " + i);
        }
        this.c = i;
    }

    public final void h(int i) {
        if (!(i >= 0)) {
            sl2.a("Cannot set selectionStart to a negative value: " + i);
        }
        this.b = i;
    }

    public final String toString() {
        return this.a.toString();
    }
}
