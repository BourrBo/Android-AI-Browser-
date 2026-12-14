package com.aibrowser.runtime;

import android.os.Trace;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class nb3 implements bf5 {
    public static final gm2 y = hq2.D(new tv0(24), new t4(29));
    public final ua1 a;
    public boolean b;
    public fb3 c;
    public boolean d;
    public final wo0 e;
    public final hi4 f;
    public final gt3 g;
    public float h;
    public boolean i;
    public final db1 j;
    public final boolean k;
    public i63 l;
    public final lb3 m;
    public final p00 n;
    public final v93 o;
    public final q70 p;
    public final ka3 q;
    public final d45 r;
    public final ha3 s;
    public final ku3 t;
    public final hi4 u;
    public final hi4 v;
    public final ku3 w;
    public final gm2 x;

    public nb3(final int i, int i2) {
        ua1 ua1Var = new ua1();
        ua1Var.a = -1;
        ua1Var.d = -1;
        this.a = ua1Var;
        wo0 wo0Var = new wo0();
        wo0Var.b = new ei4(i);
        wo0Var.c = new ei4(i2);
        wo0Var.e = new ea3(i, 30, 100);
        this.e = wo0Var;
        this.f = new hi4(pb3.a, lr0.H);
        this.g = new gt3();
        this.j = new db1(new b6(this, (byte) 14));
        this.k = true;
        this.m = new lb3(this);
        this.n = new p00();
        this.o = new v93();
        this.p = new q70((byte) 1);
        this.q = new ka3(new k82(this) { // from class: com.aibrowser.runtime.jb3
            @Override // com.aibrowser.runtime.k82
            public final Object A(Object obj) {
                ia3 ia3Var = (ia3) obj;
                jv5 jv5VarS = qu2.s();
                qu2.G(jv5VarS, qu2.z(jv5VarS), jv5VarS != null ? jv5VarS.e() : null);
                int iA = ia3Var.a() == -1 ? 2 : ia3Var.a();
                for (int i3 = 0; i3 < iA; i3++) {
                    ia3Var.b(i + i3);
                }
                return nm6.a;
            }
        });
        this.r = new d45((Object) this, (byte) 21);
        this.s = new ha3();
        this.t = ao2.n();
        Boolean bool = Boolean.FALSE;
        this.u = ip2.A(bool);
        this.v = ip2.A(bool);
        this.w = ao2.n();
        this.x = new gm2((byte) 10);
    }

    public static Object l(nb3 nb3Var, int i, x26 x26Var) {
        nb3Var.getClass();
        Object objE = nb3Var.e(qu3.k, new c83(nb3Var, i, null, (byte) 1), x26Var);
        return objE == e31.k ? objE : nm6.a;
    }

    @Override // com.aibrowser.runtime.bf5
    public final boolean a() {
        return this.j.a();
    }

    @Override // com.aibrowser.runtime.bf5
    public final boolean b() {
        return ((Boolean) this.v.getValue()).booleanValue();
    }

    @Override // com.aibrowser.runtime.bf5
    public final boolean c() {
        return ((Boolean) this.u.getValue()).booleanValue();
    }

    @Override // com.aibrowser.runtime.bf5
    public final float d(float f) {
        return this.j.d(f);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0067, code lost:
    
        if (r6.j.e(r7, r8, r0) == r5) goto L23;
     */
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
    @Override // com.aibrowser.runtime.bf5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object e(com.aibrowser.runtime.qu3 r7, com.aibrowser.runtime.o82 r8, com.aibrowser.runtime.h11 r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof com.aibrowser.runtime.mb3
            if (r0 == 0) goto L13
            r0 = r9
            com.aibrowser.runtime.mb3 r0 = (com.aibrowser.runtime.mb3) r0
            int r1 = r0.o
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.o = r1
            goto L18
        L13:
            com.aibrowser.runtime.mb3 r0 = new com.aibrowser.runtime.mb3
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r0.m
            int r1 = r0.o
            r2 = 0
            r3 = 2
            r4 = 1
            com.aibrowser.runtime.e31 r5 = com.aibrowser.runtime.e31.k
            if (r1 == 0) goto L3c
            if (r1 == r4) goto L31
            if (r1 != r3) goto L2b
            com.aibrowser.runtime.et2.M(r9)
            goto L6a
        L2b:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            com.aibrowser.runtime.lw.r(r6)
            return r2
        L31:
            com.aibrowser.runtime.x26 r7 = r0.l
            r8 = r7
            com.aibrowser.runtime.o82 r8 = (com.aibrowser.runtime.o82) r8
            com.aibrowser.runtime.qu3 r7 = r0.k
            com.aibrowser.runtime.et2.M(r9)
            goto L5b
        L3c:
            com.aibrowser.runtime.et2.M(r9)
            com.aibrowser.runtime.hi4 r9 = r6.f
            java.lang.Object r9 = r9.getValue()
            com.aibrowser.runtime.fb3 r1 = com.aibrowser.runtime.pb3.a
            if (r9 != r1) goto L5b
            r0.k = r7
            r9 = r8
            com.aibrowser.runtime.x26 r9 = (com.aibrowser.runtime.x26) r9
            r0.l = r9
            r0.o = r4
            com.aibrowser.runtime.p00 r9 = r6.n
            java.lang.Object r9 = r9.f(r0)
            if (r9 != r5) goto L5b
            goto L69
        L5b:
            r0.k = r2
            r0.l = r2
            r0.o = r3
            com.aibrowser.runtime.db1 r6 = r6.j
            java.lang.Object r6 = r6.e(r7, r8, r0)
            if (r6 != r5) goto L6a
        L69:
            return r5
        L6a:
            com.aibrowser.runtime.nm6 r6 = com.aibrowser.runtime.nm6.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.nb3.e(com.aibrowser.runtime.qu3, com.aibrowser.runtime.o82, com.aibrowser.runtime.h11):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v2, types: [com.aibrowser.runtime.nm6, java.lang.Object] */
    public final Object f(int i, h11 h11Var) {
        kb3 kb3Var;
        if (h11Var instanceof kb3) {
            kb3Var = (kb3) h11Var;
            int i2 = kb3Var.m;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                kb3Var.m = i2 - Integer.MIN_VALUE;
            } else {
                kb3Var = new kb3(this, h11Var);
            }
        } else {
            kb3Var = new kb3(this, h11Var);
        }
        Object obj = kb3Var.k;
        int i3 = kb3Var.m;
        g11 g11Var = null;
        byte b = 1;
        try {
            if (i3 == 0) {
                et2.M(obj);
                this.i = true;
                q7 q7Var = new q7(this, i, g11Var, b);
                kb3Var.m = 1;
                Object objE = e(qu3.k, q7Var, kb3Var);
                e31 e31Var = e31.k;
                if (objE == e31Var) {
                    return e31Var;
                }
            } else {
                if (i3 != 1) {
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                et2.M(obj);
            }
            this.i = false;
            this = nm6.a;
            return this;
        } catch (Throwable th) {
            this.i = false;
            throw th;
        }
    }

    public final void g(fb3 fb3Var, boolean z, boolean z2) {
        List list = fb3Var.l;
        int i = fb3Var.o;
        int i2 = fb3Var.b;
        gb3 gb3Var = fb3Var.a;
        this.q.e = list.size();
        gm2 gm2Var = this.x;
        wo0 wo0Var = this.e;
        if (!z && this.b) {
            this.c = fb3Var;
            jv5 jv5VarS = qu2.s();
            k82 k82VarE = jv5VarS != null ? jv5VarS.e() : null;
            jv5 jv5VarZ = qu2.z(jv5VarS);
            try {
                if (!(((Number) ((om) gm2Var.l).l.getValue()).floatValue() == 0.0f) && gb3Var != null && gb3Var.a == ((ei4) wo0Var.b).g() && i2 == ((ei4) wo0Var.c).g()) {
                    gm2Var.M();
                }
                return;
            } finally {
                qu2.G(jv5VarS, jv5VarZ, k82VarE);
            }
        }
        if (z) {
            this.b = true;
        }
        this.v.setValue(Boolean.valueOf(((gb3Var != null ? gb3Var.a : 0) == 0 && i2 == 0) ? false : true));
        this.u.setValue(Boolean.valueOf(fb3Var.c));
        this.h -= fb3Var.d;
        this.f.setValue(fb3Var);
        if (z2) {
            wo0Var.getClass();
            if (i2 < 0.0f) {
                ul2.c("scrollOffset should be non-negative");
            }
            ((ei4) wo0Var.c).h(i2);
        } else {
            gb3 gb3Var2 = (gb3) is0.F0(list);
            gb3 gb3Var3 = (gb3) is0.O0(list);
            Trace.setCounter("firstVisibleItem:index", gb3Var2 != null ? gb3Var2.a : -1L);
            Trace.setCounter("lastVisibleItem:index", gb3Var3 != null ? gb3Var3.a : -1L);
            wo0Var.getClass();
            wo0Var.d = gb3Var != null ? gb3Var.i : null;
            if (wo0Var.a || i > 0) {
                wo0Var.a = true;
                if (i2 < r6) {
                    ul2.c("scrollOffset should be non-negative");
                }
                wo0Var.d(gb3Var != null ? gb3Var.a : 0, i2);
            }
            if (this.k) {
                ua1 ua1Var = this.a;
                int i3 = ua1Var.a;
                boolean z3 = ua1Var.c;
                if (i3 != -1 && !list.isEmpty() && i3 != ua1.a(fb3Var, z3)) {
                    ua1Var.a = -1;
                    ja3 ja3Var = ua1Var.b;
                    if (ja3Var != null) {
                        ja3Var.cancel();
                    }
                    ua1Var.b = null;
                }
                int i4 = ua1Var.d;
                if (i4 != -1 && ua1Var.e != r6 && i4 != i && !list.isEmpty()) {
                    int iA = ua1.a(fb3Var, ua1Var.e < 0);
                    if (iA >= 0 && iA < i) {
                        ua1Var.a = iA;
                        ua1Var.b = d45.t(this.r, iA);
                    }
                }
                ua1Var.d = i;
            }
        }
        if (z) {
            gm2Var.O(fb3Var.f, fb3Var.i, fb3Var.h);
        }
    }

    public final int h() {
        return ((ei4) this.e.b).g();
    }

    public final int i() {
        return ((ei4) this.e.c).g();
    }

    public final fb3 j() {
        return (fb3) this.f.getValue();
    }

    public final void k(float f, fb3 fb3Var) {
        ja3 ja3Var;
        ja3 ja3Var2;
        if (this.k) {
            boolean zIsEmpty = fb3Var.l.isEmpty();
            ua1 ua1Var = this.a;
            if (!zIsEmpty) {
                boolean z = f < 0.0f;
                int iA = ua1.a(fb3Var, z);
                if (iA >= 0 && iA < fb3Var.o) {
                    if (iA != ua1Var.a) {
                        if (ua1Var.c != z) {
                            ua1Var.a = -1;
                            ja3 ja3Var3 = ua1Var.b;
                            if (ja3Var3 != null) {
                                ja3Var3.cancel();
                            }
                            ua1Var.b = null;
                        }
                        ua1Var.c = z;
                        ua1Var.a = iA;
                        ua1Var.b = d45.t(this.r, iA);
                    }
                    List list = fb3Var.l;
                    if (z) {
                        gb3 gb3Var = (gb3) is0.N0(list);
                        if (((gb3Var.l + gb3Var.m) + fb3Var.r) - fb3Var.n < (-f) && (ja3Var2 = ua1Var.b) != null) {
                            ja3Var2.a();
                        }
                    } else if (fb3Var.m - ((gb3) is0.D0(list)).l < f && (ja3Var = ua1Var.b) != null) {
                        ja3Var.a();
                    }
                }
            }
            ua1Var.e = f;
        }
    }

    public final void m(int i) {
        wo0 wo0Var = this.e;
        if (((ei4) wo0Var.b).g() != i || ((ei4) wo0Var.c).g() != 0) {
            v93 v93Var = this.o;
            v93Var.d();
            v93Var.b = null;
        }
        wo0Var.d(i, 0);
        wo0Var.d = null;
        i63 i63Var = this.l;
        if (i63Var != null) {
            i63Var.k();
        }
    }
}
