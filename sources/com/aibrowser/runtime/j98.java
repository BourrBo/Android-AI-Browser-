package com.aibrowser.runtime;

import android.content.Context;
import android.os.Build;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class j98 {
    public static um3 a(String str, Collection collection) {
        um3 zm0Var;
        collection.getClass();
        Collection collection2 = collection;
        ArrayList arrayList = new ArrayList(js0.p0(collection2, 10));
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            arrayList.add(((s43) it.next()).J());
        }
        qu5 qu5VarB = ss7.b(arrayList);
        int i = qu5VarB.k;
        if (i != 0) {
            zm0Var = i != 1 ? new zm0(str, (um3[]) qu5VarB.toArray(new um3[0])) : (um3) qu5VarB.get(0);
        } else {
            zm0Var = tm3.b;
        }
        return qu5VarB.k <= 1 ? zm0Var : new xb3(zm0Var);
    }

    public static boolean b(File file) {
        if (!file.isDirectory()) {
            file.delete();
            return true;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return false;
        }
        boolean z = true;
        for (File file2 : fileArrListFiles) {
            z = b(file2) && z;
        }
        return z;
    }

    public static void c(Context context, d45 d45Var) {
        if (b(Build.VERSION.SDK_INT >= 34 ? context.createDeviceProtectedStorageContext().getCacheDir() : context.createDeviceProtectedStorageContext().getCodeCacheDir())) {
            d45Var.f(14, null);
        } else {
            d45Var.f(15, null);
        }
    }
}
