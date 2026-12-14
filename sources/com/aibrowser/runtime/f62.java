package com.aibrowser.runtime;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f62 implements Runnable {
    public final /* synthetic */ byte k;
    public final /* synthetic */ l62 l;

    public /* synthetic */ f62(l62 l62Var, Bundle bundle) {
        this.k = (byte) 10;
        this.l = l62Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.k;
        l62 l62Var = this.l;
        switch (b) {
            case 0:
                l62Var.X.d(bd3.ON_DESTROY);
                break;
            case 1:
                l62Var.O = true;
                break;
            case 2:
                l62Var.J();
                break;
            case 3:
                l62Var.N();
                break;
            case 4:
                l62Var.X.d(bd3.ON_RESUME);
                break;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                l62Var.I();
                break;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                l62Var.X.d(bd3.ON_CREATE);
                break;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                l72 l72Var = l62Var.Z;
                l72Var.p.G(l62Var.n);
                l62Var.n = null;
                break;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                l62Var.X.d(bd3.ON_STOP);
                break;
            case lo8.a /* 9 */:
                l62Var.Q();
                break;
            case lo8.b /* 10 */:
                l62Var.E();
                break;
            case 11:
                l62Var.P();
                break;
            case lo8.c /* 12 */:
                l62Var.X.d(bd3.ON_START);
                break;
            case 13:
                l62Var.G(l62Var.E.Z);
                break;
            case 14:
                l62Var.X.d(bd3.ON_PAUSE);
                break;
            default:
                l62Var.M();
                break;
        }
    }

    public /* synthetic */ f62(l62 l62Var, byte b) {
        this.k = b;
        this.l = l62Var;
    }
}
