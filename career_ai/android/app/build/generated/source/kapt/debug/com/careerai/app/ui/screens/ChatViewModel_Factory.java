package com.careerai.app.ui.screens;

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
public final class ChatViewModel_Factory implements Factory<ChatViewModel> {
  private final Provider<OpenAIService> openAIServiceProvider;

  public ChatViewModel_Factory(Provider<OpenAIService> openAIServiceProvider) {
    this.openAIServiceProvider = openAIServiceProvider;
  }

  @Override
  public ChatViewModel get() {
    return newInstance(openAIServiceProvider.get());
  }

  public static ChatViewModel_Factory create(Provider<OpenAIService> openAIServiceProvider) {
    return new ChatViewModel_Factory(openAIServiceProvider);
  }

  public static ChatViewModel newInstance(OpenAIService openAIService) {
    return new ChatViewModel(openAIService);
  }
}
