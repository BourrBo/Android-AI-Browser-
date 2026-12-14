package com.aibrowser.runtime;

import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class z83 implements z72 {
    public final /* synthetic */ byte k;
    public final c93 l;

    public /* synthetic */ z83(c93 c93Var, byte b) {
        this.k = b;
        this.l = c93Var;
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
    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        byte b = this.k;
        c93 c93Var = this.l;
        switch (b) {
            case 0:
                hf1 hf1Var = hf1.m;
                um3.a.getClass();
                k82 k82Var = hb3.m;
                hf1Var.getClass();
                List list = hf1Var.a;
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                boolean zA = hf1Var.a(hf1.l);
                ez3 ez3Var = ez3.n;
                if (zA) {
                    for (cv3 cv3Var : c93Var.h(hf1Var, k82Var)) {
                        k82Var.A(cv3Var);
                        pq0 pq0VarB = c93Var.b(cv3Var, ez3Var);
                        if (pq0VarB != null) {
                            linkedHashSet.add(pq0VarB);
                        }
                    }
                }
                if (hf1Var.a(hf1.i) && !list.contains(df1.a)) {
                    for (cv3 cv3Var2 : c93Var.i(hf1Var, k82Var)) {
                        k82Var.A(cv3Var2);
                        linkedHashSet.addAll(c93Var.g(cv3Var2, ez3Var));
                    }
                }
                if (hf1Var.a(hf1.j) && !list.contains(df1.a)) {
                    for (cv3 cv3Var3 : c93Var.o(hf1Var)) {
                        k82Var.A(cv3Var3);
                        linkedHashSet.addAll(c93Var.e(cv3Var3, ez3Var));
                    }
                }
                return is0.j1(linkedHashSet);
            case 1:
                return c93Var.k();
            case 2:
                return c93Var.i(hf1.p, null);
            case 3:
                return c93Var.o(hf1.q);
            default:
                return c93Var.h(hf1.o, null);
        }
    }
}
