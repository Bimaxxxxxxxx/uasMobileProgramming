package com.example.siakadapp;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import com.example.siakadapp.databinding.ActivityDetailBinding;
import com.example.siakadapp.model.Student;

public class DetailActivity extends AppCompatActivity {
    private ActivityDetailBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityDetailBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.toolbar.setNavigationOnClickListener(v -> onBackPressed());

        if (getIntent().hasExtra("STUDENT_DATA")) {
            Student student = (Student) getIntent().getSerializableExtra("STUDENT_DATA");
            if (student != null) {
                binding.tvName.setText(student.getName());
                binding.tvEmail.setText(student.getEmail());
                binding.tvPhone.setText(student.getPhone());
                binding.tvWebsite.setText(student.getWebsite());
                
                if (student.getCompany() != null) {
                    binding.tvMajor.setText(student.getCompany().getName());
                } else {
                    binding.tvMajor.setText("Unknown Major");
                }
            }
        }
    }
}
