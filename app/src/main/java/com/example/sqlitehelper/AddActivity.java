package com.example.sqlitehelper;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class AddActivity extends AppCompatActivity {

    EditText title_input, author_input, pages_input, price_input;
    Button add_button;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        title_input=findViewById(R.id.editTextTitle);
        author_input=findViewById(R.id.editTextAuthor);
        pages_input=findViewById(R.id.editTextPages);
        price_input=findViewById(R.id.editTextPrice);


        add_button=findViewById(R.id.buttonAdd);

        add_button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    String title = title_input.getText().toString().trim();
                    String author = author_input.getText().toString().trim();
                    String pagesStr = pages_input.getText().toString().trim();
                    String priceStr = price_input.getText().toString().trim();

                    // Provera da li su polja popunjena
                    if (title.isEmpty() || author.isEmpty() || pagesStr.isEmpty() || priceStr.isEmpty()) {
                        android.widget.Toast.makeText(AddActivity.this, "Please fill all fields!", android.widget.Toast.LENGTH_SHORT).show();
                        return;
                    }

                    int pages = Integer.parseInt(pagesStr);
                    double price = Double.parseDouble(priceStr);

                    MyDatabaseHelper myDB = new MyDatabaseHelper(AddActivity.this);
                    myDB.addBook(title, author, pages, price);
                    finish(); // Zatvara AddActivity i vraća na MainActivity
                } catch (NumberFormatException e) {
                    android.widget.Toast.makeText(AddActivity.this, "Pages and Price must be numbers!", android.widget.Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}