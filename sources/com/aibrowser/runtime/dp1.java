package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class dp1 implements Runnable {
    public final ArrayList k;
    public final byte l;

    /* JADX WARN: Multi-variable type inference failed */
    public dp1(List list, int i, Throwable th) {
        et2.l("initCallbacks cannot be null", list);
        this.k = new ArrayList(list);
        this.l = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        int i = 0;
        if (this.l != 1) {
            while (i < size) {
                ((cp1) arrayList.get(i)).a();
                i++;
            }
        } else {
            while (i < size) {
                ((cp1) arrayList.get(i)).b();
                i++;
            }
        }
    }
}
