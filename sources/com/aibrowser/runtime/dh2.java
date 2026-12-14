package com.aibrowser.runtime;

import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class dh2 implements z72 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ lh2 l;
    public final /* synthetic */ int m;

    public /* synthetic */ dh2(lh2 lh2Var, int i, List list, boolean z) {
        this.k = (byte) 0;
        this.l = lh2Var;
        this.m = i;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        switch (this.k) {
            case 0:
                lh2 lh2Var = this.l;
                int i = this.m;
                lh2Var.u.getClass();
                try {
                    lh2Var.H.w(i, ju1.CANCEL);
                    synchronized (lh2Var) {
                        lh2Var.J.remove(Integer.valueOf(i));
                    }
                } catch (IOException unused) {
                }
                return nm6.a;
            case 1:
                lh2 lh2Var2 = this.l;
                int i2 = this.m;
                lh2Var2.u.getClass();
                try {
                    lh2Var2.H.w(i2, ju1.CANCEL);
                    synchronized (lh2Var2) {
                        lh2Var2.J.remove(Integer.valueOf(i2));
                    }
                } catch (IOException unused2) {
                }
                return nm6.a;
            default:
                lh2 lh2Var3 = this.l;
                int i3 = this.m;
                lh2Var3.u.getClass();
                synchronized (lh2Var3) {
                    lh2Var3.J.remove(Integer.valueOf(i3));
                }
                return nm6.a;
        }
    }

    public /* synthetic */ dh2(lh2 lh2Var, int i, Object obj, byte b) {
        this.k = b;
        this.l = lh2Var;
        this.m = i;
    }
}
