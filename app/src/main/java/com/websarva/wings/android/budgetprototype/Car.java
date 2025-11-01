package com.websarva.wings.android.budgetprototype;

public class Car {
    /*フィールド*/
    String name ;//クラス
    int capacity;//定員
    int insurance;//免責補償料
    int chargeSix;//6時間料金
    int chargeHalfDay;//12時間料金
    int chargeDay;//24時間料金
    int extensionDay;//1日延長料金
    int extensionOneHour;//1時間延長料金

    /*コンストラクタ*/
    public Car(String name,int capacity,int insurance,
               int chargeSix,int chargeHalfDay,int chargeDay,
               int extensionDay,int extensionOneHour) {
        this.name = name;
        this.capacity = capacity;
        this.insurance = insurance;
        this.chargeSix = chargeSix;
        this.chargeHalfDay = chargeHalfDay;
        this.chargeDay = chargeDay;
        this.extensionDay = extensionDay;
        this.extensionOneHour = extensionOneHour;
    }

    /*フィールド変数をそれぞれ返すメソッド getter*/
    public String getName() {
        return this.name;
    }
    public int getCapacity() {
        return this.capacity;
    }
    public int getInsurance() {
        return this.insurance;
    }
    public int getChargeSix() {
        return this.chargeSix;
    }
    public int getChargeHalfDay() {
        return this.chargeHalfDay;
    }
    public int getChargeDay() {
        return this.chargeDay;
    }
    public int getExtensionDay() {
        return this.extensionDay;
    }
    public int getExtensionOneHour() {
        return this.extensionOneHour;
    }
}
