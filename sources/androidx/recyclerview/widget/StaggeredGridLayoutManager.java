package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import com.aibrowser.runtime.d74;
import com.aibrowser.runtime.f15;
import com.aibrowser.runtime.lw;
import com.aibrowser.runtime.pb5;
import com.aibrowser.runtime.xm7;
import java.util.ArrayList;
import java.util.BitSet;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class StaggeredGridLayoutManager extends xm7 {
    public final int a;
    public final pb5[] b;
    public final d74 c;
    public final d74 d;
    public final int e;

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        this.a = -1;
        new Rect();
        f15 f15VarF = xm7.f(context, attributeSet, i, i2);
        int i3 = f15VarF.a;
        if (i3 != 0 && i3 != 1) {
            lw.n("invalid orientation.");
            throw null;
        }
        if (i3 != this.e) {
            this.e = i3;
            d74 d74Var = this.c;
            this.c = this.d;
            this.d = d74Var;
        }
        int i4 = f15VarF.b;
        if (i4 != this.a) {
            this.a = i4;
            new BitSet(this.a);
            this.b = new pb5[this.a];
            for (int i5 = 0; i5 < this.a; i5++) {
                pb5[] pb5VarArr = this.b;
                pb5 pb5Var = new pb5((byte) 1);
                new ArrayList();
                pb5VarArr[i5] = pb5Var;
            }
        }
        this.c = d74.a(this, this.e);
        this.d = d74.a(this, 1 - this.e);
    }
}
