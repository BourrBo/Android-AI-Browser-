package com.aibrowser.runtime;

import android.content.Intent;
import android.os.Parcel;
import android.os.SystemClock;
import android.util.Pair;
import android.util.SparseIntArray;
import com.google.mlkit.vision.codescanner.internal.GmsBarcodeScanningDelegateActivity;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ev6 implements a45, bh7, v44 {
    public final Object k;

    public ev6() {
        Object obj = jc2.c;
        this.k = new SparseIntArray();
    }

    @Override // com.aibrowser.runtime.bh7
    public ih7 a(Class cls) {
        for (int i = 0; i < 2; i++) {
            bh7 bh7Var = ((bh7[]) this.k)[i];
            if (bh7Var.b(cls)) {
                return bh7Var.a(cls);
            }
        }
        lw.w("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // com.aibrowser.runtime.a45
    public void accept(Object obj, Object obj2) {
        x07 x07Var = new x07((l56) obj2, (byte) 1);
        k07 k07Var = (k07) ((b17) obj).q();
        so soVar = (so) this.k;
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(k07Var.e);
        int i = a07.a;
        parcelObtain.writeStrongBinder(x07Var);
        a07.c(parcelObtain, soVar);
        parcelObtain.writeStrongBinder(null);
        k07Var.a(parcelObtain, 2);
    }

    @Override // com.aibrowser.runtime.bh7
    public boolean b(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (((bh7[]) this.k)[i].b(cls)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0030  */
    public pt8 c(Object obj) {
        boolean z;
        final ut7 ut7Var = (ut7) this.k;
        if (((tq3) obj).k) {
            if (new Intent().setPackage("com.google.android.gms").setAction("com.google.android.gms.mlkit.ACTION_SCAN_BARCODE").resolveActivity(ut7Var.k.getApplicationContext().getPackageManager()) != null) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        synchronized (ut7.p) {
            try {
                final long jElapsedRealtime = SystemClock.elapsedRealtime();
                final long jCurrentTimeMillis = System.currentTimeMillis();
                if (!z) {
                    if (!ut7.q) {
                        w64.a(ut7Var.k, "barcode_ui");
                        ut7.q = true;
                    }
                    ut7Var.b(200, jElapsedRealtime, jCurrentTimeMillis);
                    jp3 jp3Var = new jp3(200, "Waiting for the Barcode UI module to be downloaded.");
                    pt8 pt8Var = new pt8();
                    pt8Var.f(jp3Var);
                    return pt8Var;
                }
                AtomicReference atomicReference = ut7.o;
                Pair pair = (Pair) atomicReference.getAndSet(null);
                if (pair != null) {
                    ((ml0) pair.second).a();
                }
                ml0 ml0Var = new ml0();
                l56 l56Var = new l56(ml0Var.a);
                atomicReference.set(new Pair(l56Var, ml0Var));
                Intent intent = new Intent(ut7Var.k, (Class<?>) GmsBarcodeScanningDelegateActivity.class);
                intent.putExtra("extra_supported_formats", ut7Var.l.a);
                ut7Var.l.getClass();
                intent.putExtra("extra_allow_manual_input", false);
                ut7Var.l.getClass();
                intent.putExtra("extra_enable_auto_zoom", true);
                intent.setFlags(268435456);
                ut7Var.k.startActivity(intent);
                pt8 pt8Var2 = l56Var.a;
                pt8Var2.a(new h44() { // from class: com.aibrowser.runtime.rl7
                    @Override // com.aibrowser.runtime.h44
                    public final void a(pt8 pt8Var3) {
                        int i;
                        ut7 ut7Var2 = ut7Var;
                        long j = jElapsedRealtime;
                        long j2 = jCurrentTimeMillis;
                        if (pt8Var3.d) {
                            i = 201;
                        } else if (pt8Var3.e()) {
                            i = 0;
                        } else {
                            jp3 jp3Var2 = (jp3) pt8Var3.b();
                            ip2.i(jp3Var2);
                            i = jp3Var2.k;
                        }
                        ut7Var2.b(i, j, j2);
                    }
                });
                return pt8Var2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.aibrowser.runtime.v44
    public void g(Object obj) {
        ((l56) ((ev6) this.k).k).a.h();
    }

    public /* synthetic */ ev6(Object obj) {
        this.k = obj;
    }
}
