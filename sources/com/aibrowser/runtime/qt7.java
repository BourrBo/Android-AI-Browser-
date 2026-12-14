package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class qt7 {
    public static final vs0 a = vs0.m;
    public static final al6 b = al6.o;
    public static final vs0 c = vs0.n;
    public static final float d = 6.0f;
    public static final dq5 e = dq5.m;
    public static final vs0 f;
    public static final vs0 g;
    public static final al6 h;
    public static final float i;
    public static final float j;

    static {
        vs0 vs0Var = vs0.l;
        f = vs0Var;
        g = vs0Var;
        h = al6.l;
        i = 48.0f;
        j = 68.0f;
    }

    public static final void a(lq3 lq3Var, mv0 mv0Var, z92 z92Var, int i2, int i3) {
        int i4;
        z92Var.X(1949207773);
        int i5 = i3 & 1;
        if (i5 != 0) {
            i4 = i2 | 6;
        } else {
            i4 = (z92Var.f(lq3Var) ? 4 : 2) | i2;
        }
        if (z92Var.N(i4 & 1, (i4 & 19) != 18)) {
            if (i5 != 0) {
                lq3Var = iq3.k;
            }
            Object[] objArr = new Object[0];
            gm2 gm2Var = em5.d;
            Object objK = z92Var.K();
            if (objK == dx0.a) {
                objK = new nq4((byte) 20);
                z92Var.g0(objK);
            }
            b(lq3Var, (em5) ip2.D(objArr, gm2Var, (z72) objK, z92Var, 384), mv0Var, z92Var, (i4 & 14) | 3072);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new q80(lq3Var, mv0Var, i2, i3);
        }
    }

    public static final void b(lq3 lq3Var, final em5 em5Var, mv0 mv0Var, z92 z92Var, int i2) {
        int i3;
        z92Var.X(-1922770793);
        if ((i2 & 6) == 0) {
            i3 = (z92Var.f(lq3Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= z92Var.h(em5Var) ? 32 : 16;
        }
        int i4 = i3 | 384;
        if ((i2 & 3072) == 0) {
            i4 |= z92Var.h(mv0Var) ? 2048 : 1024;
        }
        final byte b2 = 0;
        final byte b3 = 1;
        if (z92Var.N(i4 & 1, (i4 & 1171) != 1170)) {
            Object[] objArr = new Object[0];
            Object objK = z92Var.K();
            Object obj = dx0.a;
            if (objK == obj) {
                objK = new nq4((byte) 19);
                z92Var.g0(objK);
            }
            cm5 cm5Var = (cm5) ip2.D(objArr, cm5.l, (z72) objK, z92Var, 384);
            Object objK2 = z92Var.K();
            if (objK2 == obj) {
                objK2 = new rl5(cm5Var);
                z92Var.g0(objK2);
            }
            final rl5 rl5Var = (rl5) objK2;
            z92Var.W(714821931);
            z92Var.p(false);
            Object obj2 = (fr0) z92Var.j(ay0.f);
            Object objK3 = z92Var.K();
            if (objK3 == obj) {
                objK3 = rl3.A(z92Var);
                z92Var.g0(objK3);
            }
            d31 d31Var = (d31) objK3;
            rl5Var.o = (wd2) z92Var.j(ay0.l);
            boolean zF = z92Var.f(d31Var) | z92Var.f(obj2);
            Object objK4 = z92Var.K();
            if (zF || objK4 == obj) {
                objK4 = new ai5(d31Var, obj2, (byte) 4);
                z92Var.g0(objK4);
            }
            rl5Var.p = (k82) objK4;
            rl5Var.p(em5Var.a());
            boolean zH = z92Var.h(em5Var) | z92Var.h(rl5Var);
            Object objK5 = z92Var.K();
            if (zH || objK5 == obj) {
                objK5 = new k82() { // from class: com.aibrowser.runtime.vk5
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r0v3, types: [com.aibrowser.runtime.lq1] */
                    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.ArrayList] */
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
                    @Override // com.aibrowser.runtime.k82
                    public final Object A(Object obj3) {
                        Object arrayList;
                        int iNextIndex;
                        byte b4 = b2;
                        rl5 rl5Var2 = rl5Var;
                        em5 em5Var2 = em5Var;
                        switch (b4) {
                            case 0:
                                em5Var2.a.setValue((qk5) obj3);
                                cm5 cm5Var2 = rl5Var2.k;
                                if (rl5Var2.j() == null || cm5Var2.a().e == 0) {
                                    arrayList = lq1.k;
                                } else {
                                    arrayList = new ArrayList();
                                    ArrayList arrayListF = cm5Var2.f(rl5Var2.n());
                                    ListIterator listIterator = arrayListF.listIterator(arrayListF.size());
                                    while (true) {
                                        if (listIterator.hasPrevious()) {
                                            qk5 qk5Var = (qk5) cm5Var2.a().e(((qs3) listIterator.previous()).a);
                                            if (qk5Var != null && qk5Var.a.b != qk5Var.b.b) {
                                                iNextIndex = listIterator.nextIndex();
                                            }
                                        } else {
                                            iNextIndex = -1;
                                        }
                                    }
                                    if (iNextIndex != -1) {
                                        int size = arrayListF.size();
                                        for (int i5 = 0; i5 < size; i5++) {
                                            qs3 qs3Var = (qs3) arrayListF.get(i5);
                                            qk5 qk5Var2 = (qk5) cm5Var2.a().e(qs3Var.a);
                                            if (qk5Var2 != null) {
                                                an anVarE = qs3Var.e();
                                                long jD = fo2.d(qk5Var2.a.b, qk5Var2.b.b);
                                                arrayList.add(anVarE.subSequence(zb6.g(jD), zb6.f(jD)));
                                            }
                                        }
                                    }
                                }
                                em5Var2.c.setValue(arrayList);
                                return nm6.a;
                            default:
                                rl5 rl5Var3 = em5Var2.b;
                                if (rl5Var3 != null && rl5Var3 != rl5Var2) {
                                    lw.r("A SelectionState can only be bound to one SelectionContainer. Please use rememberSelectionState() to create a unique state for each container.");
                                    return null;
                                }
                                if (rl5Var3 == null || rl5Var3 == rl5Var2) {
                                    em5Var2.b = rl5Var2;
                                    return new b10(em5Var2, rl5Var2, (byte) 4);
                                }
                                lw.r("A SelectionState can only be bound to one SelectionContainer. Please use rememberSelectionState() to create a unique state for each container.");
                                return null;
                        }
                    }
                };
                z92Var.g0(objK5);
            }
            rl5Var.n = new ai5((Object) rl5Var, (k82) objK5, (byte) 5);
            z92Var.W(715702021);
            rl5Var.E = ho4.b(ok5.l, null, z92Var, 54);
            z92Var.p(false);
            rl5Var.D = d31Var;
            rl5Var.l();
            m21 m21Var = new m21(rl5Var, new uk5(rl5Var, (byte) 2), b3);
            lq3 lq3VarS = iq3.k;
            nm6 nm6Var = nm6.a;
            lq3 lq3VarY0 = qp2.b0(z26.a(b91.L(qp2.L(qp2.a0(z26.a(lq3VarS, nm6Var, m21Var), new xk5(rl5Var, (byte) 4)), rl5Var.r), new xk5(rl5Var, (byte) 5)).y0(v32.k), 8675309, new lf(new xk5(rl5Var, (byte) 6), (byte) 1)), new m(rl5Var, (byte) 28)).y0(z26.a(lq3VarS, nm6Var, new tc0(rl5Var, (byte) 2)));
            if (rl5Var.i() != null && rl5Var.k()) {
                qk5 qk5VarJ = rl5Var.j();
                if (!(qk5VarJ == null ? true : qp2.o(qk5VarJ.a, qk5VarJ.b))) {
                    tm5 tm5Var = zj3.a;
                    lq3VarS = he.s(lq3VarS, new z50(rl5Var, (byte) 17));
                }
            }
            ip2.c(lq3Var.y0(qp2.n(lq3VarY0.y0(lq3VarS), new aq4(rl5Var, (byte) 9))), ds3.e0(464404577, new wk5(rl5Var, cm5Var, mv0Var), z92Var), z92Var, 48);
            boolean zH2 = z92Var.h(em5Var) | z92Var.h(rl5Var);
            Object objK6 = z92Var.K();
            if (zH2 || objK6 == obj) {
                objK6 = new k82() { // from class: com.aibrowser.runtime.vk5
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r0v3, types: [com.aibrowser.runtime.lq1] */
                    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.ArrayList] */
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
                    @Override // com.aibrowser.runtime.k82
                    public final Object A(Object obj3) {
                        Object arrayList;
                        int iNextIndex;
                        byte b4 = b3;
                        rl5 rl5Var2 = rl5Var;
                        em5 em5Var2 = em5Var;
                        switch (b4) {
                            case 0:
                                em5Var2.a.setValue((qk5) obj3);
                                cm5 cm5Var2 = rl5Var2.k;
                                if (rl5Var2.j() == null || cm5Var2.a().e == 0) {
                                    arrayList = lq1.k;
                                } else {
                                    arrayList = new ArrayList();
                                    ArrayList arrayListF = cm5Var2.f(rl5Var2.n());
                                    ListIterator listIterator = arrayListF.listIterator(arrayListF.size());
                                    while (true) {
                                        if (listIterator.hasPrevious()) {
                                            qk5 qk5Var = (qk5) cm5Var2.a().e(((qs3) listIterator.previous()).a);
                                            if (qk5Var != null && qk5Var.a.b != qk5Var.b.b) {
                                                iNextIndex = listIterator.nextIndex();
                                            }
                                        } else {
                                            iNextIndex = -1;
                                        }
                                    }
                                    if (iNextIndex != -1) {
                                        int size = arrayListF.size();
                                        for (int i5 = 0; i5 < size; i5++) {
                                            qs3 qs3Var = (qs3) arrayListF.get(i5);
                                            qk5 qk5Var2 = (qk5) cm5Var2.a().e(qs3Var.a);
                                            if (qk5Var2 != null) {
                                                an anVarE = qs3Var.e();
                                                long jD = fo2.d(qk5Var2.a.b, qk5Var2.b.b);
                                                arrayList.add(anVarE.subSequence(zb6.g(jD), zb6.f(jD)));
                                            }
                                        }
                                    }
                                }
                                em5Var2.c.setValue(arrayList);
                                return nm6.a;
                            default:
                                rl5 rl5Var3 = em5Var2.b;
                                if (rl5Var3 != null && rl5Var3 != rl5Var2) {
                                    lw.r("A SelectionState can only be bound to one SelectionContainer. Please use rememberSelectionState() to create a unique state for each container.");
                                    return null;
                                }
                                if (rl5Var3 == null || rl5Var3 == rl5Var2) {
                                    em5Var2.b = rl5Var2;
                                    return new b10(em5Var2, rl5Var2, (byte) 4);
                                }
                                lw.r("A SelectionState can only be bound to one SelectionContainer. Please use rememberSelectionState() to create a unique state for each container.");
                                return null;
                        }
                    }
                };
                z92Var.g0(objK6);
            }
            rl3.g(em5Var, rl5Var, (k82) objK6, z92Var);
            boolean zH3 = z92Var.h(rl5Var);
            Object objK7 = z92Var.K();
            if (zH3 || objK7 == obj) {
                objK7 = new xk5(rl5Var, (byte) 0);
                z92Var.g0(objK7);
            }
            rl3.f(rl5Var, (k82) objK7, z92Var);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new sa((byte) 13, i2, lq3Var, em5Var, mv0Var);
        }
    }
}
