package com.example.sqlitehelper;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class UpdateActivity extends AppCompatActivity {

    EditText title_input, author_input, pages_input, price_input;
    Button update_button, delete_button;
    String id, title, author, pages, price;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_update);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Hvata vrednosti iz MainActivity
        getIntentData();

        update_button = findViewById(R.id.buttonUpdate);
        delete_button = findViewById(R.id.buttonDelete);

        update_button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    String title = title_input.getText().toString().trim();
                    String author = author_input.getText().toString().trim();
                    String pagesStr = pages_input.getText().toString().trim();
                    String priceStr = price_input.getText().toString().trim();

                    // Provera da li su polja popunjena
                    if (title.isEmpty() || author.isEmpty() || pagesStr.isEmpty() || priceStr.isEmpty()) {
                        Toast.makeText(UpdateActivity.this, "Please fill all fields!", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    int pages = Integer.parseInt(pagesStr);
                    double price = Double.parseDouble(priceStr);

                    MyDatabaseHelper myDB = new MyDatabaseHelper(UpdateActivity.this);
                    myDB.updateBook(id, title, author, pages, price);
                    finish(); // Zatvara UpdateActivity i vraća na MainActivity
                } catch (NumberFormatException e) {
                    Toast.makeText(UpdateActivity.this, "Pages and Price must be numbers!", Toast.LENGTH_SHORT).show();
                }
            }
        });

        delete_button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                MyDatabaseHelper myDB = new MyDatabaseHelper(UpdateActivity.this);
                myDB.deleteBook(id);
                finish(); // Zatvara UpdateActivity i vraća na MainActivity
            }
        });
    }

    void getIntentData(){
        if(getIntent().hasExtra("id") && getIntent().hasExtra("title") && 
           getIntent().hasExtra("author") && getIntent().hasExtra("pages") && 
           getIntent().hasExtra("price")){
            
            id = getIntent().getStringExtra("id");
            title = getIntent().getStringExtra("title");
            author = getIntent().getStringExtra("author");
            pages = getIntent().getStringExtra("pages");
            price = getIntent().getStringExtra("price");

            title_input = findViewById(R.id.editTextTitle);
            author_input = findViewById(R.id.editTextAuthor);
            pages_input = findViewById(R.id.editTextPages);
            price_input = findViewById(R.id.editTextPrice);

            title_input.setText(title);
            author_input.setText(author);
            pages_input.setText(pages);
            price_input.setText(price);
        }else{
            Toast.makeText(this, "No Data", Toast.LENGTH_SHORT).show();
        }
    }
}