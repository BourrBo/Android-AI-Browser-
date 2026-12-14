package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class gz3 extends vz3 {
    public final kq3 c;
    public final ho2 d;
    public final aj3 e;
    public qz3 f;
    public to4 g;
    public boolean h;
    public boolean i;
    public boolean j;

    public gz3(kq3 kq3Var) {
        this.c = kq3Var;
        ho2 ho2Var = new ho2((byte) 2);
        ho2Var.c = new long[2];
        this.d = ho2Var;
        this.e = new aj3(2);
        this.i = true;
        this.j = true;
    }

    /* JADX WARN: Code duplicated, block: B:163:0x0308  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v0, types: [com.aibrowser.runtime.kq3] */
    /* JADX WARN: Type inference failed for: r5v1, types: [com.aibrowser.runtime.kq3] */
    /* JADX WARN: Type inference failed for: r5v36 */
    /* JADX WARN: Type inference failed for: r5v37, types: [com.aibrowser.runtime.kq3] */
    /* JADX WARN: Type inference failed for: r5v38, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v39 */
    /* JADX WARN: Type inference failed for: r5v40 */
    /* JADX WARN: Type inference failed for: r5v41 */
    /* JADX WARN: Type inference failed for: r5v42 */
    /* JADX WARN: Type inference failed for: r5v43 */
    /* JADX WARN: Type inference failed for: r5v44 */
    /* JADX WARN: Type inference failed for: r5v45 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [int] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22, types: [com.aibrowser.runtime.nu3] */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v25, types: [com.aibrowser.runtime.nu3] */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r8v28 */
    /* JADX WARN: Type inference failed for: r8v29 */
    /* JADX WARN: Type inference failed for: r8v30 */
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
    @Override // com.aibrowser.runtime.vz3
    public final boolean a(aj3 aj3Var, o53 o53Var, bp2 bp2Var, boolean z) {
        ho2 ho2Var;
        aj3 aj3Var2;
        Object obj;
        boolean z2;
        boolean z3;
        to4 to4Var;
        boolean z4;
        int i;
        int i2;
        boolean z5;
        boolean zA = super.a(aj3Var, o53Var, bp2Var, z);
        ?? M = this.c;
        boolean z6 = true;
        if (M.x) {
            ?? nu3Var = 0;
            while (M != 0) {
                if (M instanceof ep4) {
                    this.f = t60.O((ep4) M, 16);
                } else if ((M.m & 16) != 0 && (M instanceof ic1)) {
                    kq3 kq3Var = ((ic1) M).z;
                    int i3 = 0;
                    while (kq3Var != null) {
                        if ((kq3Var.m & 16) != 0) {
                            i3++;
                            if (i3 == 1) {
                                M = M;
                                nu3Var = nu3Var;
                                nu3Var = nu3Var;
                                M = kq3Var;
                            } else {
                                if (nu3Var == 0) {
                                    nu3Var = new nu3(0, new kq3[16]);
                                }
                                if (M != 0) {
                                    nu3Var.b(M);
                                    M = 0;
                                }
                                nu3Var.b(kq3Var);
                            }
                        } else {
                            M = M;
                            nu3Var = nu3Var;
                        }
                        kq3Var = kq3Var.p;
                        M = M;
                        nu3Var = nu3Var;
                    }
                    if (i3 == 1) {
                        M = M;
                        nu3Var = nu3Var;
                    } else {
                        M = M;
                        nu3Var = nu3Var;
                    }
                }
                M = t60.M(nu3Var);
            }
            if (this.f != null) {
                int iG = aj3Var.g();
                int i4 = 0;
                while (true) {
                    ho2Var = this.d;
                    aj3Var2 = this.e;
                    if (i4 >= iG) {
                        break;
                    }
                    long jD = aj3Var.d(i4);
                    ap4 ap4Var = (ap4) aj3Var.h(i4);
                    if (ho2Var.b(jD)) {
                        boolean z7 = z6;
                        long j = ap4Var.g;
                        long j2 = ap4Var.c;
                        if ((((j & 9223372034707292159L) + 36028792732385279L) & (-9223372034707292160L)) == 0 && (((j2 & 9223372034707292159L) + 36028792732385279L) & (-9223372034707292160L)) == 0) {
                            z5 = z7;
                            ArrayList arrayList = new ArrayList(ap4Var.b().size());
                            List listB = ap4Var.b();
                            int size = listB.size();
                            int i5 = 0;
                            while (i5 < size) {
                                ve2 ve2Var = (ve2) listB.get(i5);
                                List list = listB;
                                int i6 = size;
                                long jC = ve2Var.c();
                                if ((((jC & 9223372034707292159L) + 36028792732385279L) & (-9223372034707292160L)) == 0) {
                                    long jE = ve2Var.e();
                                    qz3 qz3Var = this.f;
                                    qz3Var.getClass();
                                    arrayList.add(new ve2(jE, qz3Var.f(o53Var, jC), ve2Var.d(), ve2Var.b(), ve2Var.a()));
                                }
                                i5++;
                                listB = list;
                                size = i6;
                            }
                            qz3 qz3Var2 = this.f;
                            qz3Var2.getClass();
                            long jF = qz3Var2.f(o53Var, j);
                            qz3 qz3Var3 = this.f;
                            qz3Var3.getClass();
                            ap4 ap4Var2 = new ap4(ap4Var.a, ap4Var.b, qz3Var3.f(o53Var, j2), ap4Var.d, ap4Var.e, ap4Var.f, jF, ap4Var.h, ap4Var.i, arrayList, ap4Var.j, ap4Var.k, ap4Var.l, ap4Var.n);
                            ap4 ap4Var3 = ap4Var.q;
                            if (ap4Var3 == null) {
                                ap4Var3 = ap4Var;
                            }
                            ap4Var2.q = ap4Var3;
                            ap4 ap4Var4 = ap4Var.q;
                            if (ap4Var4 != null) {
                                ap4Var = ap4Var4;
                            }
                            ap4Var2.q = ap4Var;
                            aj3Var2.e(jD, ap4Var2);
                        } else {
                            z5 = z7;
                        }
                    } else {
                        z5 = z6;
                    }
                    i4++;
                    z6 = z5;
                    iG = iG;
                    zA = zA;
                }
                boolean z8 = zA;
                boolean z9 = z6;
                if (aj3Var2.g() == 0) {
                    ho2Var.b = 0;
                    this.a.g();
                    return z9;
                }
                int i7 = ho2Var.b;
                while (true) {
                    i7--;
                    if (-1 >= i7) {
                        break;
                    }
                    long j3 = ((long[]) ho2Var.c)[i7];
                    if (aj3Var.k) {
                        int i8 = aj3Var.n;
                        long[] jArr = aj3Var.l;
                        Object[] objArr = aj3Var.m;
                        int i9 = 0;
                        for (int i10 = 0; i10 < i8; i10++) {
                            Object obj2 = objArr[i10];
                            if (obj2 != y75.H) {
                                if (i10 != i9) {
                                    jArr[i9] = jArr[i10];
                                    objArr[i9] = obj2;
                                    objArr[i10] = null;
                                }
                                i9++;
                            }
                        }
                        aj3Var.k = false;
                        aj3Var.n = i9;
                    }
                    if (rl3.s(aj3Var.l, aj3Var.n, j3) < 0 && i7 < (i2 = ho2Var.b)) {
                        int i11 = i2 - 1;
                        int i12 = i7;
                        while (i12 < i11) {
                            long[] jArr2 = (long[]) ho2Var.c;
                            int i13 = i12 + 1;
                            jArr2[i12] = jArr2[i13];
                            i12 = i13;
                        }
                        ho2Var.b--;
                    }
                }
                ArrayList arrayList2 = new ArrayList(aj3Var2.g());
                int iG2 = aj3Var2.g();
                for (int i14 = 0; i14 < iG2; i14++) {
                    arrayList2.add(aj3Var2.h(i14));
                }
                to4 to4Var2 = new to4(arrayList2, bp2Var);
                int size2 = arrayList2.size();
                int i15 = 0;
                while (true) {
                    if (i15 >= size2) {
                        obj = null;
                        break;
                    }
                    obj = arrayList2.get(i15);
                    if (bp2Var.a(((ap4) obj).a)) {
                        break;
                    }
                    i15++;
                }
                ap4 ap4Var5 = (ap4) obj;
                if (ap4Var5 != null) {
                    boolean z10 = ap4Var5.d;
                    if (z) {
                        z2 = false;
                        z4 = this.i;
                        if (!z4 && (z10 || ap4Var5.h)) {
                            qz3 qz3Var4 = this.f;
                            qz3Var4.getClass();
                            long j4 = qz3Var4.m;
                            long j5 = ap4Var5.c;
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (j5 >> 32));
                            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j5 & 4294967295L));
                            int i16 = (int) (j4 >> 32);
                            z4 = !((fIntBitsToFloat2 > ((float) ((int) (j4 & 4294967295L))) ? z9 : false) | (fIntBitsToFloat2 < 0.0f ? z9 : false) | (fIntBitsToFloat > ((float) i16) ? z9 : false) | (fIntBitsToFloat < 0.0f ? z9 : false));
                            this.i = z4;
                        }
                    } else {
                        z2 = false;
                        this.i = false;
                        z4 = false;
                    }
                    boolean z11 = this.h;
                    if (z4 == z11 || !((i = to4Var2.f) == 3 || i == 4 || i == 5)) {
                        int i17 = to4Var2.f;
                        if (i17 == 4 && z11 && !this.j) {
                            to4Var2.f = 3;
                        } else if (i17 == 5 && z4 && z10) {
                            to4Var2.f = 3;
                        }
                    } else {
                        to4Var2.f = z4 ? 4 : 5;
                    }
                } else {
                    z2 = false;
                }
                if (!z8 && to4Var2.f == 3 && (to4Var = this.g) != null) {
                    ?? r1 = to4Var.a;
                    int size3 = r1.size();
                    ?? r4 = to4Var2.a;
                    if (size3 != r4.size()) {
                        z3 = z9;
                        break;
                    }
                    int size4 = r4.size();
                    ?? r5 = z2;
                    while (true) {
                        if (r5 >= size4) {
                            z3 = z2;
                            break;
                        }
                        if (!c34.b(((ap4) r1.get(r5)).c, ((ap4) r4.get(r5)).c)) {
                            z3 = z9;
                            break;
                        }
                        r5++;
                    }
                } else {
                    z3 = z9;
                    break;
                }
                this.g = to4Var2;
                return z3;
            }
        }
        return true;
    }

    @Override // com.aibrowser.runtime.vz3
    public final void b(bp2 bp2Var) {
        super.b(bp2Var);
        to4 to4Var = this.g;
        if (to4Var == null) {
            return;
        }
        this.h = this.i;
        List list = to4Var.a;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ap4 ap4Var = (ap4) list.get(i);
            boolean z = ap4Var.d;
            long j = ap4Var.a;
            boolean zA = bp2Var.a(j);
            boolean z2 = this.i;
            if ((!z && !zA) || (!z && !z2)) {
                this.d.i(j);
            }
        }
        this.i = false;
        this.j = to4Var.f == 5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [com.aibrowser.runtime.nu3] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [com.aibrowser.runtime.nu3] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r8v1, types: [com.aibrowser.runtime.kq3] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v2, types: [com.aibrowser.runtime.kq3] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [com.aibrowser.runtime.kq3] */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public final void c() {
        nu3 nu3Var = this.a;
        Object[] objArr = nu3Var.k;
        int i = nu3Var.m;
        for (int i2 = 0; i2 < i; i2++) {
            ((gz3) objArr[i2]).c();
        }
        ?? M = this.c;
        ?? nu3Var2 = 0;
        while (M != 0) {
            if (M instanceof ep4) {
                ((ep4) M).J();
            } else if ((M.m & 16) != 0 && (M instanceof ic1)) {
                kq3 kq3Var = ((ic1) M).z;
                int i3 = 0;
                nu3Var2 = nu3Var2;
                M = M;
                while (kq3Var != null) {
                    if ((kq3Var.m & 16) != 0) {
                        i3++;
                        if (i3 == 1) {
                            nu3Var2 = nu3Var2;
                            M = kq3Var;
                        } else {
                            if (nu3Var2 == 0) {
                                nu3Var2 = new nu3(0, new kq3[16]);
                            }
                            if (M != 0) {
                                nu3Var2.b(M);
                                M = 0;
                            }
                            nu3Var2.b(kq3Var);
                        }
                    }
                    kq3Var = kq3Var.p;
                    nu3Var2 = nu3Var2;
                    M = M;
                }
                if (i3 == 1) {
                }
            }
            M = t60.M(nu3Var2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [com.aibrowser.runtime.kq3] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [com.aibrowser.runtime.kq3] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [com.aibrowser.runtime.nu3] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [com.aibrowser.runtime.nu3] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public final boolean d(bp2 bp2Var) {
        i63 i63Var;
        aj3 aj3Var = this.e;
        boolean z = false;
        z = false;
        z = false;
        if (aj3Var.g() != 0) {
            kq3 kq3Var = this.c;
            if (kq3Var.x) {
                qz3 qz3Var = kq3Var.r;
                if ((qz3Var == null || (i63Var = qz3Var.E) == null) ? false : i63Var.J()) {
                    to4 to4Var = this.g;
                    to4Var.getClass();
                    qz3 qz3Var2 = this.f;
                    qz3Var2.getClass();
                    long j = qz3Var2.m;
                    ?? M = kq3Var;
                    ?? nu3Var = 0;
                    while (M != 0) {
                        if (M instanceof ep4) {
                            ((ep4) M).q0(to4Var, uo4.m, j);
                        } else if ((M.m & 16) != 0 && (M instanceof ic1)) {
                            kq3 kq3Var2 = ((ic1) M).z;
                            int i = 0;
                            while (kq3Var2 != null) {
                                if ((kq3Var2.m & 16) != 0) {
                                    i++;
                                    if (i == 1) {
                                        M = M;
                                        nu3Var = nu3Var;
                                        nu3Var = nu3Var;
                                        M = kq3Var2;
                                    } else {
                                        if (nu3Var == 0) {
                                            nu3Var = new nu3(0, new kq3[16]);
                                        }
                                        if (M != 0) {
                                            nu3Var.b(M);
                                            M = 0;
                                        }
                                        nu3Var.b(kq3Var2);
                                    }
                                } else {
                                    M = M;
                                    nu3Var = nu3Var;
                                }
                                kq3Var2 = kq3Var2.p;
                                M = M;
                                nu3Var = nu3Var;
                            }
                            if (i == 1) {
                                M = M;
                                nu3Var = nu3Var;
                            } else {
                                M = M;
                                nu3Var = nu3Var;
                            }
                        }
                        M = t60.M(nu3Var);
                    }
                    if (kq3Var.x) {
                        nu3 nu3Var2 = this.a;
                        Object[] objArr = nu3Var2.k;
                        int i2 = nu3Var2.m;
                        for (int i3 = 0; i3 < i2; i3++) {
                            ((gz3) objArr[i3]).d(bp2Var);
                        }
                    }
                    z = true;
                }
            }
        }
        b(bp2Var);
        aj3Var.a();
        this.f = null;
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.aibrowser.runtime.kq3] */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.aibrowser.runtime.kq3] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [com.aibrowser.runtime.kq3] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5, types: [com.aibrowser.runtime.nu3] */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8, types: [com.aibrowser.runtime.nu3] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [com.aibrowser.runtime.kq3] */
    /* JADX WARN: Type inference failed for: r6v10, types: [com.aibrowser.runtime.kq3] */
    /* JADX WARN: Type inference failed for: r6v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [com.aibrowser.runtime.nu3] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7, types: [com.aibrowser.runtime.nu3] */
    /* JADX WARN: Type inference failed for: r7v9 */
    public final boolean e(bp2 bp2Var, boolean z) {
        i63 i63Var;
        if (this.e.g() == 0) {
            return false;
        }
        ?? M = this.c;
        if (M.x) {
            qz3 qz3Var = M.r;
            if ((qz3Var == null || (i63Var = qz3Var.E) == null) ? false : i63Var.J()) {
                to4 to4Var = this.g;
                to4Var.getClass();
                qz3 qz3Var2 = this.f;
                qz3Var2.getClass();
                long j = qz3Var2.m;
                ?? M2 = M;
                ?? nu3Var = 0;
                while (M2 != 0) {
                    if (M2 instanceof ep4) {
                        ((ep4) M2).q0(to4Var, uo4.k, j);
                    } else if ((M2.m & 16) != 0 && (M2 instanceof ic1)) {
                        kq3 kq3Var = ((ic1) M2).z;
                        int i = 0;
                        while (kq3Var != null) {
                            if ((kq3Var.m & 16) != 0) {
                                i++;
                                if (i == 1) {
                                    M2 = M2;
                                    nu3Var = nu3Var;
                                    nu3Var = nu3Var;
                                    M2 = kq3Var;
                                } else {
                                    if (nu3Var == 0) {
                                        nu3Var = new nu3(0, new kq3[16]);
                                    }
                                    if (M2 != 0) {
                                        nu3Var.b(M2);
                                        M2 = 0;
                                    }
                                    nu3Var.b(kq3Var);
                                }
                            } else {
                                M2 = M2;
                                nu3Var = nu3Var;
                            }
                            kq3Var = kq3Var.p;
                            M2 = M2;
                            nu3Var = nu3Var;
                        }
                        if (i == 1) {
                            M2 = M2;
                            nu3Var = nu3Var;
                        } else {
                            M2 = M2;
                            nu3Var = nu3Var;
                        }
                    }
                    M2 = t60.M(nu3Var);
                }
                if (M.x) {
                    nu3 nu3Var2 = this.a;
                    Object[] objArr = nu3Var2.k;
                    int i2 = nu3Var2.m;
                    for (int i3 = 0; i3 < i2; i3++) {
                        gz3 gz3Var = (gz3) objArr[i3];
                        this.f.getClass();
                        gz3Var.e(bp2Var, z);
                    }
                }
                if (M.x) {
                    ?? nu3Var3 = 0;
                    while (M != 0) {
                        if (M instanceof ep4) {
                            ((ep4) M).q0(to4Var, uo4.l, j);
                        } else if ((M.m & 16) != 0 && (M instanceof ic1)) {
                            kq3 kq3Var2 = ((ic1) M).z;
                            int i4 = 0;
                            while (kq3Var2 != null) {
                                if ((kq3Var2.m & 16) != 0) {
                                    i4++;
                                    if (i4 == 1) {
                                        M = M;
                                        nu3Var3 = nu3Var3;
                                        nu3Var3 = nu3Var3;
                                        M = kq3Var2;
                                    } else {
                                        if (nu3Var3 == 0) {
                                            nu3Var3 = new nu3(0, new kq3[16]);
                                        }
                                        if (M != 0) {
                                            nu3Var3.b(M);
                                            M = 0;
                                        }
                                        nu3Var3.b(kq3Var2);
                                    }
                                } else {
                                    M = M;
                                    nu3Var3 = nu3Var3;
                                }
                                kq3Var2 = kq3Var2.p;
                                M = M;
                                nu3Var3 = nu3Var3;
                            }
                            if (i4 == 1) {
                                M = M;
                                nu3Var3 = nu3Var3;
                            } else {
                                M = M;
                                nu3Var3 = nu3Var3;
                            }
                        }
                        M = t60.M(nu3Var3);
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final void f(long j, tt3 tt3Var) {
        ho2 ho2Var = this.d;
        if (ho2Var.b(j) && !tt3Var.e(this)) {
            ho2Var.i(j);
            this.e.f(j);
        }
        nu3 nu3Var = this.a;
        Object[] objArr = nu3Var.k;
        int i = nu3Var.m;
        for (int i2 = 0; i2 < i; i2++) {
            ((gz3) objArr[i2]).f(j, tt3Var);
        }
    }

    public final String toString() {
        return "Node(modifierNode=" + this.c + ", children=" + this.a + ", pointerIds=" + this.d + ")";
    }
}
