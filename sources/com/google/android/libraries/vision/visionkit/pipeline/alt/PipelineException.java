package com.google.android.libraries.vision.visionkit.pipeline.alt;

import androidx.annotation.Keep;
import com.aibrowser.runtime.ac7;
import com.aibrowser.runtime.ce5;
import com.aibrowser.runtime.ec7;
import com.aibrowser.runtime.g87;
import com.aibrowser.runtime.gh7;
import com.aibrowser.runtime.l97;
import com.aibrowser.runtime.n27;
import com.aibrowser.runtime.ps4;
import com.aibrowser.runtime.rb7;
import com.aibrowser.runtime.tb7;
import com.aibrowser.runtime.vb7;
import com.aibrowser.runtime.yb7;
import com.aibrowser.runtime.yf7;
import com.aibrowser.runtime.zu3;
import com.google.android.apps.common.proguard.UsedByNative;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
@Keep
@UsedByNative("pipeline_jni.cc")
public class PipelineException extends Exception {
    private static final String ROOT_CAUSE_DELIMITER = "#vk ";
    private final g87 statusCode;
    private final String statusMessage;
    private final l97 visionkitStatus;

    private PipelineException(l97 l97Var) {
        super(ps4.l(g87.values()[l97Var.o()].k, ": ", l97Var.q()));
        this.statusCode = g87.values()[l97Var.o()];
        this.statusMessage = l97Var.q();
        this.visionkitStatus = l97Var;
    }

    public List<n27> getComponentStatuses() {
        l97 l97Var = this.visionkitStatus;
        if (l97Var != null) {
            return l97Var.r();
        }
        yb7 yb7Var = ac7.l;
        return ec7.o;
    }

    public tb7 getRootCauseMessage() {
        Object next;
        Object obj;
        if (!this.statusMessage.contains(ROOT_CAUSE_DELIMITER)) {
            return rb7.k;
        }
        String str = this.statusMessage;
        ce5 ce5Var = new ce5();
        str.getClass();
        vb7 vb7Var = new vb7(ce5Var, str);
        ArrayList arrayList = new ArrayList();
        while (vb7Var.hasNext()) {
            arrayList.add((String) vb7Var.next());
        }
        List listUnmodifiableList = Collections.unmodifiableList(arrayList);
        if (listUnmodifiableList == null) {
            Iterator it = listUnmodifiableList.iterator();
            do {
                next = it.next();
            } while (it.hasNext());
            obj = next;
        } else {
            if (listUnmodifiableList.isEmpty()) {
                zu3.r();
                return null;
            }
            obj = listUnmodifiableList.get(listUnmodifiableList.size() - 1);
        }
        return tb7.d((String) obj);
    }

    public g87 getStatusCode() {
        return this.statusCode;
    }

    public String getStatusMessage() {
        return this.statusMessage;
    }

    public PipelineException(int i, String str) {
        super(ps4.l(g87.values()[i].k, ": ", str));
        this.statusCode = g87.values()[i];
        this.statusMessage = str;
        this.visionkitStatus = null;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Keep
    @UsedByNative("pipeline_jni.cc")
    public PipelineException(byte[] bArr) {
        this(l97.p(bArr, yf7.b));
        yf7 yf7Var = yf7.a;
        gh7 gh7Var = gh7.c;
    }
}
