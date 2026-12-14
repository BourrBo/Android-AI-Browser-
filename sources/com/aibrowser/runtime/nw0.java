package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class nw0 extends z55 implements o82 {
    public int l;
    public int m;
    public int n;
    public boolean o;
    public /* synthetic */ Object p;
    public final /* synthetic */ ow0 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nw0(ow0 ow0Var, g11 g11Var) {
        super(2, g11Var);
        this.q = ow0Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        nw0 nw0Var = new nw0(this.q, g11Var);
        nw0Var.p = obj;
        return nw0Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        return ((nw0) create((gn5) obj, (g11) obj2)).invokeSuspend(nm6.a);
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        gn5 gn5Var;
        int i;
        int i2;
        int i3;
        String strG;
        int i4;
        int i5;
        String str;
        ow0 ow0Var = this.q;
        tt3 tt3Var = ow0Var.k;
        dt3 dt3Var = ow0Var.m;
        boolean z = this.o;
        if (!z) {
            et2.M(obj);
            gn5Var = (gn5) this.p;
            i = 0;
            i2 = 0;
            i3 = 0;
        } else {
            if (!z) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = this.n;
            i2 = this.m;
            i3 = this.l;
            gn5Var = (gn5) this.p;
            et2.M(obj);
        }
        if (i3 >= Math.min(ow0Var.n + 10, dt3Var.b)) {
            return nm6.a;
        }
        int i6 = i3 + 1;
        int iC = dt3Var.c(i3);
        switch (iC) {
            case 0:
                strG = "up";
                break;
            case 1:
                Object objG = tt3Var.g(i2);
                i2++;
                strG = "down " + objG;
                break;
            case 2:
                strG = ps4.g(dt3Var.c(i6), dt3Var.c(i3 + 2), "remove ", " ");
                i6 = i3 + 3;
                break;
            case 3:
                int iC2 = dt3Var.c(i6);
                int iC3 = dt3Var.c(i3 + 2);
                int iC4 = dt3Var.c(i3 + 3);
                StringBuilder sbQ = ps4.q("move ", iC2, " ", iC3, " ");
                sbQ.append(iC4);
                strG = sbQ.toString();
                i6 = i3 + 4;
                break;
            case 4:
                strG = "clear";
                break;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                i4 = i3 + 2;
                int iC5 = dt3Var.c(i6);
                i5 = i2 + 1;
                str = "insertBottomUp " + iC5 + " " + tt3Var.g(i2);
                int i7 = i4;
                strG = str;
                i6 = i7;
                i2 = i5;
                break;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                i4 = i3 + 2;
                int iC6 = dt3Var.c(i6);
                i5 = i2 + 1;
                str = "insertTopDown " + iC6 + " " + tt3Var.g(i2);
                int i8 = i4;
                strG = str;
                i6 = i8;
                i2 = i5;
                break;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                Object objG2 = tt3Var.g(i2);
                objG2.getClass();
                pj6.S(2, objG2);
                i2 += 2;
                strG = "apply " + ((o82) objG2);
                break;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                strG = "reuse " + ow0Var.l.g(i);
                i++;
                break;
            case lo8.a /* 9 */:
                strG = "recompose pending";
                break;
            default:
                strG = ps4.h(iC, "unknown op: ");
                break;
        }
        this.p = gn5Var;
        this.l = i6;
        this.m = i2;
        this.n = i;
        this.o = true;
        gn5Var.c(i3 + ": " + strG, this);
        return e31.k;
    }
}
