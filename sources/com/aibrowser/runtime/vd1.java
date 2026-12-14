package com.aibrowser.runtime;

import java.lang.reflect.Constructor;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class vd1 implements z72 {
    public final /* synthetic */ byte k;
    public final wd1 l;

    public /* synthetic */ vd1(wd1 wd1Var, byte b) {
        this.k = b;
        this.l = wd1Var;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:26:0x0062  */
    /* JADX WARN: Code duplicated, block: B:27:0x0066  */
    /* JADX WARN: Code duplicated, block: B:59:0x0112  */
    /* JADX WARN: Multi-variable type inference failed */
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
    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        yk0 yk0VarY;
        GenericDeclaration declaredConstructor;
        yk0 yk0VarY2;
        gy2 gy2Var;
        Object next;
        u25 u25Var;
        byte b = this.k;
        wd1 wd1Var = this.l;
        Object objU = null;
        switch (b) {
            case 0:
                aq0 aq0Var = ua5.a;
                e92 e92VarW = wd1Var.W();
                yy2 yy2Var = wd1Var.r;
                cn8 cn8VarC = ua5.c(e92VarW);
                boolean z = cn8VarC instanceof rw2;
                fn fnVar = fn.l;
                if (z) {
                    if (t25.d(wd1Var)) {
                        Class clsA = yy2Var.a();
                        List listG = wd1Var.g();
                        ArrayList arrayList = new ArrayList(js0.p0(listG, 10));
                        Iterator it = listG.iterator();
                        while (it.hasNext()) {
                            String name = ((rz2) it.next()).getName();
                            name.getClass();
                            arrayList.add(name);
                        }
                        return new hn(clsA, arrayList, fnVar);
                    }
                    String str = ((rw2) cn8VarC).a.c;
                    yy2Var.getClass();
                    str.getClass();
                    Class clsA2 = yy2Var.a();
                    try {
                        Class[] clsArr = (Class[]) ((ArrayList) uo6.m(p15.d(yy2Var.a()), str, false).l).toArray(new Class[0]);
                        objU = clsA2.getDeclaredConstructor((Class[]) Arrays.copyOf(clsArr, clsArr.length));
                        break;
                    } catch (NoSuchMethodException unused) {
                    }
                } else if (cn8VarC instanceof sw2) {
                    uw2 uw2Var = ((sw2) cn8VarC).a;
                    objU = yy2Var.U(uw2Var.b, uw2Var.c);
                } else if (cn8VarC instanceof qw2) {
                    objU = ((qw2) cn8VarC).a;
                } else {
                    if (!(cn8VarC instanceof pw2)) {
                        if (!(cn8VarC instanceof ow2)) {
                            bv1.p();
                            return null;
                        }
                        List list = ((ow2) cn8VarC).a;
                        Class clsA3 = yy2Var.a();
                        ArrayList arrayList2 = new ArrayList(js0.p0(list, 10));
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            arrayList2.add(((Method) it2.next()).getName());
                        }
                        return new hn(clsA3, arrayList2, fnVar, gn.k, list);
                    }
                    objU = ((pw2) cn8VarC).a;
                }
                if (objU instanceof Constructor) {
                    yk0VarY = wd1Var.X((Constructor) objU, wd1Var.W(), false);
                } else {
                    if (!(objU instanceof Method)) {
                        throw new h31("Could not compute caller for function: " + wd1Var.W() + " (member = " + objU + ')');
                    }
                    Method method = (Method) objU;
                    if (!Modifier.isStatic(method.getModifiers())) {
                        yk0VarY = t25.e(wd1Var) ? new uk0(method, t25.c(wd1Var)) : new xk0((byte) 0, 6, method, false);
                    } else if (((l1) wd1Var.W()).getAnnotations().H(uo6.a) != null) {
                        yk0VarY = t25.e(wd1Var) ? new vk0(method, false, 4) : new xk0((byte) 1, 4, method, true);
                    } else {
                        yk0VarY = wd1Var.Y(method, false);
                    }
                }
                return wa8.a(yk0VarY, wd1Var, lq1.k, false);
            case 1:
                ArrayList arrayList3 = new ArrayList();
                aq0 aq0Var2 = ua5.a;
                e92 e92VarW2 = wd1Var.W();
                yy2 yy2Var2 = wd1Var.r;
                cn8 cn8VarC2 = ua5.c(e92VarW2);
                if (!(cn8VarC2 instanceof sw2)) {
                    boolean z2 = cn8VarC2 instanceof rw2;
                    fn fnVar2 = fn.k;
                    if (z2) {
                        if (t25.d(wd1Var)) {
                            Class clsA4 = yy2Var2.a();
                            List listG2 = wd1Var.g();
                            ArrayList arrayList4 = new ArrayList(js0.p0(listG2, 10));
                            Iterator it3 = listG2.iterator();
                            while (it3.hasNext()) {
                                String name2 = ((rz2) it3.next()).getName();
                                name2.getClass();
                                arrayList4.add(name2);
                            }
                            return new hn(clsA4, arrayList4, fnVar2);
                        }
                        ba1 ba1VarB = bn7.b(wd1Var, ((rw2) cn8VarC2).a.c);
                        arrayList3.addAll((Set) ba1VarB.m);
                        String str2 = (String) ba1VarB.l;
                        yy2Var2.getClass();
                        str2.getClass();
                        Class clsA5 = yy2Var2.a();
                        ArrayList arrayList5 = new ArrayList();
                        yy2.O(arrayList5, (ArrayList) uo6.m(p15.d(yy2Var2.a()), str2, false).l, true, false);
                        try {
                            Class[] clsArr2 = (Class[]) arrayList5.toArray(new Class[0]);
                            declaredConstructor = clsA5.getDeclaredConstructor((Class[]) Arrays.copyOf(clsArr2, clsArr2.length));
                        } catch (NoSuchMethodException unused2) {
                            declaredConstructor = null;
                        }
                    } else if (cn8VarC2 instanceof ow2) {
                        List list2 = ((ow2) cn8VarC2).a;
                        Class clsA6 = yy2Var2.a();
                        ArrayList arrayList6 = new ArrayList(js0.p0(list2, 10));
                        Iterator it4 = list2.iterator();
                        while (it4.hasNext()) {
                            arrayList6.add(((Method) it4.next()).getName());
                        }
                        return new hn(clsA6, arrayList6, fnVar2, gn.k, list2);
                    }
                    declaredConstructor = null;
                    break;
                } else {
                    ArrayList arrayListA = yn8.a(wd1Var);
                    if (arrayListA.isEmpty()) {
                        if (yy2Var2 instanceof gy2) {
                            gy2Var = (gy2) yy2Var2;
                        } else {
                            gy2Var = null;
                        }
                        if (gy2Var == null && gy2Var.B()) {
                            Member memberB = wd1Var.s().b();
                            memberB.getClass();
                            if (Modifier.isStatic(memberB.getModifiers())) {
                                Collection collectionR = wd1Var.W().r();
                                collectionR.getClass();
                                Collection<e92> collection = collectionR;
                                ArrayList arrayList7 = new ArrayList(js0.p0(collection, 10));
                                for (e92 e92Var : collection) {
                                    f91 f91VarQ = e92Var.q();
                                    f91VarQ.getClass();
                                    Class clsQ = uo6.q((uq3) f91VarQ);
                                    if (clsQ == null) {
                                        bv1.y("Unknown container class for overridden function: ", wd1Var);
                                        return null;
                                    }
                                    arrayList7.add(new wd1((oy2) f35.a.b(clsQ), e92Var));
                                }
                                Iterator it5 = arrayList7.iterator();
                                while (true) {
                                    if (it5.hasNext()) {
                                        next = it5.next();
                                        ArrayList arrayListA2 = yn8.a((u25) next);
                                        if (!arrayListA2.isEmpty()) {
                                            Iterator it6 = arrayListA2.iterator();
                                            while (true) {
                                                if (it6.hasNext()) {
                                                    rz2 rz2Var = (rz2) it6.next();
                                                    v25 v25Var = rz2Var instanceof v25 ? (v25) rz2Var : null;
                                                    if (v25Var == null || !v25Var.f()) {
                                                    }
                                                } else {
                                                    continue;
                                                }
                                            }
                                        }
                                    } else {
                                        next = null;
                                    }
                                }
                                u25Var = (u25) next;
                            } else {
                                u25Var = null;
                            }
                        } else {
                            u25Var = null;
                        }
                    } else {
                        Iterator it7 = arrayListA.iterator();
                        while (true) {
                            if (it7.hasNext()) {
                                rz2 rz2Var2 = (rz2) it7.next();
                                v25 v25Var2 = rz2Var2 instanceof v25 ? (v25) rz2Var2 : null;
                                if (v25Var2 == null || !v25Var2.f()) {
                                }
                            } else {
                                if (yy2Var2 instanceof gy2) {
                                    gy2Var = (gy2) yy2Var2;
                                } else {
                                    gy2Var = null;
                                }
                                if (gy2Var == null) {
                                }
                            }
                            u25Var = null;
                        }
                    }
                    if (u25Var != null) {
                        String strG0 = j06.G0(u25Var.m(), '(');
                        ba1 ba1VarB2 = bn7.b(u25Var, u25Var.m().substring(strG0.length()));
                        arrayList3.addAll((Set) ba1VarB2.m);
                        declaredConstructor = yy2Var2.S(strG0, (String) ba1VarB2.l, true, wd1Var.W().U() != null);
                    } else {
                        uw2 uw2Var2 = ((sw2) cn8VarC2).a;
                        ba1 ba1VarB3 = bn7.b(wd1Var, uw2Var2.c);
                        arrayList3.addAll((Set) ba1VarB3.m);
                        String str3 = uw2Var2.b;
                        String str4 = (String) ba1VarB3.l;
                        Member memberB2 = wd1Var.s().b();
                        memberB2.getClass();
                        declaredConstructor = yy2Var2.S(str3, str4, !Modifier.isStatic(memberB2.getModifiers()), wd1Var.W().U() != null);
                    }
                }
                if (declaredConstructor instanceof Constructor) {
                    yk0VarY2 = wd1Var.X((Constructor) declaredConstructor, wd1Var.W(), true);
                } else if (!(declaredConstructor instanceof Method)) {
                    yk0VarY2 = null;
                } else if (((l1) wd1Var.W()).getAnnotations().H(uo6.a) != null) {
                    f91 f91VarQ2 = wd1Var.W().q();
                    f91VarQ2.getClass();
                    if (((uq3) f91VarQ2).v0()) {
                        yk0VarY2 = wd1Var.Y((Method) declaredConstructor, wd1Var.s().c());
                    } else {
                        Method method2 = (Method) declaredConstructor;
                        yk0VarY2 = t25.e(wd1Var) ? new vk0(method2, false, 4) : new xk0((byte) 1, 4, method2, true);
                    }
                } else {
                    yk0VarY2 = wd1Var.Y((Method) declaredConstructor, wd1Var.s().c());
                }
                if (yk0VarY2 != null) {
                    return wa8.a(yk0VarY2, wd1Var, arrayList3, true);
                }
                return null;
            default:
                Type typeA = bn7.a(wd1Var);
                return typeA == null ? wd1Var.s().k() : typeA;
        }
    }
}
