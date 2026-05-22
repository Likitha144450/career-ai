package com.careerai.app.ui.screens;

import androidx.lifecycle.ViewModel;
import com.careerai.app.data.local.SessionManager;
import com.careerai.app.data.model.Job;
import com.careerai.app.data.remote.OpenAIService;
import com.careerai.app.data.remote.JobSearchService;
import dagger.hilt.android.lifecycle.HiltViewModel;
import kotlinx.coroutines.flow.StateFlow;
import javax.inject.Inject;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u001e\u0010\u0010\u001a\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0006\u0010\u0017\u001a\u00020\u0011R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f\u00a8\u0006\u0018"}, d2 = {"Lcom/careerai/app/ui/screens/DashboardViewModel;", "Landroidx/lifecycle/ViewModel;", "openAIService", "Lcom/careerai/app/data/remote/OpenAIService;", "jobSearchService", "Lcom/careerai/app/data/remote/JobSearchService;", "sessionManager", "Lcom/careerai/app/data/local/SessionManager;", "(Lcom/careerai/app/data/remote/OpenAIService;Lcom/careerai/app/data/remote/JobSearchService;Lcom/careerai/app/data/local/SessionManager;)V", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/careerai/app/ui/screens/DashboardUiState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "generateResumeSummary", "", "skills", "", "", "experienceYears", "", "loadDashboard", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class DashboardViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.careerai.app.data.remote.OpenAIService openAIService = null;
    @org.jetbrains.annotations.NotNull()
    private final com.careerai.app.data.remote.JobSearchService jobSearchService = null;
    @org.jetbrains.annotations.NotNull()
    private final com.careerai.app.data.local.SessionManager sessionManager = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.careerai.app.ui.screens.DashboardUiState> _uiState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.careerai.app.ui.screens.DashboardUiState> uiState = null;
    
    @javax.inject.Inject()
    public DashboardViewModel(@org.jetbrains.annotations.NotNull()
    com.careerai.app.data.remote.OpenAIService openAIService, @org.jetbrains.annotations.NotNull()
    com.careerai.app.data.remote.JobSearchService jobSearchService, @org.jetbrains.annotations.NotNull()
    com.careerai.app.data.local.SessionManager sessionManager) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.careerai.app.ui.screens.DashboardUiState> getUiState() {
        return null;
    }
    
    public final void loadDashboard() {
    }
    
    private final void generateResumeSummary(java.util.List<java.lang.String> skills, int experienceYears) {
    }
}