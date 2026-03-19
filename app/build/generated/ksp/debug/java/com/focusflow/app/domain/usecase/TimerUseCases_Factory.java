package com.focusflow.app.domain.usecase;

import com.focusflow.app.domain.repository.SettingsRepository;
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
public final class TimerUseCases_Factory implements Factory<TimerUseCases> {
  private final Provider<TimerRepository> timerRepositoryProvider;

  private final Provider<SettingsRepository> settingsRepositoryProvider;

  public TimerUseCases_Factory(Provider<TimerRepository> timerRepositoryProvider,
      Provider<SettingsRepository> settingsRepositoryProvider) {
    this.timerRepositoryProvider = timerRepositoryProvider;
    this.settingsRepositoryProvider = settingsRepositoryProvider;
  }

  @Override
  public TimerUseCases get() {
    return newInstance(timerRepositoryProvider.get(), settingsRepositoryProvider.get());
  }

  public static TimerUseCases_Factory create(Provider<TimerRepository> timerRepositoryProvider,
      Provider<SettingsRepository> settingsRepositoryProvider) {
    return new TimerUseCases_Factory(timerRepositoryProvider, settingsRepositoryProvider);
  }

  public static TimerUseCases newInstance(TimerRepository timerRepository,
      SettingsRepository settingsRepository) {
    return new TimerUseCases(timerRepository, settingsRepository);
  }
}
