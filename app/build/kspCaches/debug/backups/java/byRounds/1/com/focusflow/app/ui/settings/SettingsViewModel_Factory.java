package com.focusflow.app.ui.settings;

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
public final class SettingsViewModel_Factory implements Factory<SettingsViewModel> {
  private final Provider<SettingsRepository> settingsRepositoryProvider;

  private final Provider<TimerRepository> timerRepositoryProvider;

  public SettingsViewModel_Factory(Provider<SettingsRepository> settingsRepositoryProvider,
      Provider<TimerRepository> timerRepositoryProvider) {
    this.settingsRepositoryProvider = settingsRepositoryProvider;
    this.timerRepositoryProvider = timerRepositoryProvider;
  }

  @Override
  public SettingsViewModel get() {
    return newInstance(settingsRepositoryProvider.get(), timerRepositoryProvider.get());
  }

  public static SettingsViewModel_Factory create(
      Provider<SettingsRepository> settingsRepositoryProvider,
      Provider<TimerRepository> timerRepositoryProvider) {
    return new SettingsViewModel_Factory(settingsRepositoryProvider, timerRepositoryProvider);
  }

  public static SettingsViewModel newInstance(SettingsRepository settingsRepository,
      TimerRepository timerRepository) {
    return new SettingsViewModel(settingsRepository, timerRepository);
  }
}
