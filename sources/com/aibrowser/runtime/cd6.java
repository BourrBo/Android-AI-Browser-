package com.aibrowser.runtime;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class cd6 {
    public static final /* synthetic */ long b = mx.a.objectFieldOffset(cd6.class.getDeclaredField("_size$volatile"));
    private volatile /* synthetic */ int _size$volatile;
    public gv1[] a;

    public final void a(gv1 gv1Var) {
        gv1Var.d((hv1) this);
        gv1[] gv1VarArr = this.a;
        if (gv1VarArr == null) {
            gv1VarArr = new gv1[4];
            this.a = gv1VarArr;
        } else if (b() >= gv1VarArr.length) {
            gv1VarArr = (gv1[]) Arrays.copyOf(gv1VarArr, b() * 2);
            this.a = gv1VarArr;
        }
        int iB = b();
        mx.a.putIntVolatile(this, b, iB + 1);
        gv1VarArr[iB] = gv1Var;
        gv1Var.l = iB;
        d(iB);
    }

    public final int b() {
        return mx.a.getIntVolatile(this, b);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0047  */
    /* JADX WARN: Code duplicated, block: B:14:0x0054  */
    /* JADX WARN: Code duplicated, block: B:17:0x0065  */
    /* JADX WARN: Code duplicated, block: B:21:0x0077 A[LOOP:0: B:9:0x003c->B:21:0x0077, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:24:0x007c A[EDGE_INSN: B:24:0x007c->B:22:0x007c BREAK  A[LOOP:0: B:9:0x003c->B:21:0x0077], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x007c A[EDGE_INSN: B:25:0x007c->B:22:0x007c BREAK  A[LOOP:0: B:9:0x003c->B:21:0x0077], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:? A[SYNTHETIC] */
    public final gv1 c(int i) {
        int i2;
        int i3;
        Object[] objArr;
        int i4;
        Comparable comparable;
        Comparable comparable2;
        Comparable comparable3;
        Object obj;
        Object[] objArr2 = this.a;
        objArr2.getClass();
        mx.a.putIntVolatile(this, b, b() - 1);
        if (i < b()) {
            e(i, b());
            int i5 = (i - 1) / 2;
            if (i > 0) {
                gv1 gv1Var = objArr2[i];
                gv1Var.getClass();
                Object obj2 = objArr2[i5];
                obj2.getClass();
                if (gv1Var.compareTo(obj2) < 0) {
                    e(i, i5);
                    d(i5);
                } else {
                    while (true) {
                        i2 = i * 2;
                        i3 = i2 + 1;
                        if (i3 >= b()) {
                            break;
                        }
                        objArr = this.a;
                        objArr.getClass();
                        i4 = i2 + 2;
                        if (i4 < b()) {
                            comparable3 = objArr[i4];
                            comparable3.getClass();
                            obj = objArr[i3];
                            obj.getClass();
                            if (comparable3.compareTo(obj) >= 0) {
                                i4 = i3;
                            }
                        } else {
                            i4 = i3;
                        }
                        comparable = objArr[i];
                        comparable.getClass();
                        comparable2 = objArr[i4];
                        comparable2.getClass();
                        if (comparable.compareTo(comparable2) <= 0) {
                            break;
                        }
                        e(i, i4);
                        i = i4;
                    }
                }
            } else {
                while (true) {
                    i2 = i * 2;
                    i3 = i2 + 1;
                    if (i3 >= b()) {
                        break;
                        break;
                    }
                    objArr = this.a;
                    objArr.getClass();
                    i4 = i2 + 2;
                    if (i4 < b()) {
                        comparable3 = objArr[i4];
                        comparable3.getClass();
                        obj = objArr[i3];
                        obj.getClass();
                        if (comparable3.compareTo(obj) >= 0) {
                            i4 = i3;
                        }
                    } else {
                        i4 = i3;
                    }
                    comparable = objArr[i];
                    comparable.getClass();
                    comparable2 = objArr[i4];
                    comparable2.getClass();
                    if (comparable.compareTo(comparable2) <= 0) {
                        break;
                        break;
                    }
                    e(i, i4);
                    i = i4;
                }
            }
        }
        gv1 gv1Var2 = objArr2[b()];
        gv1Var2.getClass();
        gv1Var2.d(null);
        gv1Var2.l = -1;
        objArr2[b()] = null;
        return gv1Var2;
    }

    public final void d(int i) {
        while (i > 0) {
            gv1[] gv1VarArr = this.a;
            gv1VarArr.getClass();
            int i2 = (i - 1) / 2;
            gv1 gv1Var = gv1VarArr[i2];
            gv1Var.getClass();
            gv1 gv1Var2 = gv1VarArr[i];
            gv1Var2.getClass();
            if (gv1Var.compareTo(gv1Var2) <= 0) {
                return;
            }
            e(i, i2);
            i = i2;
        }
    }

    public final void e(int i, int i2) {
        gv1[] gv1VarArr = this.a;
        gv1VarArr.getClass();
        gv1 gv1Var = gv1VarArr[i2];
        gv1Var.getClass();
        gv1 gv1Var2 = gv1VarArr[i];
        gv1Var2.getClass();
        gv1VarArr[i] = gv1Var;
        gv1VarArr[i2] = gv1Var2;
        gv1Var.l = i;
        gv1Var2.l = i2;
    }
}
