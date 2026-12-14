package com.aibrowser.runtime;

import android.view.InputDevice;
import android.view.KeyEvent;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class rj implements k82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;

    public /* synthetic */ rj(Object obj, Object obj2, byte b) {
        this.k = b;
        this.l = obj;
        this.m = obj2;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        long j;
        boolean zG = false;
        switch (this.k) {
            case 0:
                qj qjVar = (qj) this.l;
                sj sjVar = (sj) this.m;
                synchronized (qjVar.o) {
                    qjVar.q.remove(sjVar);
                }
                return nm6.a;
            case 1:
                KeyEvent keyEventB = ((o03) obj).b();
                if (((uc3) this.l).a() == md2.l && io8.a(keyEventB)) {
                    ((y96) this.m).d(null);
                    zG = true;
                }
                return Boolean.valueOf(zG);
            case 2:
                pv5 pv5Var = (pv5) obj;
                synchronized (sv5.c) {
                    j = sv5.e;
                    sv5.e = 1 + j;
                }
                return new iu3(j, pv5Var, (k82) this.l, (k82) this.m);
            default:
                KeyEvent keyEventB2 = ((o03) obj).b();
                h32 h32Var = (h32) this.l;
                InputDevice device = keyEventB2.getDevice();
                if (device != null && device.supportsSource(513) && ((!device.isVirtual() || keyEventB2.getSource() == 33554433) && jo8.a(ko8.b(keyEventB2), 2) && keyEventB2.getSource() != 257)) {
                    if (hq2.C(19, keyEventB2)) {
                        zG = ((k32) h32Var).g(5, true);
                    } else if (hq2.C(20, keyEventB2)) {
                        zG = ((k32) h32Var).g(6, true);
                    } else if (hq2.C(21, keyEventB2)) {
                        zG = ((k32) h32Var).g(3, true);
                    } else if (hq2.C(22, keyEventB2)) {
                        zG = ((k32) h32Var).g(4, true);
                    } else if (hq2.C(23, keyEventB2)) {
                        iw5 iw5Var = ((uc3) this.m).c;
                        if (iw5Var != null) {
                            ((mc1) iw5Var).b();
                        }
                        zG = true;
                    }
                }
                return Boolean.valueOf(zG);
        }
    }
}
