package com.aibrowser.runtime;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class qt0 implements o82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ rl5 l;
    public final /* synthetic */ mv0 m;

    public /* synthetic */ qt0(mv0 mv0Var, rl5 rl5Var) {
        this.k = (byte) 2;
        this.m = mv0Var;
        this.l = rl5Var;
    }

    /* JADX WARN: Code duplicated, block: B:70:0x0176  */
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
    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        pk5 pk5Var;
        qs3 qs3VarD;
        byte b;
        pk5 pk5Var2;
        qs3 qs3VarD2;
        boolean z;
        byte b2 = this.k;
        nm6 nm6Var = nm6.a;
        rl5 rl5Var = this.l;
        mv0 mv0Var = this.m;
        switch (b2) {
            case 0:
                ((Integer) obj2).getClass();
                t60.e(rl5Var, mv0Var, (z92) obj, hw2.z(49));
                break;
            case 1:
                ((Integer) obj2).getClass();
                ds3.e(rl5Var, mv0Var, (z92) obj, hw2.z(49));
                break;
            default:
                z92 z92Var = (z92) obj;
                int iIntValue = ((Integer) obj2).intValue();
                byte b3 = 1;
                byte b4 = 0;
                if (!z92Var.N(iIntValue & 1, (iIntValue & 3) != 2)) {
                    z92Var.Q();
                } else {
                    mv0Var.invoke(z92Var, 0);
                    if (rl5Var.k() && ((Boolean) rl5Var.s.getValue()).booleanValue()) {
                        qk5 qk5VarJ = rl5Var.j();
                        if (!(qk5VarJ == null ? true : qp2.o(qk5VarJ.a, qk5VarJ.b))) {
                            z92Var.W(1202520707);
                            qk5 qk5VarJ2 = rl5Var.j();
                            if (qk5VarJ2 == null) {
                                z92Var.W(-1376563746);
                                z92Var.p(false);
                                z = false;
                            } else {
                                z92Var.W(-1376563745);
                                z92Var.W(1202522235);
                                List listW = qp2.W(Boolean.TRUE, Boolean.FALSE);
                                int size = listW.size();
                                int i = 0;
                                while (i < size) {
                                    boolean zBooleanValue = ((Boolean) listW.get(i)).booleanValue();
                                    boolean zG = z92Var.g(zBooleanValue);
                                    Object objK = z92Var.K();
                                    Object obj3 = dx0.a;
                                    if (zG || objK == obj3) {
                                        objK = new ql5(zBooleanValue, rl5Var);
                                        z92Var.g0(objK);
                                    }
                                    i76 i76Var = (i76) objK;
                                    boolean zG2 = z92Var.g(zBooleanValue);
                                    Object objK2 = z92Var.K();
                                    if (zG2 || objK2 == obj3) {
                                        objK2 = zBooleanValue ? new uk5(rl5Var, b4) : new uk5(rl5Var, b3);
                                        z92Var.g0(objK2);
                                    }
                                    z72 z72Var = (z72) objK2;
                                    i55 i55Var = zBooleanValue ? qk5VarJ2.a.a : qk5VarJ2.b.a;
                                    float fP = 0.0f;
                                    if (zBooleanValue) {
                                        qk5 qk5VarJ3 = rl5Var.j();
                                        if (qk5VarJ3 != null && (qs3VarD2 = rl5Var.d((pk5Var2 = qk5VarJ3.a))) != null) {
                                            int i2 = pk5Var2.b;
                                            pb6 pb6Var = (pb6) qs3VarD2.c.a();
                                            if (pb6Var != null) {
                                                fP = hw2.p(pb6Var, i2);
                                            }
                                        }
                                    } else {
                                        qk5 qk5VarJ4 = rl5Var.j();
                                        if (qk5VarJ4 != null && (qs3VarD = rl5Var.d((pk5Var = qk5VarJ4.b))) != null) {
                                            int i3 = pk5Var.b;
                                            pb6 pb6Var2 = (pb6) qs3VarD.c.a();
                                            if (pb6Var2 != null) {
                                                fP = hw2.p(pb6Var2, i3);
                                            }
                                        }
                                    }
                                    int i4 = i;
                                    zk5 zk5Var = new zk5(z72Var);
                                    boolean z2 = qk5VarJ2.c;
                                    boolean zH = z92Var.h(i76Var);
                                    Object objK3 = z92Var.K();
                                    if (zH || objK3 == obj3) {
                                        b = 0;
                                        objK3 = new yk5(i76Var, (byte) 0);
                                        z92Var.g0(objK3);
                                    } else {
                                        b = 0;
                                    }
                                    f78.b(zk5Var, zBooleanValue, i55Var, z2, 0L, fP, z26.a(iq3.k, i76Var, (PointerInputEventHandler) objK3), z92Var, 0, 16);
                                    i = i4 + 1;
                                    b4 = b;
                                    b3 = 1;
                                    qk5VarJ2 = qk5VarJ2;
                                }
                                boolean z3 = b4;
                                z92Var.p(z3);
                                z92Var.p(z3);
                                z = z3;
                            }
                            z92Var.p(z);
                        } else {
                            z92Var.W(-1374590254);
                            z92Var.p(false);
                        }
                    } else {
                        z92Var.W(-1374590254);
                        z92Var.p(false);
                    }
                }
                break;
        }
        return nm6Var;
    }

    public /* synthetic */ qt0(rl5 rl5Var, mv0 mv0Var, int i, byte b) {
        this.k = b;
        this.l = rl5Var;
        this.m = mv0Var;
    }
}
