package com.unisa.s69558671.splitbill;

/*
 * Student Number : 69558671
 * Application    : S69558671 - Split the Bill
 * Purpose        : Input/output screen. Requests the restaurant bill amount,
 *                   the number of people in the group, and the quality of
 *                   service (via a Spinner). Calculates an 18% tip and
 *                   splits the total equally, displaying the tip amount
 *                   and each person's share in Rand.
 */

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public class MainActivity2 extends AppCompatActivity {

    private EditText etBillAmount;
    private EditText etNumPeople;
    private Spinner spinnerServiceQuality;
    private Button btnCalculate;
    private Button btnExitBill;
    private TextView tvTipAmount;
    private TextView tvShareAmount;
    private TextView tvServiceMessage;

    private String selectedService = "Average";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bill);

        etBillAmount = findViewById(R.id.etBillAmount);
        etNumPeople = findViewById(R.id.etNumPeople);
        spinnerServiceQuality = findViewById(R.id.spinnerServiceQuality);
        btnCalculate = findViewById(R.id.btnCalculate);
        btnExitBill = findViewById(R.id.btnExitBill);
        tvTipAmount = findViewById(R.id.tvTipAmount);
        tvShareAmount = findViewById(R.id.tvShareAmount);
        tvServiceMessage = findViewById(R.id.tvServiceMessage);

        // Spinner populated from a string-array resource (demonstrates array use)
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this, R.array.service_levels, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerServiceQuality.setAdapter(adapter);

        spinnerServiceQuality.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                selectedService = parent.getItemAtPosition(position).toString();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                selectedService = "Average";
            }
        });

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateSplit();
            }
        });

        btnExitBill.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finishAffinity();
            }
        });
    }

    private void calculateSplit() {
        String billText = etBillAmount.getText().toString().trim();
        String peopleText = etNumPeople.getText().toString().trim();

        if (billText.isEmpty() || peopleText.isEmpty()) {
            Toast.makeText(this, "Please enter the bill amount and number of people",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        double billAmount;
        int numPeople;

        try {
            billAmount = Double.parseDouble(billText);
            numPeople = Integer.parseInt(peopleText);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter valid numeric values", Toast.LENGTH_SHORT).show();
            return;
        }

        if (numPeople <= 0) {
            Toast.makeText(this, "Number of people must be at least 1", Toast.LENGTH_SHORT).show();
            return;
        }

        // OO: RestaurantBill extends Bill (inheritance in action)
        RestaurantBill restaurantBill = new RestaurantBill(billAmount, numPeople, selectedService);

        double tip = restaurantBill.getTipAmount();
        double sharePerPerson = restaurantBill.getAmountPerPerson();

        // Array use: store each person's equal share
        double[] shares = new double[numPeople];
        for (int i = 0; i < numPeople; i++) {
            shares[i] = sharePerPerson;
        }

        // String manipulation: build Rand-formatted output text
        String tipText = String.format(Locale.US, "Tip (18%%): R%.2f", tip);
        String shareText = String.format(Locale.US, "Each of the %d people pays: R%.2f",
                shares.length, shares[0]);
        String serviceText = "Service rated: " + selectedService.toUpperCase();

        tvTipAmount.setText(tipText);
        tvShareAmount.setText(shareText);
        tvServiceMessage.setText(serviceText);
    }
}
