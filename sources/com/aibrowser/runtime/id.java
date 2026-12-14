package com.aibrowser.runtime;

import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class id implements Runnable {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        tt3 tt3Var = sd.V0;
        synchronized (tt3Var) {
            try {
                int i = Build.VERSION.SDK_INT;
                Object[] objArr = tt3Var.a;
                int i2 = tt3Var.b;
                Object[] objArr2 = 0;
                if (i < 30) {
                    for (int i3 = 0; i3 < i2; i3++) {
                        final sd sdVar = (sd) objArr[i3];
                        boolean showLayoutBounds = sdVar.getShowLayoutBounds();
                        Class cls = sd.S0;
                        sdVar.setShowLayoutBounds(b91.A());
                        if (showLayoutBounds != sdVar.getShowLayoutBounds()) {
                            final Object[] objArr3 = objArr2 == true ? 1 : 0;
                            sdVar.post(new Runnable() { // from class: com.aibrowser.runtime.jd
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b = objArr3;
                                    sd sdVar2 = sdVar;
                                    switch (b) {
                                        case 0:
                                            sd.j(sdVar2.getRoot());
                                            break;
                                        default:
                                            sd.j(sdVar2.getRoot());
                                            break;
                                    }
                                }
                            });
                        }
                    }
                } else {
                    for (int i4 = 0; i4 < i2; i4++) {
                        final sd sdVar2 = (sd) objArr[i4];
                        final byte b = 1;
                        sdVar2.post(new Runnable() { // from class: com.aibrowser.runtime.jd
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b2 = b;
                                sd sdVar3 = sdVar2;
                                switch (b2) {
                                    case 0:
                                        sd.j(sdVar3.getRoot());
                                        break;
                                    default:
                                        sd.j(sdVar3.getRoot());
                                        break;
                                }
                            }
                        });
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
