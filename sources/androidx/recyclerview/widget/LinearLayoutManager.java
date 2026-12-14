package androidx.recyclerview.widget;

import android.content.Context;
import android.util.AttributeSet;
import com.aibrowser.runtime.d74;
import com.aibrowser.runtime.f15;
import com.aibrowser.runtime.lw;
import com.aibrowser.runtime.ps4;
import com.aibrowser.runtime.xm7;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class LinearLayoutManager extends xm7 {
    public final int a;
    public final d74 b;
    public final boolean c;
    public boolean d = false;

    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        this.a = 1;
        this.c = false;
        f15 f15VarF = xm7.f(context, attributeSet, i, i2);
        int i3 = f15VarF.a;
        if (i3 != 0 && i3 != 1) {
            lw.n(ps4.h(i3, "invalid orientation:"));
            throw null;
        }
        if (i3 != this.a || this.b == null) {
            this.b = d74.a(this, i3);
            this.a = i3;
        }
        boolean z = f15VarF.c;
        if (z != this.c) {
            this.c = z;
        }
        g(f15VarF.d);
    }

    public void g(boolean z) {
        if (this.d == z) {
            return;
        }
        this.d = z;
    }
}
