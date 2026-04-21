package com.example.pagingai.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.paging.PagingDataAdapter;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.example.pagingai.R;
import com.example.pagingai.model.Repo;

public class ReposAdapter extends PagingDataAdapter<Repo, ReposAdapter.RepoViewHolder> {

    public ReposAdapter() {
        super(DIFF_CALLBACK);
    }

    @NonNull
    @Override
    public RepoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.repo_view_item, parent, false);
        return new RepoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull RepoViewHolder holder, int position) {
        Repo repo = getItem(position);
        if (repo != null) {
            holder.bind(repo);
        }
    }

    public static class RepoViewHolder extends RecyclerView.ViewHolder {
        private final TextView name;
        private final TextView description;
        private final TextView stars;

        public RepoViewHolder(@NonNull View itemView) {
            super(itemView);
            name = itemView.findViewById(R.id.repo_name);
            description = itemView.findViewById(R.id.repo_description);
            stars = itemView.findViewById(R.id.repo_stars);
        }

        public void bind(Repo repo) {
            name.setText(repo.fullName);
            description.setText(repo.description);
            stars.setText(String.valueOf(repo.stars));
        }
    }

    private static final DiffUtil.ItemCallback<Repo> DIFF_CALLBACK = new DiffUtil.ItemCallback<Repo>() {
        @Override
        public boolean areItemsTheSame(@NonNull Repo oldItem, @NonNull Repo newItem) {
            return oldItem.id == newItem.id;
        }

        @Override
        public boolean areContentsTheSame(@NonNull Repo oldItem, @NonNull Repo newItem) {
            return oldItem.fullName.equals(newItem.fullName) && 
                   (oldItem.description == null ? newItem.description == null : oldItem.description.equals(newItem.description));
        }
    };
}
