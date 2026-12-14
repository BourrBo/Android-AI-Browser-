package com.aibrowser.runtime;

import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class n83 implements z72 {
    public final /* synthetic */ byte k = 1;
    public final o l;
    public final q83 m;

    public n83(o oVar, q83 q83Var) {
        this.l = oVar;
        this.m = q83Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [com.aibrowser.runtime.ar2, com.aibrowser.runtime.g92, com.aibrowser.runtime.qp0] */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [com.aibrowser.runtime.q83] */
    /* JADX WARN: Type inference failed for: r8v6, types: [com.aibrowser.runtime.q83] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v6 */
    @Override // com.aibrowser.runtime.z72
    public final Object a() throws IllegalAccessException, InvocationTargetException {
        a25 a25Var;
        uq3 uq3Var;
        Class cls;
        ArrayList arrayList;
        ik6 ik6Var;
        List listX;
        ?? arrayList2;
        ?? r9;
        ?? r8;
        gh4 gh4Var;
        List listD;
        byte b = this.k;
        o oVar = this.l;
        switch (b) {
            case 0:
                vn vnVar = pm8.m;
                q83 q83Var = this.m;
                a25 a25Var2 = q83Var.o;
                o oVar2 = q83Var.b;
                uq3 uq3Var2 = q83Var.n;
                Constructor<?>[] declaredConstructors = a25Var2.a.getDeclaredConstructors();
                declaredConstructors.getClass();
                boolean z = false;
                List<d25> listQ = hn5.Q(new eg6(new fz1(ix.r0(declaredConstructors), false, v15.r), w15.r));
                ArrayList arrayList3 = new ArrayList(listQ.size());
                for (d25 d25Var : listQ) {
                    ar2 ar2VarJ0 = ar2.J0(uq3Var2, kp8.a(oVar2, d25Var), z, qe0.v(d25Var));
                    o oVar3 = new o((is2) oVar2.l, new h93(oVar2, ar2VarJ0, d25Var, uq3Var2.l0().size()), (b73) oVar2.n);
                    Constructor constructor = d25Var.a;
                    Type[] genericParameterTypes = constructor.getGenericParameterTypes();
                    genericParameterTypes.getClass();
                    if (genericParameterTypes.length == 0) {
                        listD = lq1.k;
                    } else {
                        Class declaringClass = constructor.getDeclaringClass();
                        if (declaringClass.getDeclaringClass() != null && !Modifier.isStatic(declaringClass.getModifiers())) {
                            genericParameterTypes = (Type[]) ix.C0(genericParameterTypes, 1, genericParameterTypes.length);
                        }
                        Annotation[][] parameterAnnotations = constructor.getParameterAnnotations();
                        if (parameterAnnotations.length < genericParameterTypes.length) {
                            lw.o("Illegal generic signature: ", constructor);
                            return null;
                        }
                        if (parameterAnnotations.length > genericParameterTypes.length) {
                            parameterAnnotations = (Annotation[][]) ix.C0(parameterAnnotations, parameterAnnotations.length - genericParameterTypes.length, parameterAnnotations.length);
                        }
                        listD = d25Var.d(genericParameterTypes, parameterAnnotations, constructor.isVarArgs());
                    }
                    qh0 qh0VarU = c93.u(oVar3, ar2VarJ0, listD);
                    List listL0 = uq3Var2.l0();
                    listL0.getClass();
                    ArrayList typeParameters = d25Var.getTypeParameters();
                    ArrayList arrayList4 = new ArrayList(js0.p0(typeParameters, 10));
                    Iterator it = typeParameters.iterator();
                    while (it.hasNext()) {
                        q83 q83Var2 = q83Var;
                        tj6 tj6VarU = ((wj6) oVar3.m).U((o25) it.next());
                        tj6VarU.getClass();
                        arrayList4.add(tj6VarU);
                        q83Var = q83Var2;
                    }
                    ar2VarJ0.H0((List) qh0VarU.c, qa8.b(d25Var.e()), is0.T0(listL0, arrayList4));
                    ar2VarJ0.z0(false);
                    ar2VarJ0.A0(qh0VarU.b);
                    ar2VarJ0.B0(uq3Var2.Z());
                    arrayList3.add(ar2VarJ0);
                    q83Var = q83Var;
                    z = false;
                }
                q83 q83Var3 = q83Var;
                boolean zG = a25Var2.g();
                Class cls2 = a25Var2.a;
                ik6 ik6Var2 = ik6.l;
                if (zG) {
                    Object obj = oVar2.l;
                    ar2 ar2VarJ1 = ar2.J0(uq3Var2, vnVar, true, qe0.v(a25Var2));
                    ArrayList<m25> arrayListF = a25Var2.f();
                    ArrayList arrayList5 = new ArrayList(arrayListF.size());
                    boolean z2 = false;
                    Object obj2 = null;
                    qs2 qs2VarA = nm8.a(ik6Var2, false, null, 6);
                    int i = 0;
                    for (m25 m25Var : arrayListF) {
                        ArrayList arrayList6 = arrayList5;
                        Class cls3 = cls2;
                        ar2 ar2Var = ar2VarJ1;
                        arrayList6.add(new up6(ar2Var, null, i, vnVar, m25Var.c(), ((oz5) oVar2.o).O(m25Var.f(), qs2VarA), false, false, false, null, qe0.v(m25Var)));
                        arrayList3 = arrayList3;
                        arrayList5 = arrayList6;
                        ar2VarJ1 = ar2Var;
                        i++;
                        a25Var2 = a25Var2;
                        cls2 = cls3;
                        qs2VarA = qs2VarA;
                        uq3Var2 = uq3Var2;
                        ik6Var2 = ik6Var2;
                        z2 = false;
                        obj2 = null;
                    }
                    a25Var = a25Var2;
                    uq3Var = uq3Var2;
                    cls = cls2;
                    ik6Var = ik6Var2;
                    ArrayList arrayList7 = arrayList5;
                    qp0 qp0Var = ar2VarJ1;
                    arrayList = arrayList3;
                    qp0Var.A0(z2);
                    uf1 uf1VarE = uq3Var.e();
                    uf1VarE.getClass();
                    if (uf1VarE.equals(gr2.b)) {
                        uf1VarE = gr2.c;
                        uf1VarE.getClass();
                    }
                    qp0Var.G0(arrayList7, uf1VarE);
                    qp0Var.z0(z2);
                    qp0Var.B0(uq3Var.Z());
                    String strA = tq8.a(qp0Var, 2);
                    if (arrayList.isEmpty()) {
                        arrayList.add(qp0Var);
                        Object obj3 = oVar.l;
                    } else {
                        Iterator it2 = arrayList.iterator();
                        do {
                            if (!it2.hasNext()) {
                                arrayList.add(qp0Var);
                                Object obj4 = oVar.l;
                            }
                        } while (!tq8.a((qp0) it2.next(), 2).equals(strA));
                    }
                } else {
                    a25Var = a25Var2;
                    uq3Var = uq3Var2;
                    cls = cls2;
                    arrayList = arrayList3;
                    ik6Var = ik6Var2;
                }
                uq3Var.getClass();
                oVar.getClass();
                nr5 nr5Var = ((is2) oVar.l).k;
                if (arrayList.isEmpty()) {
                    boolean zIsAnnotation = cls.isAnnotation();
                    cls.isInterface();
                    if (zIsAnnotation) {
                        Object obj5 = oVar2.l;
                        oz5 oz5Var = (oz5) oVar2.o;
                        uq3 uq3Var3 = uq3Var;
                        ?? J0 = ar2.J0(uq3Var3, vnVar, true, qe0.v(a25Var));
                        if (zIsAnnotation) {
                            List listD2 = a25Var.d();
                            arrayList2 = new ArrayList(listD2.size());
                            qs2 qs2VarA2 = nm8.a(ik6Var, true, null, 6);
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList<j25> arrayList9 = new ArrayList();
                            for (Object obj6 : listD2) {
                                if (qp2.o(((j25) obj6).c(), sv2.b)) {
                                    arrayList8.add(obj6);
                                } else {
                                    arrayList9.add(obj6);
                                }
                            }
                            arrayList8.size();
                            j25 j25Var = (j25) is0.F0(arrayList8);
                            if (j25Var != null) {
                                n25 n25VarF = j25Var.f();
                                if (n25VarF instanceof u15) {
                                    u15 u15Var = (u15) n25VarF;
                                    gh4Var = new gh4(oz5Var.N(u15Var, qs2VarA2, true), oz5Var.O(u15Var.b, qs2VarA2));
                                } else {
                                    gh4Var = new gh4(oz5Var.O(n25VarF, qs2VarA2), null);
                                }
                                ?? r10 = q83Var3;
                                r10.v(arrayList2, J0, 0, j25Var, (s43) gh4Var.k, (s43) gh4Var.l);
                                r8 = r10;
                            } else {
                                r8 = q83Var3;
                            }
                            int i2 = j25Var != null ? 1 : 0;
                            int i3 = 0;
                            for (j25 j25Var2 : arrayList9) {
                                r8.v(arrayList2, J0, i3 + i2, j25Var2, oz5Var.O(j25Var2.f(), qs2VarA2), null);
                                i3++;
                            }
                        } else {
                            arrayList2 = Collections.EMPTY_LIST;
                        }
                        J0.A0(false);
                        uf1 uf1VarE2 = uq3Var3.e();
                        uf1VarE2.getClass();
                        if (uf1VarE2.equals(gr2.b)) {
                            uf1VarE2 = gr2.c;
                            uf1VarE2.getClass();
                        }
                        J0.G0(arrayList2, uf1VarE2);
                        J0.z0(true);
                        J0.B0(uq3Var3.Z());
                        r9 = J0;
                    } else {
                        r9 = 0;
                    }
                    listX = qp2.X(r9);
                } else {
                    listX = arrayList;
                }
                return is0.j1(nr5Var.f(oVar, listX));
            default:
                this.m.n.getClass();
                oVar.getClass();
                return is0.n1(new ArrayList());
        }
    }

    public n83(q83 q83Var, o oVar) {
        this.m = q83Var;
        this.l = oVar;
    }
}
