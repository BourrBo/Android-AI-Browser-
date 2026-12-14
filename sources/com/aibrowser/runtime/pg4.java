package com.aibrowser.runtime;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class pg4 extends yk6 {
    public final ArrayList c;
    public final int d;
    public final int e;

    public pg4(ArrayList arrayList, int i, int i2) {
        this.c = arrayList;
        this.d = i;
        this.e = i2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof pg4)) {
            return false;
        }
        pg4 pg4Var = (pg4) obj;
        return this.c.equals(pg4Var.c) && this.d == pg4Var.d && this.e == pg4Var.e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + Integer.hashCode(this.d) + this.c.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PagingDataEvent.Prepend loaded ");
        ArrayList arrayList = this.c;
        sb.append(arrayList.size());
        sb.append(" items (\n                    |   first item: ");
        sb.append(is0.F0(arrayList));
        sb.append("\n                    |   last item: ");
        sb.append(is0.O0(arrayList));
        sb.append("\n                    |   newPlaceholdersBefore: ");
        sb.append(this.d);
        sb.append("\n                    |   oldPlaceholdersBefore: ");
        sb.append(this.e);
        sb.append("\n                    |)\n                    |");
        return k06.O(sb.toString());
    }
}
