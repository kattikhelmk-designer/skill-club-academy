package com.skillclubacademy.ui.courses;

import com.skillclubacademy.data.repository.CourseRepository;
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
public final class CoursesViewModel_Factory implements Factory<CoursesViewModel> {
  private final Provider<CourseRepository> courseRepositoryProvider;

  private final Provider<NetworkMonitor> networkMonitorProvider;

  public CoursesViewModel_Factory(Provider<CourseRepository> courseRepositoryProvider,
      Provider<NetworkMonitor> networkMonitorProvider) {
    this.courseRepositoryProvider = courseRepositoryProvider;
    this.networkMonitorProvider = networkMonitorProvider;
  }

  @Override
  public CoursesViewModel get() {
    return newInstance(courseRepositoryProvider.get(), networkMonitorProvider.get());
  }

  public static CoursesViewModel_Factory create(Provider<CourseRepository> courseRepositoryProvider,
      Provider<NetworkMonitor> networkMonitorProvider) {
    return new CoursesViewModel_Factory(courseRepositoryProvider, networkMonitorProvider);
  }

  public static CoursesViewModel newInstance(CourseRepository courseRepository,
      NetworkMonitor networkMonitor) {
    return new CoursesViewModel(courseRepository, networkMonitor);
  }
}
