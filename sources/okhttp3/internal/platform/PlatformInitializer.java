package okhttp3.internal.platform;

import android.content.Context;
import com.aibrowser.runtime.dc;
import com.aibrowser.runtime.jn4;
import com.aibrowser.runtime.ll2;
import com.aibrowser.runtime.lq1;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lokhttp3/internal/platform/PlatformInitializer;", "Lcom/aibrowser/runtime/ll2;", "Lcom/aibrowser/runtime/jn4;", "<init>", "()V", "okhttp"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlatformInitializer implements ll2 {
    @Override // com.aibrowser.runtime.ll2
    public final List a() {
        return lq1.k;
    }

    @Override // com.aibrowser.runtime.ll2
    public final Object b(Context context) {
        context.getClass();
        dc dcVar = jn4.a;
        dc dcVar2 = jn4.a;
        if (dcVar2 == null) {
            dcVar2 = null;
        }
        if (dcVar2 != null) {
            dcVar2.c = context;
        }
        return jn4.a;
    }
}
