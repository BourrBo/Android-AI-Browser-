package com.aibrowser.runtime;

import android.os.Trace;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class z92 {
    public int A;
    public int B;
    public boolean C;
    public final y92 D;
    public final ArrayList E;
    public boolean F;
    public au5 G;
    public bu5 H;
    public eu5 I;
    public boolean J;
    public zl4 K;
    public an0 L;
    public final fx0 M;
    public t92 N;
    public rz1 O;
    public gr5 P;
    public final rx0 Q;
    public final u21 R;
    public boolean S;
    public long T;
    public aa2 U;
    public final kr a;
    public final ox0 b;
    public final bu5 c;
    public final gu3 d;
    public final an0 e;
    public final an0 f;
    public final d45 g;
    public final tx0 h;
    public da2 j;
    public int k;
    public int l;
    public int m;
    public int[] o;
    public ct3 p;
    public boolean q;
    public boolean r;
    public et3 v;
    public boolean w;
    public boolean y;
    public final ArrayList i = new ArrayList();
    public final ho2 n = new ho2();
    public final ArrayList s = new ArrayList();
    public final ho2 t = new ho2();
    public zl4 u = zl4.n;
    public final ho2 x = new ho2();
    public int z = -1;

    public z92(kr krVar, ox0 ox0Var, bu5 bu5Var, gu3 gu3Var, an0 an0Var, an0 an0Var2, d45 d45Var, tx0 tx0Var) {
        this.a = krVar;
        this.b = ox0Var;
        this.c = bu5Var;
        this.d = gu3Var;
        this.e = an0Var;
        this.f = an0Var2;
        this.g = d45Var;
        this.h = tx0Var;
        this.C = ox0Var.f() || ox0Var.d();
        this.D = new y92(this, (byte) 0);
        this.E = new ArrayList();
        au5 au5VarC = bu5Var.c();
        au5VarC.c();
        this.G = au5VarC;
        bu5 bu5Var2 = new bu5();
        if (ox0Var.f()) {
            bu5Var2.b();
        }
        if (ox0Var.d()) {
            bu5Var2.u = new et3();
        }
        this.H = bu5Var2;
        eu5 eu5VarE = bu5Var2.e();
        eu5VarE.e(true);
        this.I = eu5VarE;
        this.M = new fx0(this, an0Var);
        au5 au5VarC2 = this.H.c();
        try {
            t92 t92VarA = au5VarC2.a(0);
            au5VarC2.c();
            this.N = t92VarA;
            this.O = new rz1();
            this.Q = new rx0(this);
            u21 u21VarJ = ox0Var.j();
            u21 u21VarY = y();
            this.R = u21VarJ.T(u21VarY == null ? iq1.k : u21VarY);
        } catch (Throwable th) {
            au5VarC2.c();
            throw th;
        }
    }

    public static final int M(z92 z92Var, int i, boolean z, int i2) throws Throwable {
        int i3;
        long[] jArr;
        int i4;
        int i5;
        au5 au5Var;
        au5 au5Var2 = z92Var.G;
        int i6 = 0;
        if (au5Var2.j(i)) {
            int i7 = au5Var2.i(i);
            Object objP = au5Var2.p(au5Var2.b, i);
            if (i7 == 206 && qp2.o(objP, ix0.e)) {
                Object objH = au5Var2.h(i, 0);
                ea2 ea2Var = objH instanceof ea2 ? (ea2) objH : null;
                w35 w35Var = ea2Var != null ? ea2Var.a : null;
                w92 w92Var = w35Var instanceof w92 ? (w92) w35Var : null;
                if (w92Var != null) {
                    eu3 eu3Var = w92Var.k.e;
                    Object[] objArr = eu3Var.b;
                    long[] jArr2 = eu3Var.a;
                    int length = jArr2.length - 2;
                    if (length >= 0) {
                        int i8 = 0;
                        while (true) {
                            long j = jArr2[i8];
                            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i9 = 8;
                                int i10 = 8 - ((~(i8 - length)) >>> 31);
                                int i11 = i6;
                                while (i11 < i10) {
                                    if ((255 & j) < 128) {
                                        z92 z92Var2 = (z92) objArr[(i8 << 3) + i11];
                                        bu5 bu5Var = z92Var2.c;
                                        if (bu5Var.l <= 0 || (bu5Var.k[1] & 67108864) == 0) {
                                            i5 = i6;
                                        } else {
                                            tx0 tx0Var = z92Var2.h;
                                            synchronized (tx0Var.n) {
                                                tx0Var.p();
                                                du3 du3Var = tx0Var.x;
                                                tx0Var.x = ao2.m();
                                                try {
                                                    tx0Var.F.c0(du3Var);
                                                } catch (Throwable th) {
                                                    tx0Var.x = du3Var;
                                                    throw th;
                                                }
                                            }
                                            an0 an0Var = new an0();
                                            z92Var2.L = an0Var;
                                            au5 au5VarC = z92Var2.c.c();
                                            try {
                                                z92Var2.G = au5VarC;
                                                fx0 fx0Var = z92Var2.M;
                                                an0 an0Var2 = fx0Var.b;
                                                try {
                                                    fx0Var.b = an0Var;
                                                    z92Var2.L(0);
                                                    fx0 fx0Var2 = z92Var2.M;
                                                    fx0Var2.b();
                                                    try {
                                                        if (fx0Var2.c) {
                                                            au5Var = au5VarC;
                                                            try {
                                                                fx0Var2.b.s.V(e64.c);
                                                                if (fx0Var2.c) {
                                                                    fx0Var2.d(false);
                                                                    fx0Var2.d(false);
                                                                    fx0Var2.b.s.V(o54.c);
                                                                    i5 = 0;
                                                                    fx0Var2.c = false;
                                                                }
                                                                fx0Var.b = an0Var2;
                                                                au5Var.c();
                                                            } catch (Throwable th2) {
                                                                th = th2;
                                                                fx0Var.b = an0Var2;
                                                                throw th;
                                                            }
                                                        } else {
                                                            au5Var = au5VarC;
                                                        }
                                                        fx0Var.b = an0Var2;
                                                        au5Var.c();
                                                    } catch (Throwable th3) {
                                                        th = th3;
                                                        au5Var.c();
                                                        throw th;
                                                    }
                                                    i5 = 0;
                                                } catch (Throwable th4) {
                                                    th = th4;
                                                    au5Var = au5VarC;
                                                }
                                            } catch (Throwable th5) {
                                                th = th5;
                                                au5Var = au5VarC;
                                            }
                                        }
                                        z92Var.b.r(z92Var2.h);
                                    } else {
                                        jArr2 = jArr2;
                                        i5 = i6;
                                        i9 = i9;
                                    }
                                    j >>= i9;
                                    i11++;
                                    i9 = i9;
                                    i6 = i5;
                                    jArr2 = jArr2;
                                }
                                jArr = jArr2;
                                i4 = i6;
                                if (i10 != i9) {
                                    break;
                                }
                            } else {
                                jArr = jArr2;
                                i4 = i6;
                            }
                            if (i8 == length) {
                                break;
                            }
                            i8++;
                            i6 = i4;
                            jArr2 = jArr;
                        }
                    }
                }
                return au5Var2.o(i);
            }
            i3 = 1;
            if (!au5Var2.l(i)) {
                return au5Var2.o(i);
            }
        } else {
            i3 = 1;
            if (au5Var2.d(i)) {
                int i12 = au5Var2.b[(i * 5) + 3] + i;
                int iM = 0;
                for (int i13 = i + 1; i13 < i12; i13 += au5Var2.b[(i13 * 5) + 3]) {
                    boolean zL = au5Var2.l(i13);
                    if (zL) {
                        z92Var.M.c();
                        fx0 fx0Var3 = z92Var.M;
                        Object objN = au5Var2.n(i13);
                        fx0Var3.c();
                        fx0Var3.h.add(objN);
                    }
                    iM += M(z92Var, i13, zL || z, zL ? 0 : i2 + iM);
                    if (zL) {
                        z92Var.M.c();
                        z92Var.M.a();
                    }
                }
                if (!au5Var2.l(i)) {
                    return iM;
                }
            } else if (!au5Var2.l(i)) {
                return au5Var2.o(i);
            }
        }
        return i3;
    }

    public final void A(ArrayList arrayList) {
        z92 z92Var = this;
        an0 an0Var = z92Var.f;
        fx0 fx0Var = z92Var.M;
        an0 an0Var2 = fx0Var.b;
        try {
            fx0Var.b = an0Var;
            an0Var.s.V(c64.c);
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                gh4 gh4Var = (gh4) arrayList.get(i);
                as3 as3Var = (as3) gh4Var.k;
                t92 t92VarL = b91.l(as3Var.a());
                bu5 bu5VarA = du5.a(as3Var.d());
                int iA = bu5VarA.a(t92VarL);
                bo2 bo2Var = new bo2();
                fx0Var.b();
                n64 n64Var = fx0Var.b.s;
                n64Var.V(l54.c);
                hq2.K(n64Var, 0, bo2Var, 1, t92VarL);
                if (bu5VarA == z92Var.H) {
                    if (!z92Var.I.w) {
                        ix0.a("Check failed");
                    }
                    z92Var.u();
                }
                au5 au5VarC = bu5VarA.c();
                try {
                    au5VarC.r(iA);
                    fx0Var.f = iA;
                    an0 an0Var3 = new an0();
                    z92Var.F(null, null, null, lq1.k, new f30(z92Var, an0Var3, au5VarC, as3Var));
                    an0 an0Var4 = fx0Var.b;
                    an0Var4.getClass();
                    if (!an0Var3.s.U()) {
                        n64 n64Var2 = an0Var4.s;
                        n64Var2.V(h54.c);
                        hq2.K(n64Var2, 0, an0Var3, 1, bo2Var);
                    }
                    au5VarC.c();
                    fx0Var.b.s.V(e64.c);
                    i++;
                    z92Var = this;
                } catch (Throwable th) {
                    au5VarC.c();
                    throw th;
                }
            }
            fx0Var.b();
            fx0Var.b.s.V(p54.c);
            fx0Var.f = 0;
            fx0Var.b = an0Var2;
        } catch (Throwable th2) {
            fx0Var.b = an0Var2;
            throw th2;
        }
    }

    public final void B(zl4 zl4Var, Object obj) {
        U(126665345, null);
        C();
        h0(obj);
        long j = this.T;
        try {
            this.T = 126665345L;
            if (this.S) {
                eu5.y(this.I);
            }
            boolean z = (this.S || qp2.o(this.G.f(), zl4Var)) ? false : true;
            if (z) {
                I(zl4Var);
            }
            R(202, 0, ix0.c, zl4Var);
            this.K = null;
            boolean z2 = this.w;
            this.w = z;
            t60.E(this, new mv0(-59194059, true, new ik3(obj, (byte) 20)));
            this.w = z2;
            p(false);
            this.K = null;
            this.T = j;
            p(false);
        } catch (Throwable th) {
            try {
                jd8.a(th, new v92(this));
                throw th;
            } catch (Throwable th2) {
                p(false);
                this.K = null;
                this.T = j;
                p(false);
                throw th2;
            }
        }
    }

    public final Object C() {
        boolean z = this.S;
        wz7 wz7Var = dx0.a;
        if (!z) {
            Object objM = this.G.m();
            if (!this.y || (objM instanceof o65)) {
                return objM;
            }
        } else if (this.r) {
            ix0.a("A call to createNode(), emitNode() or useNode() expected");
            return wz7Var;
        }
        return wz7Var;
    }

    public final List D() {
        ox0 ox0Var = this.b;
        nx0 nx0VarH = ox0Var.h();
        tx0 tx0Var = nx0VarH != null ? (tx0) nx0VarH : null;
        if (tx0Var != null) {
            bu5 bu5Var = tx0Var.p;
            Integer numD = hd8.d(du5.a(bu5Var), ox0Var);
            if (numD != null) {
                au5 au5VarC = du5.a(bu5Var).c();
                try {
                    return is0.T0(hd8.f(au5VarC, numD.intValue(), 0), tx0Var.F.D());
                } finally {
                    au5VarC.c();
                }
            }
        }
        return lq1.k;
    }

    public final int E(int i) {
        int iQ = this.G.q(i) + 1;
        int i2 = 0;
        while (iQ < i) {
            if (!this.G.k(iQ)) {
                i2++;
            }
            iQ += this.G.b[(iQ * 5) + 3];
        }
        return i2;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0059 A[Catch: all -> 0x0024, TRY_LEAVE, TryCatch #0 {all -> 0x0024, blocks: (B:3:0x0005, B:6:0x0012, B:8:0x0020, B:12:0x0029, B:11:0x0026, B:15:0x0030, B:18:0x0038, B:21:0x0040, B:23:0x0048, B:25:0x004e, B:26:0x0052, B:27:0x0053, B:29:0x0059, B:22:0x0044), top: B:34:0x0005, inners: #1 }] */
    public final Object F(tx0 tx0Var, tx0 tx0Var2, Integer num, List list, z72 z72Var) {
        Object objA;
        boolean z = this.F;
        int i = this.k;
        try {
            this.F = true;
            this.k = 0;
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                gh4 gh4Var = (gh4) list.get(i2);
                s05 s05Var = (s05) gh4Var.k;
                Object obj = gh4Var.l;
                if (obj != null) {
                    b0(s05Var, obj);
                } else {
                    b0(s05Var, null);
                }
            }
            if (tx0Var == null) {
                objA = z72Var.a();
            } else {
                int iIntValue = num != null ? num.intValue() : -1;
                if (tx0Var2 == null || tx0Var2.equals(tx0Var) || iIntValue < 0) {
                    objA = z72Var.a();
                } else {
                    tx0Var.B = tx0Var2;
                    tx0Var.C = iIntValue;
                    try {
                        objA = z72Var.a();
                        tx0Var.B = null;
                        tx0Var.C = 0;
                    } catch (Throwable th) {
                        tx0Var.B = null;
                        tx0Var.C = 0;
                        throw th;
                    }
                }
                if (objA == null) {
                    objA = z72Var.a();
                }
            }
            this.F = z;
            this.k = i;
            return objA;
        } catch (Throwable th2) {
            this.F = z;
            this.k = i;
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x003e  */
    /* JADX WARN: Code duplicated, block: B:200:0x0131 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x0120 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x0122 A[LOOP:7: B:37:0x00cb->B:56:0x0122, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:57:0x012b  */
    /* JADX WARN: Code duplicated, block: B:61:0x0139  */
    /* JADX WARN: Code duplicated, block: B:68:0x0164  */
    /* JADX WARN: Code duplicated, block: B:69:0x0166  */
    /* JADX WARN: Code duplicated, block: B:72:0x016b  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:73:0x0177
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    public final void G() {
        /*
            Method dump skipped, instruction units count: 887
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.z92.G():void");
    }

    public final void H() throws Throwable {
        int i;
        L(this.G.g);
        fx0 fx0Var = this.M;
        fx0Var.d(false);
        ho2 ho2Var = fx0Var.d;
        z92 z92Var = fx0Var.a;
        au5 au5Var = z92Var.G;
        if (au5Var.c > 0 && ho2Var.f(-2) != (i = au5Var.i)) {
            if (!fx0Var.c && fx0Var.e) {
                fx0Var.d(false);
                fx0Var.b.s.V(s54.c);
                fx0Var.c = true;
            }
            if (i > 0) {
                t92 t92VarA = au5Var.a(i);
                ho2Var.h(i);
                fx0Var.d(false);
                n64 n64Var = fx0Var.b.s;
                n64Var.V(r54.c);
                hq2.J(n64Var, 0, t92VarA);
                fx0Var.c = true;
            }
        }
        fx0Var.b.s.V(a64.c);
        int i2 = fx0Var.f;
        au5 au5Var2 = z92Var.G;
        fx0Var.f = au5Var2.b[(au5Var2.g * 5) + 3] + i2;
    }

    public final void I(zl4 zl4Var) {
        et3 et3Var = this.v;
        if (et3Var == null) {
            et3Var = new et3();
            this.v = et3Var;
        }
        et3Var.h(this.G.g, zl4Var);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x001a  */
    public final void J(int i, int i2, int i3) {
        au5 au5Var = this.G;
        if (i == i2) {
            i3 = i;
        } else if (i != i3 && i2 != i3) {
            if (au5Var.q(i) == i2) {
                i3 = i2;
            } else if (au5Var.q(i2) == i) {
                i3 = i;
            } else if (au5Var.q(i) == au5Var.q(i2)) {
                i3 = au5Var.q(i);
            } else {
                int iQ = i;
                int i4 = 0;
                while (iQ > 0 && iQ != i3) {
                    iQ = au5Var.q(iQ);
                    i4++;
                }
                int iQ2 = i2;
                int i5 = 0;
                while (iQ2 > 0 && iQ2 != i3) {
                    iQ2 = au5Var.q(iQ2);
                    i5++;
                }
                int i6 = i4 - i5;
                int iQ3 = i;
                for (int i7 = 0; i7 < i6; i7++) {
                    iQ3 = au5Var.q(iQ3);
                }
                int i8 = i5 - i4;
                int iQ4 = i2;
                for (int i9 = 0; i9 < i8; i9++) {
                    iQ4 = au5Var.q(iQ4);
                }
                i3 = iQ3;
                for (int iQ5 = iQ4; i3 != iQ5; iQ5 = au5Var.q(iQ5)) {
                    i3 = au5Var.q(i3);
                }
            }
        }
        while (i > 0 && i != i3) {
            if (au5Var.l(i)) {
                this.M.a();
            }
            i = au5Var.q(i);
        }
        o(i2, i3);
    }

    public final Object K() {
        boolean z = this.S;
        wz7 wz7Var = dx0.a;
        if (!z) {
            Object objM = this.G.m();
            if (!this.y || (objM instanceof o65)) {
                return objM instanceof ea2 ? ((ea2) objM).a : objM;
            }
        } else if (this.r) {
            ix0.a("A call to createNode(), emitNode() or useNode() expected");
            return wz7Var;
        }
        return wz7Var;
    }

    public final void L(int i) throws Throwable {
        boolean zL = this.G.l(i);
        fx0 fx0Var = this.M;
        if (zL) {
            fx0Var.c();
            Object objN = this.G.n(i);
            fx0Var.c();
            fx0Var.h.add(objN);
        }
        M(this, i, zL, 0);
        fx0Var.c();
        if (zL) {
            fx0Var.a();
        }
    }

    public final boolean N(int i, boolean z) {
        s05 s05VarW;
        if ((i & 1) == 0 && (this.S || this.y)) {
            gr5 gr5Var = this.P;
            if (gr5Var != null && (s05VarW = w()) != null && gr5Var.a()) {
                int i2 = s05VarW.b;
                if ((i2 & 512) != 0) {
                    return true;
                }
                int i3 = i2 | 1;
                s05VarW.b = i3;
                s05VarW.b = (this.y ? i2 | 129 : i3 & (-129)) | 256;
                n64 n64Var = this.M.b.s;
                n64Var.V(z54.c);
                hq2.J(n64Var, 0, s05VarW);
                this.b.q(s05VarW);
                return false;
            }
        } else if (!z && z()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0093  */
    /* JADX WARN: Code duplicated, block: B:30:0x009f  */
    /* JADX WARN: Code duplicated, block: B:38:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ea  */
    public final void O() {
        long jRotateLeft;
        if (this.s.isEmpty()) {
            this.l = this.G.s() + this.l;
            return;
        }
        au5 au5Var = this.G;
        int iG = au5Var.g();
        int[] iArr = au5Var.b;
        int i = au5Var.g;
        Object objP = i < au5Var.h ? au5Var.p(iArr, i) : null;
        Object objF = au5Var.f();
        int i2 = this.m;
        wz7 wz7Var = dx0.a;
        if (objP == null) {
            if (objF == null || iG != 207 || objF.equals(wz7Var)) {
                jRotateLeft = Long.rotateLeft(Long.rotateLeft(this.T, 3) ^ ((long) iG), 3) ^ ((long) i2);
            } else {
                this.T = Long.rotateLeft(Long.rotateLeft(this.T, 3) ^ ((long) objF.hashCode()), 3) ^ ((long) i2);
            }
            V(null, (iArr[(au5Var.g * 5) + 1] & 1073741824) != 0);
            G();
            au5Var.e();
            if (objP != null) {
                if (objP instanceof Enum) {
                    this.T = Long.rotateRight(Long.rotateRight(this.T, 3) ^ ((long) ((Enum) objP).ordinal()), 3);
                } else {
                    this.T = Long.rotateRight(Long.rotateRight(this.T, 3) ^ ((long) objP.hashCode()), 3);
                }
            }
            if (objF == null && iG == 207 && !objF.equals(wz7Var)) {
                this.T = Long.rotateRight(Long.rotateRight(this.T ^ ((long) i2), 3) ^ ((long) objF.hashCode()), 3);
                return;
            } else {
                this.T = Long.rotateRight(((long) iG) ^ Long.rotateRight(this.T ^ ((long) i2), 3), 3);
            }
        }
        jRotateLeft = Long.rotateLeft(Long.rotateLeft(this.T, 3) ^ ((long) (objP instanceof Enum ? ((Enum) objP).ordinal() : objP.hashCode())), 3);
        this.T = jRotateLeft;
        V(null, (iArr[(au5Var.g * 5) + 1] & 1073741824) != 0);
        G();
        au5Var.e();
        if (objP != null) {
            if (objF == null) {
            }
            this.T = Long.rotateRight(((long) iG) ^ Long.rotateRight(this.T ^ ((long) i2), 3), 3);
        } else if (objP instanceof Enum) {
            this.T = Long.rotateRight(Long.rotateRight(this.T, 3) ^ ((long) ((Enum) objP).ordinal()), 3);
        } else {
            this.T = Long.rotateRight(Long.rotateRight(this.T, 3) ^ ((long) objP.hashCode()), 3);
        }
    }

    public final void P() {
        au5 au5Var = this.G;
        int i = au5Var.i;
        this.l = i >= 0 ? au5Var.b[(i * 5) + 1] & 67108863 : 0;
        au5Var.t();
    }

    public final void Q() {
        if (this.l != 0) {
            ix0.a("No nodes can be emitted before calling skipAndEndGroup");
        }
        if (this.S) {
            return;
        }
        s05 s05VarW = w();
        if (s05VarW != null) {
            int i = s05VarW.b;
            if ((i & 128) == 0) {
                s05VarW.b = i | 16;
            }
        }
        if (this.s.isEmpty()) {
            P();
        } else {
            G();
        }
    }

    /* JADX WARN: Code duplicated, block: B:173:0x0326  */
    /* JADX WARN: Code duplicated, block: B:176:0x033c  */
    /* JADX WARN: Code duplicated, block: B:179:0x0357  */
    /* JADX WARN: Code duplicated, block: B:180:0x035d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:181:0x035f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:183:0x0363  */
    /* JADX WARN: Code duplicated, block: B:185:0x036a  */
    /* JADX WARN: Code duplicated, block: B:187:0x036d  */
    /* JADX WARN: Code duplicated, block: B:188:0x036f  */
    /* JADX WARN: Code duplicated, block: B:192:0x039d  */
    /* JADX WARN: Code duplicated, block: B:193:0x039f  */
    /* JADX WARN: Code duplicated, block: B:22:0x0072  */
    /* JADX WARN: Code duplicated, block: B:25:0x007a  */
    /* JADX WARN: Code duplicated, block: B:26:0x007c  */
    /* JADX WARN: Code duplicated, block: B:29:0x0083  */
    /* JADX WARN: Code duplicated, block: B:31:0x0090  */
    /* JADX WARN: Code duplicated, block: B:32:0x0094 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x0096 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x0098  */
    /* JADX WARN: Code duplicated, block: B:36:0x009d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x009f  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:61:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:62:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:66:0x010b  */
    /* JADX WARN: Code duplicated, block: B:69:0x0111  */
    /* JADX WARN: Code duplicated, block: B:71:0x0125  */
    /* JADX WARN: Code duplicated, block: B:72:0x0129  */
    /* JADX WARN: Code duplicated, block: B:77:0x014d  */
    /* JADX WARN: Code duplicated, block: B:79:0x0155  */
    /* JADX WARN: Code duplicated, block: B:80:0x015f  */
    /* JADX WARN: Code duplicated, block: B:83:0x0173  */
    /* JADX WARN: Code duplicated, block: B:84:0x0175  */
    /* JADX WARN: Code duplicated, block: B:86:0x0179  */
    /* JADX WARN: Code duplicated, block: B:88:0x0186  */
    /* JADX WARN: Code duplicated, block: B:91:0x018e  */
    /* JADX WARN: Code duplicated, block: B:93:0x0197  */
    public final void R(int i, int i2, Object obj, Object obj2) {
        long jRotateLeft;
        boolean z;
        boolean z2;
        boolean z3;
        da2 da2Var;
        da2 da2Var2;
        ArrayList arrayList;
        et3 et3Var;
        int i3;
        Object objValueOf;
        du3 du3Var;
        Object objG;
        tt3 tt3Var;
        eu5 eu5Var;
        int i4;
        Object obj3;
        int i5;
        int i6;
        Object[] objArr;
        Object[] objArr2;
        int i7;
        int i8;
        int i9;
        au5 au5Var;
        int[] iArr;
        ArrayList arrayList2;
        int i10;
        int i11;
        int i12;
        au5 au5Var2;
        int i13;
        Object objP;
        eu5 eu5Var2;
        int i14;
        da2 da2Var3;
        Object obj4 = obj;
        if (this.r) {
            ix0.a("A call to createNode(), emitNode() or useNode() expected");
        }
        int i15 = this.m;
        Object obj5 = dx0.a;
        if (obj4 == null) {
            if (obj2 == null || i != 207 || obj2.equals(obj5)) {
                jRotateLeft = Long.rotateLeft(Long.rotateLeft(this.T, 3) ^ ((long) i), 3) ^ ((long) i15);
            } else {
                this.T = Long.rotateLeft(Long.rotateLeft(this.T, 3) ^ ((long) obj2.hashCode()), 3) ^ ((long) i15);
            }
            if (obj4 == null) {
                this.m++;
            }
            if (i2 != 0) {
                z = true;
            } else {
                z = false;
            }
            if (this.S) {
                this.G.k++;
                eu5Var2 = this.I;
                i14 = eu5Var2.t;
                if (z) {
                    eu5Var2.P(i, obj5, true, obj5);
                } else if (obj2 != null) {
                    if (obj4 == null) {
                        obj4 = obj5;
                    }
                    eu5Var2.P(i, obj4, false, obj2);
                } else {
                    if (obj4 == null) {
                        obj4 = obj5;
                    }
                    eu5Var2.P(i, obj4, false, obj5);
                }
                da2Var3 = this.j;
                if (da2Var3 != null) {
                    int i16 = (-2) - i14;
                    q03 q03Var = new q03(-1, i, i16, -1);
                    da2Var3.e.h(i16, new fd2(-1, this.k - da2Var3.b, 0));
                    da2Var3.d.add(q03Var);
                }
                t(z, null);
                return;
            }
            if (i2 != 1 && this.y) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (this.j == null) {
                int iG = this.G.g();
                if (!z2 && iG == i) {
                    au5Var2 = this.G;
                    i13 = au5Var2.g;
                    if (i13 < au5Var2.h) {
                        objP = au5Var2.p(au5Var2.b, i13);
                    } else {
                        objP = null;
                    }
                    if (qp2.o(obj4, objP)) {
                        V(obj2, z);
                        z3 = z2;
                    }
                }
                au5Var = this.G;
                iArr = au5Var.b;
                arrayList2 = new ArrayList();
                if (au5Var.k <= 0) {
                    i10 = au5Var.g;
                    while (i10 < au5Var.h) {
                        int i17 = i10 * 5;
                        int i18 = iArr[i17];
                        Object objP2 = au5Var.p(iArr, i10);
                        i11 = iArr[i17 + 1];
                        if ((i11 & 1073741824) != 0) {
                            i12 = 1;
                        } else {
                            i12 = i11 & 67108863;
                        }
                        arrayList2.add(new q03(objP2, i18, i10, i12));
                        i10 += iArr[i17 + 3];
                        z2 = z2;
                    }
                }
                z3 = z2;
                this.j = new da2(this.k, arrayList2);
            } else {
                z3 = z2;
            }
            da2Var = this.j;
            if (da2Var != null) {
                arrayList = da2Var.d;
                et3Var = da2Var.e;
                i3 = da2Var.b;
                if (obj4 != null) {
                    objValueOf = new lt2(Integer.valueOf(i), obj4);
                } else {
                    objValueOf = Integer.valueOf(i);
                }
                du3Var = ((ps3) da2Var.f.getValue()).a;
                objG = du3Var.g(objValueOf);
                if (objG == null) {
                    objG = null;
                } else if (objG instanceof tt3) {
                    tt3Var = (tt3) objG;
                    Object objL = tt3Var.l(0);
                    if (tt3Var.i()) {
                        du3Var.l(objValueOf);
                    }
                    if (tt3Var.b == 1) {
                        du3Var.n(objValueOf, tt3Var.f());
                    }
                    objG = objL;
                } else {
                    du3Var.l(objValueOf);
                }
                q03 q03Var2 = (q03) objG;
                if (!z3 || q03Var2 == null) {
                    this.G.k++;
                    this.S = true;
                    this.K = null;
                    if (this.I.w) {
                        eu5 eu5VarE = this.H.e();
                        this.I = eu5VarE;
                        eu5VarE.L();
                        this.J = false;
                        this.K = null;
                    }
                    this.I.d();
                    eu5Var = this.I;
                    int i19 = eu5Var.t;
                    if (z) {
                        eu5Var.P(i, obj5, true, obj5);
                        i4 = 0;
                    } else if (obj2 != null) {
                        if (obj != null) {
                            obj5 = obj;
                        }
                        i4 = 0;
                        eu5Var.P(i, obj5, false, obj2);
                    } else {
                        i4 = 0;
                        if (obj == null) {
                            obj3 = obj5;
                        } else {
                            obj3 = obj;
                        }
                        eu5Var.P(i, obj3, false, obj5);
                    }
                    this.N = this.I.b(i19);
                    int i20 = (-2) - i19;
                    q03 q03Var3 = new q03(-1, i, i20, -1);
                    et3Var.h(i20, new fd2(-1, this.k - i3, i4));
                    arrayList.add(q03Var3);
                    ArrayList arrayList3 = new ArrayList();
                    if (z) {
                        i5 = i4;
                    } else {
                        i5 = this.k;
                    }
                    da2Var2 = new da2(i5, arrayList3);
                } else {
                    int i21 = q03Var2.c;
                    arrayList.add(q03Var2);
                    fd2 fd2Var = (fd2) et3Var.b(i21);
                    this.k = (fd2Var != null ? fd2Var.b : -1) + i3;
                    fd2 fd2Var2 = (fd2) et3Var.b(i21);
                    int i22 = fd2Var2 != null ? fd2Var2.a : -1;
                    int i23 = da2Var.c;
                    int i24 = i22 - i23;
                    int i25 = 8;
                    if (i22 <= i23) {
                        i6 = i24;
                        if (i23 > i22) {
                            Object[] objArr3 = et3Var.c;
                            long[] jArr = et3Var.a;
                            int length = jArr.length - 2;
                            if (length >= 0) {
                                int i26 = 0;
                                while (true) {
                                    long j = jArr[i26];
                                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i27 = 8 - ((~(i26 - length)) >>> 31);
                                        int i28 = 0;
                                        while (i28 < i27) {
                                            if ((j & 255) >= 128) {
                                                objArr2 = objArr3;
                                            } else {
                                                fd2 fd2Var3 = (fd2) objArr3[(i26 << 3) + i28];
                                                int i29 = fd2Var3.a;
                                                if (i29 == i22) {
                                                    fd2Var3.a = i23;
                                                    objArr2 = objArr3;
                                                } else {
                                                    objArr2 = objArr3;
                                                    if (i22 + 1 <= i29 && i29 < i23) {
                                                        fd2Var3.a = i29 - 1;
                                                    }
                                                }
                                            }
                                            j >>= 8;
                                            i28++;
                                            objArr3 = objArr2;
                                        }
                                        objArr = objArr3;
                                        if (i27 != 8) {
                                            break;
                                        }
                                    } else {
                                        objArr = objArr3;
                                    }
                                    if (i26 == length) {
                                        break;
                                    }
                                    i26++;
                                    objArr3 = objArr;
                                }
                            }
                        }
                    } else {
                        Object[] objArr4 = et3Var.c;
                        long[] jArr2 = et3Var.a;
                        int length2 = jArr2.length - 2;
                        if (length2 >= 0) {
                            int i30 = 0;
                            while (true) {
                                long j2 = jArr2[i30];
                                if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i31 = 8 - ((~(i30 - length2)) >>> 31);
                                    int i32 = 0;
                                    while (i32 < i31) {
                                        if ((j2 & 255) < 128) {
                                            i9 = i25;
                                            fd2 fd2Var4 = (fd2) objArr4[(i30 << 3) + i32];
                                            i8 = i24;
                                            int i33 = fd2Var4.a;
                                            if (i33 == i22) {
                                                fd2Var4.a = i23;
                                            } else if (i23 <= i33 && i33 < i22) {
                                                fd2Var4.a = i33 + 1;
                                            }
                                        } else {
                                            i8 = i24;
                                            i9 = i25;
                                        }
                                        j2 >>= i9;
                                        i32++;
                                        i24 = i8;
                                        i25 = i9;
                                    }
                                    i6 = i24;
                                    if (i31 != i25) {
                                        break;
                                    }
                                } else {
                                    i6 = i24;
                                }
                                if (i30 == length2) {
                                    break;
                                }
                                i30++;
                                i24 = i6;
                                i25 = 8;
                            }
                        } else {
                            i6 = i24;
                        }
                    }
                    fx0 fx0Var = this.M;
                    int i34 = fx0Var.f;
                    z92 z92Var = fx0Var.a;
                    fx0Var.f = (i21 - z92Var.G.g) + i34;
                    this.G.r(i21);
                    if (i6 > 0) {
                        fx0Var.d(false);
                        ho2 ho2Var = fx0Var.d;
                        au5 au5Var3 = z92Var.G;
                        if (au5Var3.c > 0 && ho2Var.f(-2) != (i7 = au5Var3.i)) {
                            if (!fx0Var.c && fx0Var.e) {
                                fx0Var.d(false);
                                fx0Var.b.s.V(s54.c);
                                fx0Var.c = true;
                            }
                            if (i7 > 0) {
                                t92 t92VarA = au5Var3.a(i7);
                                ho2Var.h(i7);
                                fx0Var.d(false);
                                n64 n64Var = fx0Var.b.s;
                                n64Var.V(r54.c);
                                hq2.J(n64Var, 0, t92VarA);
                                fx0Var.c = true;
                            }
                        }
                        n64 n64Var2 = fx0Var.b.s;
                        n64Var2.V(w54.c);
                        n64Var2.d[n64Var2.e - n64Var2.b[n64Var2.c - 1].a] = i6;
                    }
                    V(obj2, z);
                    da2Var2 = null;
                }
            } else {
                da2Var2 = null;
            }
            t(z, da2Var2);
        }
        jRotateLeft = Long.rotateLeft(Long.rotateLeft(this.T, 3) ^ ((long) (obj4 instanceof Enum ? ((Enum) obj4).ordinal() : obj4.hashCode())), 3);
        this.T = jRotateLeft;
        if (obj4 == null) {
            this.m++;
        }
        if (i2 != 0) {
            z = true;
        } else {
            z = false;
        }
        if (this.S) {
            this.G.k++;
            eu5Var2 = this.I;
            i14 = eu5Var2.t;
            if (z) {
                eu5Var2.P(i, obj5, true, obj5);
            } else if (obj2 != null) {
                if (obj4 == null) {
                    obj4 = obj5;
                }
                eu5Var2.P(i, obj4, false, obj2);
            } else {
                if (obj4 == null) {
                    obj4 = obj5;
                }
                eu5Var2.P(i, obj4, false, obj5);
            }
            da2Var3 = this.j;
            if (da2Var3 != null) {
                int i110 = (-2) - i14;
                q03 q03Var4 = new q03(-1, i, i110, -1);
                da2Var3.e.h(i110, new fd2(-1, this.k - da2Var3.b, 0));
                da2Var3.d.add(q03Var4);
            }
            t(z, null);
            return;
        }
        if (i2 != 1) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (this.j == null) {
            int iG2 = this.G.g();
            if (!z2) {
                au5Var2 = this.G;
                i13 = au5Var2.g;
                if (i13 < au5Var2.h) {
                    objP = au5Var2.p(au5Var2.b, i13);
                } else {
                    objP = null;
                }
                if (qp2.o(obj4, objP)) {
                    V(obj2, z);
                    z3 = z2;
                }
            }
            au5Var = this.G;
            iArr = au5Var.b;
            arrayList2 = new ArrayList();
            if (au5Var.k <= 0) {
                i10 = au5Var.g;
                while (i10 < au5Var.h) {
                    int i111 = i10 * 5;
                    int i112 = iArr[i111];
                    Object objP3 = au5Var.p(iArr, i10);
                    i11 = iArr[i111 + 1];
                    if ((i11 & 1073741824) != 0) {
                        i12 = 1;
                    } else {
                        i12 = i11 & 67108863;
                    }
                    arrayList2.add(new q03(objP3, i112, i10, i12));
                    i10 += iArr[i111 + 3];
                    z2 = z2;
                }
            }
            z3 = z2;
            this.j = new da2(this.k, arrayList2);
        } else {
            z3 = z2;
        }
        da2Var = this.j;
        if (da2Var != null) {
            arrayList = da2Var.d;
            et3Var = da2Var.e;
            i3 = da2Var.b;
            if (obj4 != null) {
                objValueOf = new lt2(Integer.valueOf(i), obj4);
            } else {
                objValueOf = Integer.valueOf(i);
            }
            du3Var = ((ps3) da2Var.f.getValue()).a;
            objG = du3Var.g(objValueOf);
            if (objG == null) {
                objG = null;
            } else if (objG instanceof tt3) {
                tt3Var = (tt3) objG;
                Object objL2 = tt3Var.l(0);
                if (tt3Var.i()) {
                    du3Var.l(objValueOf);
                }
                if (tt3Var.b == 1) {
                    du3Var.n(objValueOf, tt3Var.f());
                }
                objG = objL2;
            } else {
                du3Var.l(objValueOf);
            }
            q03 q03Var5 = (q03) objG;
            if (z3) {
            }
            this.G.k++;
            this.S = true;
            this.K = null;
            if (this.I.w) {
                eu5 eu5VarE2 = this.H.e();
                this.I = eu5VarE2;
                eu5VarE2.L();
                this.J = false;
                this.K = null;
            }
            this.I.d();
            eu5Var = this.I;
            int i113 = eu5Var.t;
            if (z) {
                eu5Var.P(i, obj5, true, obj5);
                i4 = 0;
            } else if (obj2 != null) {
                if (obj != null) {
                    obj5 = obj;
                }
                i4 = 0;
                eu5Var.P(i, obj5, false, obj2);
            } else {
                i4 = 0;
                if (obj == null) {
                    obj3 = obj5;
                } else {
                    obj3 = obj;
                }
                eu5Var.P(i, obj3, false, obj5);
            }
            this.N = this.I.b(i113);
            int i210 = (-2) - i113;
            q03 q03Var6 = new q03(-1, i, i210, -1);
            et3Var.h(i210, new fd2(-1, this.k - i3, i4));
            arrayList.add(q03Var6);
            ArrayList arrayList4 = new ArrayList();
            if (z) {
                i5 = i4;
            } else {
                i5 = this.k;
            }
            da2Var2 = new da2(i5, arrayList4);
        } else {
            da2Var2 = null;
        }
        t(z, da2Var2);
    }

    public final void S() {
        R(-127, 0, null, null);
    }

    public final void T(int i, b54 b54Var) {
        R(i, 0, b54Var, null);
    }

    public final void U(int i, Object obj) {
        R(i, 0, obj, null);
    }

    public final void V(Object obj, boolean z) {
        if (z) {
            au5 au5Var = this.G;
            if (au5Var.k <= 0) {
                if ((au5Var.b[(au5Var.g * 5) + 1] & 1073741824) == 0) {
                    ur4.a("Expected a node group");
                }
                au5Var.u();
                return;
            }
            return;
        }
        if (obj != null && this.G.f() != obj) {
            fx0 fx0Var = this.M;
            fx0Var.getClass();
            fx0Var.d(false);
            n64 n64Var = fx0Var.b.s;
            n64Var.V(h64.c);
            hq2.J(n64Var, 0, obj);
        }
        this.G.u();
    }

    public final void W(int i) {
        int i2;
        int i3;
        if (this.j != null) {
            R(i, 0, null, null);
            return;
        }
        if (this.r) {
            ix0.a("A call to createNode(), emitNode() or useNode() expected");
        }
        this.T = Long.rotateLeft(Long.rotateLeft(this.T, 3) ^ ((long) i), 3) ^ ((long) this.m);
        this.m++;
        au5 au5Var = this.G;
        boolean z = this.S;
        wz7 wz7Var = dx0.a;
        if (z) {
            au5Var.k++;
            this.I.P(i, wz7Var, false, wz7Var);
            t(false, null);
            return;
        }
        if (au5Var.g() == i && ((i3 = au5Var.g) >= au5Var.h || (au5Var.b[(i3 * 5) + 1] & 536870912) == 0)) {
            au5Var.u();
            t(false, null);
            return;
        }
        if (au5Var.k <= 0 && (i2 = au5Var.g) != au5Var.h) {
            int i4 = this.k;
            H();
            this.M.e(i4, au5Var.s());
            ds3.h0(i2, au5Var.g, this.s);
        }
        au5Var.k++;
        this.S = true;
        this.K = null;
        if (this.I.w) {
            eu5 eu5VarE = this.H.e();
            this.I = eu5VarE;
            eu5VarE.L();
            this.J = false;
            this.K = null;
        }
        eu5 eu5Var = this.I;
        eu5Var.d();
        int i5 = eu5Var.t;
        eu5Var.P(i, wz7Var, false, wz7Var);
        this.N = eu5Var.b(i5);
        t(false, null);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006e  */
    public final z92 X(int i) {
        s05 s05Var;
        boolean z;
        W(i);
        boolean z2 = this.S;
        d45 d45Var = this.g;
        ArrayList arrayList = this.E;
        tx0 tx0Var = this.h;
        if (z2) {
            s05 s05Var2 = new s05(tx0Var);
            arrayList.add(s05Var2);
            h0(s05Var2);
            s05Var2.e = this.B;
            s05Var2.b &= -17;
            d45Var.h();
            return this;
        }
        int i2 = this.G.i;
        ArrayList arrayList2 = this.s;
        int iM = ds3.M(i2, arrayList2);
        dq2 dq2Var = iM >= 0 ? (dq2) arrayList2.remove(iM) : null;
        Object objM = this.G.m();
        if (qp2.o(objM, dx0.a)) {
            s05Var = new s05(tx0Var);
            h0(s05Var);
        } else {
            objM.getClass();
            s05Var = (s05) objM;
        }
        if (dq2Var == null) {
            int i3 = s05Var.b;
            boolean z3 = (i3 & 64) != 0;
            if (z3) {
                s05Var.b = i3 & (-65);
            }
            if (z3) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = true;
        }
        int i4 = s05Var.b;
        s05Var.b = z ? i4 | 8 : i4 & (-9);
        arrayList.add(s05Var);
        s05Var.e = this.B;
        s05Var.b &= -17;
        d45Var.h();
        int i5 = s05Var.b;
        if ((i5 & 256) != 0) {
            s05Var.b = (i5 & (-257)) | 512;
            n64 n64Var = this.M.b.s;
            n64Var.V(f64.c);
            hq2.J(n64Var, 0, s05Var);
            if (!this.y) {
                int i6 = s05Var.b;
                if ((i6 & 128) != 0) {
                    this.y = true;
                    this.z = this.G.i;
                    s05Var.b = i6 | 1024;
                }
            }
        }
        return this;
    }

    public final void Y(Object obj) {
        if (!this.S && this.G.g() == 207 && !qp2.o(this.G.f(), obj) && this.z < 0) {
            this.z = this.G.g;
            this.y = true;
        }
        R(207, 0, null, obj);
    }

    public final void Z() {
        R(125, 2, null, null);
        this.r = true;
    }

    public final void a() {
        i();
        this.i.clear();
        this.n.b = 0;
        this.t.b = 0;
        this.x.b = 0;
        this.v = null;
        rz1 rz1Var = this.O;
        rz1Var.c.S();
        rz1Var.b.S();
        this.T = 0L;
        this.A = 0;
        this.r = false;
        this.S = false;
        this.y = false;
        this.F = false;
        this.z = -1;
        au5 au5Var = this.G;
        if (!au5Var.f) {
            au5Var.c();
        }
        if (this.I.w) {
            return;
        }
        u();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void a0() {
        this.m = 0;
        this.G = this.c.c();
        R(100, 0, null, null);
        ox0 ox0Var = this.b;
        ox0Var.t();
        zl4 zl4VarI = ox0Var.i();
        this.x.h(this.w ? 1 : 0);
        this.w = f(zl4VarI);
        this.K = null;
        if (!this.q) {
            this.q = ox0Var.e();
        }
        boolean zF = this.C;
        if (!zF) {
            zF = ox0Var.f();
            this.C = zF;
        }
        if (zF) {
            zn1 zn1VarA = sx0.a();
            zn1VarA.getClass();
            zl4VarI = zl4VarI.b(zn1VarA, new pz5(y()));
        }
        this.u = zl4VarI;
        Set set = (Set) qp2.g0(zl4VarI, bn2.a);
        if (set != null) {
            set.add(v());
            ox0Var.o(set);
        }
        R(Long.hashCode(ox0Var.g()), 0, null, null);
    }

    public final void b(o82 o82Var, Object obj) {
        if (this.S) {
            n64 n64Var = this.O.b;
            n64Var.V(i64.c);
            hq2.J(n64Var, 0, obj);
            pj6.S(2, o82Var);
            hq2.J(n64Var, 1, o82Var);
            return;
        }
        fx0 fx0Var = this.M;
        fx0Var.b();
        n64 n64Var2 = fx0Var.b.s;
        n64Var2.V(i64.c);
        pj6.S(2, o82Var);
        hq2.K(n64Var2, 0, obj, 1, o82Var);
    }

    public final boolean b0(s05 s05Var, Object obj) {
        t92 t92Var = s05Var.c;
        if (t92Var == null) {
            return false;
        }
        int iA = this.G.a.a(b91.l(t92Var));
        if (!this.F || iA < this.G.g) {
            return false;
        }
        ArrayList arrayList = this.s;
        int iM = ds3.M(iA, arrayList);
        if (iM < 0) {
            int i = -(iM + 1);
            if (!(obj instanceof pd1)) {
                obj = null;
            }
            arrayList.add(i, new dq2(s05Var, iA, obj));
            return true;
        }
        dq2 dq2Var = (dq2) arrayList.get(iM);
        if (!(obj instanceof pd1)) {
            dq2Var.c = null;
            return true;
        }
        Object obj2 = dq2Var.c;
        if (obj2 == null) {
            dq2Var.c = obj;
            return true;
        }
        if (obj2 instanceof eu3) {
            ((eu3) obj2).a(obj);
            return true;
        }
        eu3 eu3Var = hd5.a;
        eu3 eu3Var2 = new eu3(2);
        eu3Var2.k(obj2);
        eu3Var2.k(obj);
        dq2Var.c = eu3Var2;
        return true;
    }

    public final boolean c(float f) {
        Object objC = C();
        if ((objC instanceof Float) && f == ((Number) objC).floatValue()) {
            return false;
        }
        h0(Float.valueOf(f));
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0091 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0093 A[LOOP:1: B:20:0x0043->B:35:0x0093, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:43:0x0096 A[EDGE_INSN: B:43:0x0096->B:36:0x0096 BREAK  A[LOOP:1: B:20:0x0043->B:35:0x0093], SYNTHETIC] */
    public final void c0(du3 du3Var) {
        ArrayList arrayList = this.s;
        for (int iQ = qp2.Q(arrayList); -1 < iQ; iQ--) {
            dq2 dq2Var = (dq2) arrayList.get(iQ);
            t92 t92Var = dq2Var.a.c;
            t92 t92VarL = t92Var != null ? b91.l(t92Var) : null;
            if (t92VarL == null || !t92VarL.a()) {
                arrayList.remove(iQ);
            } else {
                int i = dq2Var.b;
                int i2 = t92VarL.a;
                if (i != i2) {
                    dq2Var.b = i2;
                }
            }
        }
        Object[] objArr = du3Var.b;
        Object[] objArr2 = du3Var.c;
        long[] jArr = du3Var.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i3 = 0;
            while (true) {
                long j = jArr[i3];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i3 != length) {
                        break;
                        break;
                    }
                    i3++;
                } else {
                    int i4 = 8 - ((~(i3 - length)) >>> 31);
                    for (int i5 = 0; i5 < i4; i5++) {
                        if ((255 & j) < 128) {
                            int i6 = (i3 << 3) + i5;
                            Object obj = objArr[i6];
                            Object obj2 = objArr2[i6];
                            obj.getClass();
                            s05 s05Var = (s05) obj;
                            t92 t92Var2 = s05Var.c;
                            if (t92Var2 != null) {
                                int i7 = b91.l(t92Var2).a;
                                if (obj2 == wz7.w) {
                                    obj2 = null;
                                }
                                arrayList.add(new dq2(s05Var, i7, obj2));
                            }
                        }
                        j >>= 8;
                    }
                    if (i4 != 8) {
                        break;
                    } else if (i3 != length) {
                        break;
                    } else {
                        i3++;
                    }
                }
            }
        }
        ms0.r0(arrayList, ds3.l);
    }

    public final boolean d(int i) {
        Object objC = C();
        if ((objC instanceof Integer) && i == ((Number) objC).intValue()) {
            return false;
        }
        h0(Integer.valueOf(i));
        return true;
    }

    public final void d0(int i, int i2) {
        if (i0(i) != i2) {
            if (i < 0) {
                ct3 ct3Var = this.p;
                if (ct3Var == null) {
                    ct3Var = new ct3();
                    this.p = ct3Var;
                }
                ct3Var.f(i, i2);
                return;
            }
            int[] iArr = this.o;
            if (iArr == null) {
                int i3 = this.G.c;
                int[] iArr2 = new int[i3];
                Arrays.fill(iArr2, 0, i3, -1);
                this.o = iArr2;
                iArr = iArr2;
            }
            iArr[i] = i2;
        }
    }

    public final boolean e(long j) {
        Object objC = C();
        if ((objC instanceof Long) && j == ((Number) objC).longValue()) {
            return false;
        }
        h0(Long.valueOf(j));
        return true;
    }

    public final void e0(int i, int i2) {
        int iI0 = i0(i);
        if (iI0 != i2) {
            int i3 = i2 - iI0;
            ArrayList arrayList = this.i;
            int size = arrayList.size() - 1;
            while (i != -1) {
                int iI1 = i0(i) + i3;
                d0(i, iI1);
                for (int i4 = size; -1 < i4; i4--) {
                    da2 da2Var = (da2) arrayList.get(i4);
                    if (da2Var != null && da2Var.a(i, iI1)) {
                        size = i4 - 1;
                        break;
                    }
                }
                au5 au5Var = this.G;
                if (i < 0) {
                    i = au5Var.i;
                } else if (au5Var.l(i)) {
                    return;
                } else {
                    i = this.G.q(i);
                }
            }
        }
    }

    public final boolean f(Object obj) {
        if (qp2.o(C(), obj)) {
            return false;
        }
        h0(obj);
        return true;
    }

    public final zl4 f0(zl4 zl4Var, zl4 zl4Var2) {
        zl4Var.getClass();
        yl4 yl4Var = new yl4(zl4Var);
        yl4Var.putAll(zl4Var2);
        zl4 zl4VarA = yl4Var.a();
        T(204, ix0.d);
        C();
        h0(zl4VarA);
        C();
        h0(zl4Var2);
        p(false);
        return zl4VarA;
    }

    public final boolean g(boolean z) {
        Object objC = C();
        if ((objC instanceof Boolean) && z == ((Boolean) objC).booleanValue()) {
            return false;
        }
        h0(Boolean.valueOf(z));
        return true;
    }

    public final void g0(Object obj) {
        if (obj instanceof w35) {
            ea2 ea2Var = new ea2((w35) obj, this.m - 1);
            if (this.S) {
                n64 n64Var = this.M.b.s;
                n64Var.V(y54.c);
                hq2.J(n64Var, 0, ea2Var);
            }
            this.d.add(obj);
            obj = ea2Var;
        }
        h0(obj);
    }

    public final boolean h(Object obj) {
        if (C() == obj) {
            return false;
        }
        h0(obj);
        return true;
    }

    public final void h0(Object obj) {
        if (this.S) {
            eu5 eu5Var = this.I;
            if (eu5Var.n <= 0 || eu5Var.i == eu5Var.k) {
                eu5Var.E(obj);
                return;
            }
            et3 et3Var = eu5Var.s;
            if (et3Var == null) {
                et3Var = new et3();
            }
            eu5Var.s = et3Var;
            int i = eu5Var.v;
            Object objB = et3Var.b(i);
            if (objB == null) {
                objB = new tt3();
                et3Var.h(i, objB);
            }
            ((tt3) objB).a(obj);
            return;
        }
        au5 au5Var = this.G;
        boolean z = au5Var.n;
        fx0 fx0Var = this.M;
        if (!z) {
            t92 t92VarA = au5Var.a(au5Var.i);
            n64 n64Var = fx0Var.b.s;
            n64Var.V(g54.c);
            hq2.K(n64Var, 0, t92VarA, 1, obj);
            return;
        }
        int iD = (au5Var.l - du5.d(au5Var.b, au5Var.i)) - 1;
        if (fx0Var.a.G.i - fx0Var.f >= 0) {
            fx0Var.d(true);
            n64 n64Var2 = fx0Var.b.s;
            n64Var2.V(t54.g);
            hq2.J(n64Var2, 0, obj);
            n64Var2.d[n64Var2.e - n64Var2.b[n64Var2.c - 1].a] = iD;
            return;
        }
        au5 au5Var2 = this.G;
        t92 t92VarA2 = au5Var2.a(au5Var2.i);
        n64 n64Var3 = fx0Var.b.s;
        n64Var3.V(t54.f);
        hq2.K(n64Var3, 0, obj, 1, t92VarA2);
        n64Var3.d[n64Var3.e - n64Var3.b[n64Var3.c - 1].a] = iD;
    }

    public final void i() {
        this.j = null;
        this.k = 0;
        this.l = 0;
        this.T = 0L;
        this.r = false;
        fx0 fx0Var = this.M;
        fx0Var.c = false;
        fx0Var.d.b = 0;
        fx0Var.f = 0;
        fx0Var.e = true;
        fx0Var.g = 0;
        fx0Var.h.clear();
        fx0Var.i = -1;
        fx0Var.j = -1;
        fx0Var.k = -1;
        fx0Var.l = 0;
        this.E.clear();
        this.o = null;
        this.p = null;
    }

    public final int i0(int i) {
        int i2;
        if (i >= 0) {
            int[] iArr = this.o;
            return (iArr == null || (i2 = iArr[i]) < 0) ? this.G.o(i) : i2;
        }
        ct3 ct3Var = this.p;
        if (ct3Var == null || ct3Var.c(i) < 0) {
            return 0;
        }
        int iC = ct3Var.c(i);
        if (iC >= 0) {
            return ct3Var.c[iC];
        }
        yn7.h("Cannot find value for key " + i);
        throw null;
    }

    public final Object j(ox4 ox4Var) {
        return qp2.g0(l(), ox4Var);
    }

    public final void j0() {
        if (!this.r) {
            ix0.a("A call to createNode(), emitNode() or useNode() expected was not expected");
        }
        this.r = false;
        if (this.S) {
            ix0.a("useNode() called while inserting");
        }
        au5 au5Var = this.G;
        Object objN = au5Var.n(au5Var.i);
        fx0 fx0Var = this.M;
        fx0Var.c();
        fx0Var.h.add(objN);
        if (this.y && (objN instanceof mw0)) {
            fx0Var.b();
            fx0Var.b.s.V(k64.c);
        }
    }

    public final void k(z72 z72Var) {
        if (!this.r) {
            ix0.a("A call to createNode(), emitNode() or useNode() expected was not expected");
        }
        this.r = false;
        if (!this.S) {
            ix0.a("createNode() can only be called when inserting");
        }
        ho2 ho2Var = this.n;
        int i = ((int[]) ho2Var.c)[ho2Var.b - 1];
        eu5 eu5Var = this.I;
        t92 t92VarB = eu5Var.b(eu5Var.v);
        this.l++;
        rz1 rz1Var = this.O;
        n64 n64Var = rz1Var.b;
        n64Var.V(t54.d);
        hq2.J(n64Var, 0, z72Var);
        n64Var.d[n64Var.e - n64Var.b[n64Var.c - 1].a] = i;
        hq2.J(n64Var, 1, t92VarB);
        n64 n64Var2 = rz1Var.c;
        n64Var2.V(t54.e);
        n64Var2.d[n64Var2.e - n64Var2.b[n64Var2.c - 1].a] = i;
        hq2.J(n64Var2, 0, t92VarB);
    }

    public final zl4 l() {
        zl4 zl4Var;
        zl4 zl4Var2 = this.K;
        if (zl4Var2 != null) {
            return zl4Var2;
        }
        int iQ = this.G.i;
        boolean z = this.S;
        b54 b54Var = ix0.c;
        if (z && this.J) {
            int iD = this.I.v;
            while (iD > 0) {
                if (this.I.r(iD) == 202 && qp2.o(this.I.s(iD), b54Var)) {
                    Object objP = this.I.p(iD);
                    objP.getClass();
                    zl4 zl4Var3 = (zl4) objP;
                    this.K = zl4Var3;
                    return zl4Var3;
                }
                eu5 eu5Var = this.I;
                iD = eu5Var.D(eu5Var.b, iD);
            }
        }
        if (this.G.c > 0) {
            while (iQ > 0) {
                if (this.G.i(iQ) == 202) {
                    au5 au5Var = this.G;
                    if (qp2.o(au5Var.p(au5Var.b, iQ), b54Var)) {
                        et3 et3Var = this.v;
                        if (et3Var == null || (zl4Var = (zl4) et3Var.b(iQ)) == null) {
                            au5 au5Var2 = this.G;
                            Object objB = au5Var2.b(au5Var2.b, iQ);
                            objB.getClass();
                            zl4Var = (zl4) objB;
                        }
                        this.K = zl4Var;
                        return zl4Var;
                    }
                }
                iQ = this.G.q(iQ);
            }
        }
        zl4 zl4Var4 = this.u;
        this.K = zl4Var4;
        return zl4Var4;
    }

    public final uw0 m() {
        if (!this.b.k()) {
            return null;
        }
        df3 df3VarF = qp2.F();
        df3VarF.addAll(hd8.c(this.I));
        df3VarF.addAll(hd8.a(this.G));
        df3VarF.addAll(D());
        return new uw0(qp2.t(df3VarF), this.C);
    }

    public final void n(du3 du3Var, o82 o82Var) {
        ArrayList arrayList = this.s;
        if (this.F) {
            ix0.a("Reentrant composition is not supported");
        }
        this.g.h();
        Trace.beginSection("Compose:recompose");
        try {
            this.B = Long.hashCode(sv5.h().g());
            this.v = null;
            c0(du3Var);
            this.k = 0;
            this.F = true;
            try {
                a0();
                Object objC = C();
                if (objC != o82Var && o82Var != null) {
                    h0(o82Var);
                }
                y92 y92Var = this.D;
                nu3 nu3VarA = zv5.a();
                try {
                    nu3VarA.b(y92Var);
                    b54 b54Var = ix0.a;
                    if (o82Var != null) {
                        T(200, b54Var);
                        t60.E(this, o82Var);
                        p(false);
                    } else if (!this.w || objC == null || objC.equals(dx0.a)) {
                        O();
                    } else {
                        T(200, b54Var);
                        pj6.S(2, objC);
                        t60.E(this, (o82) objC);
                        p(false);
                    }
                    nu3VarA.k(nu3VarA.m - 1);
                    s();
                    this.F = false;
                    arrayList.clear();
                    if (!this.I.w) {
                        ix0.a("Check failed");
                    }
                    u();
                    Trace.endSection();
                } catch (Throwable th) {
                    nu3VarA.k(nu3VarA.m - 1);
                    throw th;
                }
            } catch (Throwable th2) {
                try {
                    jd8.a(th2, new ai(this, (byte) 8));
                    throw th2;
                } catch (Throwable th3) {
                    this.F = false;
                    arrayList.clear();
                    a();
                    if (!this.I.w) {
                        ix0.a("Check failed");
                    }
                    u();
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            Trace.endSection();
            throw th4;
        }
    }

    public final void o(int i, int i2) {
        if (i <= 0 || i == i2) {
            return;
        }
        o(this.G.q(i), i2);
        if (this.G.l(i)) {
            Object objN = this.G.n(i);
            fx0 fx0Var = this.M;
            fx0Var.c();
            fx0Var.h.add(objN);
        }
    }

    /* JADX WARN: Code duplicated, block: B:150:0x039c  */
    /* JADX WARN: Code duplicated, block: B:202:0x050e  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v29, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v32 */
    public final void p(boolean z) {
        long jRotateRight;
        ho2 ho2Var;
        ArrayList arrayList;
        int i;
        ?? r3;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        ho2 ho2Var2;
        int i7;
        eu3 eu3Var;
        int i8;
        int i9;
        ArrayList arrayList2;
        ArrayList arrayList3;
        HashSet hashSet;
        int i10;
        int i11;
        Object[] objArr;
        long[] jArr;
        int i12;
        Object[] objArr2;
        long[] jArr2;
        int i13;
        Object[] objArr3;
        long[] jArr3;
        int i14;
        Object[] objArr4;
        long[] jArr4;
        long jRotateRight2;
        ho2 ho2Var3 = this.n;
        int i15 = ((int[]) ho2Var3.c)[ho2Var3.b - 2] - 1;
        boolean z2 = this.S;
        wz7 wz7Var = dx0.a;
        if (z2) {
            eu5 eu5Var = this.I;
            int i16 = eu5Var.v;
            int iR = eu5Var.r(i16);
            Object objS = this.I.s(i16);
            Object objP = this.I.p(i16);
            if (objS != null) {
                jRotateRight2 = Long.rotateRight(this.T, 3) ^ ((long) (objS instanceof Enum ? ((Enum) objS).ordinal() : objS.hashCode()));
            } else if (objP == null || iR != 207 || objP.equals(wz7Var)) {
                jRotateRight2 = Long.rotateRight(this.T ^ ((long) i15), 3) ^ ((long) iR);
            } else {
                this.T = Long.rotateRight(Long.rotateRight(this.T ^ ((long) i15), 3) ^ ((long) objP.hashCode()), 3);
            }
            this.T = Long.rotateRight(jRotateRight2, 3);
        } else {
            au5 au5Var = this.G;
            int i17 = au5Var.i;
            int i18 = au5Var.i(i17);
            au5 au5Var2 = this.G;
            Object objP2 = au5Var2.p(au5Var2.b, i17);
            au5 au5Var3 = this.G;
            Object objB = au5Var3.b(au5Var3.b, i17);
            if (objP2 != null) {
                jRotateRight = Long.rotateRight(this.T, 3) ^ ((long) (objP2 instanceof Enum ? ((Enum) objP2).ordinal() : objP2.hashCode()));
            } else if (objB == null || i18 != 207 || objB.equals(wz7Var)) {
                jRotateRight = Long.rotateRight(this.T ^ ((long) i15), 3) ^ ((long) i18);
            } else {
                this.T = Long.rotateRight(Long.rotateRight(this.T ^ ((long) i15), 3) ^ ((long) objB.hashCode()), 3);
            }
            this.T = Long.rotateRight(jRotateRight, 3);
        }
        int i19 = this.l;
        da2 da2Var = this.j;
        ArrayList arrayList4 = this.s;
        fx0 fx0Var = this.M;
        if (da2Var != null) {
            et3 et3Var = da2Var.e;
            int i20 = da2Var.b;
            ArrayList arrayList5 = da2Var.a;
            if (arrayList5.size() > 0) {
                ArrayList arrayList6 = da2Var.d;
                HashSet hashSet2 = new HashSet(arrayList6.size());
                int size = arrayList6.size();
                for (int i21 = 0; i21 < size; i21++) {
                    hashSet2.add(arrayList6.get(i21));
                }
                i = -1;
                eu3 eu3Var2 = hd5.a;
                eu3 eu3Var3 = new eu3();
                int size2 = arrayList6.size();
                int size3 = arrayList5.size();
                int i22 = 0;
                int i23 = 0;
                int i24 = 0;
                while (i22 < size3) {
                    q03 q03Var = (q03) arrayList5.get(i22);
                    if (hashSet2.contains(q03Var)) {
                        ho2Var2 = ho2Var3;
                        i7 = i22;
                        if (!eu3Var3.c(q03Var)) {
                            int i25 = i23;
                            if (i25 < size2) {
                                q03 q03Var2 = (q03) arrayList6.get(i25);
                                if (q03Var2 != q03Var) {
                                    fd2 fd2Var = (fd2) et3Var.b(q03Var2.c);
                                    int i26 = fd2Var != null ? fd2Var.b : -1;
                                    eu3Var3.a(q03Var2);
                                    i10 = i24;
                                    if (i26 != i10) {
                                        fd2 fd2Var2 = (fd2) et3Var.b(q03Var2.c);
                                        int i27 = fd2Var2 != null ? fd2Var2.c : q03Var2.d;
                                        eu3Var = eu3Var3;
                                        int i28 = i26 + i20;
                                        i8 = size2;
                                        int i29 = i10 + i20;
                                        if (i27 > 0) {
                                            i9 = i20;
                                            int i30 = fx0Var.l;
                                            if (i30 > 0) {
                                                arrayList2 = arrayList5;
                                                if (fx0Var.j == i28 - i30 && fx0Var.k == i29 - i30) {
                                                    fx0Var.l = i30 + i27;
                                                }
                                            } else {
                                                arrayList2 = arrayList5;
                                            }
                                            fx0Var.c();
                                            fx0Var.j = i28;
                                            fx0Var.k = i29;
                                            fx0Var.l = i27;
                                        } else {
                                            i9 = i20;
                                            arrayList2 = arrayList5;
                                            fx0Var.getClass();
                                        }
                                        if (i26 <= i10) {
                                            int i31 = i27;
                                            arrayList4 = arrayList4;
                                            arrayList3 = arrayList6;
                                            hashSet = hashSet2;
                                            if (i10 > i26) {
                                                Object[] objArr5 = et3Var.c;
                                                long[] jArr5 = et3Var.a;
                                                int length = jArr5.length - 2;
                                                if (length >= 0) {
                                                    int i32 = 0;
                                                    while (true) {
                                                        long j = jArr5[i32];
                                                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                                            int i33 = 8 - ((~(i32 - length)) >>> 31);
                                                            int i34 = 0;
                                                            while (i34 < i33) {
                                                                if ((j & 255) < 128) {
                                                                    objArr2 = objArr5;
                                                                    fd2 fd2Var3 = (fd2) objArr5[(i32 << 3) + i34];
                                                                    jArr2 = jArr5;
                                                                    int i35 = fd2Var3.b;
                                                                    i13 = i26;
                                                                    if (i26 <= i35 && i35 < i13 + i31) {
                                                                        fd2Var3.b = (i35 - i13) + i10;
                                                                    } else if (i13 + 1 <= i35 && i35 < i10) {
                                                                        fd2Var3.b = i35 - i31;
                                                                    }
                                                                } else {
                                                                    objArr2 = objArr5;
                                                                    jArr2 = jArr5;
                                                                    i13 = i26;
                                                                }
                                                                j >>= 8;
                                                                i34++;
                                                                jArr5 = jArr2;
                                                                objArr5 = objArr2;
                                                                i26 = i13;
                                                            }
                                                            objArr = objArr5;
                                                            jArr = jArr5;
                                                            i12 = i26;
                                                            if (i33 != 8) {
                                                                break;
                                                            }
                                                        } else {
                                                            objArr = objArr5;
                                                            jArr = jArr5;
                                                            i12 = i26;
                                                        }
                                                        if (i32 == length) {
                                                            break;
                                                        }
                                                        i32++;
                                                        jArr5 = jArr;
                                                        objArr5 = objArr;
                                                        i26 = i12;
                                                    }
                                                }
                                            }
                                        } else {
                                            Object[] objArr6 = et3Var.c;
                                            long[] jArr6 = et3Var.a;
                                            int length2 = jArr6.length - 2;
                                            if (length2 >= 0) {
                                                arrayList3 = arrayList6;
                                                hashSet = hashSet2;
                                                int i36 = 0;
                                                while (true) {
                                                    long j2 = jArr6[i36];
                                                    int i37 = i27;
                                                    arrayList4 = arrayList4;
                                                    if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                        int i38 = 8 - ((~(i36 - length2)) >>> 31);
                                                        int i39 = 0;
                                                        while (i39 < i38) {
                                                            if ((j2 & 255) < 128) {
                                                                i14 = i39;
                                                                fd2 fd2Var4 = (fd2) objArr6[(i36 << 3) + i39];
                                                                objArr4 = objArr6;
                                                                int i40 = fd2Var4.b;
                                                                jArr4 = jArr6;
                                                                if (i26 <= i40 && i40 < i26 + i37) {
                                                                    fd2Var4.b = (i40 - i26) + i10;
                                                                } else if (i10 <= i40 && i40 < i26) {
                                                                    fd2Var4.b = i40 + i37;
                                                                }
                                                            } else {
                                                                i14 = i39;
                                                                objArr4 = objArr6;
                                                                jArr4 = jArr6;
                                                            }
                                                            j2 >>= 8;
                                                            i39 = i14 + 1;
                                                            objArr6 = objArr4;
                                                            jArr6 = jArr4;
                                                        }
                                                        objArr3 = objArr6;
                                                        jArr3 = jArr6;
                                                        if (i38 != 8) {
                                                            break;
                                                        }
                                                    } else {
                                                        objArr3 = objArr6;
                                                        jArr3 = jArr6;
                                                    }
                                                    if (i36 == length2) {
                                                        break;
                                                    }
                                                    i36++;
                                                    arrayList4 = arrayList4;
                                                    i27 = i37;
                                                    objArr6 = objArr3;
                                                    jArr6 = jArr3;
                                                }
                                            }
                                        }
                                        i11 = i7;
                                    } else {
                                        eu3Var = eu3Var3;
                                        i8 = size2;
                                        i9 = i20;
                                        arrayList2 = arrayList5;
                                    }
                                    arrayList3 = arrayList6;
                                    hashSet = hashSet2;
                                    i11 = i7;
                                } else {
                                    arrayList4 = arrayList4;
                                    eu3Var = eu3Var3;
                                    i8 = size2;
                                    i9 = i20;
                                    arrayList2 = arrayList5;
                                    arrayList3 = arrayList6;
                                    hashSet = hashSet2;
                                    i10 = i24;
                                    i11 = i7 + 1;
                                }
                                i23 = i25 + 1;
                                fd2 fd2Var5 = (fd2) et3Var.b(q03Var2.c);
                                int i41 = i10 + (fd2Var5 != null ? fd2Var5.c : q03Var2.d);
                                i22 = i11;
                                da2Var = da2Var;
                                eu3Var3 = eu3Var;
                                size2 = i8;
                                i20 = i9;
                                arrayList5 = arrayList2;
                                arrayList6 = arrayList3;
                                hashSet2 = hashSet;
                                arrayList4 = arrayList4;
                                i24 = i41;
                                ho2Var3 = ho2Var2;
                            } else {
                                i23 = i25;
                                ho2Var3 = ho2Var2;
                                i22 = i7;
                            }
                        }
                    } else {
                        ho2Var2 = ho2Var3;
                        fd2 fd2Var6 = (fd2) et3Var.b(q03Var.c);
                        int i42 = fd2Var6 != null ? fd2Var6.b : -1;
                        int i43 = q03Var.c;
                        i7 = i22;
                        fx0Var.e(i42 + i20, q03Var.d);
                        da2Var.a(i43, 0);
                        fx0Var.f = (i43 - fx0Var.a.G.g) + fx0Var.f;
                        this.G.r(i43);
                        H();
                        this.G.s();
                        ds3.h0(i43, this.G.b[(i43 * 5) + 3] + i43, arrayList4);
                    }
                    i22 = i7 + 1;
                    ho2Var3 = ho2Var2;
                }
                ho2Var = ho2Var3;
                arrayList = arrayList4;
                fx0Var.c();
                if (arrayList5.size() > 0) {
                    au5 au5Var4 = this.G;
                    fx0Var.f = (au5Var4.h - fx0Var.a.G.g) + fx0Var.f;
                    au5Var4.t();
                }
            } else {
                ho2Var = ho2Var3;
                arrayList = arrayList4;
                i = -1;
            }
        } else {
            ho2Var = ho2Var3;
            arrayList = arrayList4;
            i = -1;
        }
        boolean z3 = this.S;
        if (!z3) {
            au5 au5Var5 = this.G;
            int i44 = au5Var5.m - au5Var5.l;
            if (i44 > 0) {
                if (i44 > 0) {
                    fx0Var.d(false);
                    ho2 ho2Var4 = fx0Var.d;
                    au5 au5Var6 = fx0Var.a.G;
                    if (au5Var6.c > 0 && ho2Var4.f(-2) != (i6 = au5Var6.i)) {
                        if (!fx0Var.c && fx0Var.e) {
                            fx0Var.d(false);
                            fx0Var.b.s.V(s54.c);
                            fx0Var.c = true;
                        }
                        if (i6 > 0) {
                            t92 t92VarA = au5Var6.a(i6);
                            ho2Var4.h(i6);
                            fx0Var.d(false);
                            n64 n64Var = fx0Var.b.s;
                            n64Var.V(r54.c);
                            hq2.J(n64Var, 0, t92VarA);
                            fx0Var.c = true;
                        }
                    }
                    n64 n64Var2 = fx0Var.b.s;
                    n64Var2.V(g64.c);
                    n64Var2.d[n64Var2.e - n64Var2.b[n64Var2.c - 1].a] = i44;
                } else {
                    fx0Var.getClass();
                }
            }
        }
        int i45 = this.k;
        while (true) {
            au5 au5Var7 = this.G;
            if (au5Var7.k > 0 || (i5 = au5Var7.g) == au5Var7.h) {
                break;
            }
            H();
            fx0Var.e(i45, this.G.s());
            ds3.h0(i5, this.G.g, arrayList);
        }
        if (z3) {
            if (z) {
                rz1 rz1Var = this.O;
                n64 n64Var3 = rz1Var.c;
                if (n64Var3.c == 0) {
                    ix0.a("Cannot end node insertion, there are no pending operations that can be realized.");
                }
                n64 n64Var4 = rz1Var.b;
                l64[] l64VarArr = n64Var3.b;
                int i46 = n64Var3.c - 1;
                n64Var3.c = i46;
                l64 l64Var = l64VarArr[i46];
                l64VarArr[i46] = null;
                n64Var4.V(l64Var);
                Object[] objArr7 = n64Var3.f;
                Object[] objArr8 = n64Var4.f;
                int i47 = n64Var4.g;
                int i48 = l64Var.b;
                int i49 = n64Var3.g;
                int i50 = i49 - i48;
                System.arraycopy(objArr7, i50, objArr8, i47 - i48, i49 - i50);
                Object[] objArr9 = n64Var3.f;
                int i51 = n64Var3.g;
                Arrays.fill(objArr9, i51 - i48, i51, (Object) null);
                int[] iArr = n64Var3.d;
                int[] iArr2 = n64Var4.d;
                int i52 = n64Var4.e;
                int i53 = l64Var.a;
                int i54 = n64Var3.e;
                ix.v0(i52 - i53, i54 - i53, i54, iArr, iArr2);
                n64Var3.g -= i48;
                n64Var3.e -= i53;
                i19 = 1;
            }
            au5 au5Var8 = this.G;
            if (au5Var8.k <= 0) {
                ur4.a("Unbalanced begin/end empty");
            }
            au5Var8.k--;
            eu5 eu5Var2 = this.I;
            int i55 = eu5Var2.v;
            eu5Var2.i();
            if (this.G.k <= 0) {
                int i56 = (-2) - i55;
                this.I.j();
                this.I.e(true);
                t92 t92Var = this.N;
                boolean zU = this.O.b.U();
                bu5 bu5Var = this.H;
                if (zU) {
                    fx0Var.b();
                    fx0Var.d(false);
                    ho2 ho2Var5 = fx0Var.d;
                    au5 au5Var9 = fx0Var.a.G;
                    if (au5Var9.c <= 0 || ho2Var5.f(-2) == (i4 = au5Var9.i)) {
                        i3 = 1;
                    } else {
                        if (!fx0Var.c && fx0Var.e) {
                            fx0Var.d(false);
                            fx0Var.b.s.V(s54.c);
                            fx0Var.c = true;
                        }
                        if (i4 > 0) {
                            t92 t92VarA2 = au5Var9.a(i4);
                            ho2Var5.h(i4);
                            fx0Var.d(false);
                            n64 n64Var5 = fx0Var.b.s;
                            n64Var5.V(r54.c);
                            hq2.J(n64Var5, 0, t92VarA2);
                            i3 = 1;
                            fx0Var.c = true;
                        } else {
                            i3 = 1;
                        }
                    }
                    fx0Var.c();
                    n64 n64Var6 = fx0Var.b.s;
                    n64Var6.V(u54.c);
                    hq2.K(n64Var6, 0, t92Var, i3, bu5Var);
                    r3 = 0;
                } else {
                    rz1 rz1Var2 = this.O;
                    fx0Var.b();
                    fx0Var.d(false);
                    ho2 ho2Var6 = fx0Var.d;
                    au5 au5Var10 = fx0Var.a.G;
                    if (au5Var10.c > 0 && ho2Var6.f(-2) != (i2 = au5Var10.i)) {
                        if (!fx0Var.c && fx0Var.e) {
                            fx0Var.d(false);
                            fx0Var.b.s.V(s54.c);
                            fx0Var.c = true;
                        }
                        if (i2 > 0) {
                            t92 t92VarA3 = au5Var10.a(i2);
                            ho2Var6.h(i2);
                            fx0Var.d(false);
                            n64 n64Var7 = fx0Var.b.s;
                            n64Var7.V(r54.c);
                            hq2.J(n64Var7, 0, t92VarA3);
                            fx0Var.c = true;
                        }
                    }
                    fx0Var.c();
                    n64 n64Var8 = fx0Var.b.s;
                    n64Var8.V(v54.c);
                    int i57 = n64Var8.g - n64Var8.b[n64Var8.c - 1].b;
                    Object[] objArr10 = n64Var8.f;
                    objArr10[i57] = t92Var;
                    objArr10[i57 + 1] = bu5Var;
                    objArr10[i57 + 2] = rz1Var2;
                    this.O = new rz1();
                    r3 = 0;
                }
                this.S = r3;
                if (this.c.l != 0) {
                    d0(i56, r3);
                    e0(i56, i19);
                }
            }
        } else {
            if (z) {
                fx0Var.a();
            }
            int i58 = fx0Var.a.G.i;
            ho2 ho2Var7 = fx0Var.d;
            int i59 = i;
            if (ho2Var7.f(i59) > i58) {
                ix0.a("Missed recording an endGroup");
            }
            if (ho2Var7.f(i59) == i58) {
                fx0Var.d(false);
                ho2Var7.g();
                fx0Var.b.s.V(o54.c);
            }
            int i60 = this.G.i;
            if (i19 != i0(i60)) {
                e0(i60, i19);
            }
            if (z) {
                i19 = 1;
            }
            this.G.e();
            fx0Var.c();
        }
        ArrayList arrayList7 = this.i;
        da2 da2Var2 = (da2) arrayList7.remove(arrayList7.size() - 1);
        if (da2Var2 != null && !z3) {
            da2Var2.c++;
        }
        this.j = da2Var2;
        this.k = ho2Var.g() + i19;
        this.m = ho2Var.g();
        this.l = ho2Var.g() + i19;
    }

    public final void q() {
        p(false);
        s05 s05VarW = w();
        if (s05VarW != null) {
            int i = s05VarW.b;
            if ((i & 1) != 0) {
                s05VarW.b = i | 2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x007d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x007f A[LOOP:0: B:15:0x003e->B:27:0x007f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:28:0x0082 A[EDGE_INSN: B:28:0x0082->B:29:0x0083 BREAK  A[LOOP:0: B:15:0x003e->B:27:0x007f]] */
    /* JADX WARN: Code duplicated, block: B:57:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:62:0x0082 A[SYNTHETIC] */
    public final s05 r() {
        s05 s05Var;
        t92 t92VarA;
        k82 k82Var;
        ArrayList arrayList = this.E;
        final s05 s05Var2 = !arrayList.isEmpty() ? (s05) arrayList.remove(arrayList.size() - 1) : null;
        if (s05Var2 != null) {
            s05Var2.b &= -9;
            this.g.h();
            final int i = this.B;
            final pt3 pt3Var = s05Var2.f;
            if (pt3Var == null || (s05Var2.b & 16) != 0) {
                k82Var = null;
                break;
            }
            Object[] objArr = pt3Var.b;
            int[] iArr = pt3Var.c;
            long[] jArr = pt3Var.a;
            int length = jArr.length - 2;
            if (length < 0) {
                k82Var = null;
                break;
            }
            int i2 = 0;
            loop0: while (true) {
                long j = jArr[i2];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i3 = 8 - ((~(i2 - length)) >>> 31);
                    for (int i4 = 0; i4 < i3; i4++) {
                        if ((j & 255) < 128) {
                            int i5 = (i2 << 3) + i4;
                            Object obj = objArr[i5];
                            if (iArr[i5] != i) {
                                k82Var = new k82() { // from class: com.aibrowser.runtime.r05
                                    @Override // com.aibrowser.runtime.k82
                                    public final Object A(Object obj2) {
                                        nx0 nx0Var;
                                        nx0 nx0Var2;
                                        int i6;
                                        nx0 nx0Var3 = (nx0) obj2;
                                        s05 s05Var3 = s05Var2;
                                        int i7 = s05Var3.e;
                                        int i8 = i;
                                        if (i7 == i8) {
                                            pt3 pt3Var2 = s05Var3.f;
                                            pt3 pt3Var3 = pt3Var;
                                            if (qp2.o(pt3Var3, pt3Var2) && (nx0Var3 instanceof tx0)) {
                                                long[] jArr2 = pt3Var3.a;
                                                int length2 = jArr2.length - 2;
                                                if (length2 >= 0) {
                                                    int i9 = 0;
                                                    while (true) {
                                                        long j2 = jArr2[i9];
                                                        if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                            int i10 = 8;
                                                            int i11 = 8 - ((~(i9 - length2)) >>> 31);
                                                            int i12 = 0;
                                                            while (i12 < i11) {
                                                                if ((255 & j2) < 128) {
                                                                    int i13 = (i9 << 3) + i12;
                                                                    Object obj3 = pt3Var3.b[i13];
                                                                    boolean z = pt3Var3.c[i13] != i8;
                                                                    if (z) {
                                                                        tx0 tx0Var = (tx0) nx0Var3;
                                                                        i6 = i10;
                                                                        du3 du3Var = tx0Var.q;
                                                                        ao2.x(du3Var, obj3, s05Var3);
                                                                        nx0Var2 = nx0Var3;
                                                                        if (obj3 instanceof pd1) {
                                                                            pd1 pd1Var = (pd1) obj3;
                                                                            if (!du3Var.c(pd1Var)) {
                                                                                ao2.z(tx0Var.t, pd1Var);
                                                                            }
                                                                            du3 du3Var2 = s05Var3.g;
                                                                            if (du3Var2 != null) {
                                                                                du3Var2.l(obj3);
                                                                            }
                                                                        }
                                                                    } else {
                                                                        nx0Var2 = nx0Var3;
                                                                        i6 = i10;
                                                                    }
                                                                    if (z) {
                                                                        pt3Var3.f(i13);
                                                                    }
                                                                } else {
                                                                    nx0Var2 = nx0Var3;
                                                                    i6 = i10;
                                                                }
                                                                j2 >>= i6;
                                                                i12++;
                                                                i10 = i6;
                                                                nx0Var3 = nx0Var2;
                                                            }
                                                            nx0Var = nx0Var3;
                                                            if (i11 != i10) {
                                                                break;
                                                            }
                                                        } else {
                                                            nx0Var = nx0Var3;
                                                        }
                                                        if (i9 == length2) {
                                                            break;
                                                        }
                                                        i9++;
                                                        nx0Var3 = nx0Var;
                                                    }
                                                }
                                            }
                                        }
                                        return nm6.a;
                                    }
                                };
                                break loop0;
                            }
                        }
                        j >>= 8;
                    }
                    if (i3 == 8) {
                        if (i2 == length) {
                            i2++;
                        }
                    }
                    k82Var = null;
                    break;
                }
                if (i2 == length) {
                    k82Var = null;
                    break;
                }
                i2++;
            }
            fx0 fx0Var = this.M;
            if (k82Var != null) {
                n64 n64Var = fx0Var.b.s;
                n64Var.V(n54.c);
                hq2.K(n64Var, 0, k82Var, 1, this.h);
            }
            int i6 = s05Var2.b;
            if ((i6 & 512) != 0) {
                s05Var2.b = i6 & (-513);
                n64 n64Var2 = fx0Var.b.s;
                n64Var2.V(q54.c);
                hq2.J(n64Var2, 0, s05Var2);
                int i7 = s05Var2.b;
                s05Var2.b = i7 & (-129);
                if ((i7 & 1024) != 0) {
                    s05Var2.b = i7 & (-1153);
                    if (this.z == this.G.i) {
                        this.y = false;
                        this.z = -1;
                    }
                }
            }
        }
        if (s05Var2 != null) {
            int i8 = s05Var2.b;
            if ((i8 & 16) == 0 && ((i8 & 1) != 0 || this.q)) {
                if (s05Var2.c == null) {
                    if (this.S) {
                        eu5 eu5Var = this.I;
                        t92VarA = eu5Var.b(eu5Var.v);
                    } else {
                        au5 au5Var = this.G;
                        t92VarA = au5Var.a(au5Var.i);
                    }
                    s05Var2.c = t92VarA;
                }
                s05Var2.b &= -5;
                s05Var = s05Var2;
            } else {
                s05Var = null;
            }
        } else {
            s05Var = null;
        }
        p(false);
        return s05Var;
    }

    public final void s() {
        p(false);
        this.b.c();
        p(false);
        fx0 fx0Var = this.M;
        if (fx0Var.c) {
            fx0Var.d(false);
            fx0Var.d(false);
            fx0Var.b.s.V(o54.c);
            fx0Var.c = false;
        }
        fx0Var.b();
        if (fx0Var.d.b != 0) {
            ix0.a("Missed recording an endGroup()");
        }
        if (!this.i.isEmpty()) {
            ix0.a("Start/end imbalance");
        }
        i();
        this.G.c();
        this.w = this.x.g() != 0;
    }

    public final void t(boolean z, da2 da2Var) {
        this.i.add(this.j);
        this.j = da2Var;
        int i = this.l;
        ho2 ho2Var = this.n;
        ho2Var.h(i);
        ho2Var.h(this.m);
        ho2Var.h(this.k);
        if (z) {
            this.k = 0;
        }
        this.l = 0;
        this.m = 0;
    }

    public final void u() {
        bu5 bu5Var = new bu5();
        if (this.C) {
            bu5Var.b();
        }
        if (this.b.d()) {
            bu5Var.u = new et3();
        }
        this.H = bu5Var;
        eu5 eu5VarE = bu5Var.e();
        eu5VarE.e(true);
        this.I = eu5VarE;
    }

    public final qx0 v() {
        aa2 aa2Var = this.U;
        if (aa2Var != null) {
            return aa2Var;
        }
        aa2 aa2Var2 = new aa2(this.h);
        this.U = aa2Var2;
        return aa2Var2;
    }

    public final s05 w() {
        if (this.A != 0) {
            return null;
        }
        ArrayList arrayList = this.E;
        if (arrayList.isEmpty()) {
            return null;
        }
        return (s05) ps4.e(1, arrayList);
    }

    public final boolean x() {
        if (!z() || this.w) {
            return true;
        }
        s05 s05VarW = w();
        return (s05VarW == null || (s05VarW.b & 4) == 0) ? false : true;
    }

    public final rx0 y() {
        if (this.b.k()) {
            return this.Q;
        }
        return null;
    }

    public final boolean z() {
        s05 s05VarW;
        return (this.S || this.y || this.w || (s05VarW = w()) == null || (s05VarW.b & 8) != 0) ? false : true;
    }
}
