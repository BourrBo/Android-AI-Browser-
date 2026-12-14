package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class ps3 {
    public final du3 a;

    public static final Object a(du3 du3Var) {
        Object objG = du3Var.g(null);
        if (objG == null) {
            return null;
        }
        if (!(objG instanceof tt3)) {
            du3Var.l(null);
            return objG;
        }
        tt3 tt3Var = (tt3) objG;
        Object objA = ci8.a(tt3Var);
        objA.getClass();
        if (tt3Var.i()) {
            du3Var.l(null);
        }
        if (tt3Var.b == 1) {
            du3Var.n(null, tt3Var.f());
        }
        return objA;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x005e A[LOOP:0: B:9:0x001c->B:22:0x005e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:25:0x0061 A[EDGE_INSN: B:25:0x0061->B:23:0x0061 BREAK  A[LOOP:0: B:9:0x001c->B:22:0x005e], SYNTHETIC] */
    public static final tt3 b(du3 du3Var) {
        if (du3Var.i()) {
            tt3 tt3Var = v14.b;
            tt3Var.getClass();
            return tt3Var;
        }
        tt3 tt3Var2 = new tt3();
        Object[] objArr = du3Var.c;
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
                            Object obj = objArr[(i << 3) + i3];
                            if (obj instanceof tt3) {
                                tt3Var2.b((tt3) obj);
                            } else {
                                obj.getClass();
                                tt3Var2.a(obj);
                            }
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
        return tt3Var2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ps3) {
            return this.a.equals(((ps3) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "MultiValueMap(map=" + this.a + ")";
    }
}
