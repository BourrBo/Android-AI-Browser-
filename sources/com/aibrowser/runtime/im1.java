package com.aibrowser.runtime;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class im1 extends x26 implements o82 {
    public final /* synthetic */ byte k;
    public Object l;
    public byte m;
    public /* synthetic */ Object n;
    public Object o;
    public final /* synthetic */ Object p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public im1(r46 r46Var, String str, String str2, String str3, g11 g11Var) {
        super(2, g11Var);
        this.k = (byte) 8;
        this.l = r46Var;
        this.o = str;
        this.n = str2;
        this.p = str3;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        byte b = this.k;
        Object obj2 = this.p;
        switch (b) {
            case 0:
                im1 im1Var = new im1((byte) 0, g11Var, (jm1) obj2);
                im1Var.n = obj;
                return im1Var;
            case 1:
                im1 im1Var2 = new im1((x12) this.o, (jf4) obj2, g11Var, (byte) 1);
                im1Var2.n = obj;
                return im1Var2;
            case 2:
                im1 im1Var3 = new im1((wj5) this.l, (pv3) this.o, (pg6) obj2, g11Var, (byte) 2);
                im1Var3.n = obj;
                return im1Var3;
            case 3:
                im1 im1Var4 = new im1((byte) 3, g11Var, (bg4) obj2);
                im1Var4.n = obj;
                return im1Var4;
            case 4:
                im1 im1Var5 = new im1((byte) 4, g11Var, (bg4) obj2);
                im1Var5.n = obj;
                return im1Var5;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                return new im1((fo4) this.n, (o82) obj2, g11Var);
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                im1 im1Var6 = new im1((k82) this.l, (AtomicReference) this.o, (o82) obj2, g11Var, (byte) 6);
                im1Var6.n = obj;
                return im1Var6;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                im1 im1Var7 = new im1((f12) this.o, (o82) obj2, g11Var, (byte) 7);
                im1Var7.n = obj;
                return im1Var7;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                return new im1((r46) this.l, (String) this.o, (String) this.n, (String) obj2, g11Var);
            case lo8.a /* 9 */:
                return new im1((r46) this.o, (String) this.n, (k82) obj2, g11Var);
            default:
                im1 im1Var8 = new im1((byte) 10, g11Var, (pf6) obj2);
                im1Var8.n = obj;
                return im1Var8;
        }
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        switch (b) {
            case 0:
                return ((im1) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 1:
                return ((im1) create((f12) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 2:
                return ((im1) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 3:
                return ((im1) create((yr5) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 4:
                return ((im1) create((f12) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                return ((im1) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                return ((im1) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                return ((im1) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                return ((im1) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case lo8.a /* 9 */:
                return ((im1) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            default:
                return ((im1) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:297:0x05b4 A[PHI: r0 r2
  0x05b4: PHI (r0v17 com.aibrowser.runtime.m15) = (r0v9 com.aibrowser.runtime.m15), (r0v25 com.aibrowser.runtime.m15) binds: [B:296:0x05b1, B:320:0x0634] A[DONT_GENERATE, DONT_INLINE]
  0x05b4: PHI (r2v10 com.aibrowser.runtime.d31) = (r2v7 com.aibrowser.runtime.d31), (r2v12 com.aibrowser.runtime.d31) binds: [B:296:0x05b1, B:320:0x0634] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:303:0x05e3 A[PHI: r3
  0x05e3: PHI (r3v10 com.aibrowser.runtime.d31) = 
  (r3v4 com.aibrowser.runtime.d31)
  (r3v4 com.aibrowser.runtime.d31)
  (r3v4 com.aibrowser.runtime.d31)
  (r3v8 com.aibrowser.runtime.d31)
  (r3v13 com.aibrowser.runtime.d31)
 binds: [B:329:0x0650, B:331:0x065d, B:325:0x0649, B:336:0x066e, B:302:0x05e2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:305:0x05e9  */
    /* JADX WARN: Code duplicated, block: B:307:0x05f2  */
    /* JADX WARN: Code duplicated, block: B:310:0x0602  */
    /* JADX WARN: Code duplicated, block: B:315:0x0612  */
    /* JADX WARN: Code duplicated, block: B:318:0x0623  */
    /* JADX WARN: Code duplicated, block: B:328:0x064e A[Catch: CancellationException -> 0x064c, TryCatch #4 {CancellationException -> 0x064c, blocks: (B:322:0x0637, B:324:0x063d, B:328:0x064e, B:330:0x0652), top: B:347:0x0637 }] */
    /* JADX WARN: Code duplicated, block: B:330:0x0652 A[Catch: CancellationException -> 0x064c, TRY_LEAVE, TryCatch #4 {CancellationException -> 0x064c, blocks: (B:322:0x0637, B:324:0x063d, B:328:0x064e, B:330:0x0652), top: B:347:0x0637 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v42, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v46 */
    /* JADX WARN: Type inference failed for: r2v74 */
    /* JADX WARN: Type inference failed for: r2v75 */
    /* JADX WARN: Type inference failed for: r3v40, types: [java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:124:0x0256 -> B:115:0x0226). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0080 -> B:18:0x004d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:325:0x0649 -> B:303:0x05e3). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:329:0x0650 -> B:303:0x05e3). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:331:0x065d -> B:303:0x05e3). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:334:0x066a -> B:302:0x05e2). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:336:0x066e -> B:303:0x05e3). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.aibrowser.runtime.s10
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            Method dump skipped, instruction units count: 1692
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.im1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public im1(fo4 fo4Var, o82 o82Var, g11 g11Var) {
        super(2, g11Var);
        this.k = (byte) 5;
        this.n = fo4Var;
        this.p = o82Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public im1(r46 r46Var, String str, k82 k82Var, g11 g11Var) {
        super(2, g11Var);
        this.k = (byte) 9;
        this.o = r46Var;
        this.n = str;
        this.p = k82Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ im1(byte b, g11 g11Var, Object obj) {
        super(2, g11Var);
        this.k = b;
        this.p = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ im1(Object obj, w82 w82Var, g11 g11Var, byte b) {
        super(2, g11Var);
        this.k = b;
        this.o = obj;
        this.p = w82Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ im1(Object obj, Object obj2, Object obj3, g11 g11Var, byte b) {
        super(2, g11Var);
        this.k = b;
        this.l = obj;
        this.o = obj2;
        this.p = obj3;
    }
}
