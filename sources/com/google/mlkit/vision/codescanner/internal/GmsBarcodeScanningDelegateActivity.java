package com.google.mlkit.vision.codescanner.internal;

import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.os.Bundle;
import com.aibrowser.runtime.cd3;
import com.aibrowser.runtime.g5;
import com.aibrowser.runtime.k5;
import com.aibrowser.runtime.ld3;
import com.aibrowser.runtime.ln3;
import com.aibrowser.runtime.rd3;
import com.aibrowser.runtime.xu0;
import com.aibrowser.runtime.zu0;
import com.aibrowser.runtime.zu3;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class GmsBarcodeScanningDelegateActivity extends zu0 {
    @Override // com.aibrowser.runtime.zu0, com.aibrowser.runtime.yu0, android.app.Activity
    public final void onCreate(Bundle bundle) throws Exception {
        super.onCreate(bundle);
        Intent action = new Intent().setPackage("com.google.android.gms").setAction("com.google.android.gms.mlkit.ACTION_SCAN_BARCODE");
        ApplicationInfo applicationInfo = getApplicationInfo();
        int i = applicationInfo.labelRes;
        Intent intentPutExtra = action.putExtra("extra_calling_app_name", i != 0 ? getString(i) : getPackageManager().getApplicationLabel(applicationInfo).toString()).putExtra("extra_supported_formats", getIntent().getIntExtra("extra_supported_formats", 0)).putExtra("extra_allow_manual_input", getIntent().getBooleanExtra("extra_allow_manual_input", false)).putExtra("extra_enable_auto_zoom", getIntent().getBooleanExtra("extra_enable_auto_zoom", false));
        final g5 g5Var = new g5((byte) 1);
        final ln3 ln3Var = new ln3(this, (byte) 27);
        final xu0 xu0Var = this.s;
        xu0Var.getClass();
        final String str = "activity_rq#" + this.r.getAndIncrement();
        LinkedHashMap linkedHashMap = xu0Var.c;
        rd3 rd3Var = this.k;
        if (rd3Var.i.compareTo(cd3.n) >= 0) {
            StringBuilder sb = new StringBuilder("LifecycleOwner ");
            sb.append(this);
            cd3 cd3Var = rd3Var.i;
            sb.append(" is attempting to register while current state is ");
            sb.append(cd3Var);
            sb.append(". LifecycleOwners must call register before they are STARTED.");
            throw new IllegalStateException(sb.toString().toString());
        }
        xu0Var.d(str);
        k5 k5Var = (k5) linkedHashMap.get(str);
        if (k5Var == null) {
            k5Var = new k5(rd3Var);
        }
        ld3 ld3Var = new ld3() { // from class: com.aibrowser.runtime.h5
            @Override // com.aibrowser.runtime.ld3
            public final void b(od3 od3Var, bd3 bd3Var) {
                bd3 bd3Var2 = bd3.ON_START;
                xu0 xu0Var2 = xu0Var;
                String str2 = str;
                if (bd3Var2 != bd3Var) {
                    if (bd3.ON_STOP == bd3Var) {
                        xu0Var2.e.remove(str2);
                        return;
                    } else {
                        if (bd3.ON_DESTROY == bd3Var) {
                            xu0Var2.e(str2);
                            return;
                        }
                        return;
                    }
                }
                LinkedHashMap linkedHashMap2 = xu0Var2.e;
                Bundle bundle2 = xu0Var2.g;
                LinkedHashMap linkedHashMap3 = xu0Var2.f;
                ln3 ln3Var2 = ln3Var;
                linkedHashMap2.put(str2, new j5(ln3Var2, g5Var));
                if (linkedHashMap3.containsKey(str2)) {
                    Object obj = linkedHashMap3.get(str2);
                    linkedHashMap3.remove(str2);
                    ln3Var2.c(obj);
                }
                x4 x4Var = (x4) rl3.M(str2, bundle2);
                if (x4Var != null) {
                    bundle2.remove(str2);
                    ln3Var2.c(new x4(x4Var.l, x4Var.k));
                }
            }
        };
        k5Var.a.a(ld3Var);
        k5Var.b.add(ld3Var);
        linkedHashMap.put(str, k5Var);
        LinkedHashMap linkedHashMap2 = xu0Var.b;
        ArrayList arrayList = xu0Var.d;
        Object obj = linkedHashMap2.get(str);
        if (obj == null) {
            zu3.j("Attempting to launch an unregistered ActivityResultLauncher with contract ", g5Var, " and input ", intentPutExtra, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
            return;
        }
        int iIntValue = ((Number) obj).intValue();
        arrayList.add(str);
        try {
            xu0Var.b(iIntValue, g5Var, intentPutExtra);
        } catch (Exception e) {
            arrayList.remove(str);
            throw e;
        }
    }
}
