package com.aibrowser.runtime;

import com.google.ai.edge.litertlm.R;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class zp3 implements o82 {
    public final /* synthetic */ byte k = 0;
    public final /* synthetic */ xq5 l;
    public final /* synthetic */ z72 m;
    public final /* synthetic */ d31 n;
    public final /* synthetic */ boolean o;
    public final /* synthetic */ o82 p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;

    public zp3(o82 o82Var, al alVar, xq5 xq5Var, o82 o82Var2, mv0 mv0Var, z72 z72Var, d31 d31Var, boolean z) {
        this.p = o82Var;
        this.r = alVar;
        this.l = xq5Var;
        this.q = o82Var2;
        this.s = mv0Var;
        this.m = z72Var;
        this.n = d31Var;
        this.o = z;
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
    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        xx0 xx0Var = i63.c0;
        o82 o82Var = this.p;
        wz7 wz7Var = dx0.a;
        Object obj3 = this.s;
        Object obj4 = this.r;
        Object obj5 = this.q;
        switch (b) {
            case 0:
                z92 z92Var = (z92) obj;
                int iIntValue = ((Number) obj2).intValue();
                al alVar = (al) obj4;
                if (!z92Var.N(iIntValue & 1, (iIntValue & 3) != 2)) {
                    z92Var.Q();
                } else {
                    lq3 lq3VarM0 = ds3.m0(qt5.a, (jv6) o82Var.invoke(z92Var, 0));
                    boolean zH = z92Var.h(alVar);
                    Object objK = z92Var.K();
                    if (zH || objK == wz7Var) {
                        objK = new rm1(alVar, (byte) 11);
                        z92Var.g0(objK);
                    }
                    lq3 lq3VarE = y75.E(lq3VarM0, (k82) objK);
                    xq5 xq5Var = this.l;
                    lq3 lq3VarE2 = y75.E(lq3VarE, new r60(xq5Var, (byte) 1));
                    o82 o82Var2 = (o82) obj5;
                    mv0 mv0Var = (mv0) obj3;
                    gt0 gt0VarA = et0.a(ds3.c, lr0.x, z92Var, 0);
                    int iB = y75.B(z92Var);
                    zl4 zl4VarL = z92Var.l();
                    lq3 lq3VarD0 = he.d0(z92Var, lq3VarE2);
                    xw0.c.getClass();
                    z92Var.Z();
                    if (z92Var.S) {
                        z92Var.k(xx0Var);
                    } else {
                        z92Var.j0();
                    }
                    qu2.M(wz7.p, z92Var, gt0VarA);
                    qu2.M(wz7.o, z92Var, zl4VarL);
                    tv0 tv0Var = wz7.q;
                    if (z92Var.S || !qp2.o(z92Var.K(), Integer.valueOf(iB))) {
                        ps4.s(iB, z92Var, iB, tv0Var);
                    }
                    qu2.M(wz7.n, z92Var, lq3VarD0);
                    if (o82Var2 != null) {
                        z92Var.W(1352934765);
                        uq5.a(ds3.e0(2000500644, new zp3(xq5Var, this.m, this.n, this.o, ip2.s(R.string.m3c_bottom_sheet_dismiss_description, z92Var), ip2.s(R.string.m3c_bottom_sheet_expand_description, z92Var), ip2.s(R.string.m3c_bottom_sheet_collapse_description, z92Var), o82Var2), z92Var), z92Var, 54);
                        z92Var.p(false);
                    } else {
                        z92Var.W(1356009965);
                        z92Var.p(false);
                    }
                    mv0Var.f(ht0.a, z92Var, 6);
                    z92Var.p(true);
                }
                break;
            default:
                z92 z92Var2 = (z92) obj;
                int iIntValue2 = ((Number) obj2).intValue();
                if (!z92Var2.N(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    z92Var2.Q();
                } else {
                    xq5 xq5Var2 = this.l;
                    boolean zF = z92Var2.f(xq5Var2);
                    z72 z72Var = this.m;
                    boolean zF2 = zF | z92Var2.f(z72Var);
                    d31 d31Var = this.n;
                    boolean zH2 = zF2 | z92Var2.h(d31Var);
                    Object objK2 = z92Var2.K();
                    if (zH2 || objK2 == wz7Var) {
                        objK2 = new tp3(xq5Var2, z72Var, d31Var);
                        z92Var2.g0(objK2);
                    }
                    cx0 cx0Var = new cx0(new xq0((z72) objK2, (byte) 0));
                    boolean zG = z92Var2.g(this.o) | z92Var2.f(xq5Var2) | z92Var2.f((String) obj5) | z92Var2.f(z72Var) | z92Var2.f((String) obj4) | z92Var2.h(d31Var) | z92Var2.f((String) obj3);
                    String str = (String) obj5;
                    String str2 = (String) obj4;
                    String str3 = (String) obj3;
                    Object objK3 = z92Var2.K();
                    if (zG || objK3 == wz7Var) {
                        ht htVar = new ht(this.o, xq5Var2, str, str2, str3, this.m, this.n);
                        z92Var2.g0(htVar);
                        objK3 = htVar;
                    }
                    lq3 lq3VarA = jm5.a(cx0Var, true, (k82) objK3);
                    am3 am3VarC = g70.c(lr0.l, false);
                    int iB2 = y75.B(z92Var2);
                    zl4 zl4VarL2 = z92Var2.l();
                    lq3 lq3VarD1 = he.d0(z92Var2, lq3VarA);
                    xw0.c.getClass();
                    z92Var2.Z();
                    if (z92Var2.S) {
                        z92Var2.k(xx0Var);
                    } else {
                        z92Var2.j0();
                    }
                    qu2.M(wz7.p, z92Var2, am3VarC);
                    qu2.M(wz7.o, z92Var2, zl4VarL2);
                    tv0 tv0Var2 = wz7.q;
                    if (z92Var2.S || !qp2.o(z92Var2.K(), Integer.valueOf(iB2))) {
                        ps4.s(iB2, z92Var2, iB2, tv0Var2);
                    }
                    qu2.M(wz7.n, z92Var2, lq3VarD1);
                    o82Var.invoke(z92Var2, 0);
                    z92Var2.p(true);
                }
                break;
        }
        return nm6Var;
    }

    public zp3(xq5 xq5Var, z72 z72Var, d31 d31Var, boolean z, String str, String str2, String str3, o82 o82Var) {
        this.l = xq5Var;
        this.m = z72Var;
        this.n = d31Var;
        this.o = z;
        this.q = str;
        this.r = str2;
        this.s = str3;
        this.p = o82Var;
    }
}
