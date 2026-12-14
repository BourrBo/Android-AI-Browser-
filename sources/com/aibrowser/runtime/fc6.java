package com.aibrowser.runtime;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aibrowser/runtime/fc6;", "Lcom/aibrowser/runtime/sq3;", "Lcom/aibrowser/runtime/ic6;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class fc6 extends sq3 {
    public final String k;
    public final jc6 l;
    public final g42 m;
    public final int n;
    public final boolean o;
    public final int p;
    public final int q;

    public fc6(String str, jc6 jc6Var, g42 g42Var, int i, boolean z, int i2, int i3) {
        this.k = str;
        this.l = jc6Var;
        this.m = g42Var;
        this.n = i;
        this.o = z;
        this.p = i2;
        this.q = i3;
    }

    @Override // com.aibrowser.runtime.sq3
    public final kq3 a() {
        ic6 ic6Var = new ic6();
        ic6Var.y = this.k;
        ic6Var.z = this.l;
        ic6Var.A = this.m;
        ic6Var.B = this.n;
        ic6Var.C = this.o;
        ic6Var.D = this.p;
        ic6Var.E = this.q;
        return ic6Var;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0029  */
    /* JADX WARN: Code duplicated, block: B:16:0x003e  */
    /* JADX WARN: Code duplicated, block: B:19:0x0047  */
    /* JADX WARN: Code duplicated, block: B:22:0x0050  */
    /* JADX WARN: Code duplicated, block: B:25:0x005d  */
    /* JADX WARN: Code duplicated, block: B:28:0x0066  */
    /* JADX WARN: Code duplicated, block: B:29:0x0068  */
    /* JADX WARN: Code duplicated, block: B:32:0x006e  */
    /* JADX WARN: Code duplicated, block: B:36:0x009f  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:47:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:? A[RETURN, SYNTHETIC] */
    @Override // com.aibrowser.runtime.sq3
    public final void b(kq3 kq3Var) {
        boolean z;
        String str;
        String str2;
        boolean z2;
        int i;
        int i2;
        int i3;
        int i4;
        boolean z3;
        boolean z4;
        g42 g42Var;
        g42 g42Var2;
        int i5;
        int i6;
        ic6 ic6Var = (ic6) kq3Var;
        ic6Var.getClass();
        jc6 jc6Var = ic6Var.z;
        boolean z5 = false;
        boolean z6 = true;
        jc6 jc6Var2 = this.l;
        if (jc6Var2 != jc6Var) {
            if (!jc6Var2.a.b(jc6Var.a)) {
                z = true;
            }
            str = ic6Var.y;
            str2 = this.k;
            if (!qp2.o(str, str2)) {
                ic6Var.y = str2;
                ic6Var.I = null;
                z5 = true;
            }
            z2 = !ic6Var.z.c(jc6Var2);
            ic6Var.z = jc6Var2;
            i = ic6Var.E;
            i2 = this.q;
            if (i != i2) {
                ic6Var.E = i2;
                z2 = true;
            }
            i3 = ic6Var.D;
            i4 = this.p;
            if (i3 != i4) {
                ic6Var.D = i4;
                z2 = true;
            }
            z3 = ic6Var.C;
            z4 = this.o;
            if (z3 != z4) {
                ic6Var.C = z4;
                z2 = true;
            }
            g42Var = ic6Var.A;
            g42Var2 = this.m;
            if (!qp2.o(g42Var, g42Var2)) {
                ic6Var.A = g42Var2;
                z2 = true;
            }
            i5 = ic6Var.B;
            i6 = this.n;
            if (i5 == i6) {
                z6 = z2;
            } else {
                ic6Var.B = i6;
            }
            if (z5 || z6) {
                lh4 lh4VarE1 = ic6Var.e1();
                String str3 = ic6Var.y;
                jc6 jc6Var3 = ic6Var.z;
                g42 g42Var3 = ic6Var.A;
                int i7 = ic6Var.B;
                boolean z7 = ic6Var.C;
                int i8 = ic6Var.D;
                int i9 = ic6Var.E;
                lh4VarE1.a = str3;
                lh4VarE1.b = jc6Var3;
                lh4VarE1.c = g42Var3;
                lh4VarE1.d = i7;
                lh4VarE1.e = z7;
                lh4VarE1.f = i8;
                lh4VarE1.g = i9;
                lh4VarE1.s = (lh4VarE1.s << 2) | 2;
                lh4VarE1.c();
            }
            if (ic6Var.x) {
                if (z5 || (z && ic6Var.H != null)) {
                    hw2.q(ic6Var);
                }
                if (z5 || z6) {
                    ip2.y(ic6Var);
                    t60.D(ic6Var);
                }
                if (z) {
                    t60.D(ic6Var);
                }
            }
            return;
        }
        jc6Var2.getClass();
        z = false;
        str = ic6Var.y;
        str2 = this.k;
        if (!qp2.o(str, str2)) {
            ic6Var.y = str2;
            ic6Var.I = null;
            z5 = true;
        }
        z2 = !ic6Var.z.c(jc6Var2);
        ic6Var.z = jc6Var2;
        i = ic6Var.E;
        i2 = this.q;
        if (i != i2) {
            ic6Var.E = i2;
            z2 = true;
        }
        i3 = ic6Var.D;
        i4 = this.p;
        if (i3 != i4) {
            ic6Var.D = i4;
            z2 = true;
        }
        z3 = ic6Var.C;
        z4 = this.o;
        if (z3 != z4) {
            ic6Var.C = z4;
            z2 = true;
        }
        g42Var = ic6Var.A;
        g42Var2 = this.m;
        if (!qp2.o(g42Var, g42Var2)) {
            ic6Var.A = g42Var2;
            z2 = true;
        }
        i5 = ic6Var.B;
        i6 = this.n;
        if (i5 == i6) {
            z6 = z2;
        } else {
            ic6Var.B = i6;
        }
        if (z5) {
            lh4 lh4VarE2 = ic6Var.e1();
            String str4 = ic6Var.y;
            jc6 jc6Var4 = ic6Var.z;
            g42 g42Var4 = ic6Var.A;
            int i10 = ic6Var.B;
            boolean z8 = ic6Var.C;
            int i11 = ic6Var.D;
            int i12 = ic6Var.E;
            lh4VarE2.a = str4;
            lh4VarE2.b = jc6Var4;
            lh4VarE2.c = g42Var4;
            lh4VarE2.d = i10;
            lh4VarE2.e = z8;
            lh4VarE2.f = i11;
            lh4VarE2.g = i12;
            lh4VarE2.s = (lh4VarE2.s << 2) | 2;
            lh4VarE2.c();
        } else {
            lh4 lh4VarE3 = ic6Var.e1();
            String str5 = ic6Var.y;
            jc6 jc6Var5 = ic6Var.z;
            g42 g42Var5 = ic6Var.A;
            int i13 = ic6Var.B;
            boolean z9 = ic6Var.C;
            int i14 = ic6Var.D;
            int i15 = ic6Var.E;
            lh4VarE3.a = str5;
            lh4VarE3.b = jc6Var5;
            lh4VarE3.c = g42Var5;
            lh4VarE3.d = i13;
            lh4VarE3.e = z9;
            lh4VarE3.f = i14;
            lh4VarE3.g = i15;
            lh4VarE3.s = (lh4VarE3.s << 2) | 2;
            lh4VarE3.c();
        }
        if (ic6Var.x) {
            return;
        }
        if (z5) {
            hw2.q(ic6Var);
        } else {
            hw2.q(ic6Var);
        }
        if (z5) {
            ip2.y(ic6Var);
            t60.D(ic6Var);
        } else {
            ip2.y(ic6Var);
            t60.D(ic6Var);
        }
        if (z) {
            t60.D(ic6Var);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fc6)) {
            return false;
        }
        fc6 fc6Var = (fc6) obj;
        return qp2.o(this.k, fc6Var.k) && qp2.o(this.l, fc6Var.l) && qp2.o(this.m, fc6Var.m) && this.n == fc6Var.n && this.o == fc6Var.o && this.p == fc6Var.p && this.q == fc6Var.q;
    }

    public final int hashCode() {
        return (((gt2.f(ps4.b(this.n, (this.m.hashCode() + gt2.h(this.l, this.k.hashCode() * 31, 31)) * 31, 31), 31, this.o) + this.p) * 31) + this.q) * 31;
    }
}
