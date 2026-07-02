package com.example.practice;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.textfield.TextInputEditText;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private TextInputEditText editName, editEmail, editPhone, editMessage;
    private AutoCompleteTextView editCountry;
    private TextView txtResult;
    private Button btnSubmit;
    private EditText editSearch;
    private RecyclerView recyclerView;
    private SubmissionAdapter adapter;
    private List<Submission> submissionList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize all views
        editName = findViewById(R.id.editName);
        editEmail = findViewById(R.id.editEmail);
        editCountry = findViewById(R.id.editCountry);
        editPhone = findViewById(R.id.editPhone);
        editMessage = findViewById(R.id.editMessage);
        txtResult = findViewById(R.id.txtResult);
        btnSubmit = findViewById(R.id.btnSubmit);
        editSearch = findViewById(R.id.editSearch);
        recyclerView = findViewById(R.id.recyclerView);

        // Setup Country Dropdown
        setupCountryDropdown();

        // Setup RecyclerView
        submissionList = new ArrayList<>();
        // Add sample data
        submissionList.add(new Submission("John Doe", "john@example.com", "1234567890", "USA", "Hello!"));
        submissionList.add(new Submission("Jane Smith", "jane@example.com", "0987654321", "UK", "Greetings."));
        submissionList.add(new Submission("Ali Khan", "ali@example.com", "1122334455", "Pakistan", "Testing..."));

        adapter = new SubmissionAdapter(submissionList);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.addItemDecoration(new DividerItemDecoration(this, DividerItemDecoration.VERTICAL));
        recyclerView.setAdapter(adapter);

        // Set click listener on submit button
        btnSubmit.setOnClickListener(v -> submitForm());

        // Search Filter
        editSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                adapter.getFilter().filter(s);
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });
    }

    private void setupCountryDropdown() {
        String[] countries = Locale.getISOCountries();
        List<String> countryNames = new ArrayList<>();
        for (String countryCode : countries) {
            Locale locale = new Locale("", countryCode);
            countryNames.add(locale.getDisplayCountry());
        }
        Collections.sort(countryNames);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_dropdown_item_1line, countryNames);
        editCountry.setAdapter(adapter);
    }

    private void submitForm() {
        String name = editName.getText().toString().trim();
        String email = editEmail.getText().toString().trim();
        String country = editCountry.getText().toString().trim();
        String phone = editPhone.getText().toString().trim();
        String message = editMessage.getText().toString().trim();

        if (name.isEmpty()) { editName.setError("Required"); editName.requestFocus(); return; }
        if (email.isEmpty() || !android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            editEmail.setError("Valid email required"); editEmail.requestFocus(); return;
        }
        if (country.isEmpty()) { editCountry.setError("Required"); editCountry.requestFocus(); return; }
        if (phone.isEmpty()) { editPhone.setError("Required"); editPhone.requestFocus(); return; }

        // Create new submission
        Submission newSubmission = new Submission(name, email, phone, country, message);
        submissionList.add(newSubmission);
        adapter.updateList(new ArrayList<>(submissionList));

        // Show success
        txtResult.setVisibility(View.VISIBLE);
        txtResult.setText("✅ " + name + " added from " + country);
        txtResult.setTextColor(getColor(android.R.color.holo_green_dark));
        Toast.makeText(this, "Success!", Toast.LENGTH_SHORT).show();

        // Clear fields
        editName.setText("");
        editEmail.setText("");
        editCountry.setText("");
        editPhone.setText("");
        editMessage.setText("");
        editName.requestFocus();
    }
}