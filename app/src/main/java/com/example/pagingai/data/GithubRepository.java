package com.example.pagingai.data;

import androidx.lifecycle.LiveData;
import androidx.paging.LivePagedListBuilder;
import androidx.paging.Pager;
import androidx.paging.PagingConfig;
import androidx.paging.PagingData;
import androidx.paging.PagingLiveData;
import com.example.pagingai.api.GithubService;
import com.example.pagingai.model.Repo;
import kotlinx.coroutines.CoroutineScope;

public class GithubRepository {
    private final GithubService service;

    public GithubRepository(GithubService service) {
        this.service = service;
    }

    public LiveData<PagingData<Repo>> getSearchResultStream(String query) {
        return PagingLiveData.getLiveData(new Pager<>(
                new PagingConfig(20, 20, false),
                () -> new GithubPagingSource(service, query)
        ));
    }
}
