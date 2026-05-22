package com.careerai.app.ui.screens;

import androidx.lifecycle.ViewModel;
import com.careerai.app.data.local.SessionManager;
import com.careerai.app.data.model.Job;
import com.careerai.app.data.remote.JobSearchService;
import dagger.hilt.android.lifecycle.HiltViewModel;
import kotlinx.coroutines.flow.StateFlow;
import javax.inject.Inject;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\b\u0010\u000e\u001a\u00020\u000fH\u0002J\u0006\u0010\u0010\u001a\u00020\u000fJ\u0006\u0010\u0011\u001a\u00020\u000fR\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r\u00a8\u0006\u0012"}, d2 = {"Lcom/careerai/app/ui/screens/JobsViewModel;", "Landroidx/lifecycle/ViewModel;", "jobSearchService", "Lcom/careerai/app/data/remote/JobSearchService;", "sessionManager", "Lcom/careerai/app/data/local/SessionManager;", "(Lcom/careerai/app/data/remote/JobSearchService;Lcom/careerai/app/data/local/SessionManager;)V", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/careerai/app/ui/screens/JobsUiState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "loadRecommended", "", "searchWebJobs", "toggleViewMode", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class JobsViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.careerai.app.data.remote.JobSearchService jobSearchService = null;
    @org.jetbrains.annotations.NotNull()
    private final com.careerai.app.data.local.SessionManager sessionManager = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.careerai.app.ui.screens.JobsUiState> _uiState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.careerai.app.ui.screens.JobsUiState> uiState = null;
    
    @javax.inject.Inject()
    public JobsViewModel(@org.jetbrains.annotations.NotNull()
    com.careerai.app.data.remote.JobSearchService jobSearchService, @org.jetbrains.annotations.NotNull()
    com.careerai.app.data.local.SessionManager sessionManager) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.careerai.app.ui.screens.JobsUiState> getUiState() {
        return null;
    }
    
    private final void loadRecommended() {
    }
    
    /**
     * AI-powered web job search using OpenAI ChatGPT.
     */
    public final void searchWebJobs() {
    }
    
    public final void toggleViewMode() {
    }
}