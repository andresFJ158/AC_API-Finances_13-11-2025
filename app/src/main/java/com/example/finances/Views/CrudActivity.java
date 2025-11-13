package com.example.finances.Views;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.finances.Controllers.ExchangeController;
import com.example.finances.Models.Exchange;
import com.example.finances.R;

import java.util.List;

public class CrudActivity extends AppCompatActivity {

    EditText inputId, inputName, inputType, inputAsset, inputLocale, inputUrl;
    Button btnCreate, btnRead, btnUpdate, btnDelete;
    TextView output;

    ExchangeController controller;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_crud);

        controller = new ExchangeController(this);

        inputId = findViewById(R.id.inputId);
        inputName = findViewById(R.id.inputName);
        inputType = findViewById(R.id.inputType);
        inputAsset = findViewById(R.id.inputAsset);
        inputLocale = findViewById(R.id.inputLocale);
        inputUrl = findViewById(R.id.inputUrl);

        btnCreate = findViewById(R.id.btnCreate);
        btnRead = findViewById(R.id.btnRead);
        btnUpdate = findViewById(R.id.btnUpdate);
        btnDelete = findViewById(R.id.btnDelete);

        output = findViewById(R.id.output);

        btnCreate.setOnClickListener(v -> {
            Exchange ex = getExchangeFromForm();
            controller.create(ex);
            output.setText("✓ Creado correctamente");
        });

        btnRead.setOnClickListener(v -> {
            List<Exchange> list = controller.readAll();
            StringBuilder sb = new StringBuilder();
            for (Exchange ex : list) {
                sb.append(ex.getId()).append(" - ").append(ex.getName()).append("\n");
            }
            output.setText(sb.toString());
        });

        btnUpdate.setOnClickListener(v -> {
            Exchange ex = getExchangeFromForm();
            controller.update(ex);
            output.setText("✓ Actualizado");
        });

        btnDelete.setOnClickListener(v -> {
            int id = Integer.parseInt(inputId.getText().toString());
            controller.delete(id);
            output.setText("✓ Eliminado");
        });
    }

    private Exchange getExchangeFromForm() {
        Exchange ex = new Exchange();
        ex.setId(Integer.parseInt(inputId.getText().toString()));
        ex.setName(inputName.getText().toString());
        ex.setType(inputType.getText().toString());
        ex.setAsset_class(inputAsset.getText().toString());
        ex.setLocale(inputLocale.getText().toString());
        ex.setUrl(inputUrl.getText().toString());
        return ex;
    }
}