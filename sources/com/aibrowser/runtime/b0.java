package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class b0 extends x26 implements o82 {
    public final /* synthetic */ byte k;
    public byte l;
    public Object m;
    public Object n;
    public final /* synthetic */ Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b0(Object obj, Object obj2, Object obj3, g11 g11Var, byte b) {
        super(2, g11Var);
        this.k = b;
        this.m = obj;
        this.n = obj2;
        this.o = obj3;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0054  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x005a, code lost:
    
        if (r8.A(r7) == r6) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final java.lang.Object e(java.lang.Object r8) throws java.lang.Throwable {
        /*
            r7 = this;
            java.lang.Object r0 = r7.n
            com.aibrowser.runtime.c76 r0 = (com.aibrowser.runtime.c76) r0
            byte r1 = r7.l
            r2 = 4
            r3 = 3
            r4 = 2
            r5 = 1
            com.aibrowser.runtime.e31 r6 = com.aibrowser.runtime.e31.k
            if (r1 == 0) goto L33
            if (r1 == r5) goto L2f
            if (r1 == r4) goto L29
            if (r1 == r3) goto L25
            if (r1 == r2) goto L1d
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            com.aibrowser.runtime.lw.r(r7)
            r7 = 0
            return r7
        L1d:
            java.lang.Object r7 = r7.m
            java.lang.Throwable r7 = (java.lang.Throwable) r7
            com.aibrowser.runtime.et2.M(r8)
            goto L70
        L25:
            com.aibrowser.runtime.et2.M(r8)
            goto L5d
        L29:
            com.aibrowser.runtime.et2.M(r8)     // Catch: java.lang.Throwable -> L2d
            goto L50
        L2d:
            r8 = move-exception
            goto L60
        L2f:
            com.aibrowser.runtime.et2.M(r8)     // Catch: java.lang.Throwable -> L2d
            goto L43
        L33:
            com.aibrowser.runtime.et2.M(r8)
            com.aibrowser.runtime.k82 r8 = r0.B     // Catch: java.lang.Throwable -> L2d
            if (r8 == 0) goto L43
            r7.l = r5     // Catch: java.lang.Throwable -> L2d
            java.lang.Object r8 = r8.A(r7)     // Catch: java.lang.Throwable -> L2d
            if (r8 != r6) goto L43
            goto L6e
        L43:
            java.lang.Object r8 = r7.o     // Catch: java.lang.Throwable -> L2d
            com.aibrowser.runtime.w66 r8 = (com.aibrowser.runtime.w66) r8     // Catch: java.lang.Throwable -> L2d
            r7.l = r4     // Catch: java.lang.Throwable -> L2d
            java.lang.Object r8 = r8.a(r0, r7)     // Catch: java.lang.Throwable -> L2d
            if (r8 != r6) goto L50
            goto L6e
        L50:
            com.aibrowser.runtime.k82 r8 = r0.C
            if (r8 == 0) goto L5d
            r7.l = r3
            java.lang.Object r7 = r8.A(r7)
            if (r7 != r6) goto L5d
            goto L6e
        L5d:
            com.aibrowser.runtime.nm6 r7 = com.aibrowser.runtime.nm6.a
            return r7
        L60:
            com.aibrowser.runtime.k82 r0 = r0.C
            if (r0 == 0) goto L71
            r7.m = r8
            r7.l = r2
            java.lang.Object r7 = r0.A(r7)
            if (r7 != r6) goto L6f
        L6e:
            return r6
        L6f:
            r7 = r8
        L70:
            r8 = r7
        L71:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.b0.e(java.lang.Object):java.lang.Object");
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        byte b = this.k;
        Object obj2 = this.o;
        switch (b) {
            case 0:
                return new b0((gt3) this.m, (at4) this.n, (zq0) obj2, g11Var, (byte) 0);
            case 1:
                return new b0((byte) 1, g11Var, (ff) obj2);
            case 2:
                return new b0((cy) this.n, (vx) obj2, g11Var, (byte) 2);
            case 3:
                return new b0((xy5) this.n, (ff6) obj2, g11Var, (byte) 3);
            case 4:
                b0 b0Var = new b0((byte) 4, g11Var, (rr) obj2);
                b0Var.n = obj;
                return b0Var;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                b0 b0Var2 = new b0((s9) this.n, (sj3) obj2, g11Var, (byte) 5);
                b0Var2.m = obj;
                return b0Var2;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                return new b0((ef4) this.m, (sb3) this.n, (lg4) obj2, g11Var, (byte) 6);
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                b0 b0Var3 = new b0((d14) this.n, (bj5) obj2, g11Var, (byte) 7);
                b0Var3.m = obj;
                return b0Var3;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                b0 b0Var4 = new b0((ln3) this.n, (k82) obj2, g11Var, (byte) 8);
                b0Var4.m = obj;
                return b0Var4;
            case lo8.a /* 9 */:
                b0 b0Var5 = new b0((bt2) this.n, (o82) obj2, g11Var, (byte) 9);
                b0Var5.m = obj;
                return b0Var5;
            case lo8.b /* 10 */:
                return new b0((c76) this.n, (w66) obj2, g11Var, (byte) 10);
            default:
                b0 b0Var6 = new b0((byte) 11, g11Var, (yh6) obj2);
                b0Var6.n = obj;
                return b0Var6;
        }
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        switch (b) {
            case 0:
                return ((b0) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 1:
                return ((b0) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 2:
                return ((b0) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 3:
                return ((b0) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 4:
                return ((b0) create((f12) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                return ((b0) create((f12) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                return ((b0) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                return ((b0) create((v16) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                return ((b0) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case lo8.a /* 9 */:
                return ((b0) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case lo8.b /* 10 */:
                return ((b0) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            default:
                return ((b0) create((uf6) obj, (g11) obj2)).invokeSuspend(nm6Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:159:0x023d  */
    /* JADX WARN: Code duplicated, block: B:160:0x023f  */
    /* JADX WARN: Code duplicated, block: B:187:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:189:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:192:0x0308  */
    /* JADX WARN: Code duplicated, block: B:233:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:235:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:237:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:239:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:241:0x0401  */
    /* JADX WARN: Code duplicated, block: B:244:0x040b  */
    /* JADX WARN: Code duplicated, block: B:249:0x043e  */
    /* JADX WARN: Code duplicated, block: B:251:0x0442  */
    /* JADX WARN: Code duplicated, block: B:254:0x0459  */
    /* JADX WARN: Code duplicated, block: B:258:0x0461  */
    /* JADX WARN: Code duplicated, block: B:25:0x0070  */
    /* JADX WARN: Code duplicated, block: B:261:0x0471 A[LOOP:1: B:259:0x046b->B:261:0x0471, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:391:0x066f  */
    /* JADX WARN: Code duplicated, block: B:469:0x086c  */
    /* JADX WARN: Code duplicated, block: B:528:0x0968  */
    /* JADX WARN: Code duplicated, block: B:530:0x097b  */
    /* JADX WARN: Code duplicated, block: B:532:0x097f  */
    /* JADX WARN: Code duplicated, block: B:534:0x0987  */
    /* JADX WARN: Code duplicated, block: B:535:0x0990  */
    /* JADX WARN: Code duplicated, block: B:538:0x099b  */
    /* JADX WARN: Code duplicated, block: B:555:0x09f8  */
    /* JADX WARN: Code duplicated, block: B:558:0x0a1d  */
    /* JADX WARN: Code duplicated, block: B:606:0x087f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:608:? A[LOOP:5: B:467:0x0866->B:608:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:610:0x0a20 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:612:0x0a1e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:614:? A[LOOP:6: B:553:0x09f2->B:614:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:619:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x01ba, code lost:
    
        if (r1.k(r5, r27) == r4) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x024e, code lost:
    
        if (r0 == r2) goto L163;
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x02b9, code lost:
    
        if (r1.a(r0, 0, 0, false, null, null, r7, r27) == r11) goto L246;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x02e6, code lost:
    
        if (r0.a(r1, r2, r3, true, r5, r6, r7, r27) == r11) goto L246;
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x0324, code lost:
    
        if (r10 == r11) goto L246;
     */
    /* JADX WARN: Code restructure failed: missing block: B:245:0x0427, code lost:
    
        if (r10 == r11) goto L246;
     */
    /* JADX WARN: Code restructure failed: missing block: B:398:0x0694, code lost:
    
        if (r11.d(r1, r27) == r12) goto L449;
     */
    /* JADX WARN: Code restructure failed: missing block: B:448:0x0804, code lost:
    
        if (r1.f0(r3, r27) == r12) goto L449;
     */
    /* JADX WARN: Code restructure failed: missing block: B:464:0x0856, code lost:
    
        if (r3 == r1) goto L471;
     */
    /* JADX WARN: Code restructure failed: missing block: B:496:0x08e0, code lost:
    
        if (com.aibrowser.runtime.ds3.G(r1, r0, r27) == r3) goto L503;
     */
    /* JADX WARN: Code restructure failed: missing block: B:519:0x0942, code lost:
    
        if (r0 == r2) goto L524;
     */
    /* JADX WARN: Code restructure failed: missing block: B:550:0x09e4, code lost:
    
        if (r3 == r2) goto L560;
     */
    /* JADX WARN: Code restructure failed: missing block: B:575:0x0a59, code lost:
    
        if (r2.a(r0, r27) == r1) goto L576;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x012f, code lost:
    
        if (r2.invoke(r1, r27) == r0) goto L87;
     */
    @Override // com.aibrowser.runtime.s10
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r28) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 2706
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.b0.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b0(Object obj, Object obj2, g11 g11Var, byte b) {
        super(2, g11Var);
        this.k = b;
        this.n = obj;
        this.o = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b0(byte b, g11 g11Var, Object obj) {
        super(2, g11Var);
        this.k = b;
        this.o = obj;
    }
}
