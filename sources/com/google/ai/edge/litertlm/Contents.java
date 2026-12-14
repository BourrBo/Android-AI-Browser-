package com.google.ai.edge.litertlm;

import com.aibrowser.runtime.ea1;
import com.aibrowser.runtime.is0;
import com.aibrowser.runtime.ix;
import com.aibrowser.runtime.lq1;
import com.aibrowser.runtime.qt2;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0017\b\u0002\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\n\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/google/ai/edge/litertlm/Contents;", "", "", "Lcom/google/ai/edge/litertlm/Content;", "contents", "<init>", "(Ljava/util/List;)V", "Lcom/aibrowser/runtime/qt2;", "toJson$third_party_odml_litert_lm_kotlin_java_com_google_ai_edge_litertlm_litertlm_android", "()Lcom/aibrowser/runtime/qt2;", "toJson", "", "toString", "()Ljava/lang/String;", "Ljava/util/List;", "getContents", "()Ljava/util/List;", "Companion", "third_party.odml.litert_lm.kotlin.java.com.google.ai.edge.litertlm_litertlm-android"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class Contents {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final List<Content> contents;

    /* JADX WARN: Multi-variable type inference failed */
    private Contents(List<? extends Content> list) {
        this.contents = list;
    }

    public final List<Content> getContents() {
        return this.contents;
    }

    public final qt2 toJson$third_party_odml_litert_lm_kotlin_java_com_google_ai_edge_litertlm_litertlm_android() {
        qt2 qt2Var = new qt2();
        Iterator<Content> it = this.contents.iterator();
        while (it.hasNext()) {
            qt2Var.c(it.next().toJson$third_party_odml_litert_lm_kotlin_java_com_google_ai_edge_litertlm_litertlm_android());
        }
        return qt2Var;
    }

    public String toString() {
        return is0.L0(this.contents, "", null, null, null, 62);
    }

    /* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0004\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\u0006J\u000e\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tJ\u001f\u0010\u0007\u001a\u00020\u00052\u0012\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00020\f0\u000b\"\u00020\f¢\u0006\u0002\u0010\rJ\u0014\u0010\u0007\u001a\u00020\u00052\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000e¨\u0006\u000f"}, d2 = {"Lcom/google/ai/edge/litertlm/Contents$Companion;", "", "<init>", "()V", "empty", "Lcom/google/ai/edge/litertlm/Contents;", "empty$third_party_odml_litert_lm_kotlin_java_com_google_ai_edge_litertlm_litertlm_android", "of", "text", "", "contents", "", "Lcom/google/ai/edge/litertlm/Content;", "([Lcom/google/ai/edge/litertlm/Content;)Lcom/google/ai/edge/litertlm/Contents;", "", "third_party.odml.litert_lm.kotlin.java.com.google.ai.edge.litertlm_litertlm-android"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(ea1 ea1Var) {
            this();
        }

        public final Contents empty$third_party_odml_litert_lm_kotlin_java_com_google_ai_edge_litertlm_litertlm_android() {
            return new Contents(lq1.k, null);
        }

        public final Contents of(String text) {
            text.getClass();
            return Contents.INSTANCE.of(new Content.Text(text));
        }

        private Companion() {
        }

        public final Contents of(Content... contents) {
            contents.getClass();
            return Contents.INSTANCE.of(ix.d1(contents));
        }

        public final Contents of(List<? extends Content> contents) {
            contents.getClass();
            return new Contents(contents, null);
        }
    }

    public /* synthetic */ Contents(List list, ea1 ea1Var) {
        this(list);
    }
}
