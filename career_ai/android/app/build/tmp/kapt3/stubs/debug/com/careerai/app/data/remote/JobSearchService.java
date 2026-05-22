package com.careerai.app.data.remote;

import com.careerai.app.data.model.Job;
import kotlinx.coroutines.Dispatchers;

/**
 * Uses OpenAI ChatGPT to find matching jobs/schemes for user's skills.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J$\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0006H\u0002J6\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u00062\b\b\u0002\u0010\r\u001a\u00020\t2\b\b\u0002\u0010\u000e\u001a\u00020\tH\u0086@\u00a2\u0006\u0002\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0010"}, d2 = {"Lcom/careerai/app/data/remote/JobSearchService;", "", "openAIService", "Lcom/careerai/app/data/remote/OpenAIService;", "(Lcom/careerai/app/data/remote/OpenAIService;)V", "parseJobResults", "", "Lcom/careerai/app/data/model/Job;", "text", "", "userSkills", "searchJobs", "skills", "location", "category", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public final class JobSearchService {
    @org.jetbrains.annotations.NotNull()
    private final com.careerai.app.data.remote.OpenAIService openAIService = null;
    
    public JobSearchService(@org.jetbrains.annotations.NotNull()
    com.careerai.app.data.remote.OpenAIService openAIService) {
        super();
    }
    
    /**
     * Search for jobs matching user's skills using ChatGPT AI.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object searchJobs(@org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.String> skills, @org.jetbrains.annotations.NotNull()
    java.lang.String location, @org.jetbrains.annotations.NotNull()
    java.lang.String category, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.careerai.app.data.model.Job>> $completion) {
        return null;
    }
    
    private final java.util.List<com.careerai.app.data.model.Job> parseJobResults(java.lang.String text, java.util.List<java.lang.String> userSkills) {
        return null;
    }
}