package com.websarva.wings.android.budgetprototype;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.util.Log;
import android.widget.EditText;
import android.widget.TextView;


public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    public void onButton(View view){
        String DepartureDateStr; String DepartureTimeStr;
                String ReturnDateStr; String ReturnTimeStr;
                String discountRate;String VehicleClass;

                //出発日
                EditText DepartureDateStrEd = (EditText)findViewById(R.id.DepartureDateStr);
                DepartureDateStr = DepartureDateStrEd.getText().toString();

                //出発時間
                EditText DepartureTimeStrEd = (EditText)findViewById(R.id.DepartureTimeStr);
                DepartureTimeStr = DepartureTimeStrEd.getText().toString();

                //返却日
                EditText ReturnDateStrEd =(EditText)findViewById(R.id.ReturnDateStr);
                ReturnDateStr = ReturnDateStrEd.getText().toString();

                //返却時間
                EditText ReturnTimeStrEd = (EditText)findViewById(R.id.ReturnTimeStr);
                ReturnTimeStr = ReturnTimeStrEd.getText().toString();

                //割引率
                EditText discountRateStr = (EditText)findViewById(R.id.discountRate);
                discountRate  = discountRateStr.getText().toString();

                //車両クラス
                EditText VehicleClassEd = (EditText)findViewById(R.id.VehicleClass);
                VehicleClass = VehicleClassEd.getText().toString().toUpperCase();//入力文字を大文字変換
                //VehicleClass = VehicleClassEd.getText().toString();

       int RentalTime;//貸渡時間
        Car CarClass;//クラス
        int DiscountRate;//割引
        int ChargeBase; //
        int ChargeInsurance;
        int ChargeSp;


                DayAndTime RentalPeriod = new DayAndTime(DepartureDateStr,DepartureTimeStr,ReturnDateStr,ReturnTimeStr);
                //貸渡時間を表示する
                RentalTime = RentalPeriod.RentalTimeCalc();
                ((TextView)findViewById(R.id.RentalTime)).setText(""+RentalTime);


                Vehicle Vehicle = new Vehicle();
                CarClass = Vehicle.CreateCar(VehicleClass);


                Discount discount = new Discount();
                DiscountRate = discount.DiscountValue(discountRate);


                RentalPriceCalc Charge = new RentalPriceCalc(RentalTime, CarClass, DiscountRate);

                ChargeBase = Charge.BasePrice();
                ((TextView)findViewById(R.id.ChargeBase)).setText(""+ChargeBase);

                ChargeInsurance = Charge.InsurancePrice();
                ((TextView)findViewById(R.id.ChargeInsurance)).setText(""+ChargeInsurance);

                ChargeSp = Charge.SpPrice();
                ((TextView)findViewById(R.id.ChargeSp)).setText(""+ChargeSp);



           /* try {
                String DepartureDateStr; String DepartureTimeStr;
                String ReturnDateStr; String ReturnTimeStr;
                String discountRate;String VehicleClass;
                //出発日
                EditText DepartureDateStrEd = (EditText)findViewById(R.id.DepartureDateStr);
                DepartureDateStr = DepartureDateStrEd.getText().toString();
                //出発時間
                EditText DepartureTimeStrEd = (EditText)findViewById(R.id.DepartureTimeStr);
                DepartureTimeStr = DepartureTimeStrEd.getText().toString();
                //返却日
                EditText ReturnDateStrEd =(EditText)findViewById(R.id.ReturnDateStr);
                ReturnDateStr = ReturnDateStrEd.getText().toString();
                //返却時間
                EditText ReturnTimeStrEd = (EditText)findViewById(R.id.ReturnTimeStr);
                ReturnTimeStr = ReturnTimeStrEd.getText().toString();
                //割引率
                EditText discountRateStr = (EditText)findViewById(R.id.discountRate);
                discountRate  = discountRateStr.getText().toString();
                //車両クラス
                EditText VehicleClassEd = (EditText)findViewById(R.id.VehicleClass);
                VehicleClass = VehicleClassEd.getText().toString().toUpperCase();//入力文字を大文字変換
                //VehicleClass = VehicleClassEd.getText().toString();
                int RentalTime; // 貸渡時間
                Car CarClass;   // クラス
                int DiscountRate; // 割引
                int ChargeBase; //
                int ChargeInsurance;
                int ChargeSp;

                // DayAndTime クラスのインスタンス作成
                Log.d("Debug", "Creating DayAndTime instance");
                DayAndTime RentalPeriod = new DayAndTime(DepartureDateStr,DepartureTimeStr,ReturnDateStr,ReturnTimeStr);
                //貸渡時間を表示する
                RentalTime = RentalPeriod.RentalTimeCalc();
                ((TextView)findViewById(R.id.RentalTime)).setText(""+RentalTime);

                // Vehicle クラスのインスタンス作成
                Log.d("Debug", "Creating Vehicle instance");
                Vehicle Vehicle = new Vehicle();
                CarClass = Vehicle.CreateCar(VehicleClass);
                if (CarClass == null) {
                    Log.e("Error", "CreateCar returned null");
                    return; // クラッシュ防止
                }

                // 割引値を計算
                Log.d("Debug", "Calculating Discount");
                Discount discount = new Discount();
                DiscountRate = discount.DiscountValue(discountRate);

                // RentalPriceCalc クラスのインスタンス作成と計算
                Log.d("Debug", "Calculating Rental Price");
                RentalPriceCalc Charge = new RentalPriceCalc(RentalTime, CarClass, DiscountRate);

                ChargeBase = Charge.BasePrice();
                ((TextView)findViewById(R.id.ChargeBase)).setText(""+ChargeBase);

                ChargeInsurance = Charge.InsurancePrice();
                ((TextView)findViewById(R.id.ChargeInsurance)).setText(""+ChargeInsurance);

                ChargeSp = Charge.SpPrice();
                ((TextView)findViewById(R.id.ChargeSp)).setText(""+ChargeSp);

                Log.d("Debug", "Rental Price Calculation Completed");
            } catch (Exception e) {
                // エラー内容をログに出力
                Log.e("Error", "Exception occurred in onButton: " + e.getMessage());
                e.printStackTrace();
            }*/
    }

    public void onClear(View view){
        ((TextView)findViewById(R.id.RentalTime)).setText("");
        ((TextView)findViewById(R.id.ChargeBase)).setText("");
        ((TextView)findViewById(R.id.ChargeInsurance)).setText("");
        ((TextView)findViewById(R.id.ChargeSp)).setText("");
    }
}