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
public final class GetStatisticsUseCase_Factory implements Factory<GetStatisticsUseCase> {
  private final Provider<TimerRepository> timerRepositoryProvider;

  public GetStatisticsUseCase_Factory(Provider<TimerRepository> timerRepositoryProvider) {
    this.timerRepositoryProvider = timerRepositoryProvider;
  }

  @Override
  public GetStatisticsUseCase get() {
    return newInstance(timerRepositoryProvider.get());
  }

  public static GetStatisticsUseCase_Factory create(
      Provider<TimerRepository> timerRepositoryProvider) {
    return new GetStatisticsUseCase_Factory(timerRepositoryProvider);
  }

  public static GetStatisticsUseCase newInstance(TimerRepository timerRepository) {
    return new GetStatisticsUseCase(timerRepository);
  }
}
