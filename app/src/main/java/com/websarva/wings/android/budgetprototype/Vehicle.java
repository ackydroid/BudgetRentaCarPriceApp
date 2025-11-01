package com.websarva.wings.android.budgetprototype;

import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class Vehicle {
    /*mainメソッドにおいてCreateCar()とすると
     *入力した車両クラスのCarを作成する
     * */

    /*フィールド*/
    String VehicleClass;

    //出力変数
    Car CarClass;

    /*メソッド*/
    //入力した文字に対するCar情報を返すメソッド
    public Car CreateCar(String VehicleClass) {
        //入力変数
        this.VehicleClass = VehicleClass;

        try {//CarType enumから対応する車両クラスのインスタンスを取得
            CarType VehicleType = CarType.valueOf(VehicleClass);
            this.CarClass = VehicleType.car;
            return this.CarClass;
        }catch (IllegalArgumentException e) {//車両クラスに該当しない場合
            return null;
        }

    }
}
