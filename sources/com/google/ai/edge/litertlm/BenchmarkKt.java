package com.google.ai.edge.litertlm;

import com.aibrowser.runtime.a98;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u001aF\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\u0003H\u0007b\u0002\b\u000b¨\u0006\f"}, d2 = {"benchmark", "Lcom/google/ai/edge/litertlm/BenchmarkInfo;", "modelPath", "", "backend", "Lcom/google/ai/edge/litertlm/Backend;", "prefillTokens", "", "decodeTokens", "cacheDir", "prompt", "Lcom/google/ai/edge/litertlm/ExperimentalApi;", "third_party.odml.litert_lm.kotlin.java.com.google.ai.edge.litertlm_litertlm-android"}, k = 2, mv = {2, 4, 0}, xi = 48)
public final class BenchmarkKt {
    @ExperimentalApi
    public static final BenchmarkInfo benchmark(String str, Backend backend, int i, int i2, String str2, String str3) {
        String nativeLibraryDir;
        str.getClass();
        backend.getClass();
        str3.getClass();
        LiteRtLmJni liteRtLmJni = LiteRtLmJni.INSTANCE;
        String name = backend.getName();
        String str4 = str2 == null ? "" : str2;
        Backend.NPU npu = backend instanceof Backend.NPU ? (Backend.NPU) backend : null;
        String str5 = (npu == null || (nativeLibraryDir = npu.getNativeLibraryDir()) == null) ? "" : nativeLibraryDir;
        ExperimentalFlags experimentalFlags = ExperimentalFlags.INSTANCE;
        long jNativeCreateBenchmark = liteRtLmJni.nativeCreateBenchmark(str, name, i, i2, str4, str5, experimentalFlags.getEnableSpeculativeDecoding());
        try {
            Conversation conversation = new Conversation(liteRtLmJni.nativeCreateConversation(jNativeCreateBenchmark, null, "[]", "[]", null, "{}", experimentalFlags.getEnableConversationConstrainedDecoding(), experimentalFlags.getFilterChannelContentFromKvCache(), experimentalFlags.getOverwritePromptTemplate(), null, null, false, -1, null, false), null, false, false, 14, null);
            try {
                Conversation.sendMessage$default(conversation, str3, (Map) null, (RepetitionPenaltyConfig) null, (NoRepeatNgramConfig) null, (SuppressTokensConfig) null, (Integer) null, (ThinkingConfig) null, (ResponseFormat) null, 254, (Object) null);
                BenchmarkInfo benchmarkInfo = conversation.getBenchmarkInfo();
                a98.a(conversation, null);
                liteRtLmJni.nativeDeleteEngine(jNativeCreateBenchmark);
                return benchmarkInfo;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    a98.a(conversation, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            LiteRtLmJni.INSTANCE.nativeDeleteEngine(jNativeCreateBenchmark);
            throw th3;
        }
    }

    public static /* synthetic */ BenchmarkInfo benchmark$default(String str, Backend backend, int i, int i2, String str2, String str3, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            i = 256;
        }
        if ((i3 & 8) != 0) {
            i2 = 256;
        }
        if ((i3 & 16) != 0) {
            str2 = null;
        }
        if ((i3 & 32) != 0) {
            str3 = "How are you";
        }
        return benchmark(str, backend, i, i2, str2, str3);
    }
}
