package com.websarva.wings.android.budgetprototype;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.Duration;
import java.util.Scanner;

public class DayAndTime {
    //mainメソッドにおいて、RentalTimeCalc()とすると貸渡時間を返す。
    /*フィールド*/

    //入力変数(文字列)
    String DepartureDateStr; String DepartureTimeStr;
    String ReturnDateStr; String ReturnTimeStr;

    //日付と時間のフォーマット
    DateTimeFormatter DateTimeFormatter;
    //変数(文字列から指定の方式へのキャスト)
    LocalDateTime DepartureDateTime;//出発日時
    LocalDateTime ReturnDateTime;//返却日時
    //貸渡期間を分単位で計算する変数(途中計算用)
    long RentalDurationMinutes;//Durationはlong型を返す
    long RentalHours;long RentalMinutes;

    //出力変数
    int  RentalTime;

    /*コンストラクタ*/
    public DayAndTime (String DepartureDateStr,String DepartureTimeStr,
    String ReturnDateStr,String ReturnTimeStr){

        //出発日
        this.DepartureDateStr = DepartureDateStr;

        //出発時間
        this.DepartureTimeStr = DepartureTimeStr;

        //返却日
        this.ReturnDateStr = ReturnDateStr;

        //返却時間
        this.ReturnTimeStr = ReturnTimeStr;

        //日付と時間のフォーマットを定義
        this.DateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-ddHH:mm");

        //入力変数をキャスト
        this.DepartureDateTime = LocalDateTime.parse(this.DepartureDateStr + this.DepartureTimeStr, this.DateTimeFormatter);
        this.ReturnDateTime = LocalDateTime.parse(this.ReturnDateStr+this.ReturnTimeStr,this.DateTimeFormatter);

        //貸渡期間の計算(単位 分)
        this.RentalDurationMinutes =Duration.between(this.DepartureDateTime,this.ReturnDateTime).toMinutes();

        //時間と分を計算する
        this.RentalHours = RentalDurationMinutes / 60;
        this.RentalMinutes = RentalDurationMinutes %60;

        //貸渡時間を計算する
        this.RentalTime =(int)this.RentalHours;
        if(RentalMinutes != 0) {
            this.RentalTime +=1;
        }

    }

    /*貸渡時間を返すメソッド*/
    public int RentalTimeCalc() {
        return RentalTime;
    }
}
