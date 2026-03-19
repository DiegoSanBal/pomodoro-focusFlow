package com.focusflow.app.ui.timer;

import com.focusflow.app.domain.repository.SettingsRepository;
import com.focusflow.app.domain.usecase.GetStatisticsUseCase;
import com.focusflow.app.domain.usecase.TimerUseCases;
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
public final class TimerViewModel_Factory implements Factory<TimerViewModel> {
  private final Provider<TimerUseCases> timerUseCasesProvider;

  private final Provider<SettingsRepository> settingsRepositoryProvider;

  private final Provider<GetStatisticsUseCase> getStatisticsUseCaseProvider;

  public TimerViewModel_Factory(Provider<TimerUseCases> timerUseCasesProvider,
      Provider<SettingsRepository> settingsRepositoryProvider,
      Provider<GetStatisticsUseCase> getStatisticsUseCaseProvider) {
    this.timerUseCasesProvider = timerUseCasesProvider;
    this.settingsRepositoryProvider = settingsRepositoryProvider;
    this.getStatisticsUseCaseProvider = getStatisticsUseCaseProvider;
  }

  @Override
  public TimerViewModel get() {
    return newInstance(timerUseCasesProvider.get(), settingsRepositoryProvider.get(), getStatisticsUseCaseProvider.get());
  }

  public static TimerViewModel_Factory create(Provider<TimerUseCases> timerUseCasesProvider,
      Provider<SettingsRepository> settingsRepositoryProvider,
      Provider<GetStatisticsUseCase> getStatisticsUseCaseProvider) {
    return new TimerViewModel_Factory(timerUseCasesProvider, settingsRepositoryProvider, getStatisticsUseCaseProvider);
  }

  public static TimerViewModel newInstance(TimerUseCases timerUseCases,
      SettingsRepository settingsRepository, GetStatisticsUseCase getStatisticsUseCase) {
    return new TimerViewModel(timerUseCases, settingsRepository, getStatisticsUseCase);
  }
}
