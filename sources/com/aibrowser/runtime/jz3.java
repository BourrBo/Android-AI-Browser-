package com.aibrowser.runtime;

import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class jz3 {
    public final i63 a;
    public final iz3 b;
    public final am2 c;
    public qz3 d;
    public final t46 e;
    public kq3 f;
    public tt3 g;
    public tt3 h;
    public tt3 i;
    public hz3 j;

    public jz3(i63 i63Var) {
        this.a = i63Var;
        iz3 iz3Var = new iz3();
        iz3Var.n = -1;
        this.b = iz3Var;
        am2 am2Var = new am2(i63Var);
        this.c = am2Var;
        this.d = am2Var;
        t46 t46Var = am2Var.l0;
        this.e = t46Var;
        this.f = t46Var;
        this.g = new tt3();
    }

    public static kq3 a(jq3 jq3Var, kq3 kq3Var) {
        kq3 kq3VarA;
        if (jq3Var instanceof sq3) {
            kq3VarA = ((sq3) jq3Var).a();
            kq3VarA.m = rz3.f(kq3VarA);
        } else {
            m10 m10Var = new m10();
            m10Var.m = rz3.d(jq3Var);
            m10Var.y = jq3Var;
            m10Var.A = new HashSet();
            kq3VarA = m10Var;
        }
        if (kq3VarA.x) {
            rl2.b("A ModifierNodeElement cannot return an already attached node from create() ");
        }
        kq3VarA.s = true;
        kq3 kq3Var2 = kq3Var.p;
        if (kq3Var2 != null) {
            kq3Var2.o = kq3VarA;
            kq3VarA.p = kq3Var2;
        }
        kq3Var.p = kq3VarA;
        kq3VarA.o = kq3Var;
        return kq3VarA;
    }

    public static kq3 b(kq3 kq3Var) {
        boolean z = kq3Var.x;
        if (z) {
            pt3 pt3Var = rz3.a;
            if (!z) {
                rl2.b("autoInvalidateRemovedNode called on unattached node");
            }
            rz3.a(kq3Var, -1, 2);
            kq3Var.b1();
            kq3Var.V0();
        }
        kq3 kq3Var2 = kq3Var.p;
        kq3 kq3Var3 = kq3Var.o;
        if (kq3Var2 != null) {
            kq3Var2.o = kq3Var3;
            kq3Var.p = null;
        }
        if (kq3Var3 != null) {
            kq3Var3.p = kq3Var2;
            kq3Var.o = null;
        }
        kq3Var3.getClass();
        return kq3Var3;
    }

    public static void h(jq3 jq3Var, jq3 jq3Var2, kq3 kq3Var) {
        if ((jq3Var instanceof sq3) && (jq3Var2 instanceof sq3)) {
            kq3Var.getClass();
            ((sq3) jq3Var2).b(kq3Var);
            if (kq3Var.x) {
                rz3.c(kq3Var);
                return;
            } else {
                kq3Var.t = true;
                return;
            }
        }
        if (!(kq3Var instanceof m10)) {
            rl2.b("Unknown Modifier.Node type");
            return;
        }
        m10 m10Var = (m10) kq3Var;
        if (m10Var.x) {
            m10Var.f1();
        }
        m10Var.y = jq3Var2;
        m10Var.m = rz3.d(jq3Var2);
        if (m10Var.x) {
            m10Var.e1(false);
        }
        if (kq3Var.x) {
            rz3.c(kq3Var);
        } else {
            kq3Var.t = true;
        }
    }

    public final boolean c(int i) {
        return (this.f.n & i) != 0;
    }

    public final void d(kq3 kq3Var, qz3 qz3Var) {
        for (kq3 kq3Var2 = kq3Var.o; kq3Var2 != null; kq3Var2 = kq3Var2.o) {
            if (kq3Var2 == this.b) {
                i63 i63VarU = this.a.u();
                qz3Var.G = i63VarU != null ? i63VarU.P.c : null;
                this.d = qz3Var;
                return;
            } else {
                if ((kq3Var2.m & 2) != 0) {
                    return;
                }
                kq3Var2.d1(qz3Var);
            }
        }
    }

    public final void e() {
        for (kq3 kq3Var = this.f; kq3Var != null; kq3Var = kq3Var.p) {
            kq3Var.a1();
            if (kq3Var.s) {
                pt3 pt3Var = rz3.a;
                if (!kq3Var.x) {
                    rl2.b("autoInvalidateInsertedNode called on unattached node");
                }
                rz3.a(kq3Var, -1, 1);
            }
            if (kq3Var.t) {
                rz3.c(kq3Var);
            }
            kq3Var.s = false;
            kq3Var.t = false;
        }
    }

    public final void f(int i, tt3 tt3Var, tt3 tt3Var2, kq3 kq3Var, boolean z) {
        jz3 jz3Var;
        int i2;
        tt3 tt3Var3;
        tt3 tt3Var4;
        hz3 hz3Var = this.j;
        if (hz3Var == null) {
            jz3Var = this;
            i2 = i;
            tt3Var3 = tt3Var;
            tt3Var4 = tt3Var2;
            hz3 hz3Var2 = new hz3(jz3Var, kq3Var, i2, tt3Var3, tt3Var4, z);
            jz3Var.j = hz3Var2;
            hz3Var = hz3Var2;
        } else {
            jz3Var = this;
            i2 = i;
            tt3Var3 = tt3Var;
            tt3Var4 = tt3Var2;
            hz3Var.d(kq3Var);
            hz3Var.e(i2);
            hz3Var.c(tt3Var3);
            hz3Var.b(tt3Var4);
            hz3Var.f(z);
        }
        jz3Var.j = null;
        mr8.a(tt3Var3.b - i2, tt3Var4.b - i2, hz3Var);
        jz3Var.j = hz3Var;
        int i3 = 0;
        for (kq3 kq3Var2 = jz3Var.e.o; kq3Var2 != null && kq3Var2 != jz3Var.b; kq3Var2 = kq3Var2.o) {
            i3 |= kq3Var2.m;
            kq3Var2.n = i3;
        }
    }

    public final void g() {
        i63 i63Var;
        b63 b63Var;
        n84 n84Var;
        kq3 kq3Var = this.e.o;
        qz3 qz3Var = this.c;
        while (true) {
            i63Var = this.a;
            if (kq3Var == null) {
                break;
            }
            z53 z53VarK = t60.k(kq3Var);
            if (z53VarK != null) {
                qz3 qz3Var2 = kq3Var.r;
                if (qz3Var2 != null) {
                    b63Var = (b63) qz3Var2;
                    z53 z53Var = b63Var.l0;
                    b63Var.B1(z53VarK);
                    if (z53Var != kq3Var && (n84Var = b63Var.d0) != null) {
                        ((vc2) n84Var).c();
                    }
                } else {
                    b63Var = new b63(i63Var, z53VarK);
                    kq3Var.d1(b63Var);
                }
                qz3Var.G = b63Var;
                b63Var.F = qz3Var;
                qz3Var = b63Var;
            } else {
                kq3Var.d1(qz3Var);
            }
            kq3Var = kq3Var.o;
        }
        i63 i63VarU = i63Var.u();
        qz3Var.G = i63VarU != null ? i63VarU.P.c : null;
        this.d = qz3Var;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        kq3 kq3Var = this.f;
        t46 t46Var = this.e;
        if (kq3Var == t46Var) {
            sb.append("]");
        } else {
            while (kq3Var != null && kq3Var != t46Var) {
                sb.append(String.valueOf(kq3Var));
                if (kq3Var.p == t46Var) {
                    sb.append("]");
                    break;
                }
                sb.append(",");
                kq3Var = kq3Var.p;
            }
        }
        return sb.toString();
    }
}
