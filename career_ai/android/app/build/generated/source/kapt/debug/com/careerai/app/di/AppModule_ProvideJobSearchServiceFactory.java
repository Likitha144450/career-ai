package com.careerai.app.di;

import com.careerai.app.data.remote.JobSearchService;
import com.careerai.app.data.remote.OpenAIService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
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
public final class AppModule_ProvideJobSearchServiceFactory implements Factory<JobSearchService> {
  private final Provider<OpenAIService> openAIServiceProvider;

  public AppModule_ProvideJobSearchServiceFactory(Provider<OpenAIService> openAIServiceProvider) {
    this.openAIServiceProvider = openAIServiceProvider;
  }

  @Override
  public JobSearchService get() {
    return provideJobSearchService(openAIServiceProvider.get());
  }

  public static AppModule_ProvideJobSearchServiceFactory create(
      Provider<OpenAIService> openAIServiceProvider) {
    return new AppModule_ProvideJobSearchServiceFactory(openAIServiceProvider);
  }

  public static JobSearchService provideJobSearchService(OpenAIService openAIService) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideJobSearchService(openAIService));
  }
}
