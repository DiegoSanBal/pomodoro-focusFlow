package com.focusflow.app.di;

import com.focusflow.app.domain.repository.TimerRepository;
import com.focusflow.app.domain.usecase.GetStatisticsUseCase;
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
public final class UseCaseModule_ProvideGetStatisticsUseCaseFactory implements Factory<GetStatisticsUseCase> {
  private final Provider<TimerRepository> timerRepositoryProvider;

  public UseCaseModule_ProvideGetStatisticsUseCaseFactory(
      Provider<TimerRepository> timerRepositoryProvider) {
    this.timerRepositoryProvider = timerRepositoryProvider;
  }

  @Override
  public GetStatisticsUseCase get() {
    return provideGetStatisticsUseCase(timerRepositoryProvider.get());
  }

  public static UseCaseModule_ProvideGetStatisticsUseCaseFactory create(
      Provider<TimerRepository> timerRepositoryProvider) {
    return new UseCaseModule_ProvideGetStatisticsUseCaseFactory(timerRepositoryProvider);
  }

  public static GetStatisticsUseCase provideGetStatisticsUseCase(TimerRepository timerRepository) {
    return Preconditions.checkNotNullFromProvides(UseCaseModule.INSTANCE.provideGetStatisticsUseCase(timerRepository));
  }
}
