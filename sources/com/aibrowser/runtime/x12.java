package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class x12 implements e12 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ e12 l;
    public final /* synthetic */ o82 m;

    public x12(o82 o82Var, e12 e12Var) {
        this.k = (byte) 0;
        this.m = o82Var;
        this.l = e12Var;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0087  */
    /* JADX WARN: Code duplicated, block: B:9:0x0025  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v1, types: [int] */
    /* JADX WARN: Type inference failed for: r15v2, types: [com.aibrowser.runtime.h11] */
    /* JADX WARN: Type inference failed for: r15v4, types: [com.aibrowser.runtime.h11] */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r15v9 */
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
    @Override // com.aibrowser.runtime.e12
    public final Object f0(f12 f12Var, g11 g11Var) {
        w12 w12Var;
        int i;
        h22 h22Var;
        bs1 bs1Var;
        h e;
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        o82 o82Var = this.m;
        e12 e12Var = this.l;
        e31 e31Var = e31.k;
        switch (b) {
            case 0:
                if (g11Var instanceof w12) {
                    w12Var = (w12) g11Var;
                    int i2 = w12Var.l;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        w12Var.l = i2 - Integer.MIN_VALUE;
                    } else {
                        w12Var = new w12(this, g11Var);
                    }
                } else {
                    w12Var = new w12(this, g11Var);
                }
                Object obj = w12Var.k;
                ?? r15 = w12Var.l;
                try {
                    if (r15 == 0) {
                        et2.M(obj);
                        bb5 bb5Var = new bb5(f12Var, w12Var.getContext());
                        w12Var.n = f12Var;
                        w12Var.o = bb5Var;
                        i = 0;
                        w12Var.p = 0;
                        w12Var.l = 1;
                        Object objInvoke = o82Var.invoke(bb5Var, w12Var);
                        r15 = bb5Var;
                        if (objInvoke != e31Var) {
                        }
                        return e31Var;
                    }
                    if (r15 != 1) {
                        if (r15 == 2) {
                            et2.M(obj);
                            return nm6Var;
                        }
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    int i3 = w12Var.p;
                    bb5 bb5Var2 = w12Var.o;
                    f12 f12Var2 = w12Var.n;
                    et2.M(obj);
                    i = i3;
                    f12Var = f12Var2;
                    r15 = bb5Var2;
                    r15.releaseIntercepted();
                    w12Var.n = null;
                    w12Var.o = null;
                    w12Var.p = i;
                    w12Var.l = 2;
                    if (e12Var.f0(f12Var, w12Var) != e31Var) {
                        return nm6Var;
                    }
                    return e31Var;
                } catch (Throwable th) {
                    r15.releaseIntercepted();
                    throw th;
                }
            case 1:
                Object objF0 = e12Var.f0(new cm(new i15(), f12Var, o82Var, (byte) 2), g11Var);
                return objF0 == e31Var ? objF0 : nm6Var;
            default:
                if (g11Var instanceof h22) {
                    h22Var = (h22) g11Var;
                    int i4 = h22Var.l;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        h22Var.l = i4 - Integer.MIN_VALUE;
                    } else {
                        h22Var = new h22(this, g11Var);
                    }
                } else {
                    h22Var = new h22(this, g11Var);
                }
                Object obj2 = h22Var.k;
                int i5 = h22Var.l;
                if (i5 == 0) {
                    et2.M(obj2);
                    bs1 bs1Var2 = new bs1(o82Var, f12Var);
                    try {
                        h22Var.n = bs1Var2;
                        h22Var.l = 1;
                        return e12Var.f0(bs1Var2, h22Var) == e31Var ? e31Var : nm6Var;
                    } catch (h e2) {
                        bs1Var = bs1Var2;
                        e = e2;
                    }
                } else {
                    if (i5 != 1) {
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    bs1Var = h22Var.n;
                    try {
                        et2.M(obj2);
                        return nm6Var;
                    } catch (h e3) {
                        e = e3;
                    }
                }
                if (e.k != bs1Var) {
                    throw e;
                }
                et2.s(h22Var.getContext());
                return nm6Var;
        }
    }

    public /* synthetic */ x12(e12 e12Var, o82 o82Var, byte b) {
        this.k = b;
        this.l = e12Var;
        this.m = o82Var;
    }
}
