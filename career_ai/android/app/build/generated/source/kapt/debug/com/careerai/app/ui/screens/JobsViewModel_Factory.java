package com.careerai.app.ui.screens;

import com.careerai.app.data.local.SessionManager;
import com.careerai.app.data.remote.JobSearchService;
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
public final class JobsViewModel_Factory implements Factory<JobsViewModel> {
  private final Provider<JobSearchService> jobSearchServiceProvider;

  private final Provider<SessionManager> sessionManagerProvider;

  public JobsViewModel_Factory(Provider<JobSearchService> jobSearchServiceProvider,
      Provider<SessionManager> sessionManagerProvider) {
    this.jobSearchServiceProvider = jobSearchServiceProvider;
    this.sessionManagerProvider = sessionManagerProvider;
  }

  @Override
  public JobsViewModel get() {
    return newInstance(jobSearchServiceProvider.get(), sessionManagerProvider.get());
  }

  public static JobsViewModel_Factory create(Provider<JobSearchService> jobSearchServiceProvider,
      Provider<SessionManager> sessionManagerProvider) {
    return new JobsViewModel_Factory(jobSearchServiceProvider, sessionManagerProvider);
  }

  public static JobsViewModel newInstance(JobSearchService jobSearchService,
      SessionManager sessionManager) {
    return new JobsViewModel(jobSearchService, sessionManager);
  }
}
