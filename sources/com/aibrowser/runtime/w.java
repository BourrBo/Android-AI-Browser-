package com.aibrowser.runtime;

import com.aibrowser.app.AiBrowserApplication;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class w extends x26 implements o82 {
    public final /* synthetic */ byte k;
    public boolean l;
    public Object m;
    public final /* synthetic */ Object n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(g11 g11Var, k82 k82Var, x75 x75Var) {
        super(2, g11Var);
        this.k = (byte) 28;
        this.m = x75Var;
        this.n = k82Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        byte b = this.k;
        Object obj2 = this.n;
        switch (b) {
            case 0:
                return new w((gt3) this.m, (rg2) obj2, g11Var, (byte) 0);
            case 1:
                return new w((gt3) this.m, (sg2) obj2, g11Var, (byte) 1);
            case 2:
                w wVar = new w((byte) 2, g11Var, (AiBrowserApplication) obj2);
                wVar.m = obj;
                return wVar;
            case 3:
                return new w((t45) this.m, (h7) obj2, g11Var, (byte) 3);
            case 4:
                return new w((y8) this.m, (nb3) obj2, g11Var, (byte) 4);
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                w wVar2 = new w((byte) 5, g11Var, (e9) obj2);
                wVar2.m = obj;
                return wVar2;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                return new w((p9) this.m, (ha) obj2, g11Var, (byte) 6);
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                return new w((nc) this.m, (pt) obj2, g11Var, (byte) 7);
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                w wVar3 = new w((byte) 8, g11Var, (lh) obj2);
                wVar3.m = obj;
                return wVar3;
            case lo8.a /* 9 */:
                w wVar4 = new w((byte) 9, g11Var, (cq4) obj2);
                wVar4.m = obj;
                return wVar4;
            case lo8.b /* 10 */:
                return new w((bg6) this.m, (eh0) obj2, g11Var, (byte) 10);
            case 11:
                return new w((uk) this.m, (String) obj2, g11Var, (byte) 11);
            case lo8.c /* 12 */:
                return new w((qs) this.m, (pt) obj2, g11Var, (byte) 12);
            case 13:
                return new w((byte) 13, g11Var, (vs) obj2);
            case 14:
                return new w((byte) 14, g11Var, (tv) obj2);
            case xb8.e /* 15 */:
                return new w((s32) this.m, (ff6) obj2, g11Var, (byte) 15);
            case 16:
                return new w((o) this.m, (String) obj2, g11Var, (byte) 16);
            case 17:
                return new w((p70) this.m, (c15) obj2, g11Var, (byte) 17);
            case 18:
                return new w((x70) this.m, (f30) obj2, g11Var, (byte) 18);
            case 19:
                w wVar5 = new w((byte) 19, g11Var, (rr) obj2);
                wVar5.m = obj;
                return wVar5;
            case 20:
                return new w((e12) this.m, (rr) obj2, g11Var, (byte) 20);
            case 21:
                w wVar6 = new w((byte) 21, g11Var, (jn0) obj2);
                wVar6.m = obj;
                return wVar6;
            case 22:
                return new w((yt0) this.m, (wg4) obj2, g11Var, (byte) 22);
            case 23:
                return new w((sw0) this.m, (Runnable) obj2, g11Var, (byte) 23);
            case 24:
                return new w((o82) this.m, (yp4) obj2, g11Var, (byte) 24);
            case 25:
                return new w((o82) this.m, (m15) obj2, g11Var, (byte) 25);
            case 26:
                return new w((y96) this.m, (t70) obj2, g11Var, (byte) 26);
            case 27:
                return new w((fp4) this.m, (y96) obj2, g11Var, (byte) 27);
            case 28:
                return new w(g11Var, (k82) obj2, (x75) this.m);
            default:
                return new w((gt3) this.m, (ku3) obj2, g11Var, (byte) 29);
        }
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        byte b = this.k;
        e31 e31Var = e31.k;
        nm6 nm6Var = nm6.a;
        switch (b) {
            case 0:
                return ((w) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 1:
                return ((w) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 2:
                return ((w) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 3:
                return ((w) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 4:
                return ((w) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                return ((w) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                ((w) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
                return e31Var;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                return ((w) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                ((w) create((hm2) obj, (g11) obj2)).invokeSuspend(nm6Var);
                return e31Var;
            case lo8.a /* 9 */:
                return ((w) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case lo8.b /* 10 */:
                ((w) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
                return e31Var;
            case 11:
                return ((w) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case lo8.c /* 12 */:
                return ((w) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 13:
                return ((w) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 14:
                return ((w) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case xb8.e /* 15 */:
                return ((w) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 16:
                return ((w) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 17:
                return ((w) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 18:
                return ((w) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 19:
                return ((w) create((f12) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 20:
                return ((w) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 21:
                return ((w) create((f12) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 22:
                return ((w) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 23:
                return ((w) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 24:
                return ((w) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 25:
                return ((w) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 26:
                return ((w) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 27:
                return ((w) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 28:
                return ((w) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            default:
                return ((w) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:240:0x043b  */
    /* JADX WARN: Code duplicated, block: B:242:0x0452  */
    /* JADX WARN: Code duplicated, block: B:244:0x0460  */
    /* JADX WARN: Code duplicated, block: B:248:0x046e  */
    /* JADX WARN: Code duplicated, block: B:250:0x047b  */
    /* JADX WARN: Code duplicated, block: B:253:0x0483  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:243:0x045e -> B:245:0x0462). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.aibrowser.runtime.s10
    public final java.lang.Object invokeSuspend(java.lang.Object r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1918
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.w.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w(byte b, g11 g11Var, Object obj) {
        super(2, g11Var);
        this.k = b;
        this.n = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w(Object obj, Object obj2, g11 g11Var, byte b) {
        super(2, g11Var);
        this.k = b;
        this.m = obj;
        this.n = obj2;
    }
}
