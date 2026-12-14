package com.google.ai.edge.litertlm;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u0007\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\b\bÀ\u0002\u0018\u00002\u00020\u0001:\u0004\u0083\u0001\u0084\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u008a\u0001\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\tH\u0086 ¢\u0006\u0004\b\u0017\u0010\u0018JJ\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\rH\u0086 ¢\u0006\u0004\b\u001b\u0010\u001cJ\u0018\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u0016H\u0086 ¢\u0006\u0004\b\u001f\u0010 J6\u0010%\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u00162\b\u0010\"\u001a\u0004\u0018\u00010!2\b\u0010#\u001a\u0004\u0018\u00010\u00042\b\u0010$\u001a\u0004\u0018\u00010\u0004H\u0086 ¢\u0006\u0004\b%\u0010&J\u0018\u0010(\u001a\u00020\u001e2\u0006\u0010'\u001a\u00020\u0016H\u0086 ¢\u0006\u0004\b(\u0010 J&\u0010,\u001a\u00020\u001e2\u0006\u0010'\u001a\u00020\u00162\f\u0010+\u001a\b\u0012\u0004\u0012\u00020*0)H\u0086 ¢\u0006\u0004\b,\u0010-J\u0018\u0010.\u001a\u00020\u00042\u0006\u0010'\u001a\u00020\u0016H\u0086 ¢\u0006\u0004\b.\u0010/J&\u00100\u001a\u00020\u00042\u0006\u0010'\u001a\u00020\u00162\f\u0010+\u001a\b\u0012\u0004\u0012\u00020*0)H\u0086 ¢\u0006\u0004\b0\u00101J.\u00104\u001a\u00020\u001e2\u0006\u0010'\u001a\u00020\u00162\f\u0010+\u001a\b\u0012\u0004\u0012\u00020*0)2\u0006\u00103\u001a\u000202H\u0086 ¢\u0006\u0004\b4\u00105J\u0018\u00106\u001a\u00020\u001e2\u0006\u0010'\u001a\u00020\u0016H\u0086 ¢\u0006\u0004\b6\u0010 J\u0096\u0001\u0010C\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u00162\b\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u00107\u001a\u00020\u00042\u0006\u00108\u001a\u00020\u00042\b\u00109\u001a\u0004\u0018\u00010\u00042\u0006\u0010:\u001a\u00020\u00042\u0006\u0010;\u001a\u00020\r2\b\u0010<\u001a\u0004\u0018\u00010\r2\b\u0010=\u001a\u0004\u0018\u00010\u00042\b\u0010#\u001a\u0004\u0018\u00010\u00042\b\u0010$\u001a\u0004\u0018\u00010\u00042\u0006\u0010>\u001a\u00020\r2\u0006\u0010?\u001a\u00020\t2\b\u0010A\u001a\u0004\u0018\u00010@2\u0006\u0010B\u001a\u00020\rH\u0086 ¢\u0006\u0004\bC\u0010DJ\u0018\u0010F\u001a\u00020\u001e2\u0006\u0010E\u001a\u00020\u0016H\u0086 ¢\u0006\u0004\bF\u0010 J|\u0010Q\u001a\u00020\u001e2\u0006\u0010E\u001a\u00020\u00162\u0006\u00107\u001a\u00020\u00042\u0006\u0010:\u001a\u00020\u00042\u0006\u00103\u001a\u00020G2\b\u0010H\u001a\u0004\u0018\u00010\t2\b\u0010J\u001a\u0004\u0018\u00010I2\b\u0010L\u001a\u0004\u0018\u00010K2\b\u0010N\u001a\u0004\u0018\u00010M2\u0006\u0010?\u001a\u00020\t2\b\u0010A\u001a\u0004\u0018\u00010@2\u0006\u0010O\u001a\u00020\t2\b\u0010P\u001a\u0004\u0018\u00010\u0004H\u0086 ¢\u0006\u0004\bQ\u0010RJt\u0010S\u001a\u00020\u00042\u0006\u0010E\u001a\u00020\u00162\u0006\u00107\u001a\u00020\u00042\u0006\u0010:\u001a\u00020\u00042\b\u0010H\u001a\u0004\u0018\u00010\t2\b\u0010J\u001a\u0004\u0018\u00010I2\b\u0010L\u001a\u0004\u0018\u00010K2\b\u0010N\u001a\u0004\u0018\u00010M2\u0006\u0010?\u001a\u00020\t2\b\u0010A\u001a\u0004\u0018\u00010@2\u0006\u0010O\u001a\u00020\t2\b\u0010P\u001a\u0004\u0018\u00010\u0004H\u0086 ¢\u0006\u0004\bS\u0010TJ\u0018\u0010U\u001a\u00020\u001e2\u0006\u0010E\u001a\u00020\u0016H\u0086 ¢\u0006\u0004\bU\u0010 J\u0018\u0010W\u001a\u00020V2\u0006\u0010E\u001a\u00020\u0016H\u0086 ¢\u0006\u0004\bW\u0010XJ\u0018\u0010Y\u001a\u00020\t2\u0006\u0010E\u001a\u00020\u0016H\u0086 ¢\u0006\u0004\bY\u0010ZJ(\u0010[\u001a\u00020\u00042\u0006\u0010E\u001a\u00020\u00162\u0006\u00107\u001a\u00020\u00042\u0006\u0010:\u001a\u00020\u0004H\u0086 ¢\u0006\u0004\b[\u0010\\J\u0018\u0010]\u001a\u00020\u00042\u0006\u0010E\u001a\u00020\u0016H\u0086 ¢\u0006\u0004\b]\u0010/J\u0018\u0010_\u001a\u00020\u001e2\u0006\u0010^\u001a\u00020\tH\u0086 ¢\u0006\u0004\b_\u0010`J\u0018\u0010a\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u0004H\u0086 ¢\u0006\u0004\ba\u0010bJ\u0018\u0010d\u001a\u00020\u001e2\u0006\u0010c\u001a\u00020\u0016H\u0086 ¢\u0006\u0004\bd\u0010 J\u0018\u0010e\u001a\u00020\r2\u0006\u0010c\u001a\u00020\u0016H\u0086 ¢\u0006\u0004\be\u0010fJ\u0018\u0010g\u001a\u00020\r2\u0006\u0010c\u001a\u00020\u0016H\u0086 ¢\u0006\u0004\bg\u0010fJ\u0018\u0010h\u001a\u00020\r2\u0006\u0010c\u001a\u00020\u0016H\u0086 ¢\u0006\u0004\bh\u0010fJ\u0018\u0010i\u001a\u00020\t2\u0006\u0010c\u001a\u00020\u0016H\u0086 ¢\u0006\u0004\bi\u0010ZJ\u0018\u0010k\u001a\u00020j2\u0006\u0010c\u001a\u00020\u0016H\u0086 ¢\u0006\u0004\bk\u0010lJ\u0018\u0010m\u001a\u00020\t2\u0006\u0010c\u001a\u00020\u0016H\u0086 ¢\u0006\u0004\bm\u0010ZJ\u0018\u0010n\u001a\u00020j2\u0006\u0010c\u001a\u00020\u0016H\u0086 ¢\u0006\u0004\bn\u0010lJ \u0010p\u001a\u00020\r2\u0006\u0010c\u001a\u00020\u00162\u0006\u0010o\u001a\u00020\tH\u0086 ¢\u0006\u0004\bp\u0010qJ\u0018\u0010r\u001a\u00020\t2\u0006\u0010c\u001a\u00020\u0016H\u0086 ¢\u0006\u0004\br\u0010ZJx\u0010v\u001a\u00020\u00162\u0006\u0010s\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010t\u001a\u00020\t2\u0006\u0010u\u001a\u00020\tH\u0086 ¢\u0006\u0004\bv\u0010wJ\u0018\u0010y\u001a\u00020\u001e2\u0006\u0010x\u001a\u00020\u0016H\u0086 ¢\u0006\u0004\by\u0010 JN\u0010~\u001a\u00020}2\u0006\u0010x\u001a\u00020\u00162\f\u0010+\u001a\b\u0012\u0004\u0012\u00020*0)2\b\u0010z\u001a\u0004\u0018\u00010\r2\b\u0010{\u001a\u0004\u0018\u00010\r2\b\u0010|\u001a\u0004\u0018\u00010\t2\b\u0010u\u001a\u0004\u0018\u00010\tH\u0086 ¢\u0006\u0004\b~\u0010\u007fJ^\u0010\u0081\u0001\u001a\b\u0012\u0004\u0012\u00020}0)2\u0006\u0010x\u001a\u00020\u00162\u0013\u0010\u0080\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0)0)2\b\u0010z\u001a\u0004\u0018\u00010\r2\b\u0010{\u001a\u0004\u0018\u00010\r2\b\u0010|\u001a\u0004\u0018\u00010\t2\b\u0010u\u001a\u0004\u0018\u00010\tH\u0086 ¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001¨\u0006\u0085\u0001"}, d2 = {"Lcom/google/ai/edge/litertlm/LiteRtLmJni;", "", "<init>", "()V", "", "modelPath", "backend", "visionBackend", "audioBackend", "", "maxNumTokens", "maxNumImages", "cacheDir", "", "enableBenchmark", "enableSpeculativeDecoding", "mainNpuNativeLibraryDir", "visionNpuNativeLibraryDir", "audioNpuNativeLibraryDir", "mainBackendNumThreads", "audioBackendNumThreads", "maxVisionTokensPerImage", "", "nativeCreateEngine", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;ZLjava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;III)J", "prefillTokens", "decodeTokens", "nativeCreateBenchmark", "(Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)J", "enginePointer", "Lcom/aibrowser/runtime/nm6;", "nativeDeleteEngine", "(J)V", "Lcom/google/ai/edge/litertlm/SamplerConfig;", "samplerConfig", "loraPath", "audioLoraPath", "nativeCreateSession", "(JLcom/google/ai/edge/litertlm/SamplerConfig;Ljava/lang/String;Ljava/lang/String;)J", "sessionPointer", "nativeDeleteSession", "", "Lcom/google/ai/edge/litertlm/InputData;", "inputData", "nativeRunPrefill", "(J[Lcom/google/ai/edge/litertlm/InputData;)V", "nativeRunDecode", "(J)Ljava/lang/String;", "nativeGenerateContent", "(J[Lcom/google/ai/edge/litertlm/InputData;)Ljava/lang/String;", "Lcom/google/ai/edge/litertlm/LiteRtLmJni$JniInferenceCallback;", "callback", "nativeGenerateContentStream", "(J[Lcom/google/ai/edge/litertlm/InputData;Lcom/google/ai/edge/litertlm/LiteRtLmJni$JniInferenceCallback;)V", "nativeCancelProcess", "messageJsonString", "toolsDescriptionJsonString", "channelsJsonString", "extraContextJsonString", "enableConversationConstrainedDecoding", "filterChannelContentFromKvCache", "overwritePromptTemplate", "prefillPrefaceOnInit", "maxOutputToken", "Lcom/google/ai/edge/litertlm/ThinkingConfig;", "thinkingConfig", "enableResponseFormat", "nativeCreateConversation", "(JLcom/google/ai/edge/litertlm/SamplerConfig;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILcom/google/ai/edge/litertlm/ThinkingConfig;Z)J", "conversationPointer", "nativeDeleteConversation", "Lcom/google/ai/edge/litertlm/LiteRtLmJni$JniMessageCallback;", "visualTokenBudget", "Lcom/google/ai/edge/litertlm/RepetitionPenaltyConfig;", "repetitionPenaltyConfig", "Lcom/google/ai/edge/litertlm/NoRepeatNgramConfig;", "noRepeatNgramConfig", "", "suppressTokens", "constraintType", "constraintString", "nativeSendMessageAsync", "(JLjava/lang/String;Ljava/lang/String;Lcom/google/ai/edge/litertlm/LiteRtLmJni$JniMessageCallback;Ljava/lang/Integer;Lcom/google/ai/edge/litertlm/RepetitionPenaltyConfig;Lcom/google/ai/edge/litertlm/NoRepeatNgramConfig;[IILcom/google/ai/edge/litertlm/ThinkingConfig;ILjava/lang/String;)V", "nativeSendMessage", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lcom/google/ai/edge/litertlm/RepetitionPenaltyConfig;Lcom/google/ai/edge/litertlm/NoRepeatNgramConfig;[IILcom/google/ai/edge/litertlm/ThinkingConfig;ILjava/lang/String;)Ljava/lang/String;", "nativeConversationCancelProcess", "Lcom/google/ai/edge/litertlm/BenchmarkInfo;", "nativeConversationGetBenchmarkInfo", "(J)Lcom/google/ai/edge/litertlm/BenchmarkInfo;", "nativeConversationGetTokenCount", "(J)I", "nativeConversationRenderMessageIntoString", "(JLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "nativeConversationRenderPrefaceIntoString", "logSeverity", "nativeSetMinLogSeverity", "(I)V", "nativeCreateCapabilities", "(Ljava/lang/String;)J", "capabilitiesPointer", "nativeDeleteCapabilities", "nativeHasSpeculativeDecodingSupport", "(J)Z", "nativeSupportsThinking", "nativeSupportsFunctionCalling", "nativeSamplerType", "", "nativeSamplerTemp", "(J)F", "nativeSamplerTopK", "nativeSamplerTopP", "modality", "nativeSupportsInputModality", "(JI)Z", "nativeMaxVisionTokenBudget", "modelFd", "maxInputLength", "visionTokensPerImage", "nativeCreateEmbeddingEngine", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIII)J", "embeddingEnginePointer", "nativeDeleteEmbeddingEngine", "normalize", "insertSpecialTokens", "outputSize", "Lcom/google/ai/edge/litertlm/EmbeddingResponse;", "nativeComputeEmbedding", "(J[Lcom/google/ai/edge/litertlm/InputData;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/google/ai/edge/litertlm/EmbeddingResponse;", "inputDataBatch", "nativeComputeEmbeddingBatch", "(J[[Lcom/google/ai/edge/litertlm/InputData;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;)[Lcom/google/ai/edge/litertlm/EmbeddingResponse;", "JniInferenceCallback", "JniMessageCallback", "third_party.odml.litert_lm.kotlin.java.com.google.ai.edge.litertlm_litertlm-android"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class LiteRtLmJni {
    public static final LiteRtLmJni INSTANCE = new LiteRtLmJni();

    /* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0002H&¢\u0006\u0004\b\f\u0010\rø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000eÀ\u0006\u0001"}, d2 = {"Lcom/google/ai/edge/litertlm/LiteRtLmJni$JniInferenceCallback;", "", "", "response", "Lcom/aibrowser/runtime/nm6;", "onNext", "(Ljava/lang/String;)V", "onDone", "()V", "", "statusCode", "message", "onError", "(ILjava/lang/String;)V", "third_party.odml.litert_lm.kotlin.java.com.google.ai.edge.litertlm_litertlm-android"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public interface JniInferenceCallback {
        void onDone();

        void onError(int statusCode, String message);

        void onNext(String response);
    }

    /* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0002H&¢\u0006\u0004\b\f\u0010\rø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000eÀ\u0006\u0001"}, d2 = {"Lcom/google/ai/edge/litertlm/LiteRtLmJni$JniMessageCallback;", "", "", "messageJsonString", "Lcom/aibrowser/runtime/nm6;", "onMessage", "(Ljava/lang/String;)V", "onDone", "()V", "", "statusCode", "message", "onError", "(ILjava/lang/String;)V", "third_party.odml.litert_lm.kotlin.java.com.google.ai.edge.litertlm_litertlm-android"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public interface JniMessageCallback {
        void onDone();

        void onError(int statusCode, String message);

        void onMessage(String messageJsonString);
    }

    static {
        NativeLibraryLoader.INSTANCE.load();
    }

    private LiteRtLmJni() {
    }

    public final native void nativeCancelProcess(long sessionPointer);

    public final native EmbeddingResponse nativeComputeEmbedding(long embeddingEnginePointer, InputData[] inputData, Boolean normalize, Boolean insertSpecialTokens, Integer outputSize, Integer visionTokensPerImage);

    public final native EmbeddingResponse[] nativeComputeEmbeddingBatch(long embeddingEnginePointer, InputData[][] inputDataBatch, Boolean normalize, Boolean insertSpecialTokens, Integer outputSize, Integer visionTokensPerImage);

    public final native void nativeConversationCancelProcess(long conversationPointer);

    public final native BenchmarkInfo nativeConversationGetBenchmarkInfo(long conversationPointer);

    public final native int nativeConversationGetTokenCount(long conversationPointer);

    public final native String nativeConversationRenderMessageIntoString(long conversationPointer, String messageJsonString, String extraContextJsonString);

    public final native String nativeConversationRenderPrefaceIntoString(long conversationPointer);

    public final native long nativeCreateBenchmark(String modelPath, String backend, int prefillTokens, int decodeTokens, String cacheDir, String mainNpuNativeLibraryDir, Boolean enableSpeculativeDecoding);

    public final native long nativeCreateCapabilities(String modelPath);

    public final native long nativeCreateConversation(long enginePointer, SamplerConfig samplerConfig, String messageJsonString, String toolsDescriptionJsonString, String channelsJsonString, String extraContextJsonString, boolean enableConversationConstrainedDecoding, Boolean filterChannelContentFromKvCache, String overwritePromptTemplate, String loraPath, String audioLoraPath, boolean prefillPrefaceOnInit, int maxOutputToken, ThinkingConfig thinkingConfig, boolean enableResponseFormat);

    public final native long nativeCreateEmbeddingEngine(int modelFd, String modelPath, String backend, String visionBackend, String audioBackend, String cacheDir, String mainNpuNativeLibraryDir, String visionNpuNativeLibraryDir, String audioNpuNativeLibraryDir, int mainBackendNumThreads, int audioBackendNumThreads, int maxInputLength, int visionTokensPerImage);

    public final native long nativeCreateEngine(String modelPath, String backend, String visionBackend, String audioBackend, int maxNumTokens, int maxNumImages, String cacheDir, boolean enableBenchmark, Boolean enableSpeculativeDecoding, String mainNpuNativeLibraryDir, String visionNpuNativeLibraryDir, String audioNpuNativeLibraryDir, int mainBackendNumThreads, int audioBackendNumThreads, int maxVisionTokensPerImage);

    public final native long nativeCreateSession(long enginePointer, SamplerConfig samplerConfig, String loraPath, String audioLoraPath);

    public final native void nativeDeleteCapabilities(long capabilitiesPointer);

    public final native void nativeDeleteConversation(long conversationPointer);

    public final native void nativeDeleteEmbeddingEngine(long embeddingEnginePointer);

    public final native void nativeDeleteEngine(long enginePointer);

    public final native void nativeDeleteSession(long sessionPointer);

    public final native String nativeGenerateContent(long sessionPointer, InputData[] inputData);

    public final native void nativeGenerateContentStream(long sessionPointer, InputData[] inputData, JniInferenceCallback callback);

    public final native boolean nativeHasSpeculativeDecodingSupport(long capabilitiesPointer);

    public final native int nativeMaxVisionTokenBudget(long capabilitiesPointer);

    public final native String nativeRunDecode(long sessionPointer);

    public final native void nativeRunPrefill(long sessionPointer, InputData[] inputData);

    public final native float nativeSamplerTemp(long capabilitiesPointer);

    public final native int nativeSamplerTopK(long capabilitiesPointer);

    public final native float nativeSamplerTopP(long capabilitiesPointer);

    public final native int nativeSamplerType(long capabilitiesPointer);

    public final native String nativeSendMessage(long conversationPointer, String messageJsonString, String extraContextJsonString, Integer visualTokenBudget, RepetitionPenaltyConfig repetitionPenaltyConfig, NoRepeatNgramConfig noRepeatNgramConfig, int[] suppressTokens, int maxOutputToken, ThinkingConfig thinkingConfig, int constraintType, String constraintString);

    public final native void nativeSendMessageAsync(long conversationPointer, String messageJsonString, String extraContextJsonString, JniMessageCallback callback, Integer visualTokenBudget, RepetitionPenaltyConfig repetitionPenaltyConfig, NoRepeatNgramConfig noRepeatNgramConfig, int[] suppressTokens, int maxOutputToken, ThinkingConfig thinkingConfig, int constraintType, String constraintString);

    public final native void nativeSetMinLogSeverity(int logSeverity);

    public final native boolean nativeSupportsFunctionCalling(long capabilitiesPointer);

    public final native boolean nativeSupportsInputModality(long capabilitiesPointer, int modality);

    public final native boolean nativeSupportsThinking(long capabilitiesPointer);
}
