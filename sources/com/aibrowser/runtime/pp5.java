package com.aibrowser.runtime;

import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class pp5 extends x26 implements o82 {
    public final /* synthetic */ byte k;
    public boolean l;
    public /* synthetic */ Object m;
    public final /* synthetic */ up5 n;
    public final /* synthetic */ Uri o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pp5(up5 up5Var, Uri uri, g11 g11Var, byte b) {
        super(2, g11Var);
        this.k = b;
        this.n = up5Var;
        this.o = uri;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        byte b = this.k;
        Uri uri = this.o;
        up5 up5Var = this.n;
        switch (b) {
            case 0:
                pp5 pp5Var = new pp5(up5Var, uri, g11Var, (byte) 0);
                pp5Var.m = obj;
                return pp5Var;
            default:
                pp5 pp5Var2 = new pp5(up5Var, uri, g11Var, (byte) 1);
                pp5Var2.m = obj;
                return pp5Var2;
        }
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        char[] cArr = (char[]) obj;
        g11 g11Var = (g11) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((pp5) create(cArr, g11Var)).invokeSuspend(nm6Var);
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        Uri uri = this.o;
        up5 up5Var = this.n;
        e31 e31Var = e31.k;
        switch (b) {
            case 0:
                char[] cArr = (char[]) this.m;
                boolean z = this.l;
                if (z) {
                    if (z) {
                        et2.M(obj);
                        return nm6Var;
                    }
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                et2.M(obj);
                rr1 rr1Var = up5Var.g;
                this.m = null;
                this.l = true;
                return rr1Var.a(uri, cArr, this) == e31Var ? e31Var : nm6Var;
            default:
                char[] cArr2 = (char[]) this.m;
                boolean z2 = this.l;
                if (z2) {
                    if (z2) {
                        et2.M(obj);
                        return nm6Var;
                    }
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                et2.M(obj);
                rr1 rr1Var2 = up5Var.g;
                this.m = null;
                this.l = true;
                return rr1Var2.b(uri, cArr2, this) == e31Var ? e31Var : nm6Var;
        }
    }
}
