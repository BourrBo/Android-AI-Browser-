package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class i61 extends x26 implements o82 {
    public final /* synthetic */ byte k;
    public byte l;
    public /* synthetic */ boolean m;
    public final /* synthetic */ o61 n;
    public final /* synthetic */ int o;
    public Object p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i61(o61 o61Var, int i, g11 g11Var, byte b) {
        super(2, g11Var);
        this.k = b;
        this.n = o61Var;
        this.o = i;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        byte b = this.k;
        int i = this.o;
        o61 o61Var = this.n;
        switch (b) {
            case 0:
                i61 i61Var = new i61(o61Var, i, g11Var, (byte) 0);
                i61Var.m = ((Boolean) obj).booleanValue();
                return i61Var;
            default:
                i61 i61Var2 = new i61(o61Var, i, g11Var, (byte) 1);
                i61Var2.m = ((Boolean) obj).booleanValue();
                return i61Var2;
        }
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        g11 g11Var = (g11) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((i61) create(bool, g11Var)).invokeSuspend(nm6Var);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0066  */
    /* JADX WARN: Code duplicated, block: B:23:0x006b  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [byte] */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v7 */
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
    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) throws Throwable {
        Throwable th;
        sy5 az4Var;
        boolean z;
        boolean z2;
        Object obj2;
        int iHashCode;
        byte b = this.k;
        int iIntValue = this.o;
        e31 e31Var = e31.k;
        o61 o61Var = this.n;
        switch (b) {
            case 0:
                boolean z3 = this.l;
                try {
                    if (z3 == 0) {
                        et2.M(obj);
                        boolean z4 = this.m;
                        this.m = z4;
                        this.l = (byte) 1;
                        obj = o61Var.h(z4, this);
                        z3 = z4;
                        if (obj == e31Var) {
                            return e31Var;
                        }
                    } else {
                        if (z3 != 1) {
                            if (z3 != 2) {
                                lw.r("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            boolean z5 = this.m;
                            th = (Throwable) this.p;
                            et2.M(obj);
                            z3 = z5;
                            iIntValue = ((Number) obj).intValue();
                            th = th;
                            az4Var = new az4(th, iIntValue);
                            z = z3;
                            return new gh4(az4Var, Boolean.valueOf(z));
                        }
                        boolean z6 = this.m;
                        et2.M(obj);
                        z3 = z6;
                    }
                    az4Var = (sy5) obj;
                    z = z3;
                    break;
                } catch (Throwable th2) {
                    th = th2;
                    if (z3 != 0) {
                        js5 js5VarC = o61Var.c();
                        this.p = th;
                        this.m = z3;
                        this.l = (byte) 2;
                        Integer numA = js5VarC.a();
                        if (numA == e31Var) {
                            return e31Var;
                        }
                        obj = numA;
                        th = th;
                        z3 = z3;
                    }
                    az4Var = new az4(th, iIntValue);
                    z = z3;
                    return new gh4(az4Var, Boolean.valueOf(z));
                }
                return new gh4(az4Var, Boolean.valueOf(z));
            default:
                byte b2 = this.l;
                if (b2 != 0) {
                    if (b2 == 1) {
                        z2 = this.m;
                        et2.M(obj);
                    } else {
                        if (b2 != 2) {
                            lw.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        obj2 = this.p;
                        et2.M(obj);
                    }
                    iIntValue = ((Number) obj).intValue();
                    obj = obj2;
                    if (obj != null) {
                        iHashCode = obj.hashCode();
                    } else {
                        iHashCode = 0;
                    }
                    return new e51(iHashCode, iIntValue, obj);
                }
                et2.M(obj);
                z2 = this.m;
                this.m = z2;
                this.l = (byte) 1;
                obj = ((ry1) o61Var.s.getValue()).a(new x51(3, null, (byte) 2), this);
                if (obj == e31Var) {
                    return e31Var;
                }
                if (z2) {
                    js5 js5VarC2 = o61Var.c();
                    this.p = obj;
                    this.l = (byte) 2;
                    Integer numA2 = js5VarC2.a();
                    if (numA2 == e31Var) {
                        return e31Var;
                    }
                    Object obj3 = obj;
                    obj = numA2;
                    obj2 = obj3;
                    iIntValue = ((Number) obj).intValue();
                    obj = obj2;
                }
                if (obj != null) {
                    iHashCode = obj.hashCode();
                } else {
                    iHashCode = 0;
                }
                return new e51(iHashCode, iIntValue, obj);
        }
    }
}
