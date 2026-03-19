package com.focusflow.app.domain.usecase;

import com.focusflow.app.domain.repository.TimerRepository;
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
    "KotlinInternalInJava"
})
public final class SaveSessionUseCase_Factory implements Factory<SaveSessionUseCase> {
  private final Provider<TimerRepository> timerRepositoryProvider;

  public SaveSessionUseCase_Factory(Provider<TimerRepository> timerRepositoryProvider) {
    this.timerRepositoryProvider = timerRepositoryProvider;
  }

  @Override
  public SaveSessionUseCase get() {
    return newInstance(timerRepositoryProvider.get());
  }

  public static SaveSessionUseCase_Factory create(
      Provider<TimerRepository> timerRepositoryProvider) {
    return new SaveSessionUseCase_Factory(timerRepositoryProvider);
  }

  public static SaveSessionUseCase newInstance(TimerRepository timerRepository) {
    return new SaveSessionUseCase(timerRepository);
  }
}
