package androidx.room;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import com.aibrowser.runtime.fs3;
import com.aibrowser.runtime.gs3;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class MultiInstanceInvalidationService extends Service {
    public int k;
    public final LinkedHashMap l = new LinkedHashMap();
    public final gs3 m = new gs3(this);
    public final fs3 n = new fs3(this);

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        intent.getClass();
        return this.n;
    }
}
