package com.aibrowser.runtime;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class kp6 implements jk0 {
    public final jk0 a;
    public final boolean b;
    public final os5 c;

    /* JADX WARN: Code duplicated, block: B:100:0x0183  */
    /* JADX WARN: Code duplicated, block: B:102:0x0195  */
    /* JADX WARN: Code duplicated, block: B:108:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:113:0x01c0 A[LOOP:2: B:111:0x01ba->B:113:0x01c0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:124:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:125:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:127:0x0200  */
    /* JADX WARN: Code duplicated, block: B:131:0x020a  */
    /* JADX WARN: Code duplicated, block: B:145:0x0153 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:146:0x014d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:147:? A[LOOP:3: B:83:0x0139->B:147:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:148:0x0088 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:149:0x00ad A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:150:? A[LOOP:4: B:39:0x009b->B:150:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x006e  */
    /* JADX WARN: Code duplicated, block: B:27:0x007d  */
    /* JADX WARN: Code duplicated, block: B:29:0x0083  */
    /* JADX WARN: Code duplicated, block: B:32:0x0088 A[EDGE_INSN: B:32:0x0088->B:52:0x00c3 BREAK  A[LOOP:4: B:39:0x009b->B:150:?]] */
    /* JADX WARN: Code duplicated, block: B:33:0x008a  */
    /* JADX WARN: Code duplicated, block: B:35:0x0090  */
    /* JADX WARN: Code duplicated, block: B:38:0x0097  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:48:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:58:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:61:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:64:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:69:0x0103  */
    /* JADX WARN: Code duplicated, block: B:73:0x0112  */
    /* JADX WARN: Code duplicated, block: B:82:0x0135  */
    /* JADX WARN: Code duplicated, block: B:85:0x013f  */
    /* JADX WARN: Code duplicated, block: B:91:0x015b  */
    /* JADX WARN: Code duplicated, block: B:92:0x0161  */
    /* JADX WARN: Code duplicated, block: B:97:0x016f  */
    public kp6(jk0 jk0Var, r25 r25Var, List list, boolean z) {
        Class clsF;
        Method declaredMethod;
        boolean z2;
        qz2 qz2Var;
        int i;
        List listG;
        Iterator it;
        yy2 yy2VarD;
        oy2 oy2Var;
        ArrayList arrayList;
        pp0 pp0VarD;
        boolean z3;
        List listR;
        Iterator it2;
        int size;
        int i2;
        int i3;
        int size2;
        boolean z4;
        yn2 yn2VarR;
        Method[] methodArr;
        int i4;
        Iterator it3;
        os5 os5Var;
        Member memberB;
        Class<?> declaringClass;
        boolean z5;
        Method methodB;
        Class clsF2;
        gy2 gy2Var;
        gy2 gy2Var2;
        a03 a03VarS;
        this.a = jk0Var;
        this.b = z;
        a03 a03VarK = r25Var.k();
        boolean z6 = r25Var instanceof u25;
        if ((z6 && ((u25) r25Var).i() && (a03VarS = uo6.s(a03VarK)) != null && wa8.c(a03VarS)) || (clsF = wa8.f(a03VarK)) == null) {
            declaredMethod = null;
        } else {
            try {
                declaredMethod = clsF.getDeclaredMethod("box-impl", wa8.b(clsF, r25Var).getReturnType());
                declaredMethod.getClass();
            } catch (NoSuchMethodException unused) {
                bv1.m("No box method found in inline class: ", clsF, " (calling ", r25Var);
                throw null;
            }
        }
        if (r25Var instanceof tz2) {
            yz2 yz2VarS = ((tz2) r25Var).S();
            yz2VarS.getClass();
            if (wa8.d((w25) yz2VarS)) {
                os5Var = new os5(yn2.n, new Method[0], declaredMethod);
            } else {
                z2 = jk0Var instanceof wk0;
                qz2Var = qz2.k;
                i = -1;
                if (z2 || ((wk0) jk0Var).f) {
                    if (!t25.f(r25Var)) {
                        listG = r25Var.g();
                        if (listG != null || !listG.isEmpty()) {
                            it = listG.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (((rz2) it.next()).h() == qz2Var) {
                                        yy2VarD = r25Var.D();
                                        if (yy2VarD instanceof oy2) {
                                            oy2Var = (oy2) yy2VarD;
                                        } else {
                                            oy2Var = null;
                                        }
                                        if (oy2Var != null || !oy2Var.B()) {
                                            i = 1;
                                            break;
                                        }
                                    }
                                }
                                i = 0;
                                break;
                            }
                        }
                        i = 0;
                        break;
                    }
                    if (!(jk0Var instanceof v60)) {
                        i = 0;
                        break;
                    }
                }
                this.a.b();
                arrayList = new ArrayList();
                pp0VarD = r25Var.D();
                if (!t25.f(r25Var) && (pp0VarD instanceof gy2)) {
                    gy2Var2 = (gy2) pp0VarD;
                    if (gy2Var2.B()) {
                        arrayList.add(uy2.a(gy2Var2));
                    }
                }
                if (t25.f(r25Var)) {
                    if (pp0VarD instanceof gy2) {
                        gy2Var = (gy2) pp0VarD;
                    } else {
                        gy2Var = null;
                    }
                    if (gy2Var == null && gy2Var.o()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                } else {
                    z3 = false;
                }
                for (rz2 rz2Var : r25Var.r()) {
                    if (rz2Var.h() == qz2Var || z3) {
                        arrayList.add(rz2Var.getType());
                    }
                }
                listR = r25Var.r();
                if (listR == null && listR.isEmpty()) {
                    size = arrayList.size();
                    break;
                }
                it2 = listR.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (((rz2) it2.next()).h() == qz2.m) {
                            size = arrayList.size() - 1;
                            break;
                        }
                    } else {
                        size = arrayList.size();
                        break;
                    }
                }
                if (this.b) {
                    i2 = ((size + 31) / 32) + 1;
                } else {
                    i2 = 0;
                }
                if (z6 || !((u25) r25Var).i()) {
                    i3 = 0;
                } else {
                    i3 = 1;
                }
                size2 = arrayList.size() + i + i2 + i3;
                z4 = this.b;
                if (a().size() == size2) {
                    StringBuilder sb = new StringBuilder("Inconsistent number of parameters in the descriptor and Java reflection object: ");
                    sb.append(this.a.a().size());
                    sb.append(" != ");
                    sb.append(size2);
                    sb.append("\nCalling: ");
                    sb.append(r25Var);
                    List listA = this.a.a();
                    sb.append("\nParameter types: ");
                    sb.append(listA);
                    sb.append(")\nDefault: ");
                    sb.append(z4);
                    throw new h31(sb.toString());
                }
                yn2VarR = et2.R(Math.max(i, 0), arrayList.size() + i);
                methodArr = new Method[size2];
                for (i4 = 0; i4 < size2; i4++) {
                    int i5 = yn2VarR.k;
                    if (i4 <= yn2VarR.l || i5 > i4 || (clsF2 = wa8.f((a03) arrayList.get(i4 - i))) == null) {
                        methodB = null;
                    } else {
                        methodB = wa8.b(clsF2, r25Var);
                    }
                    methodArr[i4] = methodB;
                }
                it3 = list.iterator();
                while (it3.hasNext()) {
                    methodArr[((Number) it3.next()).intValue()] = null;
                }
                pp0 pp0VarD2 = r25Var.D();
                if (!t25.f(r25Var) && (pp0VarD2 instanceof gy2) && ((gy2) pp0VarD2).B() && (memberB = this.a.b()) != null) {
                    declaringClass = memberB.getDeclaringClass();
                    if (declaringClass == null) {
                        z5 = false;
                    } else {
                        z5 = !f35.a.b(declaringClass).B();
                    }
                    if (z5) {
                        methodArr[0] = null;
                    }
                }
                os5Var = new os5(yn2VarR, methodArr, declaredMethod);
            }
        } else {
            z2 = jk0Var instanceof wk0;
            qz2Var = qz2.k;
            i = -1;
            if (z2) {
                if (!t25.f(r25Var)) {
                    listG = r25Var.g();
                    if (listG != null) {
                        it = listG.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (((rz2) it.next()).h() == qz2Var) {
                                    yy2VarD = r25Var.D();
                                    if (yy2VarD instanceof oy2) {
                                        oy2Var = (oy2) yy2VarD;
                                    } else {
                                        oy2Var = null;
                                    }
                                    if (oy2Var != null) {
                                    }
                                    i = 1;
                                    break;
                                }
                            }
                            i = 0;
                            break;
                        }
                    }
                    it = listG.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (((rz2) it.next()).h() == qz2Var) {
                                yy2VarD = r25Var.D();
                                if (yy2VarD instanceof oy2) {
                                    oy2Var = (oy2) yy2VarD;
                                } else {
                                    oy2Var = null;
                                }
                                if (oy2Var != null) {
                                }
                                i = 1;
                                break;
                            }
                        }
                        i = 0;
                        break;
                    }
                }
                if (!(jk0Var instanceof v60)) {
                    i = 0;
                    break;
                }
            } else {
                if (!t25.f(r25Var)) {
                    listG = r25Var.g();
                    if (listG != null) {
                        it = listG.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (((rz2) it.next()).h() == qz2Var) {
                                    yy2VarD = r25Var.D();
                                    if (yy2VarD instanceof oy2) {
                                        oy2Var = (oy2) yy2VarD;
                                    } else {
                                        oy2Var = null;
                                    }
                                    if (oy2Var != null) {
                                    }
                                    i = 1;
                                    break;
                                }
                            }
                            i = 0;
                            break;
                        }
                    }
                    it = listG.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (((rz2) it.next()).h() == qz2Var) {
                                yy2VarD = r25Var.D();
                                if (yy2VarD instanceof oy2) {
                                    oy2Var = (oy2) yy2VarD;
                                } else {
                                    oy2Var = null;
                                }
                                if (oy2Var != null) {
                                }
                                i = 1;
                                break;
                            }
                        }
                        i = 0;
                        break;
                    }
                }
                if (!(jk0Var instanceof v60)) {
                    i = 0;
                    break;
                }
            }
            this.a.b();
            arrayList = new ArrayList();
            pp0VarD = r25Var.D();
            if (!t25.f(r25Var)) {
                gy2Var2 = (gy2) pp0VarD;
                if (gy2Var2.B()) {
                    arrayList.add(uy2.a(gy2Var2));
                }
            }
            if (t25.f(r25Var)) {
                z3 = false;
            } else {
                if (pp0VarD instanceof gy2) {
                    gy2Var = (gy2) pp0VarD;
                } else {
                    gy2Var = null;
                }
                if (gy2Var == null) {
                    z3 = false;
                } else {
                    z3 = false;
                }
            }
            while (r7.hasNext()) {
                if (rz2Var.h() == qz2Var) {
                }
                arrayList.add(rz2Var.getType());
            }
            listR = r25Var.r();
            if (listR == null) {
                it2 = listR.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (((rz2) it2.next()).h() == qz2.m) {
                            size = arrayList.size() - 1;
                            break;
                        }
                    } else {
                        size = arrayList.size();
                        break;
                    }
                }
            } else {
                it2 = listR.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (((rz2) it2.next()).h() == qz2.m) {
                            size = arrayList.size() - 1;
                            break;
                        }
                    } else {
                        size = arrayList.size();
                        break;
                    }
                }
            }
            if (this.b) {
                i2 = ((size + 31) / 32) + 1;
            } else {
                i2 = 0;
            }
            if (z6) {
                i3 = 0;
            } else {
                i3 = 0;
            }
            size2 = arrayList.size() + i + i2 + i3;
            z4 = this.b;
            if (a().size() == size2) {
                StringBuilder sb2 = new StringBuilder("Inconsistent number of parameters in the descriptor and Java reflection object: ");
                sb2.append(this.a.a().size());
                sb2.append(" != ");
                sb2.append(size2);
                sb2.append("\nCalling: ");
                sb2.append(r25Var);
                List listA2 = this.a.a();
                sb2.append("\nParameter types: ");
                sb2.append(listA2);
                sb2.append(")\nDefault: ");
                sb2.append(z4);
                throw new h31(sb2.toString());
            }
            yn2VarR = et2.R(Math.max(i, 0), arrayList.size() + i);
            methodArr = new Method[size2];
            while (i4 < size2) {
                int i6 = yn2VarR.k;
                if (i4 <= yn2VarR.l) {
                    methodB = null;
                } else {
                    methodB = null;
                }
                methodArr[i4] = methodB;
            }
            it3 = list.iterator();
            while (it3.hasNext()) {
                methodArr[((Number) it3.next()).intValue()] = null;
            }
            pp0 pp0VarD3 = r25Var.D();
            if (!t25.f(r25Var)) {
                declaringClass = memberB.getDeclaringClass();
                if (declaringClass == null) {
                    z5 = false;
                } else {
                    z5 = !f35.a.b(declaringClass).B();
                }
                if (z5) {
                    methodArr[0] = null;
                }
            }
            os5Var = new os5(yn2VarR, methodArr, declaredMethod);
        }
        this.c = os5Var;
    }

    @Override // com.aibrowser.runtime.jk0
    public final List a() {
        return this.a.a();
    }

    @Override // com.aibrowser.runtime.jk0
    public final Member b() {
        return this.a.b();
    }

    @Override // com.aibrowser.runtime.jk0
    public final boolean c() {
        return this.a instanceof uk0;
    }

    @Override // com.aibrowser.runtime.jk0
    public final Object d(Object[] objArr) throws IllegalAccessException, InvocationTargetException {
        Object objInvoke;
        Method method;
        objArr.getClass();
        os5 os5Var = this.c;
        yn2 yn2Var = (yn2) os5Var.a;
        Method[] methodArr = (Method[]) os5Var.b;
        Method method2 = (Method) os5Var.c;
        int length = objArr.length;
        Object[] objArr2 = new Object[length];
        for (int i = 0; i < length; i++) {
            Object objF = objArr[i];
            int i2 = yn2Var.k;
            if (i <= yn2Var.l && i2 <= i && (method = methodArr[i]) != null) {
                if (objF != null) {
                    objF = method.invoke(objF, null);
                } else {
                    Class<?> returnType = method.getReturnType();
                    returnType.getClass();
                    objF = uo6.f(returnType);
                }
            }
            objArr2[i] = objF;
        }
        Object objD = this.a.d(objArr2);
        return (objD == e31.k || method2 == null || (objInvoke = method2.invoke(null, objD)) == null) ? objD : objInvoke;
    }

    @Override // com.aibrowser.runtime.jk0
    public final Type k() {
        return this.a.k();
    }
}
