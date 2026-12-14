package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ll extends a53 implements p82 {
    public final /* synthetic */ Object l;
    public final /* synthetic */ cw5 m;
    public final /* synthetic */ xl n;
    public final /* synthetic */ mv0 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ll(Object obj, cw5 cw5Var, xl xlVar, mv0 mv0Var) {
        super(3);
        this.l = obj;
        this.m = cw5Var;
        this.n = xlVar;
        this.o = mv0Var;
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
    @Override // com.aibrowser.runtime.p82
    public final Object f(Object obj, Object obj2, Object obj3) {
        hm hmVar = (hm) obj;
        z92 z92Var = (z92) obj2;
        int iIntValue = ((Number) obj3).intValue();
        if ((iIntValue & 6) == 0) {
            iIntValue |= (iIntValue & 8) == 0 ? z92Var.f(hmVar) : z92Var.h(hmVar) ? 4 : 2;
        }
        if (z92Var.N(iIntValue & 1, (iIntValue & 19) != 18)) {
            cw5 cw5Var = this.m;
            boolean zF = z92Var.f(cw5Var);
            Object obj4 = this.l;
            boolean zH = zF | z92Var.h(obj4);
            xl xlVar = this.n;
            boolean zH2 = zH | z92Var.h(xlVar);
            Object objK = z92Var.K();
            wz7 wz7Var = dx0.a;
            if (zH2 || objK == wz7Var) {
                objK = new kl(cw5Var, obj4, xlVar, (byte) 0);
                z92Var.g0(objK);
            }
            rl3.g(hmVar, obj4, (k82) objK, z92Var);
            du3 du3Var = xlVar.d;
            hmVar.getClass();
            du3Var.n(obj4, ((im) hmVar).a);
            Object objK2 = z92Var.K();
            if (objK2 == wz7Var) {
                objK2 = new ql();
                z92Var.g0(objK2);
            }
            this.o.F((ql) objK2, obj4, z92Var, 0);
        } else {
            z92Var.Q();
        }
        return nm6.a;
    }
}
