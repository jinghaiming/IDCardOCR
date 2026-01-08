package com.example.wzj01;

import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.json.JSONObject;

public class ResultActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_result);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        TextView textView = findViewById(R.id.txtResult);
        String jsonStr = getIntent().getStringExtra("json");

        try {
            JSONObject jsonObject = new JSONObject(jsonStr);
            JSONObject response = jsonObject.getJSONObject("Response");

            String name = response.optString("Name");
            String sex = response.optString("Sex");
            String nation = response.optString("Nation");
            String birth = response.optString("Birth");
            String address = response.optString("Address");
            String idNum = response.optString("IdNum");

            String result =
                    "身份证识别结果\n\n" +
                            "姓名：" + name + "\n" +
                            "性别：" + sex + "\n" +
                            "民族：" + nation + "\n" +
                            "出生日期：" + birth + "\n" +
                            "身份证号：" + idNum + "\n" +
                            "住址：" + address;

            textView.setText(result);

        } catch (Exception e) {
            e.printStackTrace();
            textView.setText("解析识别结果失败");
        }
    }
}
