package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class rl5 implements w35 {
    public ml5 B;
    public boolean C;
    public d31 D;
    public fo4 E;
    public final lt3 F;
    public final b73 G;
    public boolean H;
    public final cm5 k;
    public wd2 o;
    public k82 p;
    public c34 u;
    public o53 v;
    public final hi4 l = ip2.A(null);
    public final hi4 m = ip2.A(Boolean.TRUE);
    public k82 n = new xk5(this, (byte) 7);
    public final ve6 q = new ve6();
    public final o32 r = new o32();
    public final hi4 s = ip2.A(Boolean.FALSE);
    public final pd1 t = zv5.b(new uk5(this, (byte) 5));
    public final hi4 w = new hi4(nm6.a, lr0.H);
    public final hi4 x = ip2.A(null);
    public final hi4 y = ip2.A(null);
    public final hi4 z = ip2.A(null);
    public final hi4 A = ip2.A(null);

    public rl5(cm5 cm5Var) {
        this.k = cm5Var;
        lt3 lt3Var = pi3.a;
        this.F = new lt3();
        this.G = hw2.t(fc3.l, new uk5(this, (byte) 6));
        cm5Var.e = new xk5(this, (byte) 8);
        cm5Var.f = new eh(this, (byte) 3);
        cm5Var.g = new pl5(this);
        cm5Var.h = new uk5(this, (byte) 3);
        cm5Var.i = new xk5(this, (byte) 1);
        cm5Var.j = new xk5(this, (byte) 2);
    }

    public final long a(o53 o53Var, long j) {
        o53 o53Var2 = this.v;
        if (o53Var2 == null || !o53Var2.s()) {
            return 9205357640488583168L;
        }
        return n().T(o53Var, j);
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0011  */
    public final void b() {
        an anVarD;
        k82 k82Var;
        int iNextIndex;
        if (j() != null) {
            cm5 cm5Var = this.k;
            if (cm5Var.a().e == 0) {
                anVarD = null;
            } else {
                ym ymVar = new ym();
                ArrayList arrayListF = cm5Var.f(n());
                ListIterator listIterator = arrayListF.listIterator(arrayListF.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        iNextIndex = -1;
                        break;
                    }
                    qk5 qk5Var = (qk5) cm5Var.a().e(((qs3) listIterator.previous()).a);
                    if (qk5Var != null && qk5Var.a.b != qk5Var.b.b) {
                        iNextIndex = listIterator.nextIndex();
                        break;
                    }
                }
                if (iNextIndex != -1) {
                    int size = arrayListF.size();
                    int i = 0;
                    while (i < size) {
                        qs3 qs3Var = (qs3) arrayListF.get(i);
                        qk5 qk5Var2 = (qk5) cm5Var.a().e(qs3Var.a);
                        if (qk5Var2 != null) {
                            an anVarE = qs3Var.e();
                            long jD = fo2.d(qk5Var2.a.b, qk5Var2.b.b);
                            boolean z = i >= iNextIndex;
                            ymVar.c(anVarE, zb6.g(jD), zb6.f(jD));
                            if (!z) {
                                ymVar.k.append('\n');
                            }
                        }
                        i++;
                    }
                }
                anVarD = ymVar.d();
            }
        } else {
            anVarD = null;
        }
        if (anVarD != null) {
            an anVar = anVarD.l.length() > 0 ? anVarD : null;
            if (anVar == null || (k82Var = this.p) == null) {
                return;
            }
            k82Var.A(anVar);
        }
    }

    @Override // com.aibrowser.runtime.w35
    public final void c() {
        r();
    }

    public final qs3 d(pk5 pk5Var) {
        return (qs3) this.k.c.e(pk5Var.c);
    }

    @Override // com.aibrowser.runtime.w35
    public final void e() {
        r();
    }

    public final lq3 g() {
        return rl3.W(b91.P(new sc((byte) 15, null, this)), this.q, new ns((byte) 2, null, this), null, new xk5(this, (byte) 3));
    }

    public final gh4 h() {
        int iNextIndex;
        int iG;
        int length;
        if (j() == null) {
            return null;
        }
        cm5 cm5Var = this.k;
        if (cm5Var.b.isEmpty()) {
            return null;
        }
        ym ymVar = new ym();
        ArrayList arrayListF = cm5Var.f(n());
        ListIterator listIterator = arrayListF.listIterator(arrayListF.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                iNextIndex = -1;
                break;
            }
            qk5 qk5Var = (qk5) cm5Var.a().e(((qs3) listIterator.previous()).a);
            if (qk5Var != null && qk5Var.a.b != qk5Var.b.b) {
                iNextIndex = listIterator.nextIndex();
                break;
            }
        }
        if (iNextIndex != -1) {
            int size = arrayListF.size();
            iG = -1;
            length = -1;
            int i = 0;
            while (i < size) {
                qs3 qs3Var = (qs3) arrayListF.get(i);
                qk5 qk5Var2 = (qk5) cm5Var.a().e(qs3Var.a);
                if (qk5Var2 != null) {
                    an anVarE = qs3Var.e();
                    long jD = fo2.d(qk5Var2.a.b, qk5Var2.b.b);
                    boolean z = i >= iNextIndex;
                    if (iG == -1) {
                        iG = zb6.g(jD);
                        ymVar.c(anVarE, 0, zb6.g(jD));
                    }
                    ymVar.c(anVarE, zb6.g(jD), zb6.f(jD));
                    StringBuilder sb = ymVar.k;
                    if (z) {
                        length = sb.length();
                        ymVar.c(anVarE, zb6.f(jD), anVarE.l.length());
                    } else {
                        sb.append('\n');
                    }
                }
                i++;
            }
        } else {
            iG = -1;
            length = -1;
        }
        an anVarD = ymVar.d();
        if (iG == -1 || length == -1) {
            return null;
        }
        return new gh4(anVarD, new zb6(fo2.d(iG, length)));
    }

    public final kd2 i() {
        return (kd2) this.z.getValue();
    }

    public final qk5 j() {
        return (qk5) this.l.getValue();
    }

    public final boolean k() {
        return ((Boolean) this.m.getValue()).booleanValue();
    }

    public final boolean l() {
        qk5 qk5VarJ = j();
        if (qk5VarJ != null) {
            pk5 pk5Var = qk5VarJ.b;
            pk5 pk5Var2 = qk5VarJ.a;
            if (!qp2.o(pk5Var2, pk5Var)) {
                if (pk5Var2.c == pk5Var.c) {
                    return true;
                }
                o53 o53VarN = n();
                cm5 cm5Var = this.k;
                ArrayList arrayListF = cm5Var.f(o53VarN);
                int size = arrayListF.size();
                for (int i = 0; i < size; i++) {
                    qk5 qk5Var = (qk5) cm5Var.a().e(((qs3) arrayListF.get(i)).a);
                    if (qk5Var != null && qk5Var.a.b != qk5Var.b.b) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void m() {
        wd2 wd2Var;
        lt3 lt3Var = pi3.a;
        lt3Var.getClass();
        this.k.k.setValue(lt3Var);
        q(false);
        this.B = null;
        if (j() != null) {
            this.n.A(null);
            if (!k() || (wd2Var = this.o) == null) {
                return;
            }
            ((tn4) wd2Var).a(9);
        }
    }

    public final o53 n() {
        o53 o53Var = this.v;
        if (o53Var != null) {
            if (!o53Var.s()) {
                ul2.a("unattached coordinates");
            }
            return o53Var;
        }
        ul2.b("null coordinates");
        bv1.t();
        return null;
    }

    public final void o(boolean z) {
        hi4 hi4Var = this.m;
        if (((Boolean) hi4Var.getValue()).booleanValue() != z) {
            hi4Var.setValue(Boolean.valueOf(z));
            u();
        }
    }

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
    public final void p(qk5 qk5Var) {
        long j;
        char c;
        long j2;
        long j3;
        qs3 qs3Var;
        fa3 fa3Var;
        long j4;
        char c2;
        long j5;
        hi4 hi4Var = this.l;
        if (qp2.o(hi4Var.getValue(), qk5Var)) {
            return;
        }
        hi4Var.setValue(qk5Var);
        if (qk5Var != null) {
            s();
        }
        lt3 lt3Var = this.F;
        long[] jArr = lt3Var.a;
        int length = jArr.length - 2;
        long j6 = 255;
        char c3 = 7;
        cm5 cm5Var = this.k;
        long j7 = -9187201950435737472L;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j8 = jArr[i];
                j3 = 128;
                if ((((~j8) << c3) & j8 & j7) != j7) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    int i3 = 0;
                    while (i3 < i2) {
                        if ((j8 & j6) < 128) {
                            j4 = j6;
                            int i4 = (i << 3) + i3;
                            c2 = c3;
                            j5 = j7;
                            long j9 = lt3Var.b[i4];
                            fa3 fa3Var2 = (fa3) lt3Var.c[i4];
                            boolean zB = cm5Var.a().b(j9);
                            if (!zB) {
                                fa3Var2.b();
                            }
                            if (!zB) {
                                lt3Var.h(i4);
                            }
                        } else {
                            j4 = j6;
                            c2 = c3;
                            j5 = j7;
                        }
                        j8 >>= 8;
                        i3++;
                        c3 = c2;
                        j6 = j4;
                        j7 = j5;
                    }
                    j = j6;
                    c = c3;
                    j2 = j7;
                    if (i2 != 8) {
                        break;
                    }
                } else {
                    j = j6;
                    c = c3;
                    j2 = j7;
                }
                if (i == length) {
                    break;
                }
                i++;
                c3 = c;
                j6 = j;
                j7 = j2;
            }
        } else {
            j = 255;
            c = 7;
            j2 = -9187201950435737472L;
            j3 = 128;
        }
        lt3 lt3VarA = cm5Var.a();
        long[] jArr2 = lt3VarA.b;
        Object[] objArr = lt3VarA.c;
        long[] jArr3 = lt3VarA.a;
        int length2 = jArr3.length - 2;
        if (length2 < 0) {
            return;
        }
        int i5 = 0;
        while (true) {
            long j10 = jArr3[i5];
            if ((((~j10) << c) & j10 & j2) != j2) {
                int i6 = 8 - ((~(i5 - length2)) >>> 31);
                for (int i7 = 0; i7 < i6; i7++) {
                    if ((j10 & j) < j3) {
                        int i8 = (i5 << 3) + i7;
                        long j11 = jArr2[i8];
                        qk5 qk5Var2 = (qk5) objArr[i8];
                        if (qk5Var2.a.b != qk5Var2.b.b && (qs3Var = (qs3) cm5Var.c.e(j11)) != null && (fa3Var = (fa3) qs3Var.d.a()) != null && !lt3Var.b(j11)) {
                            fa3Var.a();
                            lt3Var.i(j11, fa3Var);
                        }
                    }
                    j10 >>= 8;
                }
                if (i6 != 8) {
                    return;
                }
            }
            if (i5 == length2) {
                return;
            } else {
                i5++;
            }
        }
    }

    public final void q(boolean z) {
        this.H = z;
        u();
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0042 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:15:0x0044 A[LOOP:0: B:5:0x000d->B:15:0x0044, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:19:0x0047 A[EDGE_INSN: B:19:0x0047->B:16:0x0047 BREAK  A[LOOP:0: B:5:0x000d->B:15:0x0044], SYNTHETIC] */
    public final void r() {
        lt3 lt3Var = this.F;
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
                            ((fa3) objArr[(i << 3) + i3]).b();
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
        lt3Var.a();
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0083  */
    /* JADX WARN: Code duplicated, block: B:44:0x008f  */
    /* JADX WARN: Code duplicated, block: B:48:0x00a6  */
    public final void s() {
        long j;
        c34 c34Var;
        long jA;
        c34 c34Var2;
        pk5 pk5Var;
        pk5 pk5Var2;
        qk5 qk5VarJ = j();
        o53 o53Var = this.v;
        c34 c34Var3 = null;
        qs3 qs3VarD = (qk5VarJ == null || (pk5Var2 = qk5VarJ.a) == null) ? null : d(pk5Var2);
        qs3 qs3VarD2 = (qk5VarJ == null || (pk5Var = qk5VarJ.b) == null) ? null : d(pk5Var);
        o53 o53VarC = qs3VarD != null ? qs3VarD.c() : null;
        o53 o53VarC2 = qs3VarD2 != null ? qs3VarD2.c() : null;
        hi4 hi4Var = this.y;
        hi4 hi4Var2 = this.x;
        if (qk5VarJ == null || o53Var == null || !o53Var.s() || (o53VarC == null && o53VarC2 == null)) {
            hi4Var2.setValue(null);
            hi4Var.setValue(null);
            return;
        }
        c15 c15VarD = ht7.d(o53Var);
        if (o53VarC != null) {
            j = 9205357640488583168L;
            long jA2 = qs3VarD.a(qk5VarJ, true);
            if ((jA2 & 9223372034707292159L) != 9205357640488583168L) {
                long jT = o53Var.T(o53VarC, jA2);
                c34Var = new c34(jT);
                if (i() != kd2.l && !ht7.a(jT, c15VarD)) {
                }
            }
            hi4Var2.setValue(c34Var);
            if (o53VarC2 != null) {
                jA = qs3VarD2.a(qk5VarJ, false);
                if ((jA & 9223372034707292159L) != j) {
                    long jT2 = o53Var.T(o53VarC2, jA);
                    c34Var2 = new c34(jT2);
                    if (i() != kd2.m || ht7.a(jT2, c15VarD)) {
                        c34Var3 = c34Var2;
                    }
                }
            }
            hi4Var.setValue(c34Var3);
        }
        j = 9205357640488583168L;
        c34Var = null;
        hi4Var2.setValue(c34Var);
        if (o53VarC2 != null) {
            jA = qs3VarD2.a(qk5VarJ, false);
            if ((jA & 9223372034707292159L) != j) {
                long jT3 = o53Var.T(o53VarC2, jA);
                c34Var2 = new c34(jT3);
                if (i() != kd2.m) {
                    c34Var3 = c34Var2;
                } else {
                    c34Var3 = c34Var2;
                }
            }
        }
        hi4Var.setValue(c34Var3);
    }

    public final boolean t(long j, long j2, boolean z, rk5 rk5Var) {
        jt3 jt3Var;
        ArrayList arrayList;
        ml5 ml5Var;
        cm5 cm5Var;
        o53 o53VarC;
        t70 t70Var;
        c34 c34Var;
        ml5 qs5Var;
        pb6 pb6Var;
        int i;
        int i2;
        int i3;
        long j3;
        zh1 zh1VarA;
        zh1 zh1Var;
        zh1 zh1Var2;
        nl5 nl5Var;
        zh1 zh1Var3;
        zh1 zh1Var4;
        zh1 zh1Var5;
        zh1 zh1Var6;
        int i4;
        int i5;
        pk5 pk5Var;
        pk5 pk5Var2;
        zh1 zh1VarD;
        this.z.setValue(z ? kd2.l : kd2.m);
        c34 c34Var2 = new c34(j);
        hi4 hi4Var = this.A;
        hi4Var.setValue(c34Var2);
        o53 o53VarN = n();
        cm5 cm5Var2 = this.k;
        ArrayList arrayListF = cm5Var2.f(o53VarN);
        int i6 = oi3.a;
        jt3 jt3Var2 = new jt3(6);
        int size = arrayListF.size();
        for (int i7 = 0; i7 < size; i7++) {
            jt3Var2.e(((qs3) arrayListF.get(i7)).a, i7);
        }
        long j4 = j2 & 9223372034707292159L;
        int i8 = 1;
        nl5 nl5Var2 = new nl5(j, j2, o53VarN, z, j4 == 9205357640488583168L ? null : j(), j4 == 9205357640488583168L ? null : this.B, new ix1(jt3Var2, (byte) 7), !k());
        int size2 = arrayListF.size();
        int i9 = 0;
        while (true) {
            jt3Var = nl5Var2.i;
            arrayList = nl5Var2.j;
            if (i9 >= size2) {
                break;
            }
            qs3 qs3Var = (qs3) arrayListF.get(i9);
            o53 o53VarC2 = qs3Var.c();
            if (o53VarC2 == null || (pb6Var = (pb6) qs3Var.c.a()) == null) {
                cm5Var2 = cm5Var2;
                i2 = size2;
                i3 = i9;
                hi4Var = hi4Var;
                arrayListF = arrayListF;
                i = i8;
                nl5Var = nl5Var2;
            } else {
                i = i8;
                long jT = nl5Var2.c.T(o53VarC2, 0L);
                long jE = c34.e(nl5Var2.a, jT);
                ml5 ml5Var2 = nl5Var2.f;
                i2 = size2;
                i3 = i9;
                jk5 jk5VarD = ml5Var2 != null ? ml5Var2.d(qs3Var.a) : null;
                boolean z2 = nl5Var2.d;
                int i10 = jk5VarD != null ? z2 ? jk5VarD.c : jk5VarD.d : -1;
                long j5 = nl5Var2.b;
                long jE2 = (j5 & 9223372034707292159L) == 9205357640488583168L ? 9205357640488583168L : c34.e(j5, jT);
                long j6 = qs3Var.a;
                long j7 = pb6Var.c;
                float f = (int) (j7 >> 32);
                float f2 = (int) (j7 & 4294967295L);
                int i11 = (int) (jE >> 32);
                float fIntBitsToFloat = Float.intBitsToFloat(i11);
                zh1 zh1Var7 = zh1.m;
                zh1 zh1Var8 = zh1.k;
                zh1 zh1Var9 = zh1.l;
                zh1 zh1Var10 = fIntBitsToFloat < 0.0f ? zh1Var8 : Float.intBitsToFloat(i11) > f ? zh1Var7 : zh1Var9;
                int i12 = (int) (jE & 4294967295L);
                if (Float.intBitsToFloat(i12) < 0.0f) {
                    zh1Var7 = zh1Var8;
                } else if (Float.intBitsToFloat(i12) <= f2) {
                    zh1Var7 = zh1Var9;
                }
                qk5 qk5Var = nl5Var2.e;
                if (z2) {
                    nl5 nl5Var3 = nl5Var2;
                    j3 = j6;
                    zh1VarA = jr8.a(zh1Var10, zh1Var7, nl5Var3, j3, qk5Var != null ? qk5Var.b : null);
                    zh1Var4 = zh1VarA;
                    zh1Var = zh1Var10;
                    zh1Var2 = zh1Var7;
                    nl5Var = nl5Var3;
                    zh1Var3 = zh1Var4;
                    zh1Var6 = zh1Var;
                    zh1Var5 = zh1Var2;
                } else {
                    nl5 nl5Var4 = nl5Var2;
                    j3 = j6;
                    zh1VarA = jr8.a(zh1Var10, zh1Var7, nl5Var4, j3, qk5Var != null ? qk5Var.a : null);
                    zh1Var = zh1Var10;
                    zh1Var2 = zh1Var7;
                    nl5Var = nl5Var4;
                    zh1Var3 = zh1Var;
                    zh1Var4 = zh1Var2;
                    zh1Var5 = zh1VarA;
                    zh1Var6 = zh1Var5;
                }
                if (nl5Var.h || (zh1VarD = au7.d(zh1Var, zh1Var2)) == zh1Var9 || zh1VarD != zh1VarA) {
                    int length = pb6Var.a.a.l.length();
                    ix1 ix1Var = nl5Var.g;
                    if (z2) {
                        int iB = jr8.b(jE, pb6Var);
                        if (qk5Var == null || (pk5Var2 = qk5Var.b) == null) {
                            length = iB;
                        } else {
                            int iCompare = ix1Var.compare(Long.valueOf(pk5Var2.c), Long.valueOf(j3));
                            if (iCompare < 0) {
                                length = 0;
                            } else if (iCompare <= 0) {
                                length = pk5Var2.b;
                            }
                        }
                        i5 = length;
                        i4 = iB;
                    } else {
                        int iB2 = jr8.b(jE, pb6Var);
                        if (qk5Var == null || (pk5Var = qk5Var.a) == null) {
                            length = iB2;
                        } else {
                            int iCompare2 = ix1Var.compare(Long.valueOf(pk5Var.c), Long.valueOf(j3));
                            if (iCompare2 < 0) {
                                length = 0;
                            } else if (iCompare2 <= 0) {
                                length = pk5Var.b;
                            }
                        }
                        i4 = length;
                        i5 = iB2;
                    }
                    int iB3 = i10 != -1 ? i10 : (jE2 & 9223372034707292159L) == 9205357640488583168L ? -1 : jr8.b(jE2, pb6Var);
                    int i13 = nl5Var.m + 2;
                    nl5Var.m = i13;
                    long j8 = j3;
                    jk5 jk5Var = new jk5(j8, i13, i4, i5, iB3, pb6Var);
                    nl5Var.k = nl5Var.a(nl5Var.k, zh1Var6, zh1Var5);
                    nl5Var.l = nl5Var.a(nl5Var.l, zh1Var3, zh1Var4);
                    jt3Var.e(j8, arrayList.size());
                    arrayList.add(jk5Var);
                }
            }
            i9 = i3 + 1;
            nl5Var2 = nl5Var;
            hi4Var = hi4Var;
            cm5Var2 = cm5Var2;
            i8 = i;
            size2 = i2;
            arrayListF = arrayListF;
        }
        cm5 cm5Var3 = cm5Var2;
        nl5 nl5Var5 = nl5Var2;
        hi4 hi4Var2 = hi4Var;
        int i14 = i8;
        int i15 = nl5Var5.m + 1;
        int size3 = arrayList.size();
        if (size3 != 0) {
            if (size3 != i14) {
                int i16 = nl5Var5.k;
                int i17 = i16 == -1 ? i15 : i16;
                int i18 = nl5Var5.l;
                qs5Var = new ks3(jt3Var, arrayList, i17, i18 == -1 ? i15 : i18, nl5Var5.d, nl5Var5.e);
            } else {
                jk5 jk5Var2 = (jk5) is0.Z0(arrayList);
                int i19 = nl5Var5.k;
                int i20 = i19 == -1 ? i15 : i19;
                int i21 = nl5Var5.l;
                qs5Var = new qs5(nl5Var5.d, i20, i21 == -1 ? i15 : i21, nl5Var5.e, jk5Var2);
            }
            ml5Var = qs5Var;
        } else {
            ml5Var = null;
        }
        if (ml5Var == null) {
            return false;
        }
        boolean zF = ml5Var.f(this.B);
        if (zF) {
            qk5 qk5VarA = rk5Var.a(ml5Var);
            if (qp2.o(qk5VarA, j())) {
                cm5Var = cm5Var3;
            } else {
                if (k()) {
                    cm5Var = cm5Var3;
                    ArrayList arrayList2 = cm5Var.b;
                    int size4 = arrayList2.size();
                    for (int i22 = 0; i22 < size4; i22++) {
                        if (((qs3) arrayList2.get(i22)).e().l.length() > 0) {
                            wd2 wd2Var = this.o;
                            if (wd2Var == null) {
                                break;
                            }
                            ((tn4) wd2Var).a(9);
                            break;
                        }
                    }
                } else {
                    cm5Var = cm5Var3;
                }
                cm5Var.k.setValue(ml5Var.k(qk5VarA));
                this.n.A(qk5VarA);
                this.C = false;
            }
            this.B = ml5Var;
        } else {
            cm5Var = cm5Var3;
        }
        ml5 ml5Var3 = this.B;
        if (ml5Var3 != null) {
            jk5 jk5VarB = ml5Var3.b();
            qs3 qs3Var2 = (qs3) cm5Var.c.e(jk5VarB.a);
            if (qs3Var2 != null && (o53VarC = qs3Var2.c()) != null && (t70Var = qs3Var2.e) != null && (c34Var = (c34) hi4Var2.getValue()) != null) {
                long jT2 = o53VarC.T(n(), c34Var.a);
                m15 m15Var = new m15();
                m15Var.k = fo2.c(jT2, 0L);
                if (k()) {
                    c15 c15VarC = jk5VarB.f.c(ml5Var3.a() ? jk5VarB.c : jk5VarB.d);
                    c15 c15Var = (c15) m15Var.k;
                    m15Var.k = new c15(Math.min(c15Var.a, c15VarC.a), Math.min(c15Var.b, c15VarC.b), Math.max(c15Var.c, c15VarC.c), Math.max(c15Var.d, c15VarC.d));
                }
                c15 c15Var2 = (c15) m15Var.k;
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(et2.n(Float.intBitsToFloat((int) (jT2 & 4294967295L)), 0.0f, (int) (o53VarC.p() & 4294967295L)))) & 4294967295L) | (((long) Float.floatToRawIntBits(et2.n(Float.intBitsToFloat((int) (jT2 >> 32)), 0.0f, (int) (o53VarC.p() >> 32)))) << 32);
                int i23 = (int) (jFloatToRawIntBits >> 32);
                int i24 = (int) (jFloatToRawIntBits & 4294967295L);
                m15Var.k = new c15(Math.min(c15Var2.a, Float.intBitsToFloat(i23)), Math.min(c15Var2.b, Float.intBitsToFloat(i24)), Math.max(c15Var2.c, Float.intBitsToFloat(i23)), Math.max(c15Var2.d, Float.intBitsToFloat(i24)));
                d31 d31Var = this.D;
                if (d31Var != null) {
                    qp2.U(d31Var, null, g31.n, new r12(t70Var, m15Var, null, (byte) 19), 1);
                }
            }
        }
        return zF;
    }

    public final void u() {
        vx5 vx5Var;
        if (((Boolean) this.s.getValue()).booleanValue()) {
            boolean z = this.H;
            ve6 ve6Var = this.q;
            if (z && k()) {
                if (((c15) this.t.getValue()) == null) {
                    return;
                }
                ve6Var.a();
            } else {
                c76 c76Var = ve6Var.a;
                if (c76Var == null || (vx5Var = c76Var.E) == null) {
                    return;
                }
                vx5Var.a(null);
                c76Var.E = null;
            }
        }
    }

    @Override // com.aibrowser.runtime.w35
    public final void f() {
    }
}
