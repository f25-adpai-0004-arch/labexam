package com.example.practice;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.textfield.TextInputEditText;
import java.util.regex.Pattern;

public class MainActivity extends AppCompatActivity {

    // Input fields
    private TextInputEditText editName, editEmail, editPhone, editAge, editMessage;
    private RadioGroup radioGender;
    private Spinner spinnerCountry;
    private TextView txtResult;
    private Button btnSubmit, btnReset;

    // Selected data
    private String selectedCountry = "";
    private String selectedGender = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize views
        editName = findViewById(R.id.editName);
        editEmail = findViewById(R.id.editEmail);
        editPhone = findViewById(R.id.editPhone);
        editAge = findViewById(R.id.editAge);
        editMessage = findViewById(R.id.editMessage);
        radioGender = findViewById(R.id.radioGender);
        spinnerCountry = findViewById(R.id.spinnerCountry);
        txtResult = findViewById(R.id.txtResult);
        btnSubmit = findViewById(R.id.btnSubmit);
        btnReset = findViewById(R.id.btnReset);

        // Setup Spinner (Country dropdown)
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this,
                R.array.countries,
                android.R.layout.simple_spinner_item
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCountry.setAdapter(adapter);

        spinnerCountry.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                selectedCountry = parent.getItemAtPosition(position).toString();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                selectedCountry = "";
            }
        });

        // Radio Group listener
        radioGender.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup group, int checkedId) {
                RadioButton radioButton = findViewById(checkedId);
                if (radioButton != null) {
                    selectedGender = radioButton.getText().toString();
                }
            }
        });

        // Submit button
        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                submitForm();
            }
        });

        // Reset button
        btnReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetForm();
            }
        });
    }

    private void submitForm() {
        String name = editName.getText().toString().trim();
        String email = editEmail.getText().toString().trim();
        String phone = editPhone.getText().toString().trim();
        String age = editAge.getText().toString().trim();
        String message = editMessage.getText().toString().trim();

        boolean isValid = true;

        // Validate Name
        if (name.isEmpty()) {
            editName.setError("Name is required");
            isValid = false;
        }

        // Validate Email
        if (email.isEmpty()) {
            editEmail.setError("Email is required");
            isValid = false;
        } else if (!Pattern.compile(
                "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"
        ).matcher(email).matches()) {
            editEmail.setError("Enter a valid email");
            isValid = false;
        }

        // Validate Phone
        if (phone.isEmpty()) {
            editPhone.setError("Phone is required");
            isValid = false;
        } else if (phone.length() < 10) {
            editPhone.setError("Enter at least 10 digits");
            isValid = false;
        }

        // Validate Age
        if (!age.isEmpty()) {
            int ageInt = Integer.parseInt(age);
            if (ageInt < 1 || ageInt > 120) {
                editAge.setError("Enter valid age (1-120)");
                isValid = false;
            }
        }

        // Validate Gender
        if (selectedGender.isEmpty()) {
            Toast.makeText(this, "Please select a gender", Toast.LENGTH_SHORT).show();
            isValid = false;
        }

        // Validate Country
        if (selectedCountry.isEmpty() || selectedCountry.equals("Select your country")) {
            Toast.makeText(this, "Please select a country", Toast.LENGTH_SHORT).show();
            isValid = false;
        }

        // Validate Message
        if (message.isEmpty()) {
            editMessage.setError("Message is required");
            isValid = false;
        }

        // If all valid - show success
        if (isValid) {
            txtResult.setVisibility(View.VISIBLE);
            txtResult.setText(
                    "✅ Form Submitted Successfully!\n\n" +
                            "👤 Name: " + name + "\n" +
                            "📧 Email: " + email + "\n" +
                            "📱 Phone: " + phone + "\n" +
                            "🎂 Age: " + (age.isEmpty() ? "Not provided" : age) + "\n" +
                            "⚧ Gender: " + selectedGender + "\n" +
                            "🌍 Country: " + selectedCountry + "\n" +
                            "💬 Message: " + message
            );
            txtResult.setTextColor(getColor(android.R.color.holo_green_dark));

            Toast.makeText(this, "✅ Form submitted successfully!", Toast.LENGTH_LONG).show();
        } else {
            Toast.makeText(this, "⚠️ Please fix all errors", Toast.LENGTH_SHORT).show();
        }
    }

    private void resetForm() {
        // Clear text fields
        editName.setText("");
        editEmail.setText("");
        editPhone.setText("");
        editAge.setText("");
        editMessage.setText("");

        // Clear errors
        editName.setError(null);
        editEmail.setError(null);
        editPhone.setError(null);
        editAge.setError(null);
        editMessage.setError(null);

        // Reset radio group
        radioGender.clearCheck();
        selectedGender = "";

        // Reset spinner
        spinnerCountry.setSelection(0);
        selectedCountry = "";

        // Hide result
        txtResult.setVisibility(View.GONE);
        txtResult.setText("");

        // Focus on first field
        editName.requestFocus();

        Toast.makeText(this, "🔄 Form has been reset", Toast.LENGTH_SHORT).show();
    }
}