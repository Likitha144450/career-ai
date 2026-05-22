package com.careerai.app.ui.screens;

import com.careerai.app.data.local.SessionManager;
import com.careerai.app.data.remote.JobSearchService;
import com.careerai.app.data.remote.OpenAIService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast"
})
public final class DashboardViewModel_Factory implements Factory<DashboardViewModel> {
  private final Provider<OpenAIService> openAIServiceProvider;

  private final Provider<JobSearchService> jobSearchServiceProvider;

  private final Provider<SessionManager> sessionManagerProvider;

  public DashboardViewModel_Factory(Provider<OpenAIService> openAIServiceProvider,
      Provider<JobSearchService> jobSearchServiceProvider,
      Provider<SessionManager> sessionManagerProvider) {
    this.openAIServiceProvider = openAIServiceProvider;
    this.jobSearchServiceProvider = jobSearchServiceProvider;
    this.sessionManagerProvider = sessionManagerProvider;
  }

  @Override
  public DashboardViewModel get() {
    return newInstance(openAIServiceProvider.get(), jobSearchServiceProvider.get(), sessionManagerProvider.get());
  }

  public static DashboardViewModel_Factory create(Provider<OpenAIService> openAIServiceProvider,
      Provider<JobSearchService> jobSearchServiceProvider,
      Provider<SessionManager> sessionManagerProvider) {
    return new DashboardViewModel_Factory(openAIServiceProvider, jobSearchServiceProvider, sessionManagerProvider);
  }

  public static DashboardViewModel newInstance(OpenAIService openAIService,
      JobSearchService jobSearchService, SessionManager sessionManager) {
    return new DashboardViewModel(openAIService, jobSearchService, sessionManager);
  }
}
