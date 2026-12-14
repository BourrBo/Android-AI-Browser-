package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class mg extends x26 implements o82 {
    public final /* synthetic */ byte k;
    public byte l;
    public /* synthetic */ Object m;
    public final /* synthetic */ Object n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mg(Object obj, Object obj2, g11 g11Var, byte b) {
        super(2, g11Var);
        this.k = b;
        this.m = obj;
        this.n = obj2;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        byte b = this.k;
        Object obj2 = this.n;
        switch (b) {
            case 0:
                return new mg((og) this.m, (gm2) obj2, g11Var, (byte) 0);
            case 1:
                return new mg((hu3) this.m, (eh0) obj2, g11Var, (byte) 1);
            case 2:
                return new mg((yt0) this.m, (wg4) obj2, g11Var, (byte) 2);
            case 3:
                return new mg((bt2) this.m, (d41) obj2, g11Var, (byte) 3);
            case 4:
                mg mgVar = new mg((byte) 4, g11Var, (tk1) obj2);
                mgVar.m = obj;
                return mgVar;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                mg mgVar2 = new mg((byte) 5, g11Var, (yr3) obj2);
                mgVar2.m = obj;
                return mgVar2;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                return new mg((bj5) this.m, (String) obj2, g11Var, (byte) 6);
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                return new mg((bt2) this.m, (ys4) obj2, g11Var, (byte) 7);
            default:
                mg mgVar3 = new mg((byte) 8, g11Var, (yh6) obj2);
                mgVar3.m = obj;
                return mgVar3;
        }
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        byte b = this.k;
        e31 e31Var = e31.k;
        nm6 nm6Var = nm6.a;
        switch (b) {
            case 0:
                return ((mg) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 1:
                ((mg) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
                return e31Var;
            case 2:
                return ((mg) create((vi4) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 3:
                ((mg) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
                return e31Var;
            case 4:
                return ((mg) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                return ((mg) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                return ((mg) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                return ((mg) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            default:
                return ((mg) create((uf6) obj, (g11) obj2)).invokeSuspend(nm6Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:134:0x0215  */
    /* JADX WARN: Code duplicated, block: B:208:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:104:0x01b4 -> B:95:0x0184). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:136:0x021f -> B:138:0x0222). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:81:0x0161 -> B:75:0x012f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:208:?
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.aibrowser.runtime.s10
    public final java.lang.Object invokeSuspend(java.lang.Object r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 852
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.mg.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mg(byte b, g11 g11Var, Object obj) {
        super(2, g11Var);
        this.k = b;
        this.n = obj;
    }
}
