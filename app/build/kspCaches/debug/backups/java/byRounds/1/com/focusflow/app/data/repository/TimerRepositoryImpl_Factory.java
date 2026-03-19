package com.focusflow.app.data.repository;

import com.focusflow.app.data.local.database.SessionDao;
import com.focusflow.app.data.local.datastore.TimerDataStore;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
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
public final class TimerRepositoryImpl_Factory implements Factory<TimerRepositoryImpl> {
  private final Provider<TimerDataStore> timerDataStoreProvider;

  private final Provider<SessionDao> sessionDaoProvider;

  public TimerRepositoryImpl_Factory(Provider<TimerDataStore> timerDataStoreProvider,
      Provider<SessionDao> sessionDaoProvider) {
    this.timerDataStoreProvider = timerDataStoreProvider;
    this.sessionDaoProvider = sessionDaoProvider;
  }

  @Override
  public TimerRepositoryImpl get() {
    return newInstance(timerDataStoreProvider.get(), sessionDaoProvider.get());
  }

  public static TimerRepositoryImpl_Factory create(Provider<TimerDataStore> timerDataStoreProvider,
      Provider<SessionDao> sessionDaoProvider) {
    return new TimerRepositoryImpl_Factory(timerDataStoreProvider, sessionDaoProvider);
  }

  public static TimerRepositoryImpl newInstance(TimerDataStore timerDataStore,
      SessionDao sessionDao) {
    return new TimerRepositoryImpl(timerDataStore, sessionDao);
  }
}
