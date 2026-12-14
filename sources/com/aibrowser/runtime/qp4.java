package com.aibrowser.runtime;

import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class qp4 {
    public final int a;
    public final z72 b;
    public final ReentrantLock c = new ReentrantLock();
    public int d;
    public boolean e;
    public final az0[] f;
    public final an5 g;
    public final uw h;

    public qp4(int i, z72 z72Var) {
        this.a = i;
        this.b = z72Var;
        this.f = new az0[i];
        int i2 = bn5.a;
        this.g = new an5(i);
        this.h = new uw(i);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object a(h11 h11Var) {
        op4 op4Var;
        uw uwVar = this.h;
        if (h11Var instanceof op4) {
            op4Var = (op4) h11Var;
            int i = op4Var.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                op4Var.m = i - Integer.MIN_VALUE;
            } else {
                op4Var = new op4(this, h11Var);
            }
        } else {
            op4Var = new op4(this, h11Var);
        }
        Object obj = op4Var.k;
        int i2 = op4Var.m;
        an5 an5Var = this.g;
        if (i2 == 0) {
            et2.M(obj);
            op4Var.m = 1;
            Object objC = an5Var.c(op4Var);
            e31 e31Var = e31.k;
            if (objC == e31Var) {
                return e31Var;
            }
        } else {
            if (i2 != 1) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            et2.M(obj);
        }
        try {
            ReentrantLock reentrantLock = this.c;
            reentrantLock.lock();
            try {
                if (this.e) {
                    ir7.i(21, "Connection pool is closed");
                    throw null;
                }
                if (uwVar.isEmpty() && this.d < this.a) {
                    az0 az0Var = new az0((va5) this.b.a());
                    az0[] az0VarArr = this.f;
                    int i3 = this.d;
                    this.d = i3 + 1;
                    az0VarArr[i3] = az0Var;
                    uwVar.addLast(az0Var);
                }
                az0 az0Var2 = (az0) uwVar.removeLast();
                reentrantLock.unlock();
                return az0Var2;
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        } catch (Throwable th2) {
            an5Var.e();
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0055 A[Catch: all -> 0x0077, TRY_LEAVE, TryCatch #1 {all -> 0x0077, blocks: (B:20:0x003c, B:22:0x0055, B:28:0x006a, B:29:0x0071), top: B:51:0x003c }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0062 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x0063  */
    /* JADX WARN: Code duplicated, block: B:28:0x006a A[Catch: all -> 0x0077, TRY_ENTER, TryCatch #1 {all -> 0x0077, blocks: (B:20:0x003c, B:22:0x0055, B:28:0x006a, B:29:0x0071), top: B:51:0x003c }] */
    /* JADX WARN: Code duplicated, block: B:36:0x0082 A[Catch: all -> 0x0086, TryCatch #0 {all -> 0x0086, blocks: (B:34:0x007e, B:36:0x0082, B:40:0x008a, B:44:0x0091), top: B:49:0x007e }] */
    /* JADX WARN: Code duplicated, block: B:39:0x0088  */
    /* JADX WARN: Code duplicated, block: B:40:0x008a A[Catch: all -> 0x0086, TryCatch #0 {all -> 0x0086, blocks: (B:34:0x007e, B:36:0x0082, B:40:0x008a, B:44:0x0091), top: B:49:0x007e }] */
    /* JADX WARN: Code duplicated, block: B:42:0x008e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:44:0x0091 A[Catch: all -> 0x0086, TRY_LEAVE, TryCatch #0 {all -> 0x0086, blocks: (B:34:0x007e, B:36:0x0082, B:40:0x008a, B:44:0x0091), top: B:49:0x007e }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0063 -> B:27:0x0065). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:18:0x0034
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object b(long r10, com.aibrowser.runtime.lt r12, com.aibrowser.runtime.h11 r13) {
        /*
            r9 = this;
            boolean r0 = r13 instanceof com.aibrowser.runtime.pp4
            if (r0 == 0) goto L13
            r0 = r13
            com.aibrowser.runtime.pp4 r0 = (com.aibrowser.runtime.pp4) r0
            int r1 = r0.p
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.p = r1
            goto L18
        L13:
            com.aibrowser.runtime.pp4 r0 = new com.aibrowser.runtime.pp4
            r0.<init>(r9, r13)
        L18:
            java.lang.Object r13 = r0.n
            int r1 = r0.p
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L34
            if (r1 != r2) goto L2e
            long r10 = r0.k
            com.aibrowser.runtime.m15 r12 = r0.m
            com.aibrowser.runtime.z72 r1 = r0.l
            com.aibrowser.runtime.et2.M(r13)     // Catch: java.lang.Throwable -> L2c
            goto L65
        L2c:
            r13 = move-exception
            goto L79
        L2e:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            com.aibrowser.runtime.lw.r(r9)
            return r3
        L34:
            com.aibrowser.runtime.et2.M(r13)
        L37:
            com.aibrowser.runtime.m15 r13 = new com.aibrowser.runtime.m15
            r13.<init>()
            com.aibrowser.runtime.y r1 = new com.aibrowser.runtime.y     // Catch: java.lang.Throwable -> L77
            r4 = 26
            r1.<init>(r13, r9, r3, r4)     // Catch: java.lang.Throwable -> L77
            r0.l = r12     // Catch: java.lang.Throwable -> L77
            r0.m = r13     // Catch: java.lang.Throwable -> L77
            r0.k = r10     // Catch: java.lang.Throwable -> L77
            r0.p = r2     // Catch: java.lang.Throwable -> L77
            long r4 = com.aibrowser.runtime.he.o0(r10)     // Catch: java.lang.Throwable -> L77
            r6 = 0
            int r6 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r6 <= 0) goto L6a
            com.aibrowser.runtime.de6 r6 = new com.aibrowser.runtime.de6     // Catch: java.lang.Throwable -> L77
            r6.<init>(r4, r0)     // Catch: java.lang.Throwable -> L77
            java.lang.Object r1 = com.aibrowser.runtime.a88.b(r6, r1)     // Catch: java.lang.Throwable -> L77
            com.aibrowser.runtime.e31 r4 = com.aibrowser.runtime.e31.k
            if (r1 != r4) goto L63
            return r4
        L63:
            r1 = r12
            r12 = r13
        L65:
            r13 = r12
            r12 = r1
            r1 = r0
            r0 = r3
            goto L7e
        L6a:
            com.aibrowser.runtime.ce6 r1 = new com.aibrowser.runtime.ce6     // Catch: java.lang.Throwable -> L77
            java.lang.String r4 = "Timed out immediately"
            r1.<init>(r4, r3)     // Catch: java.lang.Throwable -> L77
            throw r1     // Catch: java.lang.Throwable -> L77
        L72:
            r8 = r1
            r1 = r12
            r12 = r13
            r13 = r8
            goto L79
        L77:
            r1 = move-exception
            goto L72
        L79:
            r8 = r13
            r13 = r12
            r12 = r1
            r1 = r0
            r0 = r8
        L7e:
            boolean r4 = r0 instanceof com.aibrowser.runtime.ce6     // Catch: java.lang.Throwable -> L86
            if (r4 == 0) goto L88
            r12.a()     // Catch: java.lang.Throwable -> L86
            goto L8f
        L86:
            r10 = move-exception
            goto L92
        L88:
            if (r0 != 0) goto L91
            java.lang.Object r13 = r13.k     // Catch: java.lang.Throwable -> L86
            if (r13 == 0) goto L8f
            return r13
        L8f:
            r0 = r1
            goto L37
        L91:
            throw r0     // Catch: java.lang.Throwable -> L86
        L92:
            java.lang.Object r11 = r13.k
            com.aibrowser.runtime.az0 r11 = (com.aibrowser.runtime.az0) r11
            if (r11 == 0) goto L9b
            r9.e(r11)
        L9b:
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.qp4.b(long, com.aibrowser.runtime.lt, com.aibrowser.runtime.h11):java.lang.Object");
    }

    public final void c() {
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        try {
            this.e = true;
            for (az0 az0Var : this.f) {
                if (az0Var != null) {
                    az0Var.close();
                }
            }
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final void d(StringBuilder sb) {
        uw uwVar = this.h;
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        try {
            df3 df3VarF = qp2.F();
            int i = uwVar.m;
            for (int i2 = 0; i2 < i; i2++) {
                df3VarF.add(uwVar.get(i2));
            }
            df3 df3VarT = qp2.t(df3VarF);
            sb.append('\t' + toString() + " (");
            sb.append("capacity=" + this.a + ", ");
            sb.append("permits=" + Math.max(mx.a.getIntVolatile(this.g, zm5.r), 0) + ", ");
            sb.append("queue=(size=" + df3VarT.a() + ")[" + is0.L0(df3VarT, null, null, null, null, 63) + ']');
            sb.append(")");
            sb.append('\n');
            az0[] az0VarArr = this.f;
            int length = az0VarArr.length;
            int i3 = 0;
            for (int i4 = 0; i4 < length; i4++) {
                az0 az0Var = az0VarArr[i4];
                i3++;
                StringBuilder sb2 = new StringBuilder();
                sb2.append("\t\t[");
                sb2.append(i3);
                sb2.append("] - ");
                sb2.append(az0Var != null ? az0Var.k.toString() : null);
                sb.append(sb2.toString());
                sb.append('\n');
                if (az0Var != null) {
                    az0Var.d(sb);
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void e(az0 az0Var) {
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        try {
            this.h.addLast(az0Var);
            reentrantLock.unlock();
            this.g.e();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
