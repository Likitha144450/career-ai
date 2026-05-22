package com.careerai.app.ui.screens;

import com.careerai.app.data.local.SessionManager;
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
public final class ProfileViewModel_Factory implements Factory<ProfileViewModel> {
  private final Provider<OpenAIService> openAIServiceProvider;

  private final Provider<SessionManager> sessionManagerProvider;

  public ProfileViewModel_Factory(Provider<OpenAIService> openAIServiceProvider,
      Provider<SessionManager> sessionManagerProvider) {
    this.openAIServiceProvider = openAIServiceProvider;
    this.sessionManagerProvider = sessionManagerProvider;
  }

  @Override
  public ProfileViewModel get() {
    return newInstance(openAIServiceProvider.get(), sessionManagerProvider.get());
  }

  public static ProfileViewModel_Factory create(Provider<OpenAIService> openAIServiceProvider,
      Provider<SessionManager> sessionManagerProvider) {
    return new ProfileViewModel_Factory(openAIServiceProvider, sessionManagerProvider);
  }

  public static ProfileViewModel newInstance(OpenAIService openAIService,
      SessionManager sessionManager) {
    return new ProfileViewModel(openAIService, sessionManager);
  }
}
