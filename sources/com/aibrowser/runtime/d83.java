package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class d83 implements bf5 {
    public static final gm2 w = hq2.D(new xv0((byte) 22), new hn2((byte) 7));
    public final ra1 a = new ra1();
    public boolean b;
    public u73 c;
    public final ti d;
    public final hi4 e;
    public final gt3 f;
    public float g;
    public final db1 h;
    public final boolean i;
    public i63 j;
    public final a83 k;
    public final p00 l;
    public final v93 m;
    public final q70 n;
    public final ka3 o;
    public final fr2 p;
    public final ha3 q;
    public final ku3 r;
    public final ku3 s;
    public final hi4 t;
    public final hi4 u;
    public final gm2 v;

    public d83(int i, int i2) {
        ti tiVar = new ti();
        tiVar.b = new ei4(i);
        tiVar.c = new ei4(i2);
        tiVar.e = new ea3(i, 90, 200);
        this.d = tiVar;
        this.e = new hi4(f83.a, lr0.H);
        this.f = new gt3();
        this.h = new db1(new rm1(this, (byte) 7));
        this.i = true;
        this.k = new a83(this);
        this.l = new p00();
        this.m = new v93();
        this.n = new q70((byte) 1);
        this.o = new ka3(new i32(this, i, (byte) 1));
        this.p = new fr2((Object) this, (byte) 6);
        this.q = new ha3();
        this.r = ao2.n();
        this.s = ao2.n();
        Boolean bool = Boolean.FALSE;
        this.t = ip2.A(bool);
        this.u = ip2.A(bool);
        this.v = new gm2((byte) 10);
    }

    @Override // com.aibrowser.runtime.bf5
    public final boolean a() {
        return this.h.a();
    }

    @Override // com.aibrowser.runtime.bf5
    public final boolean b() {
        return ((Boolean) this.u.getValue()).booleanValue();
    }

    @Override // com.aibrowser.runtime.bf5
    public final boolean c() {
        return ((Boolean) this.t.getValue()).booleanValue();
    }

    @Override // com.aibrowser.runtime.bf5
    public final float d(float f) {
        return this.h.d(f);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0067, code lost:
    
        if (r6.h.e(r7, r8, r0) == r5) goto L23;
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
            boolean r0 = r9 instanceof com.aibrowser.runtime.b83
            if (r0 == 0) goto L13
            r0 = r9
            com.aibrowser.runtime.b83 r0 = (com.aibrowser.runtime.b83) r0
            int r1 = r0.o
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.o = r1
            goto L18
        L13:
            com.aibrowser.runtime.b83 r0 = new com.aibrowser.runtime.b83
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
            com.aibrowser.runtime.hi4 r9 = r6.e
            java.lang.Object r9 = r9.getValue()
            com.aibrowser.runtime.u73 r1 = com.aibrowser.runtime.f83.a
            if (r9 != r1) goto L5b
            r0.k = r7
            r9 = r8
            com.aibrowser.runtime.x26 r9 = (com.aibrowser.runtime.x26) r9
            r0.l = r9
            r0.o = r4
            com.aibrowser.runtime.p00 r9 = r6.l
            java.lang.Object r9 = r9.f(r0)
            if (r9 != r5) goto L5b
            goto L69
        L5b:
            r0.k = r2
            r0.l = r2
            r0.o = r3
            com.aibrowser.runtime.db1 r6 = r6.h
            java.lang.Object r6 = r6.e(r7, r8, r0)
            if (r6 != r5) goto L6a
        L69:
            return r5
        L6a:
            com.aibrowser.runtime.nm6 r6 = com.aibrowser.runtime.nm6.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.d83.e(com.aibrowser.runtime.qu3, com.aibrowser.runtime.o82, com.aibrowser.runtime.h11):java.lang.Object");
    }

    public final void f(u73 u73Var, boolean z, boolean z2) {
        v73 v73Var;
        v73 v73Var2;
        v73 v73Var3;
        List list = u73Var.n;
        int i = u73Var.q;
        w73 w73Var = u73Var.a;
        int i2 = u73Var.b;
        this.o.e = list.size();
        Object obj = null;
        obj = null;
        ti tiVar = this.d;
        gm2 gm2Var = this.v;
        if (!z && this.b) {
            this.c = u73Var;
            jv5 jv5VarS = qu2.s();
            k82 k82VarE = jv5VarS != null ? jv5VarS.e() : null;
            jv5 jv5VarZ = qu2.z(jv5VarS);
            try {
                if (!(((Number) ((om) gm2Var.l).l.getValue()).floatValue() == 0.0f) && i2 == ((ei4) tiVar.c).g() && w73Var != null && (v73Var3 = (v73) ix.K0(w73Var.b)) != null && v73Var3.a == ((ei4) tiVar.b).g()) {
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
        this.g -= u73Var.d;
        this.e.setValue(u73Var);
        this.u.setValue(Boolean.valueOf(((w73Var != null ? w73Var.a : 0) == 0 && i2 == 0) ? false : true));
        this.t.setValue(Boolean.valueOf(u73Var.c));
        if (z2) {
            tiVar.getClass();
            if (i2 < 0.0f) {
                ul2.c("scrollOffset should be non-negative");
            }
            ((ei4) tiVar.c).h(i2);
        } else {
            tiVar.getClass();
            if (w73Var != null && (v73Var2 = (v73) ix.K0(w73Var.b)) != null) {
                obj = v73Var2.b;
            }
            tiVar.d = obj;
            if (tiVar.a || i > 0) {
                tiVar.a = true;
                if (i2 < 0.0f) {
                    ul2.c("scrollOffset should be non-negative (" + i2 + ")");
                }
                tiVar.h((w73Var == null || (v73Var = (v73) ix.K0(w73Var.b)) == null) ? 0 : v73Var.a, i2);
            }
            if (this.i) {
                ra1 ra1Var = this.a;
                nu3 nu3Var = ra1Var.b;
                int i3 = ra1Var.a;
                boolean z3 = ra1Var.c;
                if (i3 != -1 && !list.isEmpty() && i3 != ra1.a(u73Var, z3)) {
                    ra1Var.a = -1;
                    Object[] objArr = nu3Var.k;
                    int i4 = nu3Var.m;
                    for (int i5 = 0; i5 < i4; i5++) {
                        ((ja3) objArr[i5]).cancel();
                    }
                    nu3Var.g();
                }
                int i6 = ra1Var.d;
                if (i6 != -1 && ra1Var.e != 0.0f && i6 != i && !list.isEmpty()) {
                    int iA = ra1.a(u73Var, ra1Var.e < 0.0f);
                    int i7 = ra1Var.e < 0.0f ? ((v73) is0.N0(list)).a + 1 : ((v73) is0.D0(list)).a - 1;
                    if (i7 >= 0 && i7 < i && iA != ra1Var.a && iA >= 0) {
                        ra1Var.a = iA;
                        nu3Var.g();
                        nu3Var.d(nu3Var.m, this.p.D(iA));
                    }
                }
                ra1Var.d = i;
            }
        }
        if (z) {
            gm2Var.O(u73Var.f, u73Var.i, u73Var.h);
        }
    }

    public final u73 g() {
        return (u73) this.e.getValue();
    }

    public final void h(float f, u73 u73Var) {
        if (this.i) {
            ra1 ra1Var = this.a;
            nu3 nu3Var = ra1Var.b;
            List list = u73Var.n;
            List list2 = u73Var.n;
            c74 c74Var = u73Var.r;
            if (!list.isEmpty()) {
                int i = 0;
                boolean z = f < 0.0f;
                int iA = ra1.a(u73Var, z);
                int i2 = z ? ((v73) is0.N0(list2)).a + 1 : ((v73) is0.D0(list2)).a - 1;
                if (i2 >= 0 && i2 < u73Var.q) {
                    if (iA != ra1Var.a && iA >= 0) {
                        if (ra1Var.c != z) {
                            Object[] objArr = nu3Var.k;
                            int i3 = nu3Var.m;
                            for (int i4 = 0; i4 < i3; i4++) {
                                ((ja3) objArr[i4]).cancel();
                            }
                        }
                        ra1Var.c = z;
                        ra1Var.a = iA;
                        nu3Var.g();
                        nu3Var.d(nu3Var.m, this.p.D(iA));
                    }
                    if (z) {
                        v73 v73Var = (v73) is0.N0(list2);
                        if (((ip8.a(v73Var, c74Var) + ((int) (c74Var == c74.k ? v73Var.q & 4294967295L : v73Var.q >> 32))) + u73Var.t) - u73Var.p < (-f)) {
                            Object[] objArr2 = nu3Var.k;
                            int i5 = nu3Var.m;
                            while (i < i5) {
                                ((ja3) objArr2[i]).a();
                                i++;
                            }
                        }
                    } else if (u73Var.o - ip8.a((v73) is0.D0(list2), c74Var) < f) {
                        Object[] objArr3 = nu3Var.k;
                        int i6 = nu3Var.m;
                        while (i < i6) {
                            ((ja3) objArr3[i]).a();
                            i++;
                        }
                    }
                }
            }
            ra1Var.e = f;
        }
    }
}
