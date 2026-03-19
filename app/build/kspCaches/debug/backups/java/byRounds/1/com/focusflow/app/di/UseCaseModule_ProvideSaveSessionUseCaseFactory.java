package com.focusflow.app.di;

import com.focusflow.app.domain.repository.TimerRepository;
import com.focusflow.app.domain.usecase.SaveSessionUseCase;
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
    "KotlinInternalInJava"
})
public final class UseCaseModule_ProvideSaveSessionUseCaseFactory implements Factory<SaveSessionUseCase> {
  private final Provider<TimerRepository> timerRepositoryProvider;

  public UseCaseModule_ProvideSaveSessionUseCaseFactory(
      Provider<TimerRepository> timerRepositoryProvider) {
    this.timerRepositoryProvider = timerRepositoryProvider;
  }

  @Override
  public SaveSessionUseCase get() {
    return provideSaveSessionUseCase(timerRepositoryProvider.get());
  }

  public static UseCaseModule_ProvideSaveSessionUseCaseFactory create(
      Provider<TimerRepository> timerRepositoryProvider) {
    return new UseCaseModule_ProvideSaveSessionUseCaseFactory(timerRepositoryProvider);
  }

  public static SaveSessionUseCase provideSaveSessionUseCase(TimerRepository timerRepository) {
    return Preconditions.checkNotNullFromProvides(UseCaseModule.INSTANCE.provideSaveSessionUseCase(timerRepository));
  }
}
