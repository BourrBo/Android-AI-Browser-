package com.aibrowser.runtime;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class q56 implements Iterable {
    public final ArrayList k = new ArrayList();
    public final Context l;

    public q56(Context context) {
        this.l = context;
    }

    public static q56 c(Context context) {
        return new q56(context);
    }

    public final void a(Intent intent) {
        ComponentName component = intent.getComponent();
        if (component == null) {
            component = intent.resolveActivity(this.l.getPackageManager());
        }
        if (component != null) {
            b(component);
        }
        this.k.add(intent);
    }

    public final void b(ComponentName componentName) {
        Context context = this.l;
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        try {
            for (Intent intentA = zr8.a(context, componentName); intentA != null; intentA = zr8.a(context, intentA.getComponent())) {
                arrayList.add(size, intentA);
            }
        } catch (PackageManager.NameNotFoundException e) {
            Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
            throw new IllegalArgumentException(e);
        }
    }

    public final void e() {
        ArrayList arrayList = this.k;
        if (arrayList.isEmpty()) {
            lw.r("No intents added to TaskStackBuilder; cannot startActivities");
            return;
        }
        Intent[] intentArr = (Intent[]) arrayList.toArray(new Intent[0]);
        intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
        this.l.startActivities(intentArr, null);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.k.iterator();
    }
}
