package com.focusflow.app.di;

import com.focusflow.app.domain.repository.SettingsRepository;
import com.focusflow.app.domain.repository.TimerRepository;
import com.focusflow.app.domain.usecase.TimerUseCases;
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
public final class UseCaseModule_ProvideTimerUseCasesFactory implements Factory<TimerUseCases> {
  private final Provider<TimerRepository> timerRepositoryProvider;

  private final Provider<SettingsRepository> settingsRepositoryProvider;

  public UseCaseModule_ProvideTimerUseCasesFactory(
      Provider<TimerRepository> timerRepositoryProvider,
      Provider<SettingsRepository> settingsRepositoryProvider) {
    this.timerRepositoryProvider = timerRepositoryProvider;
    this.settingsRepositoryProvider = settingsRepositoryProvider;
  }

  @Override
  public TimerUseCases get() {
    return provideTimerUseCases(timerRepositoryProvider.get(), settingsRepositoryProvider.get());
  }

  public static UseCaseModule_ProvideTimerUseCasesFactory create(
      Provider<TimerRepository> timerRepositoryProvider,
      Provider<SettingsRepository> settingsRepositoryProvider) {
    return new UseCaseModule_ProvideTimerUseCasesFactory(timerRepositoryProvider, settingsRepositoryProvider);
  }

  public static TimerUseCases provideTimerUseCases(TimerRepository timerRepository,
      SettingsRepository settingsRepository) {
    return Preconditions.checkNotNullFromProvides(UseCaseModule.INSTANCE.provideTimerUseCases(timerRepository, settingsRepository));
  }
}
