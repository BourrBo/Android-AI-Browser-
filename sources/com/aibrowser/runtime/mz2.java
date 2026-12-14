package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
public final class mz2 implements z72 {
    public final /* synthetic */ byte k;
    public final oz2 l;
    public final pz2 m;

    public mz2(pz2 pz2Var, oz2 oz2Var) {
        this.k = (byte) 0;
        this.m = pz2Var;
        this.l = oz2Var;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:67:0x0179  */
    @Override // com.aibrowser.runtime.z72
    public final Object a() throws ClassNotFoundException {
        String str;
        dk0 dk0Var;
        o33 x33Var;
        byte b = this.k;
        pz2 pz2Var = this.m;
        oz2 oz2Var = this.l;
        switch (b) {
            case 0:
                Class cls = pz2Var.l;
                boolean z = v36.c;
                Iterable<um3> iterableD1 = lq1.k;
                if (!z) {
                    a35 a35Var = oz2Var.e;
                    yz2 yz2Var = oz2.g[1];
                    Object objA = a35Var.a();
                    objA.getClass();
                    um3 um3Var = (um3) objA;
                    if (um3Var instanceof sg1) {
                        iterableD1 = qp2.V(um3Var);
                    } else if (um3Var instanceof zm0) {
                        iterableD1 = ix.d1(((zm0) um3Var).c);
                    }
                    ArrayList arrayList = new ArrayList(js0.p0(iterableD1, 10));
                    for (um3 um3Var2 : iterableD1) {
                        um3Var2.getClass();
                        sg1 sg1Var = (sg1) um3Var2;
                        arrayList.add(rm7.k(sg1Var.h, sg1Var.b.b, false, 6));
                    }
                    return arrayList;
                }
                Metadata metadata = (Metadata) cls.getAnnotation(Metadata.class);
                so8 so8VarA = metadata != null ? ro8.a(metadata) : null;
                if (so8VarA instanceof c33) {
                    return qp2.V(((c33) so8VarA).a);
                }
                if (so8VarA instanceof e33) {
                    return qp2.V(((e33) so8VarA).a);
                }
                if (!(so8VarA instanceof d33)) {
                    return iterableD1;
                }
                List list = ((d33) so8VarA).a;
                ArrayList arrayList2 = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    Class<?> clsLoadClass = p15.d(cls).loadClass(q06.Z((String) it.next(), '/', '.'));
                    clsLoadClass.getClass();
                    wy2 wy2Var = (wy2) pj0.b.a(clsLoadClass);
                    wy2Var.getClass();
                    ns0.s0(arrayList2, (List) ((oz2) ((pz2) wy2Var).m.getValue()).c.getValue());
                }
                return arrayList2;
            case 1:
                a35 a35Var2 = oz2Var.d;
                yz2 yz2Var2 = oz2.g[0];
                x25 x25Var = (x25) a35Var2.a();
                if (x25Var != null) {
                    a33 a33Var = x25Var.b;
                    str = a33Var.f;
                    if (a33Var.a != z23.MULTIFILE_CLASS_PART) {
                        str = null;
                    }
                } else {
                    str = null;
                }
                if (str == null || str.length() <= 0) {
                    return null;
                }
                ClassLoader classLoaderD = p15.d(pz2Var.l);
                String strReplace = str.replace('/', '.');
                strReplace.getClass();
                return classLoaderD.loadClass(strReplace);
            default:
                boolean z2 = v36.a;
                pz2 pz2Var2 = this.m;
                if (z2) {
                    ny2 ny2Var = new ny2(pz2Var2, (byte) 1);
                    a35 a35Var3 = oz2Var.e;
                    yz2 yz2Var3 = oz2.g[1];
                    Object objA2 = a35Var3.a();
                    objA2.getClass();
                    Collection<f91> collectionA = ln7.a((um3) objA2, null, 3);
                    ArrayList arrayList3 = new ArrayList();
                    for (f91 f91Var : collectionA) {
                        ud1 ud1Var = f91Var instanceof ck0 ? (ud1) f91Var.w(ny2Var, nm6.a) : null;
                        if (ud1Var != null) {
                            arrayList3.add(ud1Var);
                        }
                    }
                    return is0.j1(arrayList3);
                }
                ArrayList arrayList4 = new ArrayList();
                for (k23 k23Var : (List) oz2Var.c.getValue()) {
                    Iterator it2 = k23Var.b.iterator();
                    while (true) {
                        boolean zHasNext = it2.hasNext();
                        dk0Var = dk0.k;
                        if (zHasNext) {
                            l23 l23Var = (l23) it2.next();
                            l23Var.getClass();
                            String str2 = l23Var.b;
                            byte b2 = l23Var.h.isEmpty() ? l23Var.f != null ? (byte) 1 : (byte) 0 : (byte) -1;
                            String strA = wd8.a(l23Var, pz2Var2);
                            if (strA == null) {
                                throw new h31(ps4.k("No field or getter signature for property: ", str2));
                            }
                            if (dz.q.I(dz.a[36], l23Var)) {
                                if (b2 == -1) {
                                    x33Var = new x33(pz2Var2, strA, l23Var, fy2.j);
                                } else if (b2 == 0) {
                                    x33Var = new t33(pz2Var2, strA, dk0Var, l23Var, fy2.j);
                                } else if (b2 != 1) {
                                    x33Var = null;
                                } else {
                                    x33Var = new v33(pz2Var2, strA, dk0Var, l23Var, fy2.j);
                                }
                            } else if (b2 == -1) {
                                x33Var = new o43(pz2Var2, strA, l23Var, fy2.j);
                            } else if (b2 == 0) {
                                x33Var = new i43(pz2Var2, strA, dk0Var, l23Var, fy2.j);
                            } else if (b2 != 1) {
                                x33Var = null;
                            } else {
                                x33Var = new l43(pz2Var2, strA, dk0Var, l23Var, fy2.j);
                            }
                            if (x33Var == null) {
                                StringBuilder sbR = ps4.r("Unsupported property: name=", str2, " signature=", strA, " container=");
                                sbR.append(pz2Var2);
                                throw new h31(sbR.toString());
                            }
                            arrayList4.add(x33Var);
                        }
                    }
                    for (j23 j23Var : k23Var.a) {
                        j23Var.getClass();
                        xw2 xw2Var = an8.c(j23Var).a;
                        if (xw2Var == null) {
                            bv1.w("No signature for function: ", j23Var.b);
                            return null;
                        }
                        arrayList4.add(new z33(pz2Var2, xw2Var.toString(), dk0Var, j23Var, fy2.j));
                    }
                }
                return is0.j1(arrayList4);
        }
    }

    public /* synthetic */ mz2(oz2 oz2Var, pz2 pz2Var, byte b) {
        this.k = b;
        this.l = oz2Var;
        this.m = pz2Var;
    }
}
