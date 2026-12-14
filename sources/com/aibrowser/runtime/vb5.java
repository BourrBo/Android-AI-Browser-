package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class vb5 implements ub5 {
    public final k82 k;
    public final du3 l;
    public du3 m;

    public vb5(Map map, k82 k82Var) {
        du3 du3Var;
        this.k = k82Var;
        if (map == null || map.isEmpty()) {
            du3Var = null;
        } else {
            du3Var = new du3(map.size());
            for (Map.Entry entry : map.entrySet()) {
                du3Var.n(entry.getKey(), entry.getValue());
            }
        }
        this.l = du3Var;
    }

    @Override // com.aibrowser.runtime.ub5
    public final tb5 b(z72 z72Var, String str) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (!rl3.P(str.charAt(i))) {
                du3 du3Var = this.m;
                if (du3Var == null) {
                    long[] jArr = gd5.a;
                    du3Var = new du3();
                    this.m = du3Var;
                }
                Object objG = du3Var.g(str);
                if (objG == null) {
                    objG = new ArrayList();
                    du3Var.n(str, objG);
                }
                ((List) objG).add(z72Var);
                return new kr((Object) du3Var, (Object) str, (Object) z72Var, (byte) 15);
            }
        }
        lw.n("Registered key is empty or blank");
        return null;
    }

    @Override // com.aibrowser.runtime.ub5
    public final boolean c(Object obj) {
        return ((Boolean) this.k.A(obj)).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:36:0x008e  */
    @Override // com.aibrowser.runtime.ub5
    public final Map d() {
        char c;
        long j;
        long j2;
        long j3;
        long[] jArr;
        int i;
        long[] jArr2;
        int i2;
        du3 du3Var = this.l;
        if (du3Var == null && this.m == null) {
            return mq1.k;
        }
        int i3 = 0;
        int i4 = du3Var != null ? du3Var.e : 0;
        du3 du3Var2 = this.m;
        HashMap map = new HashMap(i4 + (du3Var2 != null ? du3Var2.e : 0));
        char c2 = 7;
        long j4 = -9187201950435737472L;
        int i5 = 8;
        if (du3Var != null) {
            Object[] objArr = du3Var.b;
            Object[] objArr2 = du3Var.c;
            long[] jArr3 = du3Var.a;
            int length = jArr3.length - 2;
            if (length >= 0) {
                int i6 = 0;
                j2 = 128;
                while (true) {
                    long j5 = jArr3[i6];
                    j3 = 255;
                    if ((((~j5) << c2) & j5 & j4) != j4) {
                        int i7 = 8 - ((~(i6 - length)) >>> 31);
                        int i8 = 0;
                        while (i8 < i7) {
                            if ((j5 & 255) < 128) {
                                int i9 = (i6 << 3) + i8;
                                map.put((String) objArr[i9], (List) objArr2[i9]);
                            }
                            j5 >>= 8;
                            i8++;
                            c2 = c2;
                            j4 = j4;
                        }
                        c = c2;
                        j = j4;
                        if (i7 != 8) {
                            break;
                        }
                    } else {
                        c = c2;
                        j = j4;
                    }
                    if (i6 == length) {
                        break;
                    }
                    i6++;
                    c2 = c;
                    j4 = j;
                }
            } else {
                c = 7;
                j = -9187201950435737472L;
                j2 = 128;
                j3 = 255;
            }
        } else {
            c = 7;
            j = -9187201950435737472L;
            j2 = 128;
            j3 = 255;
        }
        du3 du3Var3 = this.m;
        if (du3Var3 != null) {
            Object[] objArr3 = du3Var3.b;
            Object[] objArr4 = du3Var3.c;
            long[] jArr4 = du3Var3.a;
            int length2 = jArr4.length - 2;
            if (length2 >= 0) {
                int i10 = 0;
                while (true) {
                    long j6 = jArr4[i10];
                    if ((((~j6) << c) & j6 & j) != j) {
                        int i11 = 8 - ((~(i10 - length2)) >>> 31);
                        int i12 = i3;
                        while (i12 < i11) {
                            if ((j6 & j3) < j2) {
                                int i13 = (i10 << 3) + i12;
                                Object obj = objArr3[i13];
                                List list = (List) objArr4[i13];
                                String str = (String) obj;
                                i2 = i5;
                                if (list.size() == 1) {
                                    Object objA = ((z72) list.get(i3)).a();
                                    if (objA != null) {
                                        if (!c(objA)) {
                                            zu3.e(ip2.p(objA));
                                            return null;
                                        }
                                        map.put(str, qp2.p(objA));
                                    }
                                    jArr2 = jArr4;
                                } else {
                                    int size = list.size();
                                    ArrayList arrayList = new ArrayList(size);
                                    while (i3 < size) {
                                        long[] jArr5 = jArr4;
                                        Object objA2 = ((z72) list.get(i3)).a();
                                        if (objA2 != null && !c(objA2)) {
                                            zu3.e(ip2.p(objA2));
                                            return null;
                                        }
                                        arrayList.add(objA2);
                                        i3++;
                                        jArr4 = jArr5;
                                    }
                                    jArr2 = jArr4;
                                    map.put(str, arrayList);
                                }
                            } else {
                                jArr2 = jArr4;
                                i2 = i5;
                            }
                            j6 >>= i2;
                            i12++;
                            i5 = i2;
                            jArr4 = jArr2;
                            i3 = 0;
                        }
                        jArr = jArr4;
                        i = i5;
                        if (i11 != i) {
                            break;
                        }
                    } else {
                        jArr = jArr4;
                        i = i5;
                    }
                    if (i10 == length2) {
                        break;
                    }
                    i10++;
                    i5 = i;
                    jArr4 = jArr;
                    i3 = 0;
                }
            }
        }
        return map;
    }

    @Override // com.aibrowser.runtime.ub5
    public final Object e(String str) {
        du3 du3Var = this.l;
        List list = du3Var != null ? (List) du3Var.l(str) : null;
        if (list == null || list.isEmpty()) {
            return null;
        }
        if (list.size() > 1 && du3Var != null) {
            List listSubList = list.subList(1, list.size());
            int iF = du3Var.f(str);
            if (iF < 0) {
                iF = ~iF;
            }
            Object[] objArr = du3Var.c;
            Object obj = objArr[iF];
            du3Var.b[iF] = str;
            objArr[iF] = listSubList;
        }
        return list.get(0);
    }
}
