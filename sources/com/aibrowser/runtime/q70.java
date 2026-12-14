package com.aibrowser.runtime;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class q70 {
    public final nu3 a;

    public q70(byte b) {
        switch (b) {
            case 1:
                this.a = new nu3(0, new n93[16]);
                break;
            default:
                this.a = new nu3(0, new g01[16]);
                break;
        }
    }

    public void a(CancellationException cancellationException) {
        nu3 nu3Var = this.a;
        int i = nu3Var.m;
        il0[] il0VarArr = new il0[i];
        for (int i2 = 0; i2 < i; i2++) {
            il0VarArr[i2] = ((g01) nu3Var.k[i2]).b;
        }
        for (int i3 = 0; i3 < i; i3++) {
            il0VarArr[i3].q(cancellationException);
        }
        if (nu3Var.m == 0) {
            return;
        }
        ul2.c("uncancelled requests present");
    }

    public void b() throws ni1 {
        nu3 nu3Var = this.a;
        yn2 yn2VarR = et2.R(0, nu3Var.m);
        int i = yn2VarR.k;
        int i2 = yn2VarR.l;
        if (i <= i2) {
            while (true) {
                ((g01) nu3Var.k[i]).b.resumeWith(nm6.a);
                if (i == i2) {
                    break;
                } else {
                    i++;
                }
            }
        }
        nu3Var.g();
    }
}
