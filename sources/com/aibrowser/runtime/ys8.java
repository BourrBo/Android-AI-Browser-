package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ys8 {
    public static kj8 a;

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final hd6 a(o00 o00Var, v vVar) {
        i63 i63VarQ = t60.Q(o00Var);
        int i = i63VarQ.l;
        e15 rectManager = ((sd) l63.a(i63VarQ)).getRectManager();
        id6 id6Var = rectManager.d;
        id6Var.getClass();
        et3 et3Var = id6Var.a;
        hd6 hd6Var = new hd6(id6Var, i, o00Var, vVar);
        Object objB = et3Var.b(i);
        if (objB == null) {
            et3Var.h(i, hd6Var);
            objB = hd6Var;
        }
        hd6 hd6Var2 = (hd6) objB;
        if (hd6Var2 != hd6Var) {
            while (true) {
                hd6 hd6Var3 = hd6Var2.d;
                if (hd6Var3 == null) {
                    break;
                }
                hd6Var2 = hd6Var3;
            }
            hd6Var2.d = hd6Var;
        }
        i63 i63VarQ2 = t60.Q(o00Var.k);
        if (i63VarQ2.q != -4) {
            ht3 ht3Var = rectManager.c;
            int iD = rectManager.d(i63VarQ2);
            long[] jArr = (long[]) ht3Var.b;
            int i2 = iD + 2;
            jArr[i2] = (jArr[i2] & 8070450532247928831L) | (-8070450532247928832L);
        }
        rectManager.f = true;
        rectManager.j();
        return hd6Var;
    }

    public static synchronized ws8 b(String str) {
        ws8 ws8Var;
        ns8 ns8Var = new ns8(str);
        synchronized (ys8.class) {
            try {
                kj8 kj8Var = a;
                if (kj8Var == null) {
                    kj8Var = new kj8((byte) 3);
                    a = kj8Var;
                }
                ws8Var = (ws8) kj8Var.e(ns8Var);
            } catch (Throwable th) {
                throw th;
            }
        }
        return ws8Var;
        return ws8Var;
    }
}
