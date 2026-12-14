package com.aibrowser.runtime;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class hm5 implements um5, Iterable, az2 {
    public final du3 k;
    public hl3 l;
    public boolean m;
    public boolean n;

    public hm5() {
        long[] jArr = gd5.a;
        this.k = new du3();
    }

    @Override // com.aibrowser.runtime.um5
    public final void a(tm5 tm5Var, Object obj) {
        boolean z = obj instanceof q2;
        du3 du3Var = this.k;
        if (z && du3Var.c(tm5Var)) {
            Object objG = du3Var.g(tm5Var);
            objG.getClass();
            q2 q2Var = (q2) objG;
            q2 q2Var2 = (q2) obj;
            String str = q2Var2.a;
            if (str == null) {
                str = q2Var.a;
            }
            w82 w82Var = q2Var2.b;
            if (w82Var == null) {
                w82Var = q2Var.b;
            }
            du3Var.n(tm5Var, new q2(str, w82Var));
        } else {
            du3Var.n(tm5Var, obj);
        }
        tm5Var.getClass();
    }

    public final Object b(tm5 tm5Var) {
        Object objG = this.k.g(tm5Var);
        if (objG != null) {
            return objG;
        }
        lw.t("Key not present: ", tm5Var, " - consider getOrElse or getOrNull");
        return null;
    }

    public final void c(hm5 hm5Var) {
        du3 du3Var = hm5Var.k;
        Object[] objArr = du3Var.b;
        Object[] objArr2 = du3Var.c;
        long[] jArr = du3Var.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        int i4 = (i << 3) + i3;
                        Object obj = objArr[i4];
                        Object obj2 = objArr2[i4];
                        tm5 tm5Var = (tm5) obj;
                        du3 du3Var2 = this.k;
                        Object objG = du3Var2.g(tm5Var);
                        tm5Var.getClass();
                        Object objInvoke = tm5Var.b.invoke(objG, obj2);
                        if (objInvoke != null) {
                            du3Var2.n(tm5Var, objInvoke);
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hm5)) {
            return false;
        }
        hm5 hm5Var = (hm5) obj;
        return this.k.equals(hm5Var.k) && this.m == hm5Var.m && this.n == hm5Var.n;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.n) + gt2.f(this.k.hashCode() * 31, 31, this.m);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        hl3 hl3Var = this.l;
        if (hl3Var == null) {
            du3 du3Var = this.k;
            hl3 hl3Var2 = du3Var.f;
            if (hl3Var2 == null) {
                hl3Var2 = new hl3(du3Var);
                du3Var.f = hl3Var2;
            }
            hl3Var = hl3Var2;
            this.l = hl3Var;
        }
        return ((rt1) hl3Var.entrySet()).iterator();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0078 A[DONT_INVERT, PHI: r2
  0x0078: PHI (r2v6 java.lang.String) = (r2v5 java.lang.String), (r2v7 java.lang.String) binds: [B:13:0x003f, B:20:0x0076] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:22:0x007a A[LOOP:0: B:12:0x0031->B:22:0x007a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:26:0x007d A[EDGE_INSN: B:26:0x007d->B:23:0x007d BREAK  A[LOOP:0: B:12:0x0031->B:22:0x007a], SYNTHETIC] */
    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        if (this.m) {
            sb.append("mergeDescendants=true");
            str = ", ";
        } else {
            str = "";
        }
        if (this.n) {
            sb.append(str);
            sb.append("isClearingSemantics=true");
            str = ", ";
        }
        du3 du3Var = this.k;
        Object[] objArr = du3Var.b;
        Object[] objArr2 = du3Var.c;
        long[] jArr = du3Var.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i != length) {
                        break;
                        break;
                    }
                    i++;
                } else {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            int i4 = (i << 3) + i3;
                            Object obj = objArr[i4];
                            Object obj2 = objArr2[i4];
                            sb.append(str);
                            sb.append(((tm5) obj).a);
                            sb.append(" : ");
                            sb.append(obj2);
                            str = ", ";
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    }
                    if (i != length) {
                        break;
                    }
                    i++;
                }
            }
        }
        return wm8.a(this) + "{ " + ((Object) sb) + " }";
    }
}
