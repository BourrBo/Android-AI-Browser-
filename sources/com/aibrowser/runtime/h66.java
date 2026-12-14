package com.aibrowser.runtime;

import android.os.Trace;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class h66 extends kq3 implements z53, ym1, km5 {
    public g42 A;
    public k82 B;
    public int C;
    public boolean D;
    public int E;
    public int F;
    public bl5 G;
    public Map H;
    public is3 I;
    public f66 J;
    public g66 K;
    public an y;
    public jc6 z;

    public h66(an anVar, jc6 jc6Var, g42 g42Var, k82 k82Var, int i, boolean z, int i2, int i3, bl5 bl5Var) {
        this.y = anVar;
        this.z = jc6Var;
        this.A = g42Var;
        this.B = k82Var;
        this.C = i;
        this.D = z;
        this.E = i2;
        this.F = i3;
        this.G = bl5Var;
    }

    @Override // com.aibrowser.runtime.z53
    public final int F0(gj3 gj3Var, vl3 vl3Var, int i) {
        return fo2.i(g1(gj3Var).e(gj3Var.getLayoutDirection()).b());
    }

    @Override // com.aibrowser.runtime.z53
    public final int I0(gj3 gj3Var, vl3 vl3Var, int i) {
        return g1(gj3Var).a(i, gj3Var.getLayoutDirection());
    }

    @Override // com.aibrowser.runtime.z53
    public final int M0(gj3 gj3Var, vl3 vl3Var, int i) {
        return fo2.i(g1(gj3Var).e(gj3Var.getLayoutDirection()).c());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.aibrowser.runtime.k82] */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.aibrowser.runtime.f66] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    @Override // com.aibrowser.runtime.km5
    public final void Q0(um5 um5Var) {
        f66 f66Var = this.J;
        ?? r0 = f66Var;
        if (f66Var == null) {
            final byte b = 0;
            ?? r1 = new k82(this) { // from class: com.aibrowser.runtime.f66
                public final /* synthetic */ h66 l;

                {
                    this.l = this;
                }

                @Override // com.aibrowser.runtime.k82
                public final Object A(Object obj) {
                    pb6 pb6Var;
                    boolean z;
                    byte b2 = b;
                    h66 h66Var = this.l;
                    switch (b2) {
                        case 0:
                            List list = (List) obj;
                            pb6 pb6Var2 = h66Var.f1().n;
                            if (pb6Var2 != null) {
                                ob6 ob6Var = pb6Var2.a;
                                pb6Var = new pb6(new ob6(ob6Var.a, jc6.e(h66Var.z, ps0.g, 0L, null, 0L, 0, 0L, 16777214), ob6Var.c, ob6Var.d, ob6Var.e, ob6Var.f, ob6Var.g, ob6Var.h, ob6Var.i, ob6Var.j), pb6Var2.b, pb6Var2.c);
                                list.add(pb6Var);
                            } else {
                                pb6Var = null;
                            }
                            return Boolean.valueOf(pb6Var != null);
                        case 1:
                            an anVar = (an) obj;
                            g66 g66Var = h66Var.K;
                            lq1 lq1Var = lq1.k;
                            if (g66Var == null) {
                                g66 g66Var2 = new g66(h66Var.y, anVar);
                                is3 is3Var = new is3(anVar, h66Var.z, h66Var.A, h66Var.C, h66Var.D, h66Var.E, h66Var.F, lq1Var);
                                is3Var.d(h66Var.f1().j);
                                g66Var2.d = is3Var;
                                h66Var.K = g66Var2;
                            } else if (!qp2.o(anVar, g66Var.b)) {
                                g66Var.b = anVar;
                                is3 is3Var2 = g66Var.d;
                                if (is3Var2 != null) {
                                    is3Var2.g(anVar, h66Var.z, h66Var.A, h66Var.C, h66Var.D, h66Var.E, h66Var.F, lq1Var);
                                }
                            }
                            hw2.q(h66Var);
                            ip2.y(h66Var);
                            t60.D(h66Var);
                            return Boolean.TRUE;
                        default:
                            boolean zBooleanValue = ((Boolean) obj).booleanValue();
                            g66 g66Var3 = h66Var.K;
                            if (g66Var3 == null) {
                                z = false;
                            } else {
                                if (g66Var3 != null) {
                                    g66Var3.c = zBooleanValue;
                                }
                                hw2.q(h66Var);
                                ip2.y(h66Var);
                                t60.D(h66Var);
                                z = true;
                            }
                            return Boolean.valueOf(z);
                    }
                }
            };
            this.J = r1;
            r0 = r1;
        }
        an anVar = this.y;
        yz2[] yz2VarArr = sm5.a;
        um5Var.a(rm5.C, qp2.V(anVar));
        g66 g66Var = this.K;
        if (g66Var != null) {
            an anVar2 = g66Var.b;
            tm5 tm5Var = rm5.D;
            yz2[] yz2VarArr2 = sm5.a;
            yz2 yz2Var = yz2VarArr2[16];
            tm5Var.getClass();
            um5Var.a(tm5Var, anVar2);
            boolean z = g66Var.c;
            tm5 tm5Var2 = rm5.E;
            yz2 yz2Var2 = yz2VarArr2[17];
            Boolean boolValueOf = Boolean.valueOf(z);
            tm5Var2.getClass();
            um5Var.a(tm5Var2, boolValueOf);
        }
        final byte b2 = 1;
        um5Var.a(gm5.l, new q2(null, new k82(this) { // from class: com.aibrowser.runtime.f66
            public final /* synthetic */ h66 l;

            {
                this.l = this;
            }

            @Override // com.aibrowser.runtime.k82
            public final Object A(Object obj) {
                pb6 pb6Var;
                boolean z2;
                byte b3 = b2;
                h66 h66Var = this.l;
                switch (b3) {
                    case 0:
                        List list = (List) obj;
                        pb6 pb6Var2 = h66Var.f1().n;
                        if (pb6Var2 != null) {
                            ob6 ob6Var = pb6Var2.a;
                            pb6Var = new pb6(new ob6(ob6Var.a, jc6.e(h66Var.z, ps0.g, 0L, null, 0L, 0, 0L, 16777214), ob6Var.c, ob6Var.d, ob6Var.e, ob6Var.f, ob6Var.g, ob6Var.h, ob6Var.i, ob6Var.j), pb6Var2.b, pb6Var2.c);
                            list.add(pb6Var);
                        } else {
                            pb6Var = null;
                        }
                        return Boolean.valueOf(pb6Var != null);
                    case 1:
                        an anVar3 = (an) obj;
                        g66 g66Var2 = h66Var.K;
                        lq1 lq1Var = lq1.k;
                        if (g66Var2 == null) {
                            g66 g66Var3 = new g66(h66Var.y, anVar3);
                            is3 is3Var = new is3(anVar3, h66Var.z, h66Var.A, h66Var.C, h66Var.D, h66Var.E, h66Var.F, lq1Var);
                            is3Var.d(h66Var.f1().j);
                            g66Var3.d = is3Var;
                            h66Var.K = g66Var3;
                        } else if (!qp2.o(anVar3, g66Var2.b)) {
                            g66Var2.b = anVar3;
                            is3 is3Var2 = g66Var2.d;
                            if (is3Var2 != null) {
                                is3Var2.g(anVar3, h66Var.z, h66Var.A, h66Var.C, h66Var.D, h66Var.E, h66Var.F, lq1Var);
                            }
                        }
                        hw2.q(h66Var);
                        ip2.y(h66Var);
                        t60.D(h66Var);
                        return Boolean.TRUE;
                    default:
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        g66 g66Var4 = h66Var.K;
                        if (g66Var4 == null) {
                            z2 = false;
                        } else {
                            if (g66Var4 != null) {
                                g66Var4.c = zBooleanValue;
                            }
                            hw2.q(h66Var);
                            ip2.y(h66Var);
                            t60.D(h66Var);
                            z2 = true;
                        }
                        return Boolean.valueOf(z2);
                }
            }
        }));
        final byte b3 = 2;
        um5Var.a(gm5.m, new q2(null, new k82(this) { // from class: com.aibrowser.runtime.f66
            public final /* synthetic */ h66 l;

            {
                this.l = this;
            }

            @Override // com.aibrowser.runtime.k82
            public final Object A(Object obj) {
                pb6 pb6Var;
                boolean z2;
                byte b4 = b3;
                h66 h66Var = this.l;
                switch (b4) {
                    case 0:
                        List list = (List) obj;
                        pb6 pb6Var2 = h66Var.f1().n;
                        if (pb6Var2 != null) {
                            ob6 ob6Var = pb6Var2.a;
                            pb6Var = new pb6(new ob6(ob6Var.a, jc6.e(h66Var.z, ps0.g, 0L, null, 0L, 0, 0L, 16777214), ob6Var.c, ob6Var.d, ob6Var.e, ob6Var.f, ob6Var.g, ob6Var.h, ob6Var.i, ob6Var.j), pb6Var2.b, pb6Var2.c);
                            list.add(pb6Var);
                        } else {
                            pb6Var = null;
                        }
                        return Boolean.valueOf(pb6Var != null);
                    case 1:
                        an anVar3 = (an) obj;
                        g66 g66Var2 = h66Var.K;
                        lq1 lq1Var = lq1.k;
                        if (g66Var2 == null) {
                            g66 g66Var3 = new g66(h66Var.y, anVar3);
                            is3 is3Var = new is3(anVar3, h66Var.z, h66Var.A, h66Var.C, h66Var.D, h66Var.E, h66Var.F, lq1Var);
                            is3Var.d(h66Var.f1().j);
                            g66Var3.d = is3Var;
                            h66Var.K = g66Var3;
                        } else if (!qp2.o(anVar3, g66Var2.b)) {
                            g66Var2.b = anVar3;
                            is3 is3Var2 = g66Var2.d;
                            if (is3Var2 != null) {
                                is3Var2.g(anVar3, h66Var.z, h66Var.A, h66Var.C, h66Var.D, h66Var.E, h66Var.F, lq1Var);
                            }
                        }
                        hw2.q(h66Var);
                        ip2.y(h66Var);
                        t60.D(h66Var);
                        return Boolean.TRUE;
                    default:
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        g66 g66Var4 = h66Var.K;
                        if (g66Var4 == null) {
                            z2 = false;
                        } else {
                            if (g66Var4 != null) {
                                g66Var4.c = zBooleanValue;
                            }
                            hw2.q(h66Var);
                            ip2.y(h66Var);
                            t60.D(h66Var);
                            z2 = true;
                        }
                        return Boolean.valueOf(z2);
                }
            }
        }));
        um5Var.a(gm5.n, new q2(null, new p73(this, (byte) 21)));
        sm5.a(um5Var, r0);
    }

    @Override // com.aibrowser.runtime.kq3
    public final boolean T0() {
        return false;
    }

    @Override // com.aibrowser.runtime.z53
    public final bm3 e(cm3 cm3Var, vl3 vl3Var, long j) {
        Trace.beginSection("TextAnnotatedStringNode:measure");
        try {
            is3 is3VarG1 = g1(cm3Var);
            boolean zC = is3VarG1.c(j, cm3Var.getLayoutDirection());
            pb6 pb6Var = is3VarG1.n;
            if (pb6Var == null) {
                throw new IllegalStateException("Internal Error: MultiParagraphLayoutCache could not provide TextLayoutResult during the draw phase. Please report this bug on the official Issue Tracker with the following diagnostic information: " + is3VarG1);
            }
            long j2 = pb6Var.c;
            pb6Var.b.a.a();
            if (zC) {
                t60.O(this, 2).g1();
                k82 k82Var = this.B;
                if (k82Var != null) {
                    k82Var.A(pb6Var);
                }
                bl5 bl5Var = this.G;
                if (bl5Var != null) {
                    bl5Var.d(pb6Var);
                }
                Map linkedHashMap = this.H;
                if (linkedHashMap == null) {
                    linkedHashMap = new LinkedHashMap(2);
                }
                linkedHashMap.put(fb.a, Integer.valueOf(Math.round(pb6Var.d)));
                linkedHashMap.put(fb.b, Integer.valueOf(Math.round(pb6Var.e)));
                this.H = linkedHashMap;
            }
            int i = (int) (j2 >> 32);
            int i2 = (int) (j2 & 4294967295L);
            um4 um4VarF = vl3Var.F(rl3.G(i, i, i2, i2));
            Map map = this.H;
            map.getClass();
            bm3 bm3VarZ = cm3Var.Z(i, i2, map, new l0(um4VarF, (byte) 6));
            Trace.endSection();
            return bm3VarZ;
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public final void e1(boolean z, boolean z2, boolean z3, boolean z4) {
        if (z2 || z3 || z4) {
            f1().g(this.y, this.z, this.A, this.C, this.D, this.E, this.F, null);
        }
        if (this.x) {
            if (z2 || (z && this.J != null)) {
                hw2.q(this);
            }
            if (z2 || z3 || z4) {
                ip2.y(this);
                t60.D(this);
            }
            if (z) {
                t60.D(this);
            }
        }
    }

    public final is3 f1() {
        is3 is3Var = this.I;
        if (is3Var != null) {
            return is3Var;
        }
        is3 is3Var2 = new is3(this.y, this.z, this.A, this.C, this.D, this.E, this.F, null);
        this.I = is3Var2;
        return is3Var2;
    }

    public final is3 g1(wc1 wc1Var) {
        is3 is3Var;
        g66 g66Var = this.K;
        if (g66Var != null && g66Var.c && (is3Var = g66Var.d) != null) {
            is3Var.d(wc1Var);
            return is3Var;
        }
        is3 is3VarF1 = f1();
        is3VarF1.d(wc1Var);
        return is3VarF1;
    }

    public final boolean h1(k82 k82Var, bl5 bl5Var) {
        boolean z;
        if (this.B != k82Var) {
            this.B = k82Var;
            z = true;
        } else {
            z = false;
        }
        if (qp2.o(this.G, bl5Var)) {
            return z;
        }
        this.G = bl5Var;
        return true;
    }

    public final boolean i1(jc6 jc6Var, int i, int i2, boolean z, g42 g42Var, int i3) {
        boolean z2 = !this.z.c(jc6Var);
        this.z = jc6Var;
        if (this.F != i) {
            this.F = i;
            z2 = true;
        }
        if (this.E != i2) {
            this.E = i2;
            z2 = true;
        }
        if (this.D != z) {
            this.D = z;
            z2 = true;
        }
        if (!qp2.o(this.A, g42Var)) {
            this.A = g42Var;
            z2 = true;
        }
        if (this.C == i3) {
            return z2;
        }
        this.C = i3;
        return true;
    }

    public final boolean j1(an anVar) {
        boolean zO = qp2.o(this.y.l, anVar.l);
        boolean z = (zO && qp2.o(this.y.k, anVar.k)) ? false : true;
        if (z) {
            this.y = anVar;
        }
        if (!zO) {
            this.K = null;
        }
        return z;
    }

    /* JADX WARN: Failed to calculate best type for var: r6v10 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r6v10 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r6v10 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r6v10 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r6v11 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r6v11 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r8v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r8v1 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r6v10 ??, new type: long
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 5 more
        */
    @Override // com.aibrowser.runtime.ym1
    public final void n0(com.aibrowser.runtime.k63 r27) {
        /*
            Method dump skipped, instruction units count: 477
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.h66.n0(com.aibrowser.runtime.k63):void");
    }

    @Override // com.aibrowser.runtime.z53
    public final int p(gj3 gj3Var, vl3 vl3Var, int i) {
        return g1(gj3Var).a(i, gj3Var.getLayoutDirection());
    }
}
