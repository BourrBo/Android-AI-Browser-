package com.aibrowser.runtime;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class uj {
    public final /* synthetic */ byte a;

    public /* synthetic */ uj(byte b) {
        this.a = b;
    }

    public final vn6 a(Object obj, a74 a74Var) {
        switch (this.a) {
            case 0:
                return ea8.i(((Uri) obj).toString());
            case 1:
                return ea8.e(((File) obj).getPath());
            case 2:
                return ea8.e(((pj4) obj).k.s());
            case 3:
                int iIntValue = ((Number) obj).intValue();
                Context context = a74Var.a;
                try {
                    if (context.getResources().getResourceEntryName(iIntValue) != null) {
                        return ea8.i("android.resource://" + context.getPackageName() + "/" + iIntValue);
                    }
                } catch (Resources.NotFoundException unused) {
                }
                return null;
            default:
                return ea8.i((String) obj);
        }
    }
}
