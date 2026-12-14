package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class am5 {
    public final bg6 a;
    public final pb6 b;
    public final boolean c;
    public final boolean d;
    public final float e;
    public final j96 f;
    public final l76 g;
    public final fm5 h;
    public long i;
    public wu6 j;
    public final String k;

    public am5(bg6 bg6Var, pb6 pb6Var, boolean z, boolean z2, float f, j96 j96Var) {
        this.a = bg6Var;
        this.b = pb6Var;
        this.c = z;
        this.d = z2;
        this.e = f;
        this.f = j96Var;
        jv5 jv5VarS = qu2.s();
        k82 k82VarE = jv5VarS != null ? jv5VarS.e() : null;
        jv5 jv5VarZ = qu2.z(jv5VarS);
        try {
            l76 l76VarD = bg6Var.d();
            this.g = l76VarD;
            this.h = (fm5) bg6Var.e.getValue();
            qu2.G(jv5VarS, jv5VarZ, k82VarE);
            this.i = l76VarD.n;
            this.k = l76VarD.m.toString();
        } catch (Throwable th) {
            qu2.G(jv5VarS, jv5VarZ, k82VarE);
            throw th;
        }
    }

    public final void a() {
        if (this.k.length() > 0) {
            l76 l76Var = this.g;
            boolean zD = zb6.d(l76Var.n);
            bg6 bg6Var = this.a;
            if (zD) {
                bg6.i(bg6Var, "", fo2.d((int) (l76Var.n >> 32), (int) (this.i & 4294967295L)), !this.c, this.d, 4);
            } else {
                bg6Var.c(this.d);
            }
            this.i = this.a.d().n;
            this.j = wu6.k;
        }
    }

    public final boolean b() {
        pb6 pb6Var = this.b;
        if (pb6Var == null) {
            return true;
        }
        long j = this.i;
        int i = zb6.c;
        return pb6Var.i((int) (j & 4294967295L)) == i55.k;
    }

    public final int c(pb6 pb6Var, int i) {
        long j = this.i;
        int i2 = zb6.c;
        int i3 = (int) (j & 4294967295L);
        j96 j96Var = this.f;
        if (Float.isNaN(j96Var.a)) {
            j96Var.a = pb6Var.c(i3).a;
        }
        hs3 hs3Var = pb6Var.b;
        int iD = hs3Var.d(i3) + i;
        if (iD < 0) {
            return Integer.MIN_VALUE;
        }
        if (iD >= hs3Var.f) {
            return Integer.MAX_VALUE;
        }
        float fB = hs3Var.b(iD) - 1.0f;
        float f = j96Var.a;
        if ((b() && f >= pb6Var.g(iD)) || (!b() && f <= pb6Var.f(iD))) {
            return hs3Var.c(iD, true);
        }
        return hs3Var.g((((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(fB)) & 4294967295L));
    }

    public final int d(int i) {
        long j = this.g.n;
        int i2 = zb6.c;
        int i3 = (int) (j & 4294967295L);
        pb6 pb6Var = this.b;
        if (pb6Var != null) {
            hs3 hs3Var = pb6Var.b;
            float f = this.e;
            if (!Float.isNaN(f)) {
                c15 c15VarJ = pb6Var.c(i3).j(0.0f, f * i);
                float f2 = c15VarJ.d;
                float f3 = c15VarJ.b;
                float fB = hs3Var.b(hs3Var.e(f3));
                if (Math.abs(f3 - fB) > Math.abs(f2 - fB)) {
                    return hs3Var.g(c15VarJ.f());
                }
                return hs3Var.g((((long) Float.floatToRawIntBits(f2)) & 4294967295L) | (Float.floatToRawIntBits(c15VarJ.a) << 32));
            }
        }
        return i3;
    }

    public final void e() {
        pb6 pb6Var = this.b;
        int iC = pb6Var != null ? c(pb6Var, 1) : Integer.MAX_VALUE;
        if (iC == Integer.MAX_VALUE) {
            this.f.a = Float.NaN;
        }
        String str = this.k;
        if (str.length() > 0) {
            long j = this.i;
            int i = zb6.c;
            int i2 = (int) (j & 4294967295L);
            int length = str.length();
            if (iC > length) {
                iC = length;
            }
            long jA = i78.a(iC, i2, this.a);
            int i3 = (int) (jA >> 32);
            wu6 wu6VarB = ie8.b(jA);
            if (i3 != i2 || !zb6.d(this.i)) {
                this.i = fo2.d(i3, i3);
            }
            if (wu6VarB != null) {
                this.j = wu6VarB;
            }
        }
    }

    public final void f() {
        if (this.k.length() > 0) {
            long j = this.i;
            int i = zb6.c;
            int i2 = (int) (j & 4294967295L);
            long jA = i78.a(d(1), i2, this.a);
            int i3 = (int) (jA >> 32);
            wu6 wu6VarB = ie8.b(jA);
            if (i3 != i2 || !zb6.d(this.i)) {
                this.i = fo2.d(i3, i3);
            }
            if (wu6VarB != null) {
                this.j = wu6VarB;
            }
        }
    }

    public final void g() {
        this.f.a = Float.NaN;
        String str = this.k;
        if (str.length() > 0) {
            long j = this.i;
            int i = zb6.c;
            int i2 = (int) (j & 4294967295L);
            long jA = i78.a(l48.a(i2, str), i2, this.a);
            int i3 = (int) (jA >> 32);
            wu6 wu6VarB = ie8.b(jA);
            if (i3 != i2 || !zb6.d(this.i)) {
                this.i = fo2.d(i3, i3);
            }
            if (wu6VarB != null) {
                this.j = wu6VarB;
            }
        }
    }

    public final void h() {
        this.f.a = Float.NaN;
        String str = this.k;
        if (str.length() > 0) {
            long j = this.i;
            int i = (int) (4294967295L & j);
            int iA = i48.a(zb6.f(j), str);
            if (iA == zb6.f(this.i) && iA != str.length()) {
                iA = i48.a(iA + 1, str);
            }
            long jA = i78.a(iA, i, this.a);
            int i2 = (int) (jA >> 32);
            wu6 wu6VarB = ie8.b(jA);
            if (i2 != i || !zb6.d(this.i)) {
                this.i = fo2.d(i2, i2);
            }
            if (wu6VarB != null) {
                this.j = wu6VarB;
            }
        }
    }

    public final void i() {
        int length;
        this.f.a = Float.NaN;
        String str = this.k;
        if (str.length() > 0) {
            long j = this.i;
            int i = zb6.c;
            int i2 = (int) (j & 4294967295L);
            pb6 pb6Var = this.b;
            if (pb6Var != null) {
                int i3 = i2;
                while (true) {
                    l76 l76Var = this.g;
                    if (i3 < l76Var.m.length()) {
                        int length2 = str.length() - 1;
                        if (i3 <= length2) {
                            length2 = i3;
                        }
                        long jK = pb6Var.k(length2);
                        int i4 = zb6.c;
                        int i5 = (int) (jK & 4294967295L);
                        if (i5 > i3) {
                            length = i5;
                            break;
                        }
                        i3++;
                    } else {
                        length = l76Var.m.length();
                        break;
                    }
                }
            } else {
                length = str.length();
            }
            long jA = i78.a(length, i2, this.a);
            int i6 = (int) (jA >> 32);
            wu6 wu6VarB = ie8.b(jA);
            if (i6 != i2 || !zb6.d(this.i)) {
                this.i = fo2.d(i6, i6);
            }
            if (wu6VarB != null) {
                this.j = wu6VarB;
            }
        }
    }

    public final void j() {
        this.f.a = Float.NaN;
        String str = this.k;
        if (str.length() > 0) {
            long j = this.i;
            int i = zb6.c;
            int i2 = (int) (j & 4294967295L);
            long jA = i78.a(l48.b(i2, str), i2, this.a);
            int i3 = (int) (jA >> 32);
            wu6 wu6VarB = ie8.b(jA);
            if (i3 != i2 || !zb6.d(this.i)) {
                this.i = fo2.d(i3, i3);
            }
            if (wu6VarB != null) {
                this.j = wu6VarB;
            }
        }
    }

    public final void k() {
        this.f.a = Float.NaN;
        String str = this.k;
        if (str.length() > 0) {
            long j = this.i;
            int i = (int) (4294967295L & j);
            int iB = i48.b(zb6.g(j), str);
            if (iB == zb6.g(this.i) && iB != 0) {
                iB = i48.b(iB - 1, str);
            }
            long jA = i78.a(iB, i, this.a);
            int i2 = (int) (jA >> 32);
            wu6 wu6VarB = ie8.b(jA);
            if (i2 != i || !zb6.d(this.i)) {
                this.i = fo2.d(i2, i2);
            }
            if (wu6VarB != null) {
                this.j = wu6VarB;
            }
        }
    }

    public final void l() {
        this.f.a = Float.NaN;
        String str = this.k;
        if (str.length() > 0) {
            long j = this.i;
            int i = zb6.c;
            int i2 = (int) (j & 4294967295L);
            int i3 = 0;
            pb6 pb6Var = this.b;
            if (pb6Var != null) {
                for (int i4 = i2; i4 > 0; i4--) {
                    int length = str.length() - 1;
                    if (i4 <= length) {
                        length = i4;
                    }
                    long jK = pb6Var.k(length);
                    int i5 = zb6.c;
                    int i6 = (int) (jK >> 32);
                    if (i6 < i4) {
                        i3 = i6;
                        break;
                    }
                }
            }
            long jA = i78.a(i3, i2, this.a);
            int i7 = (int) (jA >> 32);
            wu6 wu6VarB = ie8.b(jA);
            if (i7 != i2 || !zb6.d(this.i)) {
                this.i = fo2.d(i7, i7);
            }
            if (wu6VarB != null) {
                this.j = wu6VarB;
            }
        }
    }

    public final void m() {
        this.f.a = Float.NaN;
        String str = this.k;
        if (str.length() > 0) {
            long j = this.i;
            int i = zb6.c;
            int i2 = (int) (j & 4294967295L);
            long jA = i78.a(str.length(), i2, this.a);
            int i3 = (int) (jA >> 32);
            wu6 wu6VarB = ie8.b(jA);
            if (i3 != i2 || !zb6.d(this.i)) {
                this.i = fo2.d(i3, i3);
            }
            if (wu6VarB != null) {
                this.j = wu6VarB;
            }
        }
    }

    public final void n() {
        this.f.a = Float.NaN;
        if (this.k.length() > 0) {
            long j = this.i;
            int i = zb6.c;
            int i2 = (int) (j & 4294967295L);
            long jA = i78.a(0, i2, this.a);
            int i3 = (int) (jA >> 32);
            wu6 wu6VarB = ie8.b(jA);
            if (i3 != i2 || !zb6.d(this.i)) {
                this.i = fo2.d(i3, i3);
            }
            if (wu6VarB != null) {
                this.j = wu6VarB;
            }
        }
    }

    public final void o() {
        int length;
        this.f.a = Float.NaN;
        String str = this.k;
        if (str.length() > 0) {
            long j = this.i;
            int i = zb6.c;
            int i2 = (int) (4294967295L & j);
            pb6 pb6Var = this.b;
            if (pb6Var != null) {
                hs3 hs3Var = pb6Var.b;
                length = hs3Var.c(hs3Var.d(zb6.f(j)), true);
            } else {
                length = str.length();
            }
            long jA = i78.a(length, i2, this.a);
            int i3 = (int) (jA >> 32);
            wu6 wu6VarB = ie8.b(jA);
            if (i3 != i2 || !zb6.d(this.i)) {
                this.i = fo2.d(i3, i3);
            }
            if (wu6VarB != null) {
                this.j = wu6VarB;
            }
        }
    }

    public final void p() {
        int iH;
        this.f.a = Float.NaN;
        if (this.k.length() > 0) {
            long j = this.i;
            int i = zb6.c;
            int i2 = (int) (4294967295L & j);
            pb6 pb6Var = this.b;
            if (pb6Var != null) {
                iH = pb6Var.h(pb6Var.b.d(zb6.g(j)));
            } else {
                iH = 0;
            }
            long jA = i78.a(iH, i2, this.a);
            int i3 = (int) (jA >> 32);
            wu6 wu6VarB = ie8.b(jA);
            if (i3 != i2 || !zb6.d(this.i)) {
                this.i = fo2.d(i3, i3);
            }
            if (wu6VarB != null) {
                this.j = wu6VarB;
            }
        }
    }

    public final void q() {
        pb6 pb6Var = this.b;
        int iC = pb6Var != null ? c(pb6Var, -1) : Integer.MIN_VALUE;
        if (iC == Integer.MIN_VALUE) {
            this.f.a = Float.NaN;
        }
        if (this.k.length() > 0) {
            long j = this.i;
            int i = zb6.c;
            int i2 = (int) (j & 4294967295L);
            if (iC < 0) {
                iC = 0;
            }
            long jA = i78.a(iC, i2, this.a);
            int i3 = (int) (jA >> 32);
            wu6 wu6VarB = ie8.b(jA);
            if (i3 != i2 || !zb6.d(this.i)) {
                this.i = fo2.d(i3, i3);
            }
            if (wu6VarB != null) {
                this.j = wu6VarB;
            }
        }
    }

    public final void r() {
        if (this.k.length() > 0) {
            long j = this.i;
            int i = zb6.c;
            int i2 = (int) (j & 4294967295L);
            long jA = i78.a(d(-1), i2, this.a);
            int i3 = (int) (jA >> 32);
            wu6 wu6VarB = ie8.b(jA);
            if (i3 != i2 || !zb6.d(this.i)) {
                this.i = fo2.d(i3, i3);
            }
            if (wu6VarB != null) {
                this.j = wu6VarB;
            }
        }
    }

    public final void s() {
        if (this.k.length() > 0) {
            long j = this.g.n;
            int i = zb6.c;
            this.i = fo2.d((int) (j >> 32), (int) (this.i & 4294967295L));
        }
    }
}
