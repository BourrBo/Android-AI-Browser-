package com.aibrowser.runtime;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes2.dex */
public final class ie1 implements z72 {
    public final /* synthetic */ byte k;
    public final xe1 l;

    public /* synthetic */ ie1(xe1 xe1Var, byte b) {
        this.k = b;
        this.l = xe1Var;
    }

    /* JADX WARN: Code duplicated, block: B:66:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:68:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:70:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:73:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:76:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:79:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:81:0x0200  */
    /* JADX WARN: Code duplicated, block: B:82:0x0207  */
    @Override // com.aibrowser.runtime.z72
    public final Object a() throws IOException {
        f91 f91VarQ;
        Class<?> clsA;
        by1 by1VarY;
        byte b = this.k;
        xe1 xe1Var = this.l;
        switch (b) {
            case 0:
                aq0 aq0Var = ua5.a;
                su4 su4VarW = xe1Var.W();
                yy2 yy2Var = xe1Var.r;
                wn8 wn8VarB = ua5.b(su4VarW);
                if (!(wn8VarB instanceof gx2)) {
                    if (wn8VarB instanceof ex2) {
                        return ((ex2) wn8VarB).a;
                    }
                    if ((wn8VarB instanceof fx2) || (wn8VarB instanceof hx2)) {
                        return null;
                    }
                    bv1.p();
                    return null;
                }
                gx2 gx2Var = (gx2) wn8VarB;
                gw4 gw4Var = gx2Var.b;
                su4 su4Var = gx2Var.a;
                nw1 nw1Var = ux2.a;
                tw2 tw2VarB = ux2.b(gw4Var, gx2Var.d, gx2Var.e, true);
                if (tw2VarB == null) {
                    return null;
                }
                if (su4Var.h() != 2) {
                    f91 f91VarQ2 = su4Var.q();
                    if (f91VarQ2 == null) {
                        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "companionObject", "kotlin/reflect/jvm/internal/impl/load/java/DescriptorsJvmAbiUtil", "isClassCompanionObjectWithBackingFieldsInOuter"));
                    }
                    if (rf1.k(f91VarQ2)) {
                        f91 f91VarQ3 = f91VarQ2.q();
                        if (rf1.l(f91VarQ3, cq0.k) || rf1.l(f91VarQ3, cq0.m)) {
                            uq3 uq3Var = (uq3) f91VarQ2;
                            LinkedHashSet linkedHashSet = au0.a;
                            if (rf1.k(uq3Var)) {
                                LinkedHashSet linkedHashSet2 = au0.a;
                                aq0 aq0VarF = tf1.f(uq3Var);
                                if (is0.y0(linkedHashSet2, aq0VarF != null ? aq0VarF.e() : null)) {
                                    if (rf1.k(su4Var.q())) {
                                        by1VarY = su4Var.Y();
                                        if (!((by1VarY == null && by1VarY.getAnnotations().J(rv2.a)) ? true : su4Var.getAnnotations().J(rv2.a))) {
                                            if (ux2.d(gw4Var)) {
                                                f91VarQ = su4Var.q();
                                                if (f91VarQ instanceof uq3) {
                                                    clsA = uo6.q((uq3) f91VarQ);
                                                } else {
                                                    clsA = yy2Var.a();
                                                }
                                            }
                                        }
                                    } else if (ux2.d(gw4Var)) {
                                        f91VarQ = su4Var.q();
                                        if (f91VarQ instanceof uq3) {
                                            clsA = uo6.q((uq3) f91VarQ);
                                        } else {
                                            clsA = yy2Var.a();
                                        }
                                    }
                                }
                            }
                        } else if (rf1.k(su4Var.q())) {
                            by1VarY = su4Var.Y();
                            if (!((by1VarY == null && by1VarY.getAnnotations().J(rv2.a)) ? true : su4Var.getAnnotations().J(rv2.a))) {
                                if (ux2.d(gw4Var)) {
                                    f91VarQ = su4Var.q();
                                    if (f91VarQ instanceof uq3) {
                                        clsA = uo6.q((uq3) f91VarQ);
                                    } else {
                                        clsA = yy2Var.a();
                                    }
                                }
                            }
                        } else if (ux2.d(gw4Var)) {
                            f91VarQ = su4Var.q();
                            if (f91VarQ instanceof uq3) {
                                clsA = uo6.q((uq3) f91VarQ);
                            } else {
                                clsA = yy2Var.a();
                            }
                        }
                    } else if (rf1.k(su4Var.q())) {
                        by1VarY = su4Var.Y();
                        if (!((by1VarY == null && by1VarY.getAnnotations().J(rv2.a)) ? true : su4Var.getAnnotations().J(rv2.a))) {
                            if (ux2.d(gw4Var)) {
                                f91VarQ = su4Var.q();
                                if (f91VarQ instanceof uq3) {
                                    clsA = uo6.q((uq3) f91VarQ);
                                } else {
                                    clsA = yy2Var.a();
                                }
                            }
                        }
                    } else if (ux2.d(gw4Var)) {
                        f91VarQ = su4Var.q();
                        if (f91VarQ instanceof uq3) {
                            clsA = uo6.q((uq3) f91VarQ);
                        } else {
                            clsA = yy2Var.a();
                        }
                    }
                    clsA = yy2Var.a().getEnclosingClass();
                } else if (ux2.d(gw4Var)) {
                    clsA = yy2Var.a().getEnclosingClass();
                } else {
                    f91VarQ = su4Var.q();
                    if (f91VarQ instanceof uq3) {
                        clsA = uo6.q((uq3) f91VarQ);
                    } else {
                        clsA = yy2Var.a();
                    }
                }
                if (clsA == null) {
                    return null;
                }
                try {
                    return clsA.getDeclaredField(tw2VarB.b);
                } catch (NoSuchFieldException unused) {
                    return null;
                }
            case 1:
                yy2 yy2Var2 = xe1Var.r;
                String str = xe1Var.s;
                String str2 = xe1Var.t;
                yy2Var2.getClass();
                str.getClass();
                str2.getClass();
                nl3 nl3VarC = yy2.k.c(str2);
                if (nl3VarC != null) {
                    String str3 = (String) ((ll3) nl3VarC.a()).get(1);
                    su4 su4VarZ = yy2Var2.Z(Integer.parseInt(str3));
                    if (su4VarZ != null) {
                        return su4VarZ;
                    }
                    throw new h31("Local property #" + str3 + " not found in " + yy2Var2.a());
                }
                Collection collectionC0 = yy2Var2.c0(cv3.e(str));
                ArrayList arrayList = new ArrayList();
                for (Object obj : collectionC0) {
                    if (qp2.o(ua5.b((su4) obj).a(), str2)) {
                        arrayList.add(obj);
                    }
                }
                if (arrayList.isEmpty()) {
                    StringBuilder sbR = ps4.r("Property '", str, "' (JVM signature: ", str2, ") not resolved in ");
                    sbR.append(yy2Var2);
                    throw new h31(sbR.toString());
                }
                if (arrayList.size() == 1) {
                    return (su4) is0.Z0(arrayList);
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Object obj2 : arrayList) {
                    uf1 uf1VarE = ((su4) obj2).e();
                    Object arrayList2 = linkedHashMap.get(uf1VarE);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                        linkedHashMap.put(uf1VarE, arrayList2);
                    }
                    ((List) arrayList2).add(obj2);
                }
                TreeMap treeMap = new TreeMap(new j31((byte) 15));
                treeMap.putAll(linkedHashMap);
                Collection collectionValues = treeMap.values();
                collectionValues.getClass();
                List list = (List) is0.M0(collectionValues);
                if (list.size() == 1) {
                    return (su4) is0.D0(list);
                }
                String strL0 = is0.L0(yy2Var2.c0(cv3.e(str)), "\n", null, null, lf1.B, 30);
                StringBuilder sbR2 = ps4.r("Property '", str, "' (JVM signature: ", str2, ") not resolved in ");
                sbR2.append(yy2Var2);
                sbR2.append(':');
                sbR2.append(strL0.length() == 0 ? " no members found" : "\n".concat(strL0));
                throw new h31(sbR2.toString());
            default:
                return xe1Var.s().k();
        }
    }
}
