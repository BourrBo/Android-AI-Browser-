package com.aibrowser.runtime;

import android.content.Context;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class bv7 {
    public static final tx1 a;
    public static final tx1[] b;

    static {
        tx1 tx1Var = new tx1("CLIENT_TELEMETRY", 1L);
        a = tx1Var;
        b = new tx1[]{tx1Var};
    }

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
    public static final void a(Object obj, String str, lq3 lq3Var, s01 s01Var, z92 z92Var) {
        zz4 zz4Var;
        zz4 zz4Var2;
        ts5 ts5Var;
        ts5 ts5Var2;
        ts5 ts5Var3;
        ts5 ts5Var4;
        x30 x30Var = lr0.p;
        Context context = (Context) z92Var.j(ie.b);
        AtomicReference atomicReference = us5.a;
        Object obj2 = atomicReference.get();
        zz4 zz4Var3 = obj2 instanceof zz4 ? (zz4) obj2 : null;
        if (zz4Var3 == null) {
            zz4 zz4VarA = null;
            loop0: while (true) {
                Object obj3 = atomicReference.get();
                if (obj3 instanceof zz4) {
                    zz4Var = (zz4) obj3;
                    zz4Var2 = zz4VarA;
                } else {
                    if (zz4VarA == null) {
                        Context applicationContext = context.getApplicationContext();
                        if (obj3 instanceof ts5) {
                            ts5Var4 = (ts5) obj3;
                        } else {
                            ts5Var = null;
                        }
                        if (ts5Var != null) {
                            ts5Var = ts5Var4;
                            zz4VarA = ts5Var.a(applicationContext);
                        } else {
                            if (applicationContext instanceof ts5) {
                                ts5Var3 = (ts5) applicationContext;
                            } else {
                                ts5Var2 = null;
                            }
                            if (ts5Var2 != null) {
                                ts5Var = ts5Var4;
                                ts5Var = ts5Var4;
                                ts5Var2 = ts5Var3;
                                zz4VarA = ts5Var2.a(applicationContext);
                            } else {
                                ts5Var = ts5Var4;
                                ts5Var = ts5Var4;
                                ts5Var2 = ts5Var3;
                                zz4VarA = ws5.a.a(applicationContext);
                            }
                        }
                    }
                    zz4Var = zz4VarA;
                    zz4Var2 = zz4Var;
                }
                do {
                    if (atomicReference.compareAndSet(obj3, zz4Var)) {
                        break loop0;
                    }
                } while (atomicReference.get() == obj3);
                zz4VarA = zz4Var2;
            }
            zz4Var3 = zz4Var;
        }
        w88.a(new gy(obj, (ux) z92Var.j(rg3.a), zz4Var3), str, lq3Var, cy.D, x30Var, s01Var, z92Var, 1573248, 0);
    }
}
