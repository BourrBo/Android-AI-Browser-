package com.aibrowser.runtime;

import android.app.Activity;
import android.content.Context;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
@ox3("activity")
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/aibrowser/runtime/v4;", "Lcom/aibrowser/runtime/px3;", "Lcom/aibrowser/runtime/u4;", "navigation-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class v4 extends px3 {
    public final Activity c;

    public v4(Context context) {
        context.getClass();
        for (Object obj : hn5.L(context, new t4((byte) 0))) {
            if (((Context) obj) instanceof Activity) {
                this.c = (Activity) obj;
            }
        }
        obj = null;
        this.c = (Activity) obj;
    }

    @Override // com.aibrowser.runtime.px3
    public final bw3 a() {
        return new u4(this);
    }

    @Override // com.aibrowser.runtime.px3
    public final bw3 c(bw3 bw3Var) {
        throw new IllegalStateException(ps4.i("Destination ", ((u4) bw3Var).l.a, " does not have an Intent set.").toString());
    }

    @Override // com.aibrowser.runtime.px3
    public final boolean f() {
        Activity activity = this.c;
        if (activity == null) {
            return false;
        }
        activity.finish();
        return true;
    }
}
