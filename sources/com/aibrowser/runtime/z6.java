package com.aibrowser.runtime;

import android.os.CancellationSignal;
import android.service.autofill.FillCallback;
import com.aibrowser.feature.password.AiBrowserAutofillService;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class z6 extends x26 implements o82 {
    public final /* synthetic */ byte k;
    public boolean l;
    public Object m;
    public Object n;
    public Object o;
    public final /* synthetic */ Object p;
    public final /* synthetic */ Object q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z6(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, g11 g11Var, byte b) {
        super(2, g11Var);
        this.k = b;
        this.m = obj;
        this.n = obj2;
        this.o = obj3;
        this.p = obj4;
        this.q = obj5;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        byte b = this.k;
        Object obj2 = this.q;
        Object obj3 = this.p;
        switch (b) {
            case 0:
                return new z6((CancellationSignal) this.o, (FillCallback) this.n, (AiBrowserAutofillService) obj3, (w6) obj2, g11Var);
            case 1:
                z6 z6Var = new z6((String) obj3, (u95) obj2, g11Var, (byte) 1);
                z6Var.o = obj;
                return z6Var;
            case 2:
                z6 z6Var2 = new z6((lh) this.n, (k82) this.o, (og) obj3, (lc3) obj2, g11Var, (byte) 2);
                z6Var2.m = obj;
                return z6Var2;
            case 3:
                return new z6((String) this.m, (String) this.n, (av5) this.o, (nu6) obj3, (ku3) obj2, g11Var, (byte) 3);
            case 4:
                z6 z6Var3 = new z6((uk) this.n, (xg) this.o, (k82) obj3, (String) obj2, g11Var, (byte) 4);
                z6Var3.m = obj;
                return z6Var3;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                return new z6((t70) this.m, (bb6) this.n, (uc3) this.o, (qb6) obj3, (k34) obj2, g11Var, (byte) 5);
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                return new z6((String) obj3, (wk4) obj2, g11Var, (byte) 6);
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                return new z6((yi2) this.m, (zz4) this.n, (jt5) this.o, (pc2) obj3, (ni2) obj2, g11Var, (byte) 7);
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                z6 z6Var4 = new z6((r46) this.n, (wc0) this.o, (g80) obj3, (uk) obj2, g11Var, (byte) 8);
                z6Var4.m = obj;
                return z6Var4;
            case lo8.a /* 9 */:
                z6 z6Var5 = new z6((r46) this.n, (y80) this.o, (String) obj3, (String) obj2, g11Var, (byte) 9);
                z6Var5.m = obj;
                return z6Var5;
            case lo8.b /* 10 */:
                z6 z6Var6 = new z6((fp4) this.n, (p82) this.o, (k82) obj3, (ys4) obj2, g11Var, (byte) 10);
                z6Var6.m = obj;
                return z6Var6;
            default:
                z6 z6Var7 = new z6((pf6) this.o, (hf5) obj3, (m15) obj2, g11Var);
                z6Var7.n = obj;
                return z6Var7;
        }
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        switch (b) {
            case 0:
                return ((z6) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 1:
                return ((z6) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 2:
                ((z6) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
                return e31.k;
            case 3:
                return ((z6) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 4:
                return ((z6) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                return ((z6) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                return ((z6) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                return ((z6) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                return ((z6) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case lo8.a /* 9 */:
                return ((z6) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case lo8.b /* 10 */:
                return ((z6) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            default:
                return ((z6) create((ff5) obj, (g11) obj2)).invokeSuspend(nm6Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:106:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:108:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:116:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:119:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:121:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:12:0x007a  */
    /* JADX WARN: Code duplicated, block: B:14:0x008e  */
    /* JADX WARN: Code duplicated, block: B:15:0x0091  */
    /* JADX WARN: Code duplicated, block: B:18:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:19:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:293:0x0683 A[Catch: all -> 0x06b5, TryCatch #1 {all -> 0x06b5, blocks: (B:291:0x067f, B:293:0x0683, B:295:0x0690, B:297:0x069d, B:301:0x06ad, B:302:0x06b4, B:305:0x06b8, B:306:0x06bf, B:307:0x06c0, B:308:0x06c7), top: B:335:0x067f, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:295:0x0690 A[Catch: all -> 0x06b5, TryCatch #1 {all -> 0x06b5, blocks: (B:291:0x067f, B:293:0x0683, B:295:0x0690, B:297:0x069d, B:301:0x06ad, B:302:0x06b4, B:305:0x06b8, B:306:0x06bf, B:307:0x06c0, B:308:0x06c7), top: B:335:0x067f, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:297:0x069d A[Catch: all -> 0x06b5, TRY_LEAVE, TryCatch #1 {all -> 0x06b5, blocks: (B:291:0x067f, B:293:0x0683, B:295:0x0690, B:297:0x069d, B:301:0x06ad, B:302:0x06b4, B:305:0x06b8, B:306:0x06bf, B:307:0x06c0, B:308:0x06c7), top: B:335:0x067f, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:299:0x06a9 A[Catch: all -> 0x0621, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0621, blocks: (B:278:0x061a, B:290:0x0679, B:299:0x06a9, B:311:0x06ca, B:312:0x06cd, B:287:0x063d, B:291:0x067f, B:293:0x0683, B:295:0x0690, B:297:0x069d, B:301:0x06ad, B:302:0x06b4, B:305:0x06b8, B:306:0x06bf, B:307:0x06c0, B:308:0x06c7, B:309:0x06c8), top: B:334:0x060d, inners: #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:301:0x06ad A[Catch: all -> 0x06b5, TRY_ENTER, TryCatch #1 {all -> 0x06b5, blocks: (B:291:0x067f, B:293:0x0683, B:295:0x0690, B:297:0x069d, B:301:0x06ad, B:302:0x06b4, B:305:0x06b8, B:306:0x06bf, B:307:0x06c0, B:308:0x06c7), top: B:335:0x067f, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:305:0x06b8 A[Catch: all -> 0x06b5, TryCatch #1 {all -> 0x06b5, blocks: (B:291:0x067f, B:293:0x0683, B:295:0x0690, B:297:0x069d, B:301:0x06ad, B:302:0x06b4, B:305:0x06b8, B:306:0x06bf, B:307:0x06c0, B:308:0x06c7), top: B:335:0x067f, outer: #0 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0091 -> B:16:0x0093). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.aibrowser.runtime.s10
    public final java.lang.Object invokeSuspend(java.lang.Object r27) {
        /*
            Method dump skipped, instruction units count: 1874
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.z6.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z6(pf6 pf6Var, hf5 hf5Var, m15 m15Var, g11 g11Var) {
        super(2, g11Var);
        this.k = (byte) 11;
        this.o = pf6Var;
        this.p = hf5Var;
        this.q = m15Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z6(Object obj, Object obj2, Object obj3, Object obj4, g11 g11Var, byte b) {
        super(2, g11Var);
        this.k = b;
        this.n = obj;
        this.o = obj2;
        this.p = obj3;
        this.q = obj4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z6(CancellationSignal cancellationSignal, FillCallback fillCallback, AiBrowserAutofillService aiBrowserAutofillService, w6 w6Var, g11 g11Var) {
        super(2, g11Var);
        this.k = (byte) 0;
        this.o = cancellationSignal;
        this.n = fillCallback;
        this.p = aiBrowserAutofillService;
        this.q = w6Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z6(String str, Object obj, g11 g11Var, byte b) {
        super(2, g11Var);
        this.k = b;
        this.p = str;
        this.q = obj;
    }
}
