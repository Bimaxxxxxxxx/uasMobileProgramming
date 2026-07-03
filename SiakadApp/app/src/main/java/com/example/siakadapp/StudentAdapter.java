package com.example.siakadapp;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.siakadapp.databinding.ItemStudentBinding;
import com.example.siakadapp.model.Student;
import java.util.ArrayList;
import java.util.List;

public class StudentAdapter extends RecyclerView.Adapter<StudentAdapter.StudentViewHolder> {
    private List<Student> studentList;
    private List<Student> studentListFiltered;
    private Context context;

    public StudentAdapter(Context context, List<Student> studentList) {
        this.context = context;
        this.studentList = studentList;
        this.studentListFiltered = studentList;
    }

    @NonNull
    @Override
    public StudentViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemStudentBinding binding = ItemStudentBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        return new StudentViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull StudentViewHolder holder, int position) {
        Student student = studentListFiltered.get(position);
        holder.binding.tvName.setText(student.getName());
        holder.binding.tvEmail.setText(student.getEmail());
        
        if (student.getCompany() != null) {
            holder.binding.tvMajor.setText(student.getCompany().getName());
        } else {
            holder.binding.tvMajor.setText("Unknown Major");
        }

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, DetailActivity.class);
            intent.putExtra("STUDENT_DATA", student);
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return studentListFiltered.size();
    }

    public void filter(String query) {
        if (query.isEmpty()) {
            studentListFiltered = studentList;
        } else {
            List<Student> filteredList = new ArrayList<>();
            for (Student student : studentList) {
                if (student.getName().toLowerCase().contains(query.toLowerCase())) {
                    filteredList.add(student);
                }
            }
            studentListFiltered = filteredList;
        }
        notifyDataSetChanged();
    }

    public static class StudentViewHolder extends RecyclerView.ViewHolder {
        ItemStudentBinding binding;
        public StudentViewHolder(ItemStudentBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}
