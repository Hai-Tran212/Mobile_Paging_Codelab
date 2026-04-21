package com.example.pagingai;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import com.example.pagingai.api.GithubService;
import com.example.pagingai.data.GithubRepository;
import com.example.pagingai.databinding.ActivityMainBinding;
import com.example.pagingai.ui.GithubViewModel;
import com.example.pagingai.ui.GithubViewModelFactory;
import com.example.pagingai.ui.ReposAdapter;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private GithubViewModel viewModel;
    private ReposAdapter adapter = new ReposAdapter();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Initialize Repository and ViewModel
        GithubService service = GithubService.create();
        GithubRepository repository = new GithubRepository(service);
        viewModel = new ViewModelProvider(this, new GithubViewModelFactory(repository))
                .get(GithubViewModel.class);

        // Setup RecyclerView
        binding.list.setAdapter(adapter);

        // Observe PagingData
        viewModel.searchRepo("Android").observe(this, pagingData -> {
            adapter.submitData(getLifecycle(), pagingData);
        });
    }
}
