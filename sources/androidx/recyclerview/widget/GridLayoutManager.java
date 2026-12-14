package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import com.aibrowser.runtime.lw;
import com.aibrowser.runtime.ps4;
import com.aibrowser.runtime.xm7;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class GridLayoutManager extends LinearLayoutManager {
    public final int e;

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.e = -1;
        new SparseIntArray();
        new SparseIntArray();
        SparseIntArray sparseIntArray = new SparseIntArray();
        new SparseIntArray();
        new Rect();
        int i3 = xm7.f(context, attributeSet, i, i2).b;
        if (i3 == this.e) {
            return;
        }
        if (i3 < 1) {
            lw.n(ps4.h(i3, "Span count should be at least 1. Provided "));
            throw null;
        }
        this.e = i3;
        sparseIntArray.clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void g(boolean z) {
        if (z) {
            lw.w("GridLayoutManager does not support stack from end. Consider using reverse layout");
        } else {
            super.g(false);
        }
    }
}
