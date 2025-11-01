package com.websarva.wings.android.budgetprototype;

import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class RentalPriceCalc extends AppCompatActivity {
    //各料金の値はBasePrice()、InsurancePrice()、SpPrice()で呼び出す
    /*フィールド*/
    //変数
    int ChargeBase = 0;
    int ChargeInsurance = 0;
    int ChargeSp = 0;
    int day = 0;
    int hour = 0;
    int money = 0;
    int SP = 770;

    public RentalPriceCalc(int RentalTime,Car CarClass,int DiscountRate) {
        this.day = RentalTime / 24;
        this.hour = RentalTime % 24;

        if(RentalTime <= 6) {
            this.money = CarClass.getChargeSix();
        }
        else if(RentalTime <= 12) {
            this.money = CarClass.getChargeHalfDay();
        }
        else if(RentalTime <= 24) {
            this.money = CarClass.getChargeDay();
        }
        else {
            this.money = (CarClass.getChargeDay())+(CarClass.getExtensionDay()*(this.day -1));
            int moneyD = (this.money)+CarClass.getExtensionDay();
            int moneyH = (this.money)+((CarClass.getExtensionOneHour())*this.hour);

            if(moneyD < moneyH) {
                this.money = moneyD;
            }
            else {
                this.money = moneyH;
            }
        }
        this.ChargeBase = (this.money*(100-DiscountRate)+50)/100;

        if(hour == 0 ) {
            this.ChargeInsurance = this.ChargeBase + (CarClass.getInsurance())*(day);
            this.ChargeSp = this.ChargeInsurance + (SP*(day));
        }
        else {
            this.ChargeInsurance = this.ChargeBase + (CarClass.getInsurance())*(day+1);
            this.ChargeSp = this.ChargeInsurance + (SP*(day+1));
        }
    }

    public int BasePrice() {
        return this.ChargeBase;
        //((TextView)findViewById(R.id.ChargeBase)).setText(""+this.ChargeBase);
    }
    public int InsurancePrice() {
        return this.ChargeInsurance;
    }
    public int SpPrice() {
        return this.ChargeSp;
        //((TextView)findViewById(R.id.ChargeSp)).setText(""+this.ChargeSp);
    }

}
