package com.aibrowser.runtime;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class rk6 {
    public static final ThreadLocal d = new ThreadLocal();
    public final int a;
    public final u51 b;
    public volatile int c = 0;

    public rk6(u51 u51Var, int i) {
        this.b = u51Var;
        this.a = i;
    }

    public final int a(int i) {
        ro3 ro3VarB = b();
        int iA = ro3VarB.a(16);
        if (iA == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = (ByteBuffer) ro3VarB.n;
        int i2 = iA + ro3VarB.k;
        return byteBuffer.getInt((i * 4) + byteBuffer.getInt(i2) + i2 + 4);
    }

    public final ro3 b() {
        ThreadLocal threadLocal = d;
        ro3 ro3Var = (ro3) threadLocal.get();
        if (ro3Var == null) {
            ro3Var = new ro3();
            threadLocal.set(ro3Var);
        }
        so3 so3Var = (so3) this.b.k;
        int iA = so3Var.a(6);
        if (iA != 0) {
            int i = iA + so3Var.k;
            int i2 = (this.a * 4) + ((ByteBuffer) so3Var.n).getInt(i) + i + 4;
            int i3 = ((ByteBuffer) so3Var.n).getInt(i2) + i2;
            ByteBuffer byteBuffer = (ByteBuffer) so3Var.n;
            ro3Var.n = byteBuffer;
            if (byteBuffer != null) {
                ro3Var.k = i3;
                int i4 = i3 - byteBuffer.getInt(i3);
                ro3Var.l = i4;
                ro3Var.m = ((ByteBuffer) ro3Var.n).getShort(i4);
                return ro3Var;
            }
            ro3Var.k = 0;
            ro3Var.l = 0;
            ro3Var.m = 0;
        }
        return ro3Var;
    }

    public final String toString() {
        int i;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        ro3 ro3VarB = b();
        int iA = ro3VarB.a(4);
        sb.append(Integer.toHexString(iA != 0 ? ((ByteBuffer) ro3VarB.n).getInt(iA + ro3VarB.k) : 0));
        sb.append(", codepoints:");
        ro3 ro3VarB2 = b();
        int iA2 = ro3VarB2.a(16);
        if (iA2 != 0) {
            int i2 = iA2 + ro3VarB2.k;
            i = ((ByteBuffer) ro3VarB2.n).getInt(((ByteBuffer) ro3VarB2.n).getInt(i2) + i2);
        } else {
            i = 0;
        }
        for (int i3 = 0; i3 < i; i3++) {
            sb.append(Integer.toHexString(a(i3)));
            sb.append(" ");
        }
        return sb.toString();
    }
}
