package com.aibrowser.runtime;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class mg4 extends yk6 {
    public final int c;
    public final ArrayList d;
    public final int e;
    public final int f;

    public mg4(int i, ArrayList arrayList, int i2, int i3) {
        this.c = i;
        this.d = arrayList;
        this.e = i2;
        this.f = i3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof mg4)) {
            return false;
        }
        mg4 mg4Var = (mg4) obj;
        return this.c == mg4Var.c && this.d.equals(mg4Var.d) && this.e == mg4Var.e && this.f == mg4Var.f;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f) + Integer.hashCode(this.e) + this.d.hashCode() + Integer.hashCode(this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PagingDataEvent.Append loaded ");
        ArrayList arrayList = this.d;
        sb.append(arrayList.size());
        sb.append(" items (\n                    |   startIndex: ");
        sb.append(this.c);
        sb.append("\n                    |   first item: ");
        sb.append(is0.F0(arrayList));
        sb.append("\n                    |   last item: ");
        sb.append(is0.O0(arrayList));
        sb.append("\n                    |   newPlaceholdersBefore: ");
        sb.append(this.e);
        sb.append("\n                    |   oldPlaceholdersBefore: ");
        sb.append(this.f);
        sb.append("\n                    |)\n                    |");
        return k06.O(sb.toString());
    }
}
