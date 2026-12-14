package androidx.profileinstaller;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import com.aibrowser.runtime.es3;
import com.aibrowser.runtime.ll2;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public class ProfileInstallerInitializer implements ll2 {
    @Override // com.aibrowser.runtime.ll2
    public final List a() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.aibrowser.runtime.ll2
    public final Object b(Context context) {
        final Context applicationContext = context.getApplicationContext();
        Choreographer.getInstance().postFrameCallback(new Choreographer.FrameCallback(this) { // from class: com.aibrowser.runtime.fu4
            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j) {
                Handler.createAsync(Looper.getMainLooper()).postDelayed(new gu4(applicationContext, (byte) 0), new Random().nextInt(Math.max(1000, 1)) + 5000);
            }
        });
        return new es3((byte) 17, false);
    }
}
