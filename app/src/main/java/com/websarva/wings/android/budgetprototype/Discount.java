package com.websarva.wings.android.budgetprototype;

import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class Discount  {
    //DiscountValue()で割引率を返す
    /*フィールド*/
    int discountRate = 0;
    public int DiscountValue(String discountRate) {
        while(true) {
            int num = Integer.parseInt(discountRate);
            if(0<=num && num <= 100) {
                this.discountRate = num;
                break;
            }
        }
        return this.discountRate;
    }
}
