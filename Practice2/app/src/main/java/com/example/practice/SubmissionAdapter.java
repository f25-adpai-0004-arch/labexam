package com.example.practice;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class SubmissionAdapter extends RecyclerView.Adapter<SubmissionAdapter.ViewHolder> implements Filterable {

    private List<Submission> submissionList;
    private List<Submission> submissionListFull;

    public SubmissionAdapter(List<Submission> submissionList) {
        this.submissionList = submissionList;
        this.submissionListFull = new ArrayList<>(submissionList);
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_submission, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Submission submission = submissionList.get(position);
        holder.rowName.setText(submission.getName());
        holder.rowCountry.setText(submission.getCountry());
        holder.rowEmail.setText(submission.getEmail());
    }

    @Override
    public int getItemCount() {
        return submissionList.size();
    }

    public void updateList(List<Submission> newList) {
        this.submissionList = newList;
        this.submissionListFull = new ArrayList<>(newList);
        notifyDataSetChanged();
    }

    @Override
    public Filter getFilter() {
        return submissionFilter;
    }

    private Filter submissionFilter = new Filter() {
        @Override
        protected FilterResults performFiltering(CharSequence constraint) {
            List<Submission> filteredList = new ArrayList<>();
            if (constraint == null || constraint.length() == 0) {
                filteredList.addAll(submissionListFull);
            } else {
                String filterPattern = constraint.toString().toLowerCase().trim();
                for (Submission item : submissionListFull) {
                    if (item.getName().toLowerCase().contains(filterPattern) ||
                        item.getCountry().toLowerCase().contains(filterPattern) ||
                        item.getEmail().toLowerCase().contains(filterPattern)) {
                        filteredList.add(item);
                    }
                }
            }
            FilterResults results = new FilterResults();
            results.values = filteredList;
            return results;
        }

        @Override
        protected void publishResults(CharSequence constraint, FilterResults results) {
            submissionList.clear();
            submissionList.addAll((List) results.values);
            notifyDataSetChanged();
        }
    };

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView rowName, rowCountry, rowEmail;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            rowName = itemView.findViewById(R.id.rowName);
            rowCountry = itemView.findViewById(R.id.rowCountry);
            rowEmail = itemView.findViewById(R.id.rowEmail);
        }
    }
}