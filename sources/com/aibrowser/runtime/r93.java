package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class r93 extends kq3 implements z53 {
    public static final p93 B = new p93();
    public c74 A;
    public s93 y;
    public q70 z;

    @Override // com.aibrowser.runtime.z53
    public final bm3 e(cm3 cm3Var, vl3 vl3Var, long j) {
        um4 um4VarF = vl3Var.F(j);
        return cm3Var.Z(um4VarF.k, um4VarF.l, mq1.k, new kd(um4VarF, (byte) 3));
    }

    public final boolean e1(n93 n93Var, int i) {
        if (!l98.b(i, 5) && !l98.b(i, 6)) {
            if (l98.b(i, 3) || l98.b(i, 4)) {
                if (this.A != c74.k) {
                }
            } else if (!l98.b(i, 1) && !l98.b(i, 2)) {
                lw.r("Lazy list does not support beyond bounds layout for the specified direction");
                return false;
            }
            if (f1(i)) {
            }
        } else if (this.A != c74.l) {
            if (f1(i) ? n93Var.a > 0 : n93Var.b < this.y.a() - 1) {
                return true;
            }
        }
        return false;
    }

    public final boolean f1(int i) {
        if (l98.b(i, 1)) {
            return false;
        }
        if (l98.b(i, 2)) {
            return true;
        }
        if (l98.b(i, 5)) {
            return false;
        }
        if (l98.b(i, 6)) {
            return true;
        }
        if (l98.b(i, 3)) {
            int iOrdinal = t60.Q(this).J.ordinal();
            if (iOrdinal == 0) {
                return false;
            }
            if (iOrdinal == 1) {
                return true;
            }
            lw.q();
            return false;
        }
        if (!l98.b(i, 4)) {
            lw.r("Lazy list does not support beyond bounds layout for the specified direction");
            return false;
        }
        int iOrdinal2 = t60.Q(this).J.ordinal();
        if (iOrdinal2 == 0) {
            return true;
        }
        if (iOrdinal2 == 1) {
            return false;
        }
        lw.q();
        return false;
    }
}
