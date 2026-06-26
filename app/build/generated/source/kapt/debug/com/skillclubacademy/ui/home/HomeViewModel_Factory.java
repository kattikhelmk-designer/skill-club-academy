package com.skillclubacademy.ui.home;

import com.skillclubacademy.data.repository.HomeRepository;
import com.skillclubacademy.util.NetworkMonitor;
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
    "cast",
    "deprecation"
})
public final class HomeViewModel_Factory implements Factory<HomeViewModel> {
  private final Provider<HomeRepository> homeRepositoryProvider;

  private final Provider<NetworkMonitor> networkMonitorProvider;

  public HomeViewModel_Factory(Provider<HomeRepository> homeRepositoryProvider,
      Provider<NetworkMonitor> networkMonitorProvider) {
    this.homeRepositoryProvider = homeRepositoryProvider;
    this.networkMonitorProvider = networkMonitorProvider;
  }

  @Override
  public HomeViewModel get() {
    return newInstance(homeRepositoryProvider.get(), networkMonitorProvider.get());
  }

  public static HomeViewModel_Factory create(Provider<HomeRepository> homeRepositoryProvider,
      Provider<NetworkMonitor> networkMonitorProvider) {
    return new HomeViewModel_Factory(homeRepositoryProvider, networkMonitorProvider);
  }

  public static HomeViewModel newInstance(HomeRepository homeRepository,
      NetworkMonitor networkMonitor) {
    return new HomeViewModel(homeRepository, networkMonitor);
  }
}
