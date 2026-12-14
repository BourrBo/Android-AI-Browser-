package com.aibrowser.runtime;

import com.aibrowser.app.MainActivity;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class sc extends x26 implements o82 {
    public final /* synthetic */ byte k;
    public boolean l;
    public final /* synthetic */ Object m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sc(byte b, g11 g11Var, Object obj) {
        super(2, g11Var);
        this.k = b;
        this.m = obj;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        byte b = this.k;
        Object obj2 = this.m;
        switch (b) {
            case 0:
                return new sc((byte) 0, g11Var, (tc) obj2);
            case 1:
                return new sc((byte) 1, g11Var, (uk) obj2);
            case 2:
                return new sc((byte) 2, g11Var, (vs) obj2);
            case 3:
                return new sc((byte) 3, g11Var, (b41) obj2);
            case 4:
                return new sc((byte) 4, g11Var, (ga1) obj2);
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                return new sc((byte) 5, g11Var, (b42) obj2);
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                return new sc((byte) 6, g11Var, (cf2) obj2);
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                return new sc((byte) 7, g11Var, (gq2) obj2);
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                return new sc((byte) 8, g11Var, (gm2) obj2);
            case lo8.a /* 9 */:
                return new sc((byte) 9, g11Var, (MainActivity) obj2);
            case lo8.b /* 10 */:
                return new sc((byte) 10, g11Var, (pp3) obj2);
            case 11:
                return new sc((byte) 11, g11Var, (al) obj2);
            case lo8.c /* 12 */:
                return new sc((byte) 12, g11Var, (yr3) obj2);
            case 13:
                return new sc((byte) 13, g11Var, (du0) obj2);
            case 14:
                return new sc((byte) 14, g11Var, (wj5) obj2);
            case xb8.e /* 15 */:
                return new sc((byte) 15, g11Var, (rl5) obj2);
            case 16:
                return new sc((byte) 16, g11Var, (r76) obj2);
            case 17:
                return new sc((byte) 17, g11Var, (d41) obj2);
            case 18:
                return new sc((byte) 18, g11Var, (g96) obj2);
            case 19:
                return new sc((byte) 19, g11Var, (y96) obj2);
            case 20:
                return new sc((byte) 20, g11Var, (ns) obj2);
            default:
                return new sc((byte) 21, g11Var, (yh6) obj2);
        }
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        byte b = this.k;
        e31 e31Var = e31.k;
        nm6 nm6Var = nm6.a;
        switch (b) {
            case 0:
                return ((sc) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 1:
                ((sc) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
                return e31Var;
            case 2:
                ((sc) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
                return e31Var;
            case 3:
                return ((sc) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 4:
                return ((sc) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                return ((sc) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                return ((sc) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                return ((sc) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                return ((sc) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case lo8.a /* 9 */:
                ((sc) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
                return e31Var;
            case lo8.b /* 10 */:
                return ((sc) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 11:
                return ((sc) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case lo8.c /* 12 */:
                return ((sc) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 13:
                return ((sc) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 14:
                return ((sc) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case xb8.e /* 15 */:
                long j = ((c34) obj).a;
                return new sc((byte) 15, (g11) obj2, (rl5) this.m).invokeSuspend(nm6Var);
            case 16:
                return ((sc) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 17:
                return ((sc) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 18:
                return ((sc) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 19:
                return ((sc) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 20:
                return ((sc) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            default:
                return ((sc) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:294:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:212:0x03c0 -> B:214:0x03c3). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:205:0x03a6
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.aibrowser.runtime.s10
    public final java.lang.Object invokeSuspend(java.lang.Object r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1158
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.sc.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
