package com.careerai.app.data.remote;

import kotlinx.coroutines.Dispatchers;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import org.json.JSONArray;
import org.json.JSONObject;
import java.util.concurrent.TimeUnit;

/**
 * Direct OpenAI ChatGPT API service — calls OpenAI from the Android app.
 * No Flask backend needed.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0004\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u0005\u00a2\u0006\u0002\u0010\u0002J,\u0010\u000b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u0011J*\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00072\b\b\u0002\u0010\u0014\u001a\u00020\u00072\b\b\u0002\u0010\u0015\u001a\u00020\u0007H\u0086@\u00a2\u0006\u0002\u0010\u0016J$\u0010\u0017\u001a\u00020\u00072\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00070\u00192\u0006\u0010\u001a\u001a\u00020\u000fH\u0086@\u00a2\u0006\u0002\u0010\u001bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001d"}, d2 = {"Lcom/careerai/app/data/remote/OpenAIService;", "", "()V", "client", "Lokhttp3/OkHttpClient;", "englishContextPrompts", "", "", "englishSystemPrompt", "kannadaContextPrompts", "kannadaSystemPrompt", "callChatAPI", "systemPrompt", "userMessage", "maxTokens", "", "temperature", "", "chat", "message", "context", "language", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "generateResumeSummary", "skills", "", "experienceYears", "(Ljava/util/List;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "app_debug"})
public final class OpenAIService {
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String API_KEY = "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";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String MODEL_NAME = "gpt-4o-mini";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String BASE_URL = "https://api.openai.com/v1/chat/completions";
    @org.jetbrains.annotations.NotNull()
    private final okhttp3.OkHttpClient client = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String kannadaSystemPrompt = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String englishSystemPrompt = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.Map<java.lang.String, java.lang.String> kannadaContextPrompts = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.Map<java.lang.String, java.lang.String> englishContextPrompts = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.careerai.app.data.remote.OpenAIService.Companion Companion = null;
    
    public OpenAIService() {
        super();
    }
    
    /**
     * Send a chat message to OpenAI ChatGPT and get response.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object chat(@org.jetbrains.annotations.NotNull()
    java.lang.String message, @org.jetbrains.annotations.NotNull()
    java.lang.String context, @org.jetbrains.annotations.NotNull()
    java.lang.String language, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.String> $completion) {
        return null;
    }
    
    /**
     * Generate Kannada resume summary from user skills.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object generateResumeSummary(@org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.String> skills, int experienceYears, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.String> $completion) {
        return null;
    }
    
    /**
     * Internal helper to call OpenAI Chat Completions API.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String callChatAPI(@org.jetbrains.annotations.NotNull()
    java.lang.String systemPrompt, @org.jetbrains.annotations.NotNull()
    java.lang.String userMessage, int maxTokens, double temperature) {
        return null;
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0007"}, d2 = {"Lcom/careerai/app/data/remote/OpenAIService$Companion;", "", "()V", "API_KEY", "", "BASE_URL", "MODEL_NAME", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
    }
}