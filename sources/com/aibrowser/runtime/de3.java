package com.aibrowser.runtime;

import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class de3 extends a62 {
    public final long l;
    public final boolean m;
    public long n;

    public de3(ow5 ow5Var, long j, boolean z) {
        super(ow5Var);
        this.l = j;
        this.m = z;
        if (j >= 0) {
            return;
        }
        lw.e(gt2.j("byteCount < 0: ", j));
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x003d  */
    /* JADX WARN: Code duplicated, block: B:20:0x0057  */
    /* JADX WARN: Code duplicated, block: B:22:0x0061 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x0062  */
    /* JADX WARN: Code duplicated, block: B:9:0x0026  */
    /* JADX WARN: Instruction removed from duplicated block: B:18:0x003d, please report this as an issue */
    @Override // com.aibrowser.runtime.a62, com.aibrowser.runtime.ow5
    public final long l(id0 id0Var, long j) throws IOException {
        long jL;
        long j2;
        id0Var.getClass();
        long j3 = this.n;
        long j4 = this.l;
        long j5 = j4 - j3;
        if (j5 < 0) {
            bv1.j("expected ", j4, " bytes but got ", this.n);
            return 0L;
        }
        if (this.m) {
            j5++;
            if (j <= j5) {
                j5 = j;
            }
            jL = this.k.l(id0Var, j5);
            if (jL == -1) {
                long j6 = this.n + jL;
                this.n = j6;
                j2 = j6 - j4;
                if (j2 <= 0) {
                    return jL;
                }
                long j7 = id0Var.l - j2;
                id0 id0Var2 = new id0();
                id0Var2.E(id0Var);
                id0Var.N(id0Var2, j7);
                id0Var2.a();
                bv1.j("expected ", j4, " bytes but got ", this.n);
                return 0L;
            }
            if (j5 != 0) {
                throw new EOFException("expected " + j4 + " bytes but got " + this.n);
            }
        } else if (j5 != 0) {
            if (j <= j5) {
                j5 = j;
            }
            jL = this.k.l(id0Var, j5);
            if (jL == -1) {
                long j8 = this.n + jL;
                this.n = j8;
                j2 = j8 - j4;
                if (j2 <= 0) {
                    return jL;
                }
                long j9 = id0Var.l - j2;
                id0 id0Var3 = new id0();
                id0Var3.E(id0Var);
                id0Var.N(id0Var3, j9);
                id0Var3.a();
                bv1.j("expected ", j4, " bytes but got ", this.n);
                return 0L;
            }
            if (j5 != 0) {
                throw new EOFException("expected " + j4 + " bytes but got " + this.n);
            }
        }
        return -1L;
    }
}
