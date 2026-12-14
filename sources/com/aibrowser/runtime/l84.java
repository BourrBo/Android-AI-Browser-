package com.aibrowser.runtime;

import android.content.Intent;
import android.os.Bundle;
import com.aibrowser.app.MainActivity;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class l84 implements AutoCloseable {
    public final MainActivity k;
    public int l;
    public final LinkedHashMap m;
    public boolean n;
    public boolean o;

    public l84(MainActivity mainActivity, Bundle bundle) {
        this.k = mainActivity;
        int i = bundle != null ? bundle.getInt("ownedActivity.nextRequestCode", 1) : 1;
        this.l = (1 > i || i >= 65537) ? 65536 : i;
        this.m = new LinkedHashMap();
    }

    public final boolean a(int i, String[] strArr, int[] iArr) {
        if (1 > i || i >= 65536) {
            return false;
        }
        o82 o82Var = (o82) this.m.remove(Integer.valueOf(i));
        if (o82Var == null) {
            return true;
        }
        Intent intentPutExtra = new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", iArr);
        intentPutExtra.getClass();
        o82Var.invoke(-1, intentPutExtra);
        return true;
    }

    public final boolean b(int i, int i2, Intent intent) {
        if (1 > i || i >= 65536) {
            return false;
        }
        o82 o82Var = (o82) this.m.remove(Integer.valueOf(i));
        if (o82Var != null) {
            o82Var.invoke(Integer.valueOf(i2), intent);
        }
        return true;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.o = true;
        this.m.clear();
    }

    public final void d() {
        if (this.o) {
            return;
        }
        this.n = false;
    }

    public final void j(Bundle bundle) {
        this.n = true;
        bundle.putInt("ownedActivity.nextRequestCode", this.l);
    }
}
