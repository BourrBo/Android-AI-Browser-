package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class df2 {
    public final o53 a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public final tt3 f = new tt3();
    public final vz3 g = new vz3();
    public final lt3 h = new lt3(10);

    public df2(o53 o53Var) {
        this.a = o53Var;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0076  */
    /* JADX WARN: Code duplicated, block: B:30:0x007c  */
    public final void a(long j, List list, boolean z) {
        lt3 lt3Var;
        long[] jArr;
        gz3 gz3Var;
        Object objE;
        Object obj;
        int size = list.size();
        vz3 vz3Var = this.g;
        vz3 vz3Var2 = vz3Var;
        boolean z2 = true;
        int i = 0;
        while (true) {
            lt3Var = this.h;
            if (i >= size) {
                break;
            }
            kq3 kq3Var = (kq3) list.get(i);
            if (kq3Var.x) {
                kq3Var.w = new bl(this, kq3Var, (byte) 6);
                if (z2) {
                    nu3 nu3Var = vz3Var2.a;
                    Object[] objArr = nu3Var.k;
                    int i2 = nu3Var.m;
                    int i3 = 0;
                    while (true) {
                        if (i3 >= i2) {
                            obj = null;
                            break;
                        }
                        obj = objArr[i3];
                        if (((gz3) obj).c.equals(kq3Var)) {
                            break;
                        } else {
                            i3++;
                        }
                    }
                    gz3Var = (gz3) obj;
                    if (gz3Var != null) {
                        gz3Var.i = true;
                        gz3Var.d.a(j);
                        if (z) {
                            Object objE2 = lt3Var.e(j);
                            if (objE2 == null) {
                                objE2 = new tt3();
                                lt3Var.i(j, objE2);
                            }
                            ((tt3) objE2).a(gz3Var);
                        }
                    } else {
                        z2 = false;
                        gz3Var = new gz3(kq3Var);
                        gz3Var.d.a(j);
                        if (z) {
                            objE = lt3Var.e(j);
                            if (objE == null) {
                                objE = new tt3();
                                lt3Var.i(j, objE);
                            }
                            ((tt3) objE).a(gz3Var);
                        }
                        vz3Var2.a.b(gz3Var);
                    }
                } else {
                    gz3Var = new gz3(kq3Var);
                    gz3Var.d.a(j);
                    if (z) {
                        objE = lt3Var.e(j);
                        if (objE == null) {
                            objE = new tt3();
                            lt3Var.i(j, objE);
                        }
                        ((tt3) objE).a(gz3Var);
                    }
                    vz3Var2.a.b(gz3Var);
                }
                vz3Var2 = gz3Var;
            }
            i++;
        }
        if (z) {
            long[] jArr2 = lt3Var.b;
            Object[] objArr2 = lt3Var.c;
            long[] jArr3 = lt3Var.a;
            int length = jArr3.length - 2;
            if (length >= 0) {
                int i4 = 0;
                while (true) {
                    long j2 = jArr3[i4];
                    if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i5 = 8;
                        int i6 = 8 - ((~(i4 - length)) >>> 31);
                        int i7 = 0;
                        while (i7 < i6) {
                            if ((255 & j2) < 128) {
                                int i8 = (i4 << 3) + i7;
                                long j3 = jArr2[i8];
                                tt3 tt3Var = (tt3) objArr2[i8];
                                nu3 nu3Var2 = vz3Var.a;
                                Object[] objArr3 = nu3Var2.k;
                                int i9 = nu3Var2.m;
                                for (int i10 = 0; i10 < i9; i10++) {
                                    ((gz3) objArr3[i10]).f(j3, tt3Var);
                                }
                            }
                            j2 >>= i5;
                            i7++;
                            i5 = i5;
                            jArr2 = jArr2;
                        }
                        jArr = jArr2;
                        if (i6 != i5) {
                            break;
                        }
                    } else {
                        jArr = jArr2;
                    }
                    if (i4 == length) {
                        break;
                    }
                    i4++;
                    jArr2 = jArr;
                }
            }
        }
        lt3Var.a();
    }

    public final boolean b(bp2 bp2Var, boolean z) {
        vz3 vz3Var = this.g;
        nu3 nu3Var = vz3Var.a;
        if (!vz3Var.a(bp2Var.a, this.a, bp2Var, z)) {
            return false;
        }
        boolean z2 = true;
        this.b = true;
        Object[] objArr = nu3Var.k;
        int i = nu3Var.m;
        boolean z3 = false;
        for (int i2 = 0; i2 < i; i2++) {
            z3 = ((gz3) objArr[i2]).e(bp2Var, z) || z3;
        }
        Object[] objArr2 = nu3Var.k;
        int i3 = nu3Var.m;
        boolean z4 = false;
        for (int i4 = 0; i4 < i3; i4++) {
            z4 = ((gz3) objArr2[i4]).d(bp2Var) || z4;
        }
        vz3Var.b(bp2Var);
        if (!z4 && !z3) {
            z2 = false;
        }
        this.b = false;
        if (this.e) {
            this.e = false;
            tt3 tt3Var = this.f;
            int i5 = tt3Var.b;
            for (int i6 = 0; i6 < i5; i6++) {
                d((kq3) tt3Var.g(i6));
            }
            tt3Var.d();
        }
        if (this.c) {
            this.c = false;
            c();
        }
        if (this.d) {
            this.d = false;
            vz3Var.a.g();
        }
        return z2;
    }

    public final void c() {
        if (this.b) {
            this.c = true;
            return;
        }
        vz3 vz3Var = this.g;
        nu3 nu3Var = vz3Var.a;
        Object[] objArr = nu3Var.k;
        int i = nu3Var.m;
        for (int i2 = 0; i2 < i; i2++) {
            ((gz3) objArr[i2]).c();
        }
        if (this.d) {
            this.d = true;
        } else {
            vz3Var.a.g();
        }
    }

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
    public final void d(kq3 kq3Var) {
        if (this.b) {
            this.e = true;
            this.f.a(kq3Var);
            return;
        }
        vz3 vz3Var = this.g;
        tt3 tt3Var = vz3Var.b;
        tt3Var.d();
        tt3Var.a(vz3Var);
        while (tt3Var.j()) {
            vz3 vz3Var2 = (vz3) tt3Var.l(tt3Var.b - 1);
            int i = 0;
            while (true) {
                nu3 nu3Var = vz3Var2.a;
                if (i < nu3Var.m) {
                    gz3 gz3Var = (gz3) nu3Var.k[i];
                    if (gz3Var.c.equals(kq3Var)) {
                        vz3Var2.a.j(gz3Var);
                        gz3Var.c();
                    } else {
                        tt3Var.a(gz3Var);
                        i++;
                    }
                }
            }
        }
    }
}
