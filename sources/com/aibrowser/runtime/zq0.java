package com.aibrowser.runtime;

import android.view.KeyEvent;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public class zq0 extends ic1 implements ep4, s03, km5, ux0, d24, zk2, cb2 {
    public gt3 A;
    public pk2 B;
    public boolean C;
    public String D;
    public l75 E;
    public boolean F;
    public z72 G;
    public final b42 H;
    public pk2 I;
    public db2 J;
    public String K = "idle";
    public hc1 L;
    public at4 M;
    public rg2 N;
    public final lt3 O;
    public long P;
    public at4 Q;
    public gt3 R;
    public boolean S;
    public vx5 T;
    public ap4 U;
    public rk2 V;

    public zq0(gt3 gt3Var, pk2 pk2Var, boolean z, boolean z2, String str, l75 l75Var, z72 z72Var) {
        this.A = gt3Var;
        this.B = pk2Var;
        this.C = z;
        this.D = str;
        this.E = l75Var;
        this.F = z2;
        this.G = z72Var;
        this.H = new b42(gt3Var, 0, new x(1, this, zq0.class, "onFocusChange", "onFocusChange(Z)V", 0, (byte) 0));
        lt3 lt3Var = pi3.a;
        this.O = new lt3();
        this.P = 0L;
        gt3 gt3Var2 = this.A;
        this.R = gt3Var2;
        this.S = gt3Var2 == null;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0042  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.aibrowser.runtime.s03
    public final boolean F(KeyEvent keyEvent) {
        m1();
        long jA = ko8.a(keyEvent);
        boolean z = this.F;
        byte b = 3;
        g11 g11Var = null;
        lt3 lt3Var = this.O;
        if (!z) {
            return this.F ? false : false;
        }
        byte b2 = 2;
        if (jo8.a(ko8.b(keyEvent), 2) && qp2.S(keyEvent)) {
            if (lt3Var.b(jA)) {
                return false;
            }
            at4 at4Var = new at4(this.P);
            lt3Var.i(jA, at4Var);
            if (this.A != null) {
                qp2.U(S0(), null, null, new d0(this, at4Var, g11Var, b2), 3);
                return true;
            }
        } else {
            if (this.F || !jo8.a(ko8.b(keyEvent), 1) || !qp2.S(keyEvent)) {
                return false;
            }
            at4 at4Var2 = (at4) lt3Var.g(jA);
            if (at4Var2 != null) {
                if (this.A != null) {
                    qp2.U(S0(), null, null, new d0(this, at4Var2, g11Var, b), 3);
                }
                n1();
            }
            if (at4Var2 == null) {
                return false;
            }
        }
        return true;
    }

    @Override // com.aibrowser.runtime.ep4
    public final void J() {
        rg2 rg2Var;
        gt3 gt3Var = this.A;
        if (gt3Var != null && (rg2Var = this.N) != null) {
            gt3Var.b(new sg2(rg2Var));
        }
        this.N = null;
        i1(false);
    }

    @Override // com.aibrowser.runtime.km5
    public final boolean L0() {
        return true;
    }

    @Override // com.aibrowser.runtime.km5
    public final void Q0(um5 um5Var) {
        l75 l75Var = this.E;
        if (l75Var != null) {
            sm5.n(um5Var, l75Var.a);
        }
        String str = this.D;
        u uVar = new u(this, (byte) 1);
        yz2[] yz2VarArr = sm5.a;
        um5Var.a(gm5.b, new q2(str, uVar));
        if (this.F) {
            this.H.Q0(um5Var);
        } else {
            um5Var.a(rm5.j, nm6.a);
        }
        h1(um5Var);
    }

    @Override // com.aibrowser.runtime.cb2
    public final String R() {
        return this.K;
    }

    @Override // com.aibrowser.runtime.kq3
    public final boolean T0() {
        return false;
    }

    @Override // com.aibrowser.runtime.kq3
    public final void W0() {
        z0();
        if (!this.S) {
            m1();
        }
        if (this.F) {
            e1(this.H);
        }
    }

    @Override // com.aibrowser.runtime.kq3
    public final void X0() {
        k1();
        if (this.R == null) {
            this.A = null;
        }
        hc1 hc1Var = this.L;
        if (hc1Var != null) {
            f1(hc1Var);
        }
        this.L = null;
        db2 db2Var = this.J;
        if (db2Var != null) {
            f1(db2Var);
        }
        this.J = null;
    }

    public final void i1(boolean z) {
        if (z) {
            this.V = null;
        } else {
            this.U = null;
        }
        gt3 gt3Var = this.A;
        if (gt3Var != null) {
            vx5 vx5Var = this.T;
            if (vx5Var == null || !vx5Var.b()) {
                at4 at4Var = z ? this.Q : this.M;
                if (at4Var != null) {
                    zs4 zs4Var = new zs4(at4Var);
                    bt2 bt2Var = (bt2) ((e11) S0()).k.b0(lr0.G);
                    qp2.U(S0(), null, null, new y(gt3Var, zs4Var, bt2Var != null ? bt2Var.j(new v(gt3Var, zs4Var, (byte) 0)) : null, (g11) null, (byte) 0), 3);
                }
            } else {
                vx5 vx5Var2 = this.T;
                if (vx5Var2 != null) {
                    vx5Var2.a(null);
                }
            }
            if (z) {
                this.Q = null;
            } else {
                this.M = null;
            }
        }
        this.K = "idle";
    }

    public final boolean j1() {
        m15 m15Var = new m15();
        fo2.E(this, db2.z, new eb2(new cd(m15Var, (byte) 1), (byte) 0));
        if (m15Var.k == null) {
            int i = ar0.b;
            ViewParent parent = hf8.a(this).getParent();
            while (parent != null && (parent instanceof ViewGroup)) {
                ViewGroup viewGroup = (ViewGroup) parent;
                if (!viewGroup.shouldDelayChildPressedState()) {
                    parent = viewGroup.getParent();
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0071 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x0073 A[LOOP:0: B:16:0x0037->B:26:0x0073, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x0076 A[EDGE_INSN: B:30:0x0076->B:27:0x0076 BREAK  A[LOOP:0: B:16:0x0037->B:26:0x0073], SYNTHETIC] */
    public final void k1() {
        gt3 gt3Var = this.A;
        lt3 lt3Var = this.O;
        if (gt3Var != null) {
            at4 at4Var = this.M;
            if (at4Var != null) {
                gt3Var.b(new zs4(at4Var));
            }
            at4 at4Var2 = this.Q;
            if (at4Var2 != null) {
                gt3Var.b(new zs4(at4Var2));
            }
            rg2 rg2Var = this.N;
            if (rg2Var != null) {
                gt3Var.b(new sg2(rg2Var));
            }
            Object[] objArr = lt3Var.c;
            long[] jArr = lt3Var.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i = 0;
                while (true) {
                    long j = jArr[i];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i != length) {
                            break;
                            break;
                        }
                        i++;
                    } else {
                        int i2 = 8 - ((~(i - length)) >>> 31);
                        for (int i3 = 0; i3 < i2; i3++) {
                            if ((255 & j) < 128) {
                                gt3Var.b(new zs4((at4) objArr[(i << 3) + i3]));
                            }
                            j >>= 8;
                        }
                        if (i2 != 8) {
                            break;
                        } else if (i != length) {
                            break;
                        } else {
                            i++;
                        }
                    }
                }
            }
        }
        this.M = null;
        this.Q = null;
        this.N = null;
        lt3Var.a();
    }

    @Override // com.aibrowser.runtime.s03
    public final boolean l(KeyEvent keyEvent) {
        return false;
    }

    public final void l1(long j, boolean z) {
        gt3 gt3Var = this.A;
        if (gt3Var != null) {
            vx5 vx5Var = this.T;
            if (vx5Var == null || !vx5Var.b()) {
                at4 at4Var = z ? this.Q : this.M;
                if (at4Var != null) {
                    qp2.U(S0(), null, null, new a0(at4Var, gt3Var, null), 3);
                }
            } else {
                vx5Var.a(null);
                qp2.U(S0(), null, null, new z(vx5Var, j, gt3Var, null), 3);
            }
            if (z) {
                this.Q = null;
            } else {
                this.M = null;
            }
        }
    }

    public final void m1() {
        if (this.L != null) {
            return;
        }
        pk2 pk2Var = this.C ? this.I : this.B;
        if (pk2Var != null) {
            gt3 gt3Var = this.A;
            if (gt3Var == null) {
                gt3Var = new gt3();
                this.A = gt3Var;
            }
            this.H.j1(gt3Var);
            gt3 gt3Var2 = this.A;
            gt3Var2.getClass();
            hc1 hc1VarA = pk2Var.a(gt3Var2);
            e1(hc1VarA);
            this.L = hc1VarA;
        }
    }

    public final void n1() {
        nw5 nw5Var = (nw5) t60.s(this, ay0.v);
        if (nw5Var != null) {
            nw5Var.a();
        }
        this.G.a();
    }

    public final void o1(gt3 gt3Var, pk2 pk2Var, boolean z, boolean z2, String str, l75 l75Var, z72 z72Var) {
        boolean z3;
        boolean z4;
        hc1 hc1Var;
        boolean z5 = true;
        if (qp2.o(this.R, gt3Var)) {
            z3 = false;
        } else {
            k1();
            this.R = gt3Var;
            this.A = gt3Var;
            z3 = true;
        }
        if (!qp2.o(this.B, pk2Var)) {
            this.B = pk2Var;
            z3 = true;
        }
        if (this.C != z) {
            this.C = z;
            if (z) {
                z0();
            }
            z3 = true;
        }
        boolean z6 = this.F;
        b42 b42Var = this.H;
        if (z6 != z2) {
            if (z2) {
                e1(b42Var);
            } else {
                f1(b42Var);
                k1();
            }
            hw2.q(this);
            if (!z2) {
                hc1 hc1Var2 = this.J;
                if (hc1Var2 != null) {
                    f1(hc1Var2);
                }
                this.J = null;
                this.K = "idle";
            }
            this.F = z2;
        }
        if (!qp2.o(this.D, str)) {
            this.D = str;
            hw2.q(this);
        }
        if (!qp2.o(this.E, l75Var)) {
            this.E = l75Var;
            hw2.q(this);
        }
        this.G = z72Var;
        boolean z7 = this.S;
        gt3 gt3Var2 = this.R;
        if (z7 == (gt3Var2 == null)) {
            z5 = z3;
            z4 = z7;
        } else {
            z4 = gt3Var2 == null;
            this.S = z4;
            if (z4 || this.L != null) {
                z7 = z4;
                z5 = z3;
                z4 = z7;
            }
        }
        if (z5 && ((hc1Var = this.L) != null || !z4)) {
            if (hc1Var != null) {
                f1(hc1Var);
            }
            this.L = null;
            m1();
        }
        b42Var.j1(this.A);
    }

    @Override // com.aibrowser.runtime.zk2
    public final void p0() {
        i1(true);
    }

    @Override // com.aibrowser.runtime.ep4
    public final void q0(to4 to4Var, uo4 uo4Var, long j) {
        long j2 = ((j >> 33) << 32) | (((j << 32) >> 33) & 4294967295L);
        this.P = (((long) Float.floatToRawIntBits((int) (j2 & 4294967295L))) & 4294967295L) | (Float.floatToRawIntBits((int) (j2 >> 32)) << 32);
        m1();
        boolean z = this.F;
        uo4 uo4Var2 = uo4.l;
        byte b = 1;
        byte b2 = 0;
        g11 g11Var = null;
        if (z) {
            if (this.J == null) {
                db2 db2Var = new db2(this);
                e1(db2Var);
                this.J = db2Var;
            }
            if (uo4Var == uo4Var2) {
                int i = to4Var.f;
                if (i == 4) {
                    qp2.U(S0(), null, null, new e0(this, g11Var, b2), 3);
                } else if (i == 5) {
                    qp2.U(S0(), null, null, new e0(this, g11Var, b), 3);
                }
            }
        }
        if (uo4Var != uo4Var2) {
            if (uo4Var == uo4.m) {
                if (this.U != null) {
                    List list = to4Var.a;
                    int size = list.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        ap4 ap4Var = (ap4) list.get(i2);
                        if (ap4Var.c() && ap4Var != this.U) {
                            i1(false);
                            break;
                        }
                    }
                }
                if (bk8.a(this.K, "recognized")) {
                    this.K = "idle";
                    return;
                }
                return;
            }
            return;
        }
        if (this.U == null) {
            if (f56.f(to4Var, true, false)) {
                ap4 ap4Var2 = (ap4) to4Var.a.get(0);
                ap4Var2.a();
                this.U = ap4Var2;
                if (this.F) {
                    this.K = "waiting";
                    gt3 gt3Var = this.A;
                    if (gt3Var != null) {
                        at4 at4Var = new at4(ap4Var2.c);
                        if (j1()) {
                            this.T = qp2.U(S0(), null, null, new c0(gt3Var, at4Var, this, null, (byte) 0), 3);
                            return;
                        } else {
                            this.M = at4Var;
                            qp2.U(S0(), null, null, new a0(gt3Var, at4Var, g11Var, (byte) 2), 3);
                            return;
                        }
                    }
                    return;
                }
                return;
            }
            return;
        }
        List list2 = to4Var.a;
        int size2 = list2.size();
        for (int i3 = 0; i3 < size2; i3++) {
            if (!qu2.m((ap4) list2.get(i3))) {
                long jG0 = t60.Q(this).I.G0(((as6) t60.s(this, ay0.t)).d());
                float fMax = Math.max(0.0f, Float.intBitsToFloat((int) (jG0 >> 32)) - ((int) (j >> 32))) / 2.0f;
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Math.max(0.0f, Float.intBitsToFloat((int) (jG0 & 4294967295L)) - ((int) (j & 4294967295L))) / 2.0f)) & 4294967295L) | (Float.floatToRawIntBits(fMax) << 32);
                int size3 = list2.size();
                for (int i4 = 0; i4 < size3; i4++) {
                    ap4 ap4Var3 = (ap4) list2.get(i4);
                    if (ap4Var3.c() || qu2.w(ap4Var3, j, jFloatToRawIntBits)) {
                        i1(false);
                        return;
                    }
                }
                return;
            }
        }
        ((ap4) list2.get(0)).a();
        if (this.F) {
            this.K = "recognized";
            ap4 ap4Var4 = this.U;
            ap4Var4.getClass();
            l1(ap4Var4.c, false);
            n1();
        }
        this.U = null;
    }

    @Override // com.aibrowser.runtime.zk2
    public final void t0(yf yfVar, uo4 uo4Var) {
        m1();
        if (this.F && this.J == null) {
            db2 db2Var = new db2(this);
            e1(db2Var);
            this.J = db2Var;
        }
        byte b = 1;
        if (uo4Var != uo4.l) {
            if (uo4Var == uo4.m) {
                if (this.V != null) {
                    ArrayList arrayList = (ArrayList) yfVar.c();
                    int size = arrayList.size();
                    for (int i = 0; i < size; i++) {
                        rk2 rk2Var = (rk2) arrayList.get(i);
                        if (rk2Var.e() && rk2Var != this.V) {
                            i1(true);
                            break;
                        }
                    }
                }
                if (bk8.a(this.K, "recognized")) {
                    this.K = "idle";
                    return;
                }
                return;
            }
            return;
        }
        g11 g11Var = null;
        if (this.V == null) {
            ArrayList arrayList2 = (ArrayList) yfVar.c();
            int size2 = arrayList2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                if (jl8.a((rk2) arrayList2.get(i2))) {
                    rk2 rk2Var2 = (rk2) ((ArrayList) yfVar.c()).get(0);
                    rk2Var2.a();
                    this.V = rk2Var2;
                    if (this.F) {
                        this.K = "waiting";
                        gt3 gt3Var = this.A;
                        if (gt3Var != null) {
                            at4 at4Var = new at4(rk2Var2.b());
                            if (j1()) {
                                this.T = qp2.U(S0(), null, null, new b0(gt3Var, at4Var, this, null, (byte) 0), 3);
                                return;
                            } else {
                                this.Q = at4Var;
                                qp2.U(S0(), null, null, new a0(gt3Var, at4Var, g11Var, b), 3);
                                return;
                            }
                        }
                        return;
                    }
                    return;
                }
            }
            return;
        }
        ArrayList arrayList3 = (ArrayList) yfVar.c();
        int size3 = arrayList3.size();
        for (int i3 = 0; i3 < size3; i3++) {
            rk2 rk2Var3 = (rk2) arrayList3.get(i3);
            if (rk2Var3.e() || !rk2Var3.d() || rk2Var3.c()) {
                float f = ((as6) t60.s(this, ay0.t)).f();
                ArrayList arrayList4 = (ArrayList) yfVar.c();
                int size4 = arrayList4.size();
                for (int i4 = 0; i4 < size4; i4++) {
                    rk2 rk2Var4 = (rk2) arrayList4.get(i4);
                    long jB = rk2Var4.b();
                    rk2 rk2Var5 = this.V;
                    rk2Var5.getClass();
                    boolean z = Math.abs(c34.c(c34.e(jB, rk2Var5.b()))) > f;
                    if (rk2Var4.e() || z) {
                        i1(true);
                        return;
                    }
                }
                return;
            }
        }
        ((rk2) ((ArrayList) yfVar.c()).get(0)).a();
        if (this.F) {
            this.K = "recognized";
            rk2 rk2Var6 = this.V;
            rk2Var6.getClass();
            l1(rk2Var6.b(), true);
            n1();
        }
        this.V = null;
    }

    @Override // com.aibrowser.runtime.d24
    public final void z0() {
        if (this.C) {
            fo2.z(this, new u(this, (byte) 0));
        }
    }

    public void h1(um5 um5Var) {
    }
}
