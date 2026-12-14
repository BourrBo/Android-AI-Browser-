package com.aibrowser.runtime;

import android.graphics.Paint;
import android.os.Trace;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class ic6 extends kq3 implements z53, ym1, km5 {
    public g42 A;
    public int B;
    public boolean C;
    public int D;
    public int E;
    public HashMap F;
    public lh4 G;
    public gc6 H;
    public hc6 I;
    public String y;
    public jc6 z;

    /* JADX WARN: Code duplicated, block: B:11:0x0014  */
    @Override // com.aibrowser.runtime.z53
    public final int F0(gj3 gj3Var, vl3 vl3Var, int i) {
        lh4 lh4VarE1;
        hc6 hc6Var = this.I;
        if (hc6Var == null) {
            lh4VarE1 = e1();
        } else {
            if (!hc6Var.c()) {
                hc6Var = null;
            }
            if (hc6Var == null || (lh4VarE1 = hc6Var.a()) == null) {
                lh4VarE1 = e1();
            }
        }
        lh4VarE1.d(gj3Var);
        return fo2.i(lh4VarE1.e(gj3Var.getLayoutDirection()).b());
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0014  */
    @Override // com.aibrowser.runtime.z53
    public final int I0(gj3 gj3Var, vl3 vl3Var, int i) {
        lh4 lh4VarE1;
        hc6 hc6Var = this.I;
        if (hc6Var == null) {
            lh4VarE1 = e1();
        } else {
            if (!hc6Var.c()) {
                hc6Var = null;
            }
            if (hc6Var == null || (lh4VarE1 = hc6Var.a()) == null) {
                lh4VarE1 = e1();
            }
        }
        lh4VarE1.d(gj3Var);
        return lh4VarE1.a(i, gj3Var.getLayoutDirection());
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0014  */
    @Override // com.aibrowser.runtime.z53
    public final int M0(gj3 gj3Var, vl3 vl3Var, int i) {
        lh4 lh4VarE1;
        hc6 hc6Var = this.I;
        if (hc6Var == null) {
            lh4VarE1 = e1();
        } else {
            if (!hc6Var.c()) {
                hc6Var = null;
            }
            if (hc6Var == null || (lh4VarE1 = hc6Var.a()) == null) {
                lh4VarE1 = e1();
            }
        }
        lh4VarE1.d(gj3Var);
        return fo2.i(lh4VarE1.e(gj3Var.getLayoutDirection()).c());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.aibrowser.runtime.k82] */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.aibrowser.runtime.gc6] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    @Override // com.aibrowser.runtime.km5
    public final void Q0(um5 um5Var) {
        gc6 gc6Var = this.H;
        ?? r0 = gc6Var;
        if (gc6Var == null) {
            final byte b = 0;
            ?? r1 = new k82(this) { // from class: com.aibrowser.runtime.gc6
                public final /* synthetic */ ic6 l;

                {
                    this.l = this;
                }

                /* JADX WARN: Code duplicated, block: B:23:0x00c1  */
                @Override // com.aibrowser.runtime.k82
                public final Object A(Object obj) {
                    wc1 wc1Var;
                    pb6 pb6Var;
                    byte b2 = b;
                    boolean z = true;
                    ic6 ic6Var = this.l;
                    switch (b2) {
                        case 0:
                            List list = (List) obj;
                            lh4 lh4VarE1 = ic6Var.e1();
                            jc6 jc6VarE = jc6.e(ic6Var.z, ps0.g, 0L, null, 0L, 0, 0L, 16777214);
                            p53 p53Var = lh4VarE1.o;
                            pb6 pb6Var2 = null;
                            if (p53Var == null || (wc1Var = lh4VarE1.i) == null) {
                                pb6Var = null;
                            } else {
                                an anVar = new an(lh4VarE1.a);
                                if (lh4VarE1.j == null || lh4VarE1.n == null) {
                                    pb6Var = null;
                                } else {
                                    long j = lh4VarE1.p & (-8589934589L);
                                    int i = lh4VarE1.f;
                                    boolean z2 = lh4VarE1.e;
                                    int i2 = lh4VarE1.d;
                                    g42 g42Var = lh4VarE1.c;
                                    lq1 lq1Var = lq1.k;
                                    pb6Var = new pb6(new ob6(anVar, jc6VarE, lq1Var, i, z2, i2, wc1Var, p53Var, g42Var, j), new hs3(new s00(anVar, wc1Var, g42Var, jc6VarE, lq1Var, z2), j, lh4VarE1.f, lh4VarE1.d), lh4VarE1.l);
                                }
                            }
                            if (pb6Var != null) {
                                list.add(pb6Var);
                                pb6Var2 = pb6Var;
                            }
                            return Boolean.valueOf(pb6Var2 != null);
                        case 1:
                            String str = ((an) obj).l;
                            hc6 hc6Var = ic6Var.I;
                            if (hc6Var == null) {
                                hc6 hc6Var2 = new hc6(ic6Var.y, str);
                                lh4 lh4Var = new lh4(str, ic6Var.z, ic6Var.A, ic6Var.B, ic6Var.C, ic6Var.D, ic6Var.E);
                                lh4Var.d(ic6Var.e1().i);
                                hc6Var2.d(lh4Var);
                                ic6Var.I = hc6Var2;
                            } else if (!qp2.o(str, hc6Var.b())) {
                                hc6Var.f(str);
                                lh4 lh4VarA = hc6Var.a();
                                if (lh4VarA != null) {
                                    jc6 jc6Var = ic6Var.z;
                                    g42 g42Var2 = ic6Var.A;
                                    int i3 = ic6Var.B;
                                    boolean z3 = ic6Var.C;
                                    int i4 = ic6Var.D;
                                    int i5 = ic6Var.E;
                                    lh4VarA.a = str;
                                    lh4VarA.b = jc6Var;
                                    lh4VarA.c = g42Var2;
                                    lh4VarA.d = i3;
                                    lh4VarA.e = z3;
                                    lh4VarA.f = i4;
                                    lh4VarA.g = i5;
                                    lh4VarA.s = (lh4VarA.s << 2) | 2;
                                    lh4VarA.c();
                                }
                            }
                            hw2.q(ic6Var);
                            ip2.y(ic6Var);
                            t60.D(ic6Var);
                            return Boolean.TRUE;
                        default:
                            boolean zBooleanValue = ((Boolean) obj).booleanValue();
                            hc6 hc6Var3 = ic6Var.I;
                            if (hc6Var3 == null) {
                                z = false;
                            } else {
                                hc6Var3.e(zBooleanValue);
                                hw2.q(ic6Var);
                                ip2.y(ic6Var);
                                t60.D(ic6Var);
                            }
                            return Boolean.valueOf(z);
                    }
                }
            };
            this.H = r1;
            r0 = r1;
        }
        an anVar = new an(this.y);
        yz2[] yz2VarArr = sm5.a;
        um5Var.a(rm5.C, qp2.V(anVar));
        hc6 hc6Var = this.I;
        if (hc6Var != null) {
            boolean zC = hc6Var.c();
            tm5 tm5Var = rm5.E;
            yz2[] yz2VarArr2 = sm5.a;
            yz2 yz2Var = yz2VarArr2[17];
            Boolean boolValueOf = Boolean.valueOf(zC);
            tm5Var.getClass();
            um5Var.a(tm5Var, boolValueOf);
            an anVar2 = new an(hc6Var.b());
            tm5 tm5Var2 = rm5.D;
            yz2 yz2Var2 = yz2VarArr2[16];
            tm5Var2.getClass();
            um5Var.a(tm5Var2, anVar2);
        }
        final byte b2 = 1;
        um5Var.a(gm5.l, new q2(null, new k82(this) { // from class: com.aibrowser.runtime.gc6
            public final /* synthetic */ ic6 l;

            {
                this.l = this;
            }

            /* JADX WARN: Code duplicated, block: B:23:0x00c1  */
            @Override // com.aibrowser.runtime.k82
            public final Object A(Object obj) {
                wc1 wc1Var;
                pb6 pb6Var;
                byte b3 = b2;
                boolean z = true;
                ic6 ic6Var = this.l;
                switch (b3) {
                    case 0:
                        List list = (List) obj;
                        lh4 lh4VarE1 = ic6Var.e1();
                        jc6 jc6VarE = jc6.e(ic6Var.z, ps0.g, 0L, null, 0L, 0, 0L, 16777214);
                        p53 p53Var = lh4VarE1.o;
                        pb6 pb6Var2 = null;
                        if (p53Var == null || (wc1Var = lh4VarE1.i) == null) {
                            pb6Var = null;
                        } else {
                            an anVar3 = new an(lh4VarE1.a);
                            if (lh4VarE1.j == null || lh4VarE1.n == null) {
                                pb6Var = null;
                            } else {
                                long j = lh4VarE1.p & (-8589934589L);
                                int i = lh4VarE1.f;
                                boolean z2 = lh4VarE1.e;
                                int i2 = lh4VarE1.d;
                                g42 g42Var = lh4VarE1.c;
                                lq1 lq1Var = lq1.k;
                                pb6Var = new pb6(new ob6(anVar3, jc6VarE, lq1Var, i, z2, i2, wc1Var, p53Var, g42Var, j), new hs3(new s00(anVar3, wc1Var, g42Var, jc6VarE, lq1Var, z2), j, lh4VarE1.f, lh4VarE1.d), lh4VarE1.l);
                            }
                        }
                        if (pb6Var != null) {
                            list.add(pb6Var);
                            pb6Var2 = pb6Var;
                        }
                        return Boolean.valueOf(pb6Var2 != null);
                    case 1:
                        String str = ((an) obj).l;
                        hc6 hc6Var2 = ic6Var.I;
                        if (hc6Var2 == null) {
                            hc6 hc6Var3 = new hc6(ic6Var.y, str);
                            lh4 lh4Var = new lh4(str, ic6Var.z, ic6Var.A, ic6Var.B, ic6Var.C, ic6Var.D, ic6Var.E);
                            lh4Var.d(ic6Var.e1().i);
                            hc6Var3.d(lh4Var);
                            ic6Var.I = hc6Var3;
                        } else if (!qp2.o(str, hc6Var2.b())) {
                            hc6Var2.f(str);
                            lh4 lh4VarA = hc6Var2.a();
                            if (lh4VarA != null) {
                                jc6 jc6Var = ic6Var.z;
                                g42 g42Var2 = ic6Var.A;
                                int i3 = ic6Var.B;
                                boolean z3 = ic6Var.C;
                                int i4 = ic6Var.D;
                                int i5 = ic6Var.E;
                                lh4VarA.a = str;
                                lh4VarA.b = jc6Var;
                                lh4VarA.c = g42Var2;
                                lh4VarA.d = i3;
                                lh4VarA.e = z3;
                                lh4VarA.f = i4;
                                lh4VarA.g = i5;
                                lh4VarA.s = (lh4VarA.s << 2) | 2;
                                lh4VarA.c();
                            }
                        }
                        hw2.q(ic6Var);
                        ip2.y(ic6Var);
                        t60.D(ic6Var);
                        return Boolean.TRUE;
                    default:
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        hc6 hc6Var4 = ic6Var.I;
                        if (hc6Var4 == null) {
                            z = false;
                        } else {
                            hc6Var4.e(zBooleanValue);
                            hw2.q(ic6Var);
                            ip2.y(ic6Var);
                            t60.D(ic6Var);
                        }
                        return Boolean.valueOf(z);
                }
            }
        }));
        final byte b3 = 2;
        um5Var.a(gm5.m, new q2(null, new k82(this) { // from class: com.aibrowser.runtime.gc6
            public final /* synthetic */ ic6 l;

            {
                this.l = this;
            }

            /* JADX WARN: Code duplicated, block: B:23:0x00c1  */
            @Override // com.aibrowser.runtime.k82
            public final Object A(Object obj) {
                wc1 wc1Var;
                pb6 pb6Var;
                byte b4 = b3;
                boolean z = true;
                ic6 ic6Var = this.l;
                switch (b4) {
                    case 0:
                        List list = (List) obj;
                        lh4 lh4VarE1 = ic6Var.e1();
                        jc6 jc6VarE = jc6.e(ic6Var.z, ps0.g, 0L, null, 0L, 0, 0L, 16777214);
                        p53 p53Var = lh4VarE1.o;
                        pb6 pb6Var2 = null;
                        if (p53Var == null || (wc1Var = lh4VarE1.i) == null) {
                            pb6Var = null;
                        } else {
                            an anVar3 = new an(lh4VarE1.a);
                            if (lh4VarE1.j == null || lh4VarE1.n == null) {
                                pb6Var = null;
                            } else {
                                long j = lh4VarE1.p & (-8589934589L);
                                int i = lh4VarE1.f;
                                boolean z2 = lh4VarE1.e;
                                int i2 = lh4VarE1.d;
                                g42 g42Var = lh4VarE1.c;
                                lq1 lq1Var = lq1.k;
                                pb6Var = new pb6(new ob6(anVar3, jc6VarE, lq1Var, i, z2, i2, wc1Var, p53Var, g42Var, j), new hs3(new s00(anVar3, wc1Var, g42Var, jc6VarE, lq1Var, z2), j, lh4VarE1.f, lh4VarE1.d), lh4VarE1.l);
                            }
                        }
                        if (pb6Var != null) {
                            list.add(pb6Var);
                            pb6Var2 = pb6Var;
                        }
                        return Boolean.valueOf(pb6Var2 != null);
                    case 1:
                        String str = ((an) obj).l;
                        hc6 hc6Var2 = ic6Var.I;
                        if (hc6Var2 == null) {
                            hc6 hc6Var3 = new hc6(ic6Var.y, str);
                            lh4 lh4Var = new lh4(str, ic6Var.z, ic6Var.A, ic6Var.B, ic6Var.C, ic6Var.D, ic6Var.E);
                            lh4Var.d(ic6Var.e1().i);
                            hc6Var3.d(lh4Var);
                            ic6Var.I = hc6Var3;
                        } else if (!qp2.o(str, hc6Var2.b())) {
                            hc6Var2.f(str);
                            lh4 lh4VarA = hc6Var2.a();
                            if (lh4VarA != null) {
                                jc6 jc6Var = ic6Var.z;
                                g42 g42Var2 = ic6Var.A;
                                int i3 = ic6Var.B;
                                boolean z3 = ic6Var.C;
                                int i4 = ic6Var.D;
                                int i5 = ic6Var.E;
                                lh4VarA.a = str;
                                lh4VarA.b = jc6Var;
                                lh4VarA.c = g42Var2;
                                lh4VarA.d = i3;
                                lh4VarA.e = z3;
                                lh4VarA.f = i4;
                                lh4VarA.g = i5;
                                lh4VarA.s = (lh4VarA.s << 2) | 2;
                                lh4VarA.c();
                            }
                        }
                        hw2.q(ic6Var);
                        ip2.y(ic6Var);
                        t60.D(ic6Var);
                        return Boolean.TRUE;
                    default:
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        hc6 hc6Var4 = ic6Var.I;
                        if (hc6Var4 == null) {
                            z = false;
                        } else {
                            hc6Var4.e(zBooleanValue);
                            hw2.q(ic6Var);
                            ip2.y(ic6Var);
                            t60.D(ic6Var);
                        }
                        return Boolean.valueOf(z);
                }
            }
        }));
        um5Var.a(gm5.n, new q2(null, new ne5(this, (byte) 8)));
        sm5.a(um5Var, r0);
    }

    @Override // com.aibrowser.runtime.kq3
    public final boolean T0() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0019 A[Catch: all -> 0x00cd, TryCatch #0 {all -> 0x00cd, blocks: (B:3:0x0005, B:5:0x0009, B:10:0x0013, B:13:0x001d, B:15:0x002c, B:16:0x002f, B:18:0x003a, B:20:0x0046, B:21:0x004d, B:24:0x005d, B:26:0x006d, B:28:0x0088, B:30:0x0098, B:29:0x0091, B:25:0x0066, B:31:0x00a5, B:12:0x0019), top: B:37:0x0005 }] */
    @Override // com.aibrowser.runtime.z53
    public final bm3 e(cm3 cm3Var, vl3 vl3Var, long j) {
        lh4 lh4VarE1;
        Trace.beginSection("TextStringSimpleNode::measure");
        try {
            hc6 hc6Var = this.I;
            if (hc6Var == null) {
                lh4VarE1 = e1();
            } else {
                if (!hc6Var.c()) {
                    hc6Var = null;
                }
                if (hc6Var == null || (lh4VarE1 = hc6Var.a()) == null) {
                    lh4VarE1 = e1();
                }
            }
            lh4VarE1.d(cm3Var);
            boolean zB = lh4VarE1.b(j, cm3Var.getLayoutDirection());
            kh4 kh4Var = lh4VarE1.n;
            if (kh4Var != null) {
                kh4Var.a();
            }
            bh bhVar = lh4VarE1.j;
            bhVar.getClass();
            nb6 nb6Var = bhVar.d;
            long j2 = lh4VarE1.l;
            if (zB) {
                t60.O(this, 2).g1();
                HashMap map = this.F;
                if (map == null) {
                    map = new HashMap(2);
                    this.F = map;
                }
                fg2 fg2Var = fb.a;
                Paint.FontMetricsInt fontMetricsInt = nb6Var.l;
                map.put(fg2Var, Integer.valueOf(Math.round(nb6Var.h + ((nb6Var.g + (-1) != 0 || fontMetricsInt == null) ? nb6Var.f.getLineBaseline(0) : nb6Var.h(0) - fontMetricsInt.ascent) + 0.0f)));
                fg2 fg2Var2 = fb.b;
                int i = nb6Var.g - 1;
                Paint.FontMetricsInt fontMetricsInt2 = nb6Var.l;
                map.put(fg2Var2, Integer.valueOf(Math.round(nb6Var.h + (fontMetricsInt2 != null ? nb6Var.h(i) - fontMetricsInt2.ascent : nb6Var.f.getLineBaseline(i)) + 0.0f)));
            }
            int i2 = (int) (j2 >> 32);
            int i3 = (int) (j2 & 4294967295L);
            um4 um4VarF = vl3Var.F(rl3.G(i2, i2, i3, i3));
            HashMap map2 = this.F;
            map2.getClass();
            return cm3Var.Z(i2, i3, map2, new kd(um4VarF, (byte) 8));
        } finally {
            Trace.endSection();
        }
    }

    public final lh4 e1() {
        jc6 jc6Var = this.z;
        lh4 lh4Var = this.G;
        if (lh4Var == null) {
            lh4Var = new lh4(this.y, jc6Var, this.A, this.B, this.C, this.D, this.E);
            this.G = lh4Var;
        }
        lh4Var.getClass();
        return lh4Var;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001a  */
    @Override // com.aibrowser.runtime.ym1
    public final void n0(k63 k63Var) {
        lh4 lh4VarE1;
        if (this.x) {
            hc6 hc6Var = this.I;
            if (hc6Var == null) {
                lh4VarE1 = e1();
            } else {
                if (!hc6Var.c()) {
                    hc6Var = null;
                }
                if (hc6Var == null || (lh4VarE1 = hc6Var.a()) == null) {
                    lh4VarE1 = e1();
                }
            }
            bh bhVar = lh4VarE1.j;
            if (bhVar == null) {
                ul2.b("Internal Error: ParagraphLayoutCache could not provide a Paragraph during the draw phase. Please report this bug on the official Issue Tracker with the following diagnostic information: (layoutCache=" + this.G + ", textSubstitution=" + this.I + ")");
                lw.m();
                return;
            }
            pl0 pl0VarV = k63Var.k.l.v();
            boolean z = lh4VarE1.k;
            if (z) {
                long j = lh4VarE1.l;
                pl0VarV.e();
                pl0VarV.m(0.0f, 0.0f, (int) (j >> 32), (int) (j & 4294967295L), 1);
            }
            try {
                jc6 jc6Var = this.z;
                ww5 ww5Var = jc6Var.a;
                d76 d76Var = ww5Var.m;
                if (d76Var == null) {
                    d76Var = d76.b;
                }
                d76 d76Var2 = d76Var;
                yp5 yp5Var = ww5Var.n;
                if (yp5Var == null) {
                    yp5Var = yp5.d;
                }
                yp5 yp5Var2 = yp5Var;
                an1 an1Var = ww5Var.p;
                if (an1Var == null) {
                    an1Var = yy1.a;
                }
                an1 an1Var2 = an1Var;
                ed0 ed0VarB = ww5Var.a.b();
                if (ed0VarB != null) {
                    bhVar.f(pl0VarV, ed0VarB, jc6Var.a.a.c(), yp5Var2, d76Var2, an1Var2);
                } else {
                    long jB = ps0.g;
                    if (jB == 16) {
                        jB = jc6Var.b() != 16 ? jc6Var.b() : ps0.b;
                    }
                    bhVar.e(pl0VarV, jB, yp5Var2, d76Var2, an1Var2);
                }
            } finally {
                if (z) {
                    pl0VarV.p();
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0014  */
    @Override // com.aibrowser.runtime.z53
    public final int p(gj3 gj3Var, vl3 vl3Var, int i) {
        lh4 lh4VarE1;
        hc6 hc6Var = this.I;
        if (hc6Var == null) {
            lh4VarE1 = e1();
        } else {
            if (!hc6Var.c()) {
                hc6Var = null;
            }
            if (hc6Var == null || (lh4VarE1 = hc6Var.a()) == null) {
                lh4VarE1 = e1();
            }
        }
        lh4VarE1.d(gj3Var);
        return lh4VarE1.a(i, gj3Var.getLayoutDirection());
    }
}
