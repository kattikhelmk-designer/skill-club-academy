package com.skillclubacademy.ui.branches;

import com.skillclubacademy.data.repository.BranchRepository;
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
public final class BranchesViewModel_Factory implements Factory<BranchesViewModel> {
  private final Provider<BranchRepository> branchRepositoryProvider;

  public BranchesViewModel_Factory(Provider<BranchRepository> branchRepositoryProvider) {
    this.branchRepositoryProvider = branchRepositoryProvider;
  }

  @Override
  public BranchesViewModel get() {
    return newInstance(branchRepositoryProvider.get());
  }

  public static BranchesViewModel_Factory create(
      Provider<BranchRepository> branchRepositoryProvider) {
    return new BranchesViewModel_Factory(branchRepositoryProvider);
  }

  public static BranchesViewModel newInstance(BranchRepository branchRepository) {
    return new BranchesViewModel(branchRepository);
  }
}
