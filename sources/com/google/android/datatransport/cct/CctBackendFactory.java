package com.google.android.datatransport.cct;

import android.content.Context;
import androidx.annotation.Keep;
import com.aibrowser.runtime.k31;
import com.aibrowser.runtime.tm0;
import com.aibrowser.runtime.vz;
import com.aibrowser.runtime.zg6;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
@Keep
public class CctBackendFactory {
    public zg6 create(k31 k31Var) {
        Context context = ((vz) k31Var).a;
        vz vzVar = (vz) k31Var;
        return new tm0(context, vzVar.b, vzVar.c);
    }
}
