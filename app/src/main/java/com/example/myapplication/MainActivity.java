package com.example.myapplication;
import android.Manifest;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.telephony.SmsManager;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

public class MainActivity extends AppCompatActivity {

    EditText etUnits, etPhone;
    Button btnCalculate;
    TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etUnits = findViewById(R.id.etUnits);
        etPhone = findViewById(R.id.etPhone);
        btnCalculate = findViewById(R.id.btnCalculate);
        tvResult = findViewById(R.id.tvResult);

        // Request SMS Permission
        ActivityCompat.requestPermissions(this,
                new String[]{Manifest.permission.SEND_SMS}, 1);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                int units = Integer.parseInt(etUnits.getText().toString());
                String phone = etPhone.getText().toString();

                double bill = calculateBill(units);

                tvResult.setText("Total Bill: ₹" + bill);

                sendSMS(phone, "Your Electricity Bill is ₹" + bill);
            }
        });
    }

    // Bill Calculation Logic
    private double calculateBill(int units) {
        double bill;

        if (units <= 100)
            bill = units * 1.5;
        else if (units <= 300)
            bill = (100 * 1.5) + (units - 100) * 2.5;
        else
            bill = (100 * 1.5) + (200 * 2.5) + (units - 300) * 4;

        return bill;
    }

    // Send SMS
    private void sendSMS(String phone, String message) {
        try {
            SmsManager sms = SmsManager.getDefault();
            sms.sendTextMessage(phone, null, message, null, null);
            Toast.makeText(this, "SMS sent successfully", Toast.LENGTH_LONG).show();
        } catch (Exception e) {
            Toast.makeText(this, "SMS failed", Toast.LENGTH_LONG).show();
        }
    }
}