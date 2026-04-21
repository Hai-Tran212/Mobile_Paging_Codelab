package com.example.pagingai.ui;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.paging.PagingData;
import androidx.paging.PagingLiveData;
import com.example.pagingai.data.GithubRepository;
import com.example.pagingai.model.Repo;
import kotlinx.coroutines.CoroutineScope;

public class GithubViewModel extends ViewModel {
    private final GithubRepository repository;
    private LiveData<PagingData<Repo>> currentSearchResult;

    public GithubViewModel(GithubRepository repository) {
        this.repository = repository;
    }

    public LiveData<PagingData<Repo>> searchRepo(String queryString) {
        CoroutineScope viewModelScope = ViewModelKt.getViewModelScope(this);
        LiveData<PagingData<Repo>> result = PagingLiveData.cachedIn(repository.getSearchResultStream(queryString), viewModelScope);
        currentSearchResult = result;
        return result;
    }
}
