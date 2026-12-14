package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/aibrowser/runtime/e9;", "Lcom/aibrowser/runtime/gs6;", "ai-chat"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class e9 extends gs6 {
    public final sj3 b;
    public final r9 c;
    public final p9 d;
    public final oz5 e;
    public final xy5 f;
    public vx5 g;
    public String h;
    public final mz4 i;

    public e9(sj3 sj3Var, r9 r9Var, p9 p9Var, oz5 oz5Var) {
        r9Var.getClass();
        p9Var.getClass();
        this.b = sj3Var;
        this.c = r9Var;
        this.d = p9Var;
        this.e = oz5Var;
        xy5 xy5VarM = rl3.m(new y8(lq1.k, "", null, m9.k, ((m44) r9Var).g, w9.a, false, null));
        this.f = xy5VarM;
        this.i = qp2.q(xy5VarM);
        g11 g11Var = null;
        qp2.U(b91.D(this), null, null, new a9(this, g11Var, (byte) 0), 3);
        qp2.U(b91.D(this), null, null, new a9(this, g11Var, (byte) 1), 3);
        qp2.U(b91.D(this), null, null, new w((byte) 5, g11Var, (Object) this), 3);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x007e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0068, code lost:
    
        if (r10 == r6) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object e(java.lang.String r8, com.aibrowser.runtime.y8 r9, com.aibrowser.runtime.h11 r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof com.aibrowser.runtime.b9
            if (r0 == 0) goto L13
            r0 = r10
            com.aibrowser.runtime.b9 r0 = (com.aibrowser.runtime.b9) r0
            int r1 = r0.o
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.o = r1
            goto L18
        L13:
            com.aibrowser.runtime.b9 r0 = new com.aibrowser.runtime.b9
            r0.<init>(r7, r10)
        L18:
            java.lang.Object r10 = r0.m
            int r1 = r0.o
            com.aibrowser.runtime.oz5 r2 = r7.e
            r3 = 2
            r4 = 1
            r5 = 0
            com.aibrowser.runtime.e31 r6 = com.aibrowser.runtime.e31.k
            if (r1 == 0) goto L3b
            if (r1 == r4) goto L35
            if (r1 != r3) goto L2f
            java.lang.String r7 = r0.l
            com.aibrowser.runtime.et2.M(r10)
            return r7
        L2f:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            com.aibrowser.runtime.lw.r(r7)
            return r5
        L35:
            java.lang.String r8 = r0.k
            com.aibrowser.runtime.et2.M(r10)
            goto L6b
        L3b:
            com.aibrowser.runtime.et2.M(r10)
            com.aibrowser.runtime.o9 r10 = r9.c
            if (r10 == 0) goto L47
            boolean r10 = r10.d
            if (r10 != r4) goto L47
            return r5
        L47:
            java.lang.String r10 = r7.h
            if (r10 != 0) goto L6f
            r10 = 80
            java.lang.String r10 = com.aibrowser.runtime.j06.J0(r10, r8)
            com.aibrowser.runtime.l9 r1 = r9.e
            r1.getClass()
            com.aibrowser.runtime.o9 r9 = r9.c
            if (r9 == 0) goto L5d
            java.lang.String r9 = r9.b
            goto L5e
        L5d:
            r9 = r5
        L5e:
            r0.k = r8
            r0.o = r4
            java.lang.String r1 = "Qwen3 Instruct"
            java.lang.Object r10 = r2.f(r10, r1, r9, r0)
            if (r10 != r6) goto L6b
            goto L7d
        L6b:
            java.lang.String r10 = (java.lang.String) r10
            r7.h = r10
        L6f:
            r0.k = r5
            r0.l = r10
            r0.o = r3
            com.aibrowser.runtime.y7 r7 = com.aibrowser.runtime.y7.k
            java.lang.Object r7 = r2.a(r10, r7, r8, r0)
            if (r7 != r6) goto L7e
        L7d:
            return r6
        L7e:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.e9.e(java.lang.String, com.aibrowser.runtime.y8, com.aibrowser.runtime.h11):java.lang.Object");
    }

    public final void f(m9 m9Var) {
        while (true) {
            xy5 xy5Var = this.f;
            Object value = xy5Var.getValue();
            m9 m9Var2 = m9Var;
            if (xy5Var.h(value, y8.a((y8) value, null, null, null, m9Var2, null, false, null, 119))) {
                return;
            } else {
                m9Var = m9Var2;
            }
        }
    }

    public final void g() {
        Object value;
        y8 y8Var;
        xy5 xy5Var = this.f;
        y8 y8Var2 = (y8) xy5Var.getValue();
        String string = j06.K0(y8Var2.b).toString();
        if (string.length() == 0 || y8Var2.g || !qp2.o(y8Var2.f, x9.a)) {
            return;
        }
        List<x7> list = y8Var2.a;
        ArrayList arrayList = new ArrayList(js0.p0(list, 10));
        for (x7 x7Var : list) {
            arrayList.add(new j9(x7Var.a, x7Var.b));
        }
        do {
            value = xy5Var.getValue();
            y8Var = (y8) value;
        } while (!xy5Var.h(value, y8.a(y8Var, is0.U0(is0.U0(y8Var.a, new x7(t9.l, string)), new x7(t9.m, "")), "", null, null, null, true, null, 60)));
        this.g = qp2.U(b91.D(this), null, null, new d9(this, string, y8Var2, arrayList, (g11) null), 3);
    }

    public final void h(String str) {
        while (true) {
            xy5 xy5Var = this.f;
            Object value = xy5Var.getValue();
            String str2 = str;
            if (xy5Var.h(value, y8.a((y8) value, null, str2, null, null, null, false, null, 125))) {
                return;
            } else {
                str = str2;
            }
        }
    }
}
