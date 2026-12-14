package com.aibrowser.runtime;

import android.content.Context;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class nr5 implements yv5, jr0, sb7, eo1, n44 {
    @Override // com.aibrowser.runtime.n44
    public void B0(Exception exc) {
        Log.e("OptionalModuleUtils", "Failed to request modules install request", exc);
    }

    @Override // com.aibrowser.runtime.jr0
    public long a() {
        return System.currentTimeMillis();
    }

    @Override // com.aibrowser.runtime.eo1
    public do1 b(Context context, String str, co1 co1Var) {
        do1 do1Var = new do1((byte) 0);
        int iA = co1Var.a(context, str, true);
        do1Var.c = iA;
        if (iA != 0) {
            do1Var.d = 1;
            return do1Var;
        }
        int iB = co1Var.b(context, str);
        do1Var.b = iB;
        if (iB != 0) {
            do1Var.d = -1;
        }
        return do1Var;
    }

    @Override // com.aibrowser.runtime.sb7
    public String c(Object obj) {
        return ((nd7) obj).k;
    }

    public s43 d(zq2 zq2Var, ak0 ak0Var, boolean z, o oVar, on onVar, gj6 gj6Var, boolean z2, k82 k82Var) {
        qr5 qr5Var = new qr5(ak0Var, z, oVar, onVar, false);
        s43 s43Var = (s43) k82Var.A(zq2Var);
        Collection collectionR = zq2Var.r();
        collectionR.getClass();
        Collection<ck0> collection = collectionR;
        ArrayList arrayList = new ArrayList(js0.p0(collection, 10));
        for (ck0 ck0Var : collection) {
            ck0Var.getClass();
            arrayList.add((s43) k82Var.A(ck0Var));
        }
        return e(qr5Var, s43Var, arrayList, gj6Var, z2);
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:110:0x022b  */
    /* JADX WARN: Code duplicated, block: B:112:0x0244  */
    /* JADX WARN: Code duplicated, block: B:113:0x024b  */
    /* JADX WARN: Code duplicated, block: B:115:0x0251  */
    /* JADX WARN: Code duplicated, block: B:117:0x0258  */
    /* JADX WARN: Code duplicated, block: B:120:0x025f  */
    /* JADX WARN: Code duplicated, block: B:122:0x0269  */
    /* JADX WARN: Code duplicated, block: B:123:0x0271  */
    /* JADX WARN: Code duplicated, block: B:125:0x0283  */
    /* JADX WARN: Code duplicated, block: B:129:0x0295  */
    /* JADX WARN: Code duplicated, block: B:140:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:145:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:147:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:148:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:152:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:158:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:161:0x02f4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:162:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:163:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:165:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:166:0x0305 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:167:0x0307  */
    /* JADX WARN: Code duplicated, block: B:168:0x030a  */
    /* JADX WARN: Code duplicated, block: B:170:0x030d  */
    /* JADX WARN: Code duplicated, block: B:171:0x0312  */
    /* JADX WARN: Code duplicated, block: B:179:0x0322  */
    /* JADX WARN: Code duplicated, block: B:186:0x0337  */
    /* JADX WARN: Code duplicated, block: B:189:0x033b  */
    /* JADX WARN: Code duplicated, block: B:192:0x0340  */
    /* JADX WARN: Code duplicated, block: B:196:0x034b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:197:0x034d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:199:0x0350  */
    /* JADX WARN: Code duplicated, block: B:202:0x035b  */
    /* JADX WARN: Code duplicated, block: B:204:0x0361  */
    /* JADX WARN: Code duplicated, block: B:207:0x0366  */
    /* JADX WARN: Code duplicated, block: B:208:0x036d  */
    /* JADX WARN: Code duplicated, block: B:210:0x0371  */
    /* JADX WARN: Code duplicated, block: B:211:0x0378  */
    /* JADX WARN: Code duplicated, block: B:213:0x037c  */
    /* JADX WARN: Code duplicated, block: B:215:0x0381  */
    /* JADX WARN: Code duplicated, block: B:217:0x0387  */
    /* JADX WARN: Code duplicated, block: B:219:0x038b  */
    /* JADX WARN: Code duplicated, block: B:222:0x0392  */
    /* JADX WARN: Code duplicated, block: B:35:0x0109 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x010b  */
    /* JADX WARN: Code duplicated, block: B:37:0x010d  */
    /* JADX WARN: Code duplicated, block: B:405:0x020d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:408:0x0203 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x0112  */
    /* JADX WARN: Code duplicated, block: B:414:0x02b9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x011b  */
    /* JADX WARN: Code duplicated, block: B:43:0x011e  */
    /* JADX WARN: Code duplicated, block: B:52:0x013f  */
    /* JADX WARN: Code duplicated, block: B:54:0x014c  */
    /* JADX WARN: Code duplicated, block: B:57:0x015b  */
    /* JADX WARN: Code duplicated, block: B:58:0x015d  */
    /* JADX WARN: Code duplicated, block: B:61:0x0161 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x0163  */
    /* JADX WARN: Code duplicated, block: B:67:0x016f  */
    /* JADX WARN: Code duplicated, block: B:72:0x018f  */
    /* JADX WARN: Code duplicated, block: B:74:0x019e  */
    /* JADX WARN: Code duplicated, block: B:75:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:77:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:79:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:81:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:89:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:92:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:94:0x01ec  */
    /* JADX WARN: Multi-variable type inference failed */
    public s43 e(qr5 qr5Var, s43 s43Var, List list, gj6 gj6Var, boolean z) {
        boolean z2;
        boolean z3;
        ArrayList arrayList;
        boolean z4;
        lq1 lq1Var;
        Iterable iterableR0;
        tj6 tj6VarR;
        boolean z5;
        qn qnVar;
        Iterator it;
        vx6 vx6Var;
        boolean zHasNext;
        Iterable iterable;
        s45 s45Var;
        vm vmVar;
        xs3 xs3Var;
        xs3 xs3Var2;
        qn qnVar2;
        a2 a2Var;
        Iterator it2;
        vx6 vx6Var2;
        o oVar;
        vx6 vx6Var3;
        vx6 vx6VarB;
        vx6 vx6VarA;
        Object obj;
        boolean z6;
        vx6 vx6VarB2;
        us2 us2Var;
        e14 e14Var;
        xs3 xs3Var3;
        boolean z7;
        boolean z8;
        Object obj2;
        Object obj3;
        boolean z9;
        e14 e14Var2;
        Enum r5;
        Object obj4;
        xs3 xs3Var4;
        boolean z10;
        boolean z11;
        Object next;
        vx6 vx6VarG;
        Object objI;
        s45 s45VarH;
        a2 a2Var2;
        vx6 vx6VarG2;
        boolean z12;
        c62 c62VarD;
        xs3 xs3Var5;
        vx6 vx6Var4;
        boolean z13;
        Iterable iterable2;
        wn annotations;
        zr5 zr5VarG;
        zi6 zi6VarX;
        k02 k02VarF;
        vm vmVar2;
        boolean z14;
        xs3 xs3Var6;
        Object us2Var2;
        w43 w43Var;
        Object objD;
        mk6 mk6VarA;
        vm vmVar3 = (vm) qr5Var.c;
        o oVar2 = (o) qr5Var.d;
        boolean z15 = qr5Var.a;
        s43Var.getClass();
        ArrayList arrayListE = qr5Var.e(s43Var);
        ArrayList arrayList2 = new ArrayList(js0.p0(list, 10));
        Iterator it3 = list.iterator();
        while (it3.hasNext()) {
            arrayList2.add(qr5Var.e((w43) it3.next()));
        }
        if (!z15 || list.isEmpty()) {
            z2 = false;
            break;
        }
        Iterator it4 = list.iterator();
        while (true) {
            if (!it4.hasNext()) {
                z2 = false;
                break;
            }
            w43 w43Var2 = (w43) it4.next();
            w43Var2.getClass();
            if (!((bz3) ((is2) oVar2.l).l).a(s43Var, (s43) w43Var2)) {
                z2 = true;
                break;
            }
        }
        int size = arrayListE.size();
        us2[] us2VarArr = new us2[size];
        int i = 0;
        while (i < size) {
            b73 b73VarT = hw2.t(fc3.l, new mm3((byte) 2, i, qr5Var, arrayListE));
            us2 us2Var3 = us2.f;
            if (i <= 0 || !z2) {
                c2 c2Var = (c2) arrayListE.get(i);
                cr2 cr2Var = (cr2) b73VarT.getValue();
                w43 w43Var3 = c2Var.a;
                vj6 vj6Var = c2Var.c;
                z3 = z15;
                e14 e14Var3 = e14.k;
                xs3 xs3Var7 = xs3.l;
                arrayList = arrayList2;
                xs3 xs3Var8 = xs3.k;
                e14 e14Var4 = e14.l;
                Object obj5 = e14.m;
                vx6 vx6Var5 = null;
                if (w43Var3 != null) {
                    if (vj6Var == null) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    lq1Var = lq1.k;
                    if (w43Var3 != null) {
                        iterableR0 = ((s43) w43Var3).getAnnotations();
                    } else {
                        iterableR0 = lq1Var;
                    }
                    if (w43Var3 == null) {
                        tj6VarR = null;
                    } else {
                        zr5VarG = xc8.g(w43Var3);
                        if (zr5VarG == null && ((k02VarF = xc8.f(w43Var3)) == null || (zr5VarG = xc8.N(k02VarF)) == null)) {
                            zr5 zr5VarG2 = xc8.g(w43Var3);
                            zr5VarG2.getClass();
                            zr5VarG = zr5VarG2;
                        }
                        zi6VarX = xc8.X(zr5VarG);
                        if (zi6VarX != null) {
                            tj6VarR = xc8.r(zi6VarX);
                        } else {
                            tj6VarR = null;
                        }
                    }
                    if (((on) qr5Var.e) == on.TYPE_PARAMETER_BOUNDS) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (z4) {
                        if (!z5) {
                            Object obj6 = oVar2.l;
                        }
                        if (vmVar3 != null || (annotations = vmVar3.getAnnotations()) == null) {
                            iterable2 = lq1Var;
                        } else {
                            iterable2 = annotations;
                        }
                        iterableR0 = is0.R0(iterable2, iterableR0);
                    }
                    qnVar = ((is2) oVar2.l).j;
                    LinkedHashMap linkedHashMap = qn.c;
                    it = iterableR0.iterator();
                    vx6Var = null;
                    while (true) {
                        zHasNext = it.hasNext();
                        iterable = iterableR0;
                        s45Var = s45.IGNORE;
                        if (zHasNext) {
                            vmVar = vmVar3;
                            xs3Var = xs3Var7;
                            xs3Var2 = xs3Var8;
                            break;
                        }
                        Object next2 = it.next();
                        next2.getClass();
                        xs3Var = xs3Var7;
                        c62VarD = qn.d(next2);
                        if (c62VarD == null) {
                            vmVar = vmVar3;
                            xs3Var2 = xs3Var8;
                        } else {
                            xs3Var2 = xs3Var8;
                            if (tv2.n.contains(c62VarD)) {
                                xs3Var5 = xs3Var2;
                            } else if (tv2.o.contains(c62VarD)) {
                                xs3Var5 = xs3Var;
                            } else {
                                vmVar = vmVar3;
                            }
                            vmVar = vmVar3;
                            s45 s45Var2 = (s45) ((m) qnVar.a.n).A(c62VarD);
                            s45Var2.getClass();
                            vx6Var4 = (s45Var2 == s45Var || s45Var2.a()) ? null : new vx6(xs3Var5, s45Var2.a());
                            if (vx6Var == null) {
                                vx6Var = vx6Var4;
                            } else {
                                boolean z16 = vx6Var.b;
                                if (vx6Var4 != null && !vx6Var4.equals(vx6Var) && (!(z13 = vx6Var4.b) || z16)) {
                                    if (z13 || !z16) {
                                        vx6Var = null;
                                        break;
                                    }
                                    vx6Var = vx6Var4;
                                }
                            }
                            xs3Var8 = xs3Var2;
                            iterableR0 = iterable;
                            xs3Var7 = xs3Var;
                            vmVar3 = vmVar;
                        }
                        if (vx6Var == null) {
                            vx6Var = vx6Var4;
                        } else {
                            boolean z17 = vx6Var.b;
                            if (vx6Var4 != null) {
                                continue;
                            }
                        }
                        xs3Var8 = xs3Var2;
                        iterableR0 = iterable;
                        xs3Var7 = xs3Var;
                        vmVar3 = vmVar;
                    }
                    qnVar2 = ((is2) oVar2.l).j;
                    a2Var = new a2(qr5Var, c2Var, (byte) 0);
                    it2 = iterable.iterator();
                    vx6Var2 = null;
                    while (true) {
                        if (it2.hasNext()) {
                            oVar = oVar2;
                            vx6Var3 = vx6Var5;
                            break;
                        }
                        next = it2.next();
                        next.getClass();
                        oVar = oVar2;
                        vx6VarG = qnVar2.g(next, ((Boolean) a2Var.A(next)).booleanValue());
                        if (vx6VarG != null) {
                            a2Var2 = a2Var;
                            vx6Var3 = vx6Var5;
                        } else {
                            objI = qnVar2.i(next);
                            if (objI == null) {
                                a2Var2 = a2Var;
                            } else {
                                s45VarH = qnVar2.h(next);
                                if (s45VarH == null) {
                                    s45VarH = ((qv2) qnVar2.a.m).a;
                                }
                                if (s45VarH == s45Var) {
                                    a2Var2 = a2Var;
                                    vx6VarG = vx6Var5;
                                    vx6Var3 = vx6VarG;
                                } else {
                                    a2Var2 = a2Var;
                                    vx6VarG2 = qnVar2.g(objI, ((Boolean) a2Var.A(objI)).booleanValue());
                                    if (vx6VarG2 != null) {
                                        boolean zA = s45VarH.a();
                                        vx6Var3 = vx6Var5;
                                        vx6VarG = vx6.a(vx6VarG2, vx6Var3, zA, 1);
                                    }
                                }
                            }
                            vx6Var3 = vx6Var5;
                            vx6VarG = vx6Var3;
                        }
                        if (vx6Var2 == null) {
                            vx6Var2 = vx6VarG;
                        } else {
                            boolean z18 = vx6Var2.b;
                            if (vx6VarG != null && !vx6VarG.equals(vx6Var2) && (!(z12 = vx6VarG.b) || z18)) {
                                if (z12 || !z18) {
                                    vx6Var2 = vx6Var3;
                                    break;
                                }
                                vx6Var2 = vx6VarG;
                            }
                        }
                        vx6Var5 = vx6Var3;
                        qnVar2 = qnVar2;
                        oVar2 = oVar;
                        a2Var = a2Var2;
                    }
                    if (vx6Var2 != null) {
                        obj4 = vx6Var2.a;
                        e14 e14Var5 = (e14) obj4;
                        if (vx6Var != null) {
                            xs3Var4 = (xs3) vx6Var.a;
                        } else {
                            xs3Var4 = vx6Var3;
                        }
                        if (obj4 == obj5 || tj6VarR == null) {
                            z10 = false;
                        } else {
                            z10 = true;
                        }
                        boolean z19 = vx6Var2.b;
                        if (vx6Var == null && vx6Var.b) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        us2Var = new us2(e14Var5, xs3Var4, z10, z19, z11);
                    } else {
                        if (tj6VarR != null) {
                            vx6VarB = qr5Var.b(tj6VarR);
                        } else {
                            vx6VarB = vx6Var3;
                        }
                        if (vx6VarB != null) {
                            vx6VarA = vx6.a(vx6VarB, obj5, false, 2);
                        } else if (cr2Var != null) {
                            vx6VarA = cr2Var.a;
                        } else {
                            vx6VarA = vx6Var3;
                        }
                        if (vx6VarB != null) {
                            obj = (e14) vx6VarB.a;
                        } else {
                            obj = vx6Var3;
                        }
                        if (obj == obj5 && (tj6VarR == null || cr2Var == null || !cr2Var.c)) {
                            z6 = false;
                        } else {
                            z6 = true;
                        }
                        if (vj6Var != null || (vx6VarB2 = qr5Var.b(vj6Var)) == null) {
                            vx6VarB2 = vx6Var3;
                        } else if (vx6VarB2.a == e14Var4) {
                            vx6VarB2 = vx6.a(vx6VarB2, e14Var3, false, 2);
                        }
                        if (vx6VarB2 != null) {
                            obj2 = vx6VarB2.a;
                            if (vx6VarA == null) {
                                vx6VarA = vx6VarB2;
                            } else {
                                obj3 = vx6VarA.a;
                                boolean z20 = vx6VarA.b;
                                z9 = vx6VarB2.b;
                                if (z9 || z20) {
                                    if (z9 && z20) {
                                        vx6VarA = vx6VarB2;
                                    } else {
                                        e14Var2 = (e14) obj2;
                                        r5 = (Enum) obj3;
                                        if (e14Var2.compareTo(r5) >= 0 && e14Var2.compareTo(r5) > 0) {
                                            vx6VarA = vx6VarB2;
                                        }
                                    }
                                }
                            }
                        }
                        if (vx6VarA != null) {
                            e14Var = (e14) vx6VarA.a;
                        } else {
                            e14Var = vx6Var3;
                        }
                        if (vx6Var != null) {
                            xs3Var3 = (xs3) vx6Var.a;
                        } else {
                            xs3Var3 = vx6Var3;
                        }
                        if (vx6VarA != null) {
                            z7 = true;
                            boolean z21 = vx6VarA.b;
                            if (vx6Var == null && vx6Var.b == z7) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            us2Var = new us2(e14Var, xs3Var3, z6, z21, z8);
                        } else {
                            z7 = true;
                        }
                        if (vx6Var == null) {
                            z8 = false;
                        } else {
                            z8 = false;
                        }
                        us2Var = new us2(e14Var, xs3Var3, z6, z21, z8);
                    }
                    us2Var3 = us2Var;
                } else {
                    if (vj6Var == null) {
                        mk6VarA = null;
                    } else {
                        if (!(vj6Var instanceof tj6)) {
                            StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                            sb.append(vj6Var);
                            sb.append(", ");
                            lw.e(gt2.i(f35.a, vj6Var.getClass(), sb));
                            return null;
                        }
                        yp6 yp6VarD = ((tj6) vj6Var).D();
                        yp6VarD.getClass();
                        mk6VarA = s98.a(yp6VarD);
                    }
                    if (mk6VarA == mk6.IN) {
                        vmVar = vmVar3;
                        oVar = oVar2;
                        xs3Var = xs3Var7;
                        xs3Var2 = xs3Var8;
                        vx6Var3 = null;
                    } else {
                        if (vj6Var == null) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        lq1Var = lq1.k;
                        if (w43Var3 != null) {
                            iterableR0 = ((s43) w43Var3).getAnnotations();
                        } else {
                            iterableR0 = lq1Var;
                        }
                        if (w43Var3 == null) {
                            tj6VarR = null;
                        } else {
                            zr5VarG = xc8.g(w43Var3);
                            if (zr5VarG == null) {
                                zr5 zr5VarG3 = xc8.g(w43Var3);
                                zr5VarG3.getClass();
                                zr5VarG = zr5VarG3;
                            }
                            zi6VarX = xc8.X(zr5VarG);
                            if (zi6VarX != null) {
                                tj6VarR = xc8.r(zi6VarX);
                            } else {
                                tj6VarR = null;
                            }
                        }
                        if (((on) qr5Var.e) == on.TYPE_PARAMETER_BOUNDS) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (z4) {
                            if (!z5) {
                                Object obj7 = oVar2.l;
                            }
                            if (vmVar3 != null) {
                                iterable2 = lq1Var;
                            } else {
                                iterable2 = lq1Var;
                            }
                            iterableR0 = is0.R0(iterable2, iterableR0);
                        }
                        qnVar = ((is2) oVar2.l).j;
                        LinkedHashMap linkedHashMap2 = qn.c;
                        it = iterableR0.iterator();
                        vx6Var = null;
                        while (true) {
                            zHasNext = it.hasNext();
                            iterable = iterableR0;
                            s45Var = s45.IGNORE;
                            if (zHasNext) {
                                vmVar = vmVar3;
                                xs3Var = xs3Var7;
                                xs3Var2 = xs3Var8;
                                break;
                            }
                            Object next3 = it.next();
                            next3.getClass();
                            xs3Var = xs3Var7;
                            c62VarD = qn.d(next3);
                            if (c62VarD == null) {
                                vmVar = vmVar3;
                                xs3Var2 = xs3Var8;
                            } else {
                                xs3Var2 = xs3Var8;
                                if (tv2.n.contains(c62VarD)) {
                                    xs3Var5 = xs3Var2;
                                } else if (tv2.o.contains(c62VarD)) {
                                    xs3Var5 = xs3Var;
                                } else {
                                    vmVar = vmVar3;
                                }
                                vmVar = vmVar3;
                                s45 s45Var3 = (s45) ((m) qnVar.a.n).A(c62VarD);
                                s45Var3.getClass();
                                if (s45Var3 == s45Var) {
                                }
                                if (vx6Var == null) {
                                    vx6Var = vx6Var4;
                                } else {
                                    boolean z110 = vx6Var.b;
                                    if (vx6Var4 != null) {
                                        continue;
                                    }
                                }
                                xs3Var8 = xs3Var2;
                                iterableR0 = iterable;
                                xs3Var7 = xs3Var;
                                vmVar3 = vmVar;
                            }
                            if (vx6Var == null) {
                                vx6Var = vx6Var4;
                            } else {
                                boolean z111 = vx6Var.b;
                                if (vx6Var4 != null) {
                                    continue;
                                }
                            }
                            xs3Var8 = xs3Var2;
                            iterableR0 = iterable;
                            xs3Var7 = xs3Var;
                            vmVar3 = vmVar;
                        }
                        qnVar2 = ((is2) oVar2.l).j;
                        a2Var = new a2(qr5Var, c2Var, (byte) 0);
                        it2 = iterable.iterator();
                        vx6Var2 = null;
                        while (true) {
                            if (it2.hasNext()) {
                                oVar = oVar2;
                                vx6Var3 = vx6Var5;
                                break;
                            }
                            next = it2.next();
                            next.getClass();
                            oVar = oVar2;
                            vx6VarG = qnVar2.g(next, ((Boolean) a2Var.A(next)).booleanValue());
                            if (vx6VarG != null) {
                                a2Var2 = a2Var;
                                vx6Var3 = vx6Var5;
                            } else {
                                objI = qnVar2.i(next);
                                if (objI == null) {
                                    a2Var2 = a2Var;
                                } else {
                                    s45VarH = qnVar2.h(next);
                                    if (s45VarH == null) {
                                        s45VarH = ((qv2) qnVar2.a.m).a;
                                    }
                                    if (s45VarH == s45Var) {
                                        a2Var2 = a2Var;
                                        vx6VarG = vx6Var5;
                                        vx6Var3 = vx6VarG;
                                    } else {
                                        a2Var2 = a2Var;
                                        vx6VarG2 = qnVar2.g(objI, ((Boolean) a2Var.A(objI)).booleanValue());
                                        if (vx6VarG2 != null) {
                                            boolean zA2 = s45VarH.a();
                                            vx6Var3 = vx6Var5;
                                            vx6VarG = vx6.a(vx6VarG2, vx6Var3, zA2, 1);
                                        }
                                    }
                                }
                                vx6Var3 = vx6Var5;
                                vx6VarG = vx6Var3;
                            }
                            if (vx6Var2 == null) {
                                vx6Var2 = vx6VarG;
                            } else {
                                boolean z112 = vx6Var2.b;
                                if (vx6VarG != null) {
                                    continue;
                                }
                            }
                            vx6Var5 = vx6Var3;
                            qnVar2 = qnVar2;
                            oVar2 = oVar;
                            a2Var = a2Var2;
                        }
                        if (vx6Var2 != null) {
                            obj4 = vx6Var2.a;
                            e14 e14Var6 = (e14) obj4;
                            if (vx6Var != null) {
                                xs3Var4 = (xs3) vx6Var.a;
                            } else {
                                xs3Var4 = vx6Var3;
                            }
                            if (obj4 == obj5) {
                                z10 = false;
                            } else {
                                z10 = false;
                            }
                            boolean z113 = vx6Var2.b;
                            if (vx6Var == null) {
                                z11 = false;
                            } else {
                                z11 = false;
                            }
                            us2Var = new us2(e14Var6, xs3Var4, z10, z113, z11);
                        } else {
                            if (tj6VarR != null) {
                                vx6VarB = qr5Var.b(tj6VarR);
                            } else {
                                vx6VarB = vx6Var3;
                            }
                            if (vx6VarB != null) {
                                vx6VarA = vx6.a(vx6VarB, obj5, false, 2);
                            } else if (cr2Var != null) {
                                vx6VarA = cr2Var.a;
                            } else {
                                vx6VarA = vx6Var3;
                            }
                            if (vx6VarB != null) {
                                obj = (e14) vx6VarB.a;
                            } else {
                                obj = vx6Var3;
                            }
                            if (obj == obj5) {
                                z6 = true;
                            } else {
                                z6 = true;
                            }
                            if (vj6Var != null) {
                                vx6VarB2 = vx6Var3;
                            } else {
                                vx6VarB2 = vx6Var3;
                            }
                            if (vx6VarB2 != null) {
                                obj2 = vx6VarB2.a;
                                if (vx6VarA == null) {
                                    vx6VarA = vx6VarB2;
                                } else {
                                    obj3 = vx6VarA.a;
                                    boolean z22 = vx6VarA.b;
                                    z9 = vx6VarB2.b;
                                    if (z9) {
                                        if (z9) {
                                            e14Var2 = (e14) obj2;
                                            r5 = (Enum) obj3;
                                            if (e14Var2.compareTo(r5) >= 0) {
                                                vx6VarA = vx6VarB2;
                                            }
                                        } else {
                                            e14Var2 = (e14) obj2;
                                            r5 = (Enum) obj3;
                                            if (e14Var2.compareTo(r5) >= 0) {
                                                vx6VarA = vx6VarB2;
                                            }
                                        }
                                    } else if (z9) {
                                        e14Var2 = (e14) obj2;
                                        r5 = (Enum) obj3;
                                        if (e14Var2.compareTo(r5) >= 0) {
                                            vx6VarA = vx6VarB2;
                                        }
                                    } else {
                                        e14Var2 = (e14) obj2;
                                        r5 = (Enum) obj3;
                                        if (e14Var2.compareTo(r5) >= 0) {
                                            vx6VarA = vx6VarB2;
                                        }
                                    }
                                }
                            }
                            if (vx6VarA != null) {
                                e14Var = (e14) vx6VarA.a;
                            } else {
                                e14Var = vx6Var3;
                            }
                            if (vx6Var != null) {
                                xs3Var3 = (xs3) vx6Var.a;
                            } else {
                                xs3Var3 = vx6Var3;
                            }
                            if (vx6VarA != null) {
                                z7 = true;
                                if (vx6VarA.b) {
                                }
                                if (vx6Var == null) {
                                    z8 = false;
                                } else {
                                    z8 = false;
                                }
                                us2Var = new us2(e14Var, xs3Var3, z6, z21, z8);
                            } else {
                                z7 = true;
                            }
                            if (vx6Var == null) {
                                z8 = false;
                            } else {
                                z8 = false;
                            }
                            us2Var = new us2(e14Var, xs3Var3, z6, z21, z8);
                        }
                        us2Var3 = us2Var;
                    }
                }
                boolean z23 = us2Var3.d;
                ArrayList<us2> arrayList3 = new ArrayList();
                Iterator it5 = arrayList.iterator();
                while (it5.hasNext()) {
                    c2 c2Var2 = (c2) is0.G0(i, (List) it5.next());
                    if (c2Var2 == null || (w43Var = c2Var2.a) == null) {
                        us2Var2 = vx6Var3;
                    } else {
                        Object objD2 = qr5.d(w43Var);
                        if (objD2 == null) {
                            s43 s43VarB = v98.b((s43) w43Var);
                            objD = s43VarB != null ? qr5.d(s43VarB) : vx6Var3;
                        } else {
                            objD = objD2;
                        }
                        xs3 xs3VarC = qr5.c(w43Var);
                        Object objC = qr5.c(w43Var);
                        if (objC == null) {
                            s43 s43VarB2 = v98.b((s43) w43Var);
                            objC = s43VarB2 != null ? qr5.c(s43VarB2) : vx6Var3;
                        }
                        zr5 zr5VarG4 = xc8.g(w43Var);
                        us2Var2 = new us2(objD, xs3VarC, ((zr5VarG4 != null ? xc8.e(zr5VarG4) : vx6Var3) != null) || (((s43) w43Var).r0() instanceof q04), objD != objD2, objC != xs3VarC);
                    }
                    if (us2Var2 != null) {
                        arrayList3.add(us2Var2);
                    }
                }
                boolean z24 = i == 0 && z3;
                vmVar2 = vmVar;
                boolean z25 = i == 0 && (vmVar2 instanceof up6) && ((up6) vmVar2).t != null;
                xs3 xs3Var9 = us2Var3.b;
                e14 e14Var7 = us2Var3.a;
                ArrayList arrayList4 = new ArrayList();
                for (us2 us2Var4 : arrayList3) {
                    ArrayList arrayList5 = arrayList3;
                    e14 e14Var8 = us2Var4.d ? null : us2Var4.a;
                    if (e14Var8 != null) {
                        arrayList4.add(e14Var8);
                    }
                    arrayList3 = arrayList5;
                }
                ArrayList<us2> arrayList6 = arrayList3;
                Set setN1 = is0.n1(arrayList4);
                e14 e14Var9 = z23 ? null : e14Var7;
                e14 e14Var10 = e14Var9 == e14Var3 ? e14Var3 : (e14) i98.d(setN1, obj5, e14Var4, e14Var9, z24);
                if (e14Var10 == null) {
                    ArrayList arrayList7 = new ArrayList();
                    Iterator it6 = arrayList6.iterator();
                    while (it6.hasNext()) {
                        e14 e14Var11 = ((us2) it6.next()).a;
                        if (e14Var11 != null) {
                            arrayList7.add(e14Var11);
                        }
                    }
                    Set setN2 = is0.n1(arrayList7);
                    if (e14Var7 != e14Var3) {
                        e14Var3 = (e14) i98.d(setN2, obj5, e14Var4, e14Var7, z24);
                    }
                } else {
                    e14Var3 = e14Var10;
                }
                if (e14Var3 == null || z || (z25 && e14Var3 == e14Var4)) {
                    e14Var3 = null;
                }
                boolean z26 = e14Var3 != null && e14Var10 == null;
                if (e14Var3 != obj5) {
                    z14 = false;
                } else {
                    if (z23 != z26 || !us2Var3.c) {
                        if (!arrayList6.isEmpty()) {
                            Iterator it7 = arrayList6.iterator();
                            while (true) {
                                if (it7.hasNext()) {
                                    us2 us2Var5 = (us2) it7.next();
                                    if (us2Var5.d != z26 || !us2Var5.c) {
                                    }
                                }
                            }
                        }
                        z14 = false;
                    }
                    z14 = true;
                }
                ArrayList arrayList8 = new ArrayList();
                for (us2 us2Var6 : arrayList6) {
                    xs3 xs3Var10 = us2Var6.e ? null : us2Var6.b;
                    if (xs3Var10 != null) {
                        arrayList8.add(xs3Var10);
                    }
                }
                xs3 xs3Var11 = xs3Var2;
                xs3 xs3Var12 = xs3Var;
                xs3 xs3Var13 = (xs3) i98.d(is0.n1(arrayList8), xs3Var12, xs3Var11, us2Var3.e ? null : xs3Var9, z24);
                if (xs3Var13 == null) {
                    ArrayList arrayList9 = new ArrayList();
                    Iterator it8 = arrayList6.iterator();
                    while (it8.hasNext()) {
                        xs3 xs3Var14 = ((us2) it8.next()).b;
                        if (xs3Var14 != null) {
                            arrayList9.add(xs3Var14);
                        }
                    }
                    xs3Var6 = (xs3) i98.d(is0.n1(arrayList9), xs3Var12, xs3Var11, xs3Var9, z24);
                } else {
                    xs3Var6 = xs3Var13;
                }
                us2Var3 = new us2(e14Var3, xs3Var6, z14, z26, xs3Var6 != null && xs3Var13 == null);
            } else {
                oVar = oVar2;
                z3 = z15;
                arrayList = arrayList2;
                us2VarArr = us2VarArr;
                vmVar2 = vmVar3;
            }
            us2VarArr[i] = us2Var3;
            i++;
            z2 = z2;
            vmVar3 = vmVar2;
            z15 = z3;
            arrayListE = arrayListE;
            arrayList2 = arrayList;
            size = size;
            us2VarArr = us2VarArr;
            oVar2 = oVar;
        }
        return (s43) zs8.E0(s43Var.r0(), new a2(gj6Var, us2VarArr, (byte) 1), 0, qr5Var.b).m;
    }

    /* JADX WARN: Code duplicated, block: B:135:0x028f  */
    /* JADX WARN: Code duplicated, block: B:149:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:80:0x0175  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2, types: [com.aibrowser.runtime.ak0] */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r24v0, types: [com.aibrowser.runtime.nr5] */
    /* JADX WARN: Type inference failed for: r5v3, types: [com.aibrowser.runtime.ak0, com.aibrowser.runtime.ck0, com.aibrowser.runtime.f91] */
    /* JADX WARN: Type inference failed for: r5v4, types: [com.aibrowser.runtime.zq2] */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v38 */
    public ArrayList f(o oVar, Collection collection) {
        wn annotations;
        s43 type;
        as4 as4Var;
        gh4 gh4Var;
        int i;
        List list;
        vu4 vu4Var;
        hb3 hb3Var = hb3.L;
        oVar.getClass();
        Collection<??> collection2 = collection;
        int i2 = 10;
        ArrayList arrayList = new ArrayList(js0.p0(collection2, 10));
        for (?? V : collection2) {
            if (!(V instanceof zq2)) {
                i = i2;
            } else if (V.h() == 2 && V.s0().r().size() == 1) {
                i = 10;
            } else {
                pq0 pq0VarA = rf8.a(V);
                if (pq0VarA == null) {
                    annotations = ((l1) V).getAnnotations();
                } else {
                    m83 m83Var = pq0VarA instanceof m83 ? (m83) pq0VarA : null;
                    List list2 = m83Var != null ? (List) m83Var.u.getValue() : null;
                    if (list2 == null || list2.isEmpty()) {
                        annotations = ((l1) V).getAnnotations();
                    } else {
                        ArrayList arrayList2 = new ArrayList(js0.p0(list2, i2));
                        Iterator it = list2.iterator();
                        while (it.hasNext()) {
                            arrayList2.add(new j83(oVar, (q15) it.next(), true));
                        }
                        ArrayList arrayListR0 = is0.R0(((l1) V).getAnnotations(), arrayList2);
                        annotations = arrayListR0.isEmpty() ? pm8.m : new yn(arrayListR0, (byte) 0);
                    }
                }
                o oVarB = sd8.b(oVar, annotations);
                ?? r12 = (!(V instanceof hs2) || (vu4Var = ((uu4) V).G) == null || vu4Var.o) ? V : vu4Var;
                e73 e73VarU = V.U();
                on onVar = on.VALUE_PARAMETER;
                if (e73VarU != null) {
                    e92 e92Var = r12 instanceof e92 ? (e92) r12 : null;
                    up6 up6Var = e92Var != null ? (up6) e92Var.G(es2.P) : null;
                    type = d((zq2) V, up6Var, false, up6Var != null ? sd8.b(oVarB, up6Var.getAnnotations()) : oVarB, onVar, null, false, hb3.I);
                } else {
                    type = null;
                }
                es2 es2Var = V instanceof es2 ? (es2) V : null;
                if (es2Var != null) {
                    f91 f91VarQ = es2Var.q();
                    f91VarQ.getClass();
                    uq3 uq3Var = (uq3) f91VarQ;
                    String strA = tq8.a(es2Var, 3);
                    String str = os2.a;
                    aq0 aq0VarH = os2.h(tf1.g(uq3Var).a);
                    as4Var = (as4) zr4.d.get((aq0VarH != null ? iw2.c(aq0VarH) : kf8.a(uq3Var, vj8.y)) + '.' + strA);
                    if (as4Var != null) {
                        String str2 = as4Var.c;
                        if (str2 != null && !q06.c0(str2, "2.", false)) {
                            lw.r("Check failed.");
                            return null;
                        }
                        if (str2 != null) {
                            as4Var = as4Var.d;
                        }
                    } else {
                        as4Var = null;
                    }
                } else {
                    as4Var = null;
                }
                if (as4Var != null) {
                    as4Var.b.size();
                    ((es2) V).K().size();
                }
                boolean z = ((m) ((is2) oVar.l).m.n).A(fs2.a) == s45.STRICT && (V instanceof e92) && qp2.o(V.G(es2.Q), Boolean.TRUE);
                List<up6> listK = r12.K();
                listK.getClass();
                ArrayList arrayList3 = new ArrayList(js0.p0(listK, i2));
                for (up6 up6Var2 : listK) {
                    arrayList3.add(d((zq2) V, up6Var2, false, up6Var2 != null ? sd8.b(oVarB, up6Var2.getAnnotations()) : oVarB, onVar, (as4Var == null || (list = as4Var.b) == null) ? null : (gj6) is0.G0(up6Var2.p, list), z, new m(up6Var2, (byte) 29)));
                }
                su4 su4Var = V instanceof su4 ? (su4) V : null;
                zq2 zq2Var = (zq2) V;
                s43 s43VarD = d(zq2Var, r12, true, oVarB, (su4Var == null || !xl8.a(su4Var)) ? on.METHOD_RETURN_TYPE : on.FIELD, as4Var != null ? as4Var.a : null, false, hb3.J);
                s43 s43VarK = V.k();
                s43VarK.getClass();
                if (lk6.c(s43VarK, hb3Var, null)) {
                    gh4Var = new gh4(fm7.a, new ed1());
                } else {
                    e73 e73VarU2 = V.U();
                    if (e73VarU2 != null ? lk6.c(e73VarU2.getType(), hb3Var, null) : false) {
                        gh4Var = new gh4(fm7.a, new ed1());
                    } else {
                        List listK2 = V.K();
                        listK2.getClass();
                        if (!listK2.isEmpty()) {
                            Iterator it2 = listK2.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    s43 type2 = ((up6) it2.next()).getType();
                                    type2.getClass();
                                    if (lk6.c(type2, hb3Var, null)) {
                                        gh4Var = new gh4(fm7.a, new ed1());
                                    }
                                }
                            }
                        }
                        gh4Var = null;
                    }
                }
                if (type == null && s43VarD == null) {
                    if (!arrayList3.isEmpty()) {
                        Iterator it3 = arrayList3.iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                if (((s43) it3.next()) != null) {
                                }
                            } else if (gh4Var != null) {
                                i = 10;
                            }
                        }
                    } else if (gh4Var != null) {
                        i = 10;
                    }
                }
                if (type == null) {
                    e73 e73VarU3 = V.U();
                    type = e73VarU3 != null ? e73VarU3.getType() : null;
                }
                i = 10;
                ArrayList arrayList4 = new ArrayList(js0.p0(arrayList3, 10));
                int i3 = 0;
                for (Object obj : arrayList3) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        qp2.l0();
                        throw null;
                    }
                    s43 type3 = (s43) obj;
                    if (type3 == null) {
                        type3 = ((up6) V.K().get(i3)).getType();
                        type3.getClass();
                    }
                    arrayList4.add(type3);
                    i3 = i4;
                }
                if (s43VarD == null) {
                    s43VarD = V.k();
                    s43VarD.getClass();
                }
                V = zq2Var.v(type, arrayList4, s43VarD, gh4Var);
            }
            arrayList.add(V);
            i2 = i;
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0042 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:0x0043 A[RETURN] */
    @Override // com.aibrowser.runtime.yv5
    public boolean j(Object obj, Object obj2) {
        z86 z86Var = (z86) obj;
        z86 z86Var2 = (z86) obj2;
        if (z86Var == null || z86Var2 == null) {
            if ((z86Var == null) ^ (z86Var2 == null)) {
                return false;
            }
            return true;
        }
        if (z86Var.e == z86Var2.e && z86Var.f == z86Var2.f && z86Var.b == z86Var2.b && qp2.o(z86Var.c, z86Var2.c) && tz0.b(z86Var.d, z86Var2.d)) {
            return true;
        }
        return false;
    }
}
