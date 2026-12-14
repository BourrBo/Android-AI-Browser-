package com.aibrowser.runtime;

import java.lang.reflect.Constructor;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class q33 implements z72 {
    public final /* synthetic */ byte k;
    public final r33 l;

    public /* synthetic */ q33(r33 r33Var, byte b) {
        this.k = b;
        this.l = r33Var;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        GenericDeclaration genericDeclarationU;
        yk0 yk0VarV;
        GenericDeclaration genericDeclarationS;
        byte b = this.k;
        boolean z = false;
        r33 r33Var = this.l;
        switch (b) {
            case 0:
                r33 r33Var2 = this.l;
                return wo8.a(r33Var2, r33Var2.W(), r33Var2.X(), r33Var2.a0(), r33Var2.Z(), true);
            case 1:
                r33 r33Var3 = this.l;
                return t25.e(r33Var3) ? wo8.a(r33Var3, r33Var3.W(), r33Var3.X(), r33Var3.a0(), r33Var3.Z(), false) : r33Var3.r();
            case 2:
                boolean zF = t25.f(r33Var);
                yy2 yy2Var = r33Var.m;
                if (!zF && !(yy2Var instanceof pz2)) {
                    StringBuilder sb = new StringBuilder("Only constructors and top-level functions are supported for now: ");
                    sb.append(yy2Var);
                    bv1.o(sb, r33Var.getName(), r33Var.n);
                    return null;
                }
                xw2 xw2VarY = r33Var.Y();
                String str = xw2VarY.b;
                if (t25.f(r33Var) && (!(yy2Var instanceof oy2) || !((oy2) yy2Var).B())) {
                    if (t25.d(r33Var)) {
                        Class clsA = yy2Var.a();
                        List listG = r33Var.g();
                        ArrayList arrayList = new ArrayList(js0.p0(listG, 10));
                        Iterator it = listG.iterator();
                        while (it.hasNext()) {
                            String name = ((rz2) it.next()).getName();
                            name.getClass();
                            arrayList.add(name);
                        }
                        return new hn(clsA, arrayList, fn.l);
                    }
                    yy2Var.getClass();
                    str.getClass();
                    Class clsA2 = yy2Var.a();
                    try {
                        Class[] clsArr = (Class[]) ((ArrayList) uo6.m(p15.d(yy2Var.a()), str, false).l).toArray(new Class[0]);
                        genericDeclarationU = clsA2.getDeclaredConstructor((Class[]) Arrays.copyOf(clsArr, clsArr.length));
                    } catch (NoSuchMethodException unused) {
                        genericDeclarationU = null;
                    }
                    break;
                } else {
                    genericDeclarationU = yy2Var.U(xw2VarY.a, str);
                }
                if (genericDeclarationU instanceof Constructor) {
                    yk0VarV = r33Var.U((Constructor) genericDeclarationU, false);
                } else {
                    if (!(genericDeclarationU instanceof Method)) {
                        bv1.y("Could not compute caller for function: ", r33Var);
                        return null;
                    }
                    yk0VarV = r33Var.V((Method) genericDeclarationU, false);
                }
                return wa8.a(yk0VarV, r33Var, lq1.k, false);
            default:
                boolean zF2 = t25.f(r33Var);
                yy2 yy2Var2 = r33Var.m;
                if (!zF2 && !(yy2Var2 instanceof pz2)) {
                    StringBuilder sb2 = new StringBuilder("Only constructors and top-level functions are supported for now: ");
                    sb2.append(yy2Var2);
                    bv1.o(sb2, r33Var.getName(), r33Var.n);
                    return null;
                }
                xw2 xw2VarY2 = r33Var.Y();
                ArrayList arrayList2 = new ArrayList();
                if (t25.f(r33Var) && (!(yy2Var2 instanceof oy2) || !((oy2) yy2Var2).B())) {
                    if (t25.d(r33Var)) {
                        Class clsA3 = yy2Var2.a();
                        List listG2 = r33Var.g();
                        ArrayList arrayList3 = new ArrayList(js0.p0(listG2, 10));
                        Iterator it2 = listG2.iterator();
                        while (it2.hasNext()) {
                            String name2 = ((rz2) it2.next()).getName();
                            name2.getClass();
                            arrayList3.add(name2);
                        }
                        return new hn(clsA3, arrayList3, fn.k);
                    }
                    ba1 ba1VarB = bn7.b(r33Var, r33Var.Y().b);
                    arrayList2.addAll((Set) ba1VarB.m);
                    String str2 = (String) ba1VarB.l;
                    yy2Var2.getClass();
                    str2.getClass();
                    Class clsA4 = yy2Var2.a();
                    ArrayList arrayList4 = new ArrayList();
                    yy2.O(arrayList4, (ArrayList) uo6.m(p15.d(yy2Var2.a()), str2, false).l, true, false);
                    try {
                        Class[] clsArr2 = (Class[]) arrayList4.toArray(new Class[0]);
                        genericDeclarationS = clsA4.getDeclaredConstructor((Class[]) Arrays.copyOf(clsArr2, clsArr2.length));
                    } catch (NoSuchMethodException unused2) {
                        genericDeclarationS = null;
                    }
                    break;
                } else {
                    ba1 ba1VarB2 = bn7.b(r33Var, xw2VarY2.b);
                    arrayList2.addAll((Set) ba1VarB2.m);
                    String str3 = xw2VarY2.a;
                    String str4 = (String) ba1VarB2.l;
                    Member memberB = r33Var.s().b();
                    memberB.getClass();
                    boolean z2 = !Modifier.isStatic(memberB.getModifiers());
                    List listR = r33Var.r();
                    if (listR == null || !listR.isEmpty()) {
                        Iterator it3 = listR.iterator();
                        while (it3.hasNext()) {
                            if (((rz2) it3.next()).h() == qz2.m) {
                                z = true;
                            }
                        }
                    }
                    genericDeclarationS = yy2Var2.S(str3, str4, z2, z);
                }
                yk0 yk0VarU = genericDeclarationS instanceof Constructor ? r33Var.U((Constructor) genericDeclarationS, true) : genericDeclarationS instanceof Method ? r33Var.V((Method) genericDeclarationS, r33Var.s().c()) : null;
                if (yk0VarU != null) {
                    return wa8.a(yk0VarU, r33Var, arrayList2, true);
                }
                return null;
        }
    }
}
