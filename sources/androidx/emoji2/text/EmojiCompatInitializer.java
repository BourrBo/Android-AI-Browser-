package androidx.emoji2.text;

import android.content.Context;
import androidx.lifecycle.ProcessLifecycleInitializer;
import com.aibrowser.runtime.cw;
import com.aibrowser.runtime.fp1;
import com.aibrowser.runtime.gp1;
import com.aibrowser.runtime.kr;
import com.aibrowser.runtime.ll2;
import com.aibrowser.runtime.od3;
import com.aibrowser.runtime.rd3;
import com.aibrowser.runtime.w42;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public class EmojiCompatInitializer implements ll2 {
    @Override // com.aibrowser.runtime.ll2
    public final List a() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    @Override // com.aibrowser.runtime.ll2
    public final Object b(Context context) {
        Object objT;
        w42 w42Var = new w42(new cw(context, (byte) 3));
        w42Var.b = true;
        if (fp1.k == null) {
            synchronized (fp1.j) {
                try {
                    if (fp1.k == null) {
                        fp1.k = new fp1(w42Var);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        kr krVarY = kr.y(context);
        krVarY.getClass();
        synchronized (kr.p) {
            try {
                objT = ((HashMap) krVarY.l).get(ProcessLifecycleInitializer.class);
                if (objT == null) {
                    objT = krVarY.t(ProcessLifecycleInitializer.class, new HashSet());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        rd3 rd3VarM = ((od3) objT).m();
        rd3VarM.a(new gp1(this, rd3VarM));
        return Boolean.TRUE;
    }
}
