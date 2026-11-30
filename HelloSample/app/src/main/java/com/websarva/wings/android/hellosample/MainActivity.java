
package com.websarva.wings.android.hellosample;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btClick = findViewById(R.id.btClick);
        Button btClear = findViewById(R.id.btClear);

        HelloListener listener = new HelloListener();

        btClick.setOnClickListener(listener);
        btClear.setOnClickListener(listener);
    }

    // ボタンをクリックしたときのリスナクラス。
    private class HelloListener implements View.OnClickListener {

        @Override
        public void onClick(View view) {

            EditText input = findViewById(R.id.etName);
            TextView output = findViewById(R.id.tvOutput);

            // 表示ボタンを押したとき
            if (view.getId() == R.id.btClick) {

                String inputStr = input.getText().toString();

                output.setText(inputStr + "さん、こんにちは！");
            }

            // クリアボタンを押したとき
            else if (view.getId() == R.id.btClear) {

                input.setText("");
                output.setText("");
            }
        }
    }
}
